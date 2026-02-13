package com.parichakra.nepalienglishdateconverter.repository;

import com.parichakra.nepalienglishdateconverter.model.AdDate;
import com.parichakra.nepalienglishdateconverter.model.BsDate;
import com.parichakra.nepalienglishdateconverter.model.DateMapping;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Optional;

@Repository
public class NepaliDateRepository {
    private final DataSource dataSource;

    public NepaliDateRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public Optional<DateMapping> findByBsDate(int year, int month, int day) {

        String sql = """
                SELECT bs_y, bs_m, bs_d,
                       ad_y, ad_m, ad_d, date_ad
                FROM date_converters
                WHERE bs_y = ? AND bs_m = ? AND bs_d = ?
                """;

        return executeQuery(sql, year, month, day);
    }

    public Optional<DateMapping> findByAdDate(int year, int month, int day) {

        String sql = """
                SELECT bs_y, bs_m, bs_d,
                       ad_y, ad_m, ad_d, date_ad
                FROM date_converters
                WHERE ad_y = ? AND ad_m = ? AND ad_d = ?
                """;

        return executeQuery(sql, year, month, day);
    }

    private Optional<DateMapping> executeQuery(String sql, int y, int m, int d) {

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, y);
            ps.setInt(2, m);
            ps.setInt(3, d);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    BsDate bs = new BsDate(
                            rs.getInt("bs_y"),
                            rs.getInt("bs_m"),
                            rs.getInt("bs_d")
                    );

                    AdDate ad = new AdDate(
                            rs.getInt("ad_y"),
                            rs.getInt("ad_m"),
                            rs.getInt("ad_d")
                    );

                    return Optional.of(
                            new DateMapping(bs, ad, rs.getString("date_ad"))
                    );
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Database error", e);
        }

        return Optional.empty();
    }

}
