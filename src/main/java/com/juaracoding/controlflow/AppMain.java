package com.juaracoding.controlflow;

import com.juaracoding.UserAccount;

public class AppMain {

    public static void main(String[] args) {
        UserAccount andika = new UserAccount("dika", "andik@gmail.com", "admin");
        UserAccount fadli = new UserAccount();

        andika.printAccountInfo();
        fadli.printAccountInfo();

    }

}