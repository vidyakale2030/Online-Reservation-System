
package com.reservation.gui;

import com.reservation.dao.TrainDAO;
import com.reservation.dao.ReservationDAO;
import com.reservation.model.Reservation;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class ReservationFrame extends JFrame {

    JTextField passengerField;
    JTextField trainNumberField;
    JTextField trainNameField;
    JTextField dateField;
    JTextField sourceField;
    JTextField destinationField;

    JComboBox<String> classBox;

    TrainDAO trainDAO = new TrainDAO();

    public ReservationFrame() {

        setTitle("Online Reservation System - Booking");
        setSize(550, 570);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(10, 2, 10, 12));

        panel.setBorder(
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        panel.setBackground(new Color(230, 240, 250));

        JLabel heading = new JLabel("TRAIN RESERVATION");
        heading.setFont(new Font("Arial", Font.BOLD, 22));

        panel.add(heading);
        panel.add(new JLabel(""));

        panel.add(new JLabel("Passenger Name:"));
        passengerField = new JTextField();
        panel.add(passengerField);

        panel.add(new JLabel("Train Number:"));
        trainNumberField = new JTextField();
        panel.add(trainNumberField);

        panel.add(new JLabel("Train Name:"));
        trainNameField = new JTextField();
        trainNameField.setEditable(false);
        panel.add(trainNameField);

        panel.add(new JLabel("Class Type:"));

        String[] classes = {
                "Sleeper",
                "AC 3 Tier",
                "AC 2 Tier",
                "First AC"
        };

        classBox = new JComboBox<>(classes);
        panel.add(classBox);

        panel.add(new JLabel("Journey Date (YYYY-MM-DD):"));
        dateField = new JTextField();
        panel.add(dateField);

        panel.add(new JLabel("Source Station:"));
        sourceField = new JTextField();
        panel.add(sourceField);

        panel.add(new JLabel("Destination Station:"));
        destinationField = new JTextField();
        panel.add(destinationField);

        JButton bookButton = new JButton("BOOK TICKET");
        JButton cancelButton = new JButton("CANCEL TICKET");

        panel.add(bookButton);
        panel.add(cancelButton);

        trainNumberField.addFocusListener(
                new java.awt.event.FocusAdapter() {

                    public void focusLost(java.awt.event.FocusEvent e) {

                        loadTrainName();
                    }
                });

        bookButton.addActionListener(e -> bookTicket());

        cancelButton.addActionListener(e -> {

            dispose();

            new CancellationFrame();
        });

        add(panel);
        setVisible(true);
    }

    private void loadTrainName() {

        String number = trainNumberField.getText().trim();

        if (number.isEmpty()) {
            trainNameField.setText("");
            return;
        }

        try {

            int trainNumber = Integer.parseInt(number);

            String trainName =
                    trainDAO.getTrainName(trainNumber);

            if (trainName != null) {

                trainNameField.setText(trainName);

            } else {

                trainNameField.setText("");

                JOptionPane.showMessageDialog(
                        this, "Train number not found!"
                );
            }

        } catch (NumberFormatException ex) {

            trainNameField.setText("");

            JOptionPane.showMessageDialog(
                    this, "Enter a valid numeric train number!"
            );
        }
    }

    private void bookTicket() {

        String passenger = passengerField.getText().trim();
        String trainNumber = trainNumberField.getText().trim();
        String trainName = trainNameField.getText().trim();
        String date = dateField.getText().trim();
        String source = sourceField.getText().trim();
        String destination = destinationField.getText().trim();

        String classType =
                classBox.getSelectedItem().toString();

        // Empty field validation
        if (passenger.isEmpty() ||
                trainNumber.isEmpty() ||
                trainName.isEmpty() ||
                date.isEmpty() ||
                source.isEmpty() ||
                destination.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please fill all required fields!"
            );

            return;
        }

        // Train number validation
        int number;

        try {

            number = Integer.parseInt(trainNumber);

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this, "Train number must be numeric!"
            );

            return;
        }

        // Date validation
        try {

            LocalDate journeyDate =
                    LocalDate.parse(date);

            if (journeyDate.isBefore(LocalDate.now())) {

                JOptionPane.showMessageDialog(
                        this, "Journey date cannot be in the past!"
                );

                return;
            }

        } catch (DateTimeParseException ex) {

            JOptionPane.showMessageDialog(
                    this, "Enter date in YYYY-MM-DD format!"
            );

            return;
        }

        // Source and destination validation
        if (source.equalsIgnoreCase(destination)) {

            JOptionPane.showMessageDialog(
                    this, "Source and destination cannot be same!"
            );

            return;
        }

        // Verify train exists
        String verifiedTrainName =
                trainDAO.getTrainName(number);

        if (verifiedTrainName == null) {

            JOptionPane.showMessageDialog(
                    this, "Invalid train number!"
            );

            return;
        }

        // Create reservation object
        Reservation reservation = new Reservation();

        reservation.setPassengerName(passenger);
        reservation.setTrainNumber(number);
        reservation.setTrainName(verifiedTrainName);
        reservation.setClassType(classType);
        reservation.setJourneyDate(date);
        reservation.setSourceStation(source);
        reservation.setDestinationStation(destination);

        // Save booking
        ReservationDAO dao = new ReservationDAO();

        String pnr = dao.bookTicket(reservation);

        if (pnr != null) {

            JOptionPane.showMessageDialog(
                    this,
                    "BOOKING SUCCESSFUL!\n\n" +
                            "PNR Number: " + pnr + "\n" +
                            "Passenger: " + passenger + "\n" +
                            "Train: " + verifiedTrainName + "\n" +
                            "Train Number: " + number + "\n" +
                            "Class: " + classType + "\n" +
                            "Journey Date: " + date + "\n" +
                            "From: " + source + "\n" +
                            "To: " + destination,
                    "Booking Confirmation",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                    this, "Booking failed! Please try again."
            );
        }
    }

    private void clearFields() {

        passengerField.setText("");
        trainNumberField.setText("");
        trainNameField.setText("");
        dateField.setText("");
        sourceField.setText("");
        destinationField.setText("");

        classBox.setSelectedIndex(0);
    }
}
