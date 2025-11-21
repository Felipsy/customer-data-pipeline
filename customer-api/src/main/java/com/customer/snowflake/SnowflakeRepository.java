package com.customer.snowflake;

import com.customer.dto.AddressDTO;
import com.customer.dto.CustomerDTO;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.*;

import static com.customer.snowflake.SnowflakeQueries.SELECT_CUSTOMERS_PAGED;
import static com.customer.snowflake.SnowflakeQueries.SELECT_CUSTOMER_BY_ID;

@Repository
public class SnowflakeRepository {

    private final DataSource dataSource;

    public SnowflakeRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<CustomerDTO> getCustomers(int page, int size) throws SQLException {
        int offset = (page - 1) * size;

        List<CustomerDTO> customers = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_CUSTOMERS_PAGED)) {

            ps.setInt(1, size);
            ps.setInt(2, offset);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                customers.add(mapRow(rs));
            }
        }

        return customers;
    }

    public Optional<CustomerDTO> getCustomerById(long id) throws SQLException {
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_CUSTOMER_BY_ID)) {

            ps.setLong(1, id);

            ResultSet rs = ps.executeQuery();
            if (!rs.next()) return Optional.empty();

            return Optional.of(mapRow(rs));
        }
    }

    private CustomerDTO mapRow(ResultSet rs) throws SQLException {
        AddressDTO address = null;
        // Si no hay address asociado, las columnas de a.* vienen null
        if (rs.getString("CA_STREET_NAME") != null ||
                rs.getString("CA_STREET_NUMBER") != null ||
                rs.getString("CA_CITY") != null ||
                rs.getString("CA_STATE") != null ||
                rs.getString("CA_COUNTRY") != null) {

            address = new AddressDTO(
                    rs.getString("CA_STREET_NAME"),
                    rs.getString("CA_STREET_NUMBER"),
                    rs.getString("CA_CITY"),
                    rs.getString("CA_STATE"),
                    rs.getString("CA_COUNTRY")
            );
        }

        return new CustomerDTO(
                rs.getLong("C_CUSTOMER_SK"),
                rs.getString("C_FIRST_NAME"),
                rs.getString("C_LAST_NAME"),
                rs.getObject("C_BIRTH_DAY") == null ? null : rs.getInt("C_BIRTH_DAY"),
                rs.getObject("C_BIRTH_MONTH") == null ? null : rs.getInt("C_BIRTH_MONTH"),
                rs.getObject("C_BIRTH_YEAR") == null ? null : rs.getInt("C_BIRTH_YEAR"),
                rs.getString("C_EMAIL_ADDRESS"),
                address,
                null // receivedAt se llena en consumer
        );
    }

}
