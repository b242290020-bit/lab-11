package com.example.lab11;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BankAccount {
    private static final Logger logger = LogManager.getLogger(BankAccount.class);
    private double balance;

    public BankAccount(double initialBalance) {
        logger.trace("BankAccount() руу орж байна. initialBalance={}", initialBalance);
        if (initialBalance < 0) {
            logger.warn("Эхний үлдэгдэл {} сөрөг байж болохгүй. 0 болгож ашиглалаа.", initialBalance);
            this.balance = 0;
        } else {
            this.balance = initialBalance;
        }
        logger.info("Банкны данс үүслээ. Үлдэгдэл={}", balance);
        logger.trace("BankAccount()-оос гарч байна");
    }

    public void deposit(double amount) {
        logger.trace("deposit() руу орж байна. amount={}", amount);
        if (amount <= 0) {
            logger.warn("Буруу орлого хийх оролдлого: {} дүн 0-ээс их байх ёстой", amount);
            logger.trace("deposit()-оос өөрчлөлтгүй гарч байна");
            return;
        }

        logger.debug("Орлого хийхийн өмнөх үлдэгдэл: {}", balance);
        balance += amount;
        logger.debug("Орлого хийсний дараах үлдэгдэл: {}", balance);
        logger.info("{} төгрөгийн орлого хийгдлээ. Шинэ үлдэгдэл={}", amount, balance);
        logger.trace("deposit()-оос гарч байна");
    }

    public boolean withdraw(double amount) {
        logger.trace("withdraw() руу орж байна. amount={}", amount);
        if (amount <= 0) {
            logger.warn("Буруу зарлага хийх оролдлого: {} дүн 0-ээс их байх ёстой", amount);
            logger.trace("withdraw()-оос өөрчлөлтгүй гарч байна");
            return false;
        }

        logger.debug("Зарлага хийхийн өмнөх үлдэгдэл: {}", balance);
        if (amount > balance) {
            logger.error("Зарлага цуцлагдлаа: {} дүн нь одоогийн үлдэгдэл {}-ээс их байна", amount, balance);
            logger.trace("withdraw()-оос result=false утгатай гарч байна");
            return false;
        }

        balance -= amount;
        logger.debug("Зарлага хийсний дараах үлдэгдэл: {}", balance);
        logger.info("{} төгрөгийн зарлага хийгдлээ. Шинэ үлдэгдэл={}", amount, balance);
        logger.trace("withdraw()-оос result=true утгатай гарч байна");
        return true;
    }

    public double getBalance() {
        logger.trace("getBalance() руу орж байна");
        logger.debug("Одоогийн үлдэгдэл асуугдлаа: {}", balance);
        logger.trace("getBalance()-оос balance={} утгатай гарч байна", balance);
        return balance;
    }
}
