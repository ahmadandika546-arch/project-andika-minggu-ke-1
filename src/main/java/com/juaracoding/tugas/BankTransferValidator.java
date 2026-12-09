package com.juaracoding.tugas;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.juaracoding.oop.LoginPage;

public class BankTransferValidator {

    private static final Pattern TRANSFER_PATTERN = Pattern.compile(
            "TRX:\\s*(FT\\d{8}-\\d{6})\\s*\\|\\s*" +
                    "Waktu:\\s*(\\d{4}-\\d{2}-\\d{2}\\s+\\d{2}:\\d{2}:\\d{2})\\s*\\|\\s*" +
                    "Rek Asal:\\s*[^|]+\\|\\s*" +
                    "Rek Tujuan:\\s*([^(|]+?)\\s*\\(([^)]+)\\)\\s*\\|\\s*" +
                    "Nominal:\\s*(Rp\\s*[\\d.,]+)\\s*\\|\\s*" +
                    "Tipe:\\s*(BI-FAST|REALTIME_ONLINE|RTGS)\\s*\\|\\s*" +
                    "Status:\\s*\\w+");

    private static final DateTimeFormatter TIMESTAMP_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private static final LocalTime RTGS_OPEN_TIME = LocalTime.of(8, 0, 0);
    private static final LocalTime RTGS_CUTOFF_TIME = LocalTime.of(15, 0, 0);

    private static final double FEE_BI_FAST = 2500.00;
    private static final double FEE_REALTIME_ONLINE = 6500.00;
    private static final double FEE_RTGS = 30000.00;

    private static final Locale LOCALE_ID = Locale.forLanguageTag("id-ID");

    private record AuditRecord(
            String trxCode,
            LocalDateTime timestamp,
            String destAccount,
            String destName,
            String transferType,
            double netAmount,
            double adminFee,
            double totalDebit,
            String clearingStatus) {
    }

    public static void main(String[] args) {
        String[] rawTransfers = {
                "TRX: FT20261008-882190 | Waktu: 2026-10-08 09:15:30 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: BCA-8830192841 (Siti Rahma) | Nominal: Rp 2.500.000,00 | Tipe: BI-FAST | Status: SUCCESS",
                "TRX: FT20261008-882191 | Waktu: 2026-10-08 11:20:10 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: MANDIRI-1200098124 (Toko Komputer) | Nominal: Rp 14.750.000,00 | Tipe: REALTIME_ONLINE | Status: SUCCESS",
                "TRX: FT20261008-882192 | Waktu: 2026-10-08 14:45:00 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: BRI-0209182391 (Andi Wijaya) | Nominal: Rp 500.000,00 | Tipe: BI-FAST | Status: SUCCESS",
                "TRX: FT20261008-882193 | Waktu: 2026-10-08 20:10:45 | Rek Asal: 5210984122 (Budi Santoso) | Rek Tujuan: BNI-9910293841 (Rina Amelia) | Nominal: Rp 50.000.000,00 | Tipe: RTGS | Status: SUCCESS"
        };

        List<AuditRecord> auditedRecords = new ArrayList<>();
        double totalNetTransfer = 0.0;
        double totalAdminFee = 0.0;
        double grandTotalDebit = 0.0;

        for (String rawLog : rawTransfers) {
            AuditRecord record = parseAndAudit(rawLog.strip());
            auditedRecords.add(record);

            totalNetTransfer += record.netAmount();
            totalAdminFee += record.adminFee();
            grandTotalDebit += record.totalDebit();
        }

        printAuditTable(auditedRecords);
        printRecapitulation(totalNetTransfer, totalAdminFee, grandTotalDebit);
    }

    private static AuditRecord parseAndAudit(String rawLog) {
        Matcher matcher = TRANSFER_PATTERN.matcher(rawLog);
        if (!matcher.find()) {
            throw new IllegalArgumentException("Format mutasi tidak sesuai pola yang diharapkan: " + rawLog);
        }

        String trxCode = matcher.group(1).strip();
        String rawTimestamp = matcher.group(2).strip();
        String destAccount = matcher.group(3).strip();
        String destName = matcher.group(4).strip();
        String rawNominal = matcher.group(5).strip();
        String transferType = matcher.group(6).strip();

        double netAmount = parseCurrencyToDouble(rawNominal);
        double adminFee = calculateAdminFee(transferType);
        double totalDebit = netAmount + adminFee;

        LocalDateTime transactionDateTime = LocalDateTime.parse(rawTimestamp, TIMESTAMP_FORMATTER);
        String clearingStatus = evaluateClearingStatus(transferType, transactionDateTime.toLocalTime());

        return new AuditRecord(
                trxCode,
                transactionDateTime,
                destAccount,
                destName,
                transferType,
                netAmount,
                adminFee,
                totalDebit,
                clearingStatus);
    }

    public static double parseCurrencyToDouble(String rawCurrency) {
        if (rawCurrency == null || rawCurrency.isBlank()) {
            throw new IllegalArgumentException("Nominal uang tidak boleh kosong.");
        }

        String sanitized = rawCurrency
                .replace("Rp", "")
                .replaceAll("\\s+", "")
                .replace(".", "")
                .replace(",", ".")
                .strip();

        return Double.parseDouble(sanitized);
    }

    public static double calculateAdminFee(String transferType) {
        return switch (transferType) {
            case "BI-FAST" -> FEE_BI_FAST;
            case "REALTIME_ONLINE" -> FEE_REALTIME_ONLINE;
            case "RTGS" -> FEE_RTGS;
            default -> throw new IllegalArgumentException("Tipe transfer tidak dikenali: " + transferType);
        };
    }

    public static String evaluateClearingStatus(String transferType, LocalTime transactionTime) {
        if (!"RTGS".equals(transferType)) {
            return "-";
        }

        boolean withinOperationalWindow = !transactionTime.isBefore(RTGS_OPEN_TIME)
                && !transactionTime.isAfter(RTGS_CUTOFF_TIME);

        return withinOperationalWindow
                ? "[SAME_DAY_SETTLED]"
                : "[PENDING_NEXT_DAY_SETTLEMENT]";
    }

    private static void printAuditTable(List<AuditRecord> records) {
        // Lebar total presisi (tidak melebar ke bawah pada layar terminal standar)
        String line = "+-------------------+---------------------+------------------------------------+-----------------+------------------+---------------+------------------+-------------------------------+";
        String fmt = "| %-17s | %-19s | %-34s | %-15s | %16s | %13s | %16s | %-29s |%n";

        StringBuilder sb = new StringBuilder();
        sb.append("\n=== HASIL AUDIT MUTASI TRANSFER & BIAYA ADMIN ===\n");
        sb.append(line).append("\n");
        sb.append(String.format(
                fmt,
                "Kode Transaksi",
                "Timestamp",
                "Rekening & Nama Tujuan",
                "Tipe Transfer",
                "Nominal Transfer",
                "Biaya Admin",
                "Total Debit",
                "Status Kliring RTGS"));
        sb.append(line).append("\n");

        for (AuditRecord r : records) {
            String destinationInfo = r.destAccount() + " (" + r.destName() + ")";
            sb.append(String.format(
                    fmt,
                    r.trxCode(),
                    r.timestamp().format(TIMESTAMP_FORMATTER),
                    truncate(destinationInfo, 34),
                    r.transferType(),
                    formatRupiah(r.netAmount()),
                    formatRupiah(r.adminFee()),
                    formatRupiah(r.totalDebit()),
                    r.clearingStatus()));
        }

        sb.append(line).append("\n");
        System.out.print(sb);
    }

    private static void printRecapitulation(double totalNetTransfer, double totalAdminFee, double grandTotalDebit) {
        String line = "+-------------------------------------------------------+--------------------+";
        String fmt = "| %-53s | %18s |%n";

        StringBuilder summary = new StringBuilder();
        summary.append("\n=== REKAPITULASI LAPORAN UJI QA ===\n");
        summary.append(line).append("\n");
        summary.append(String.format(fmt, "Total Transfer Bersih", formatRupiah(totalNetTransfer)));
        summary.append(String.format(fmt, "Total Biaya Admin Perbankan", formatRupiah(totalAdminFee)));
        summary.append(line).append("\n");
        summary.append(String.format(fmt, "Total Pengurangan Saldo Nasabah (Grand Total Debit)",
                formatRupiah(grandTotalDebit)));
        summary.append(line).append("\n");
        System.out.print(summary);
    }

    private static String formatRupiah(double amount) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(LOCALE_ID);
        formatter.setMinimumFractionDigits(2);
        formatter.setMaximumFractionDigits(2);
        return formatter.format(amount).replace("Rp", "Rp ");
    }

    private static String truncate(String text, int maxLength) {
        if (text.length() <= maxLength) {
            return text;
        }
        return text.substring(0, maxLength - 3) + "...";
    }
}