
package com.reservation.dao;

import com.reservation.database.DBConnection;
import com.reservation.model.Reservation;

import java.sql.*;
import java.util.UUID;

public class ReservationDAO {

    // Generate unique PNR
    public String generatePNR() {

        return "PNR" +
                UUID.randomUUID()
                        .toString()
                        .replace("-", "")
                        .substring(0, 10)
                        .toUpperCase();
    }

    // Book ticket
    public String bookTicket(Reservation r) {

        String pnr;

        String sql = "INSERT INTO reservations " +
                "(pnr, passenger_name, train_number, train_name, " +
                "class_type, journey_date, source_station, destination_station) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            do {
                pnr = generatePNR();

                try (PreparedStatement check = con.prepareStatement(
                        "SELECT pnr FROM reservations WHERE pnr=?")) {

                    check.setString(1, pnr);

                    try (ResultSet rs = check.executeQuery()) {
                        if (!rs.next()) {
                            break;
                        }
                    }
                }

            } while (true);

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, pnr);
                ps.setString(2, r.getPassengerName());
                ps.setInt(3, r.getTrainNumber());
                ps.setString(4, r.getTrainName());
                ps.setString(5, r.getClassType());
                ps.setDate(6, Date.valueOf(r.getJourneyDate()));
                ps.setString(7, r.getSourceStation());
                ps.setString(8, r.getDestinationStation());

                ps.executeUpdate();

                return pnr;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Fetch reservation using PNR
    public Reservation getReservation(String pnr) {

        String sql = "SELECT * FROM reservations WHERE pnr=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, pnr);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Reservation r = new Reservation();

                r.setPnr(rs.getString("pnr"));
                r.setPassengerName(rs.getString("passenger_name"));
                r.setTrainNumber(rs.getInt("train_number"));
                r.setTrainName(rs.getString("train_name"));
                r.setClassType(rs.getString("class_type"));
                r.setJourneyDate(
                        rs.getDate("journey_date").toString()
                );
                r.setSourceStation(rs.getString("source_station"));
                r.setDestinationStation(rs.getString("destination_station"));

                return r;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // Cancel reservation
    public boolean cancelTicket(String pnr) {

        String sql = "DELETE FROM reservations WHERE pnr=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, pnr);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
