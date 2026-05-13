package com.example.lab11;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Customer {
    private static final Logger logger = LogManager.getLogger(Customer.class);

    private final String name;
    private final String email;

    public Customer(String name, String email) {
        logger.trace("Customer() руу орж байна. name={}, email={}", mask(name), maskEmail(email));
        this.name = name;
        this.email = email;
        logger.debug("Customer объект үүслээ. name={}, email={}", mask(name), maskEmail(email));
        logger.trace("Customer()-оос гарч байна");
    }

    public String getDomain() {
        logger.trace("getDomain() руу орж байна. customer={}", mask(name));
        logger.debug("getDomain() дуудагдлаа. email={}", maskEmail(email));

        if (email == null || email.isBlank()) {
            logger.warn("customer={} дээр email null эсвэл хоосон байна. UNKNOWN буцаана", mask(name));
            logger.trace("getDomain()-оос domain=UNKNOWN утгатай гарч байна");
            return "UNKNOWN";
        }

        int atIndex = email.indexOf('@');
        logger.debug("customer={} дээр @ тэмдгийн байрлал={}", mask(name), atIndex);
        if (atIndex < 0 || atIndex == email.length() - 1) {
            logger.warn("customer={} дээр email буруу форматтай байна: {}", mask(name), maskEmail(email));
            logger.trace("getDomain()-оос domain=UNKNOWN утгатай гарч байна");
            return "UNKNOWN";
        }

        String domain = email.substring(atIndex + 1).toUpperCase();
        logger.info("customer={} дээр email domain={} гэж тодорхойлогдлоо", mask(name), domain);
        logger.trace("getDomain()-оос domain={} утгатай гарч байна", domain);
        return domain;
    }

    private static String mask(String value) {
        if (value == null || value.length() < 2) {
            return "***";
        }
        return value.charAt(0) + "***" + value.charAt(value.length() - 1);
    }

    private static String maskEmail(String value) {
        if (value == null || value.isBlank()) {
            return "***";
        }
        int atIndex = value.indexOf('@');
        if (atIndex <= 1) {
            return "***";
        }
        return value.substring(0, 2) + "***" + value.substring(atIndex);
    }
}
