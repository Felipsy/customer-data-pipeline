package com.customer.snowflake;

public class SnowflakeQueries {

    public static final String SELECT_CUSTOMERS_PAGED = """
        SELECT
            c.C_CUSTOMER_SK,
            c.C_FIRST_NAME,
            c.C_LAST_NAME,
            c.C_EMAIL_ADDRESS,
            c.C_BIRTH_DAY,
            c.C_BIRTH_MONTH,
            c.C_BIRTH_YEAR,
            a.CA_STREET_NAME,
            a.CA_STREET_NUMBER,
            a.CA_CITY,
            a.CA_STATE,
            a.CA_COUNTRY
        FROM CUSTOMER c
        LEFT JOIN CUSTOMER_ADDRESS a
            ON c.C_CURRENT_ADDR_SK = a.CA_ADDRESS_SK
        ORDER BY c.C_CUSTOMER_SK
        LIMIT ? OFFSET ?
        """;

    public static final String SELECT_CUSTOMER_BY_ID = """
        SELECT
            c.C_CUSTOMER_SK,
            c.C_FIRST_NAME,
            c.C_LAST_NAME,
            c.C_EMAIL_ADDRESS,
            c.C_BIRTH_DAY,
            c.C_BIRTH_MONTH,
            c.C_BIRTH_YEAR,
            a.CA_STREET_NAME,
            a.CA_STREET_NUMBER,
            a.CA_CITY,
            a.CA_STATE,
            a.CA_COUNTRY
        FROM CUSTOMER c
        LEFT JOIN CUSTOMER_ADDRESS a
            ON c.C_CURRENT_ADDR_SK = a.CA_ADDRESS_SK
        WHERE c.C_CUSTOMER_SK = ?
        LIMIT 1
        """;
}
