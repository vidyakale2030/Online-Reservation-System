
package com.reservation.gui;

import com.reservation.dao.ReservationDAO;
import com.reservation.model.Reservation;

import javax.swing.*;
import java.awt.*;

public class CancellationFrame extends JFrame {

    JTextField pnrField;

    JTextArea detailsArea;

    JButton fetchButton;
    JButton cancelButton;

    ReservationDAO dao = new ReservationDAO();

    Reservation currentReservation;

    public CancellationFrame() {

        setTitle("Online Reservation System - Cancellation");

        setSize(500, 450);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        JPanel panel = new JPanel(null);

        panel.setBackground(new Color(230, 240, 250));

        JLabel heading = new JLabel("TICKET CANCELLATION");

        heading.setFont(new Font("Arial", Font.BOLD, 21));

        heading.setBounds(120, 25, 300, 30);

        panel.add(heading);

        JLabel pnrLabel = new JLabel("Enter PNR Number:");

        pnrLabel.setBounds(40, 90, 130, 25);

        panel.add(pnrLabel);

        pnrField = new JTextField();

        pnrField.setBounds(180, 90, 160, 28);

        panel.add(pnrField);

        fetchButton = new JButton("FETCH");

        fetchButton.setBounds(350, 90, 90, 28);

        panel.add(fetchButton);

        detailsArea = new JTextArea();

        detailsArea.setEditable(false);

        detailsArea.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane scrollPane =
                new JScrollPane(detailsArea);

        scrollPane.setBounds(40, 140, 400, 180);

        panel.add(scrollPane);

        cancelButton = new JButton("CONFIRM CANCELLATION");

        cancelButton.setBounds(110, 340, 230, 35);

        cancelButton.setEnabled(false);

        panel.add(cancelButton);

        fetchButton.addActionListener(e -> fetchReservation());

        cancelButton.addActionListener(e -> cancelReservation());

        add(panel);

        setVisible(true);
    }

    private void fetchReservation() {

        String pnr = pnrField.getText().trim();

        if (pnr.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please enter PNR number!"
            );

            return;
        }

        currentReservation = dao.getReservation(pnr);

        if (currentReservation != null) {

            detailsArea.setText(
                    "PNR Number: " +
                            currentReservation.getPnr() + "\n\n" +

                            "Passenger Name: " +
                            currentReservation.getPassengerName() + "\n\n" +

                            "Train Number: " +
                            currentReservation.getTrainNumber() + "\n\n" +

                            "Train Name: " +
                            currentReservation.getTrainName() + "\n\n" +

                            "Class: " +
                            currentReservation.getClassType() + "\n\n" +

                            "Journey Date: " +
                            currentReservation.getJourneyDate() + "\n\n" +

                            "Source: " +
                            currentReservation.getSourceStation() + "\n\n" +

                            "Destination: " +
                            currentReservation.getDestinationStation()
            );

            cancelButton.setEnabled(true);

        } else {

            currentReservation = null;

            detailsArea.setText("");

            cancelButton.setEnabled(false);

            JOptionPane.showMessageDialog(
                    this, "No reservation found for this PNR!"
            );
        }
    }

    private void cancelReservation() {

        if (currentReservation == null) {
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to cancel this ticket?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            boolean deleted =
                    dao.cancelTicket(currentReservation.getPnr());

            if (deleted) {

                JOptionPane.showMessageDialog(
                        this, "Ticket cancelled successfully!"
                );

                currentReservation = null;

                detailsArea.setText("");

                pnrField.setText("");

                cancelButton.setEnabled(false);

            } else {

                JOptionPane.showMessageDialog(
                        this, "Cancellation failed!"
                );
            }
        }
    }
}
