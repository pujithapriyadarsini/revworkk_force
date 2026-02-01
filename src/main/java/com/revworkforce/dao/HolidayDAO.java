package com.revworkforce.dao;

import com.revworkforce.model.Holiday;
import com.revworkforce.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HolidayDAO {

    public List<Holiday> getAllHolidays() {

        List<Holiday> list = new ArrayList<>();

        String sql =
                "SELECT holiday_id, holiday_name, holiday_date " +
                        "FROM holidays ORDER BY holiday_date";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Holiday(
                        rs.getInt("holiday_id"),
                        rs.getString("holiday_name"),
                        rs.getString("holiday_date")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
