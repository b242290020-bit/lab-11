package com.example.lab11;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Lab11 logging demo эхэллээ");

        simulateFatalConfigurationCheck();

        BankAccount account = new BankAccount(1000);
        account.deposit(250);
        account.deposit(-50);
        account.withdraw(120);
        account.withdraw(5000);
        account.getBalance();

        Customer validCustomer = new Customer("Bat", "bat@example.com");
        Customer nullEmailCustomer = new Customer("Saraa", null);
        Customer invalidEmailCustomer = new Customer("Bold", "invalid-email");

        logger.info("Хэвийн customer-ийн domain={}", validCustomer.getDomain());
        logger.info("Null email-тэй customer-ийн domain={}", nullEmailCustomer.getDomain());
        logger.info("Буруу email-тэй customer-ийн domain={}", invalidEmailCustomer.getDomain());

        logger.info("Lab11 logging demo дууслаа");
    }

    private static void simulateFatalConfigurationCheck() {
        String region = System.getenv("BANK_REGION");
        if (region == null || region.isBlank()) {
            logger.fatal("Критик тохиргоо дутуу байна: BANK_REGION environment variable тохируулагдаагүй");
        } else {
            logger.info("BANK_REGION={}", region);
        }
    }
}
