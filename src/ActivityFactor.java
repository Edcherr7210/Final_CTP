//Creating Calorie Plan
//Gets Active Status Of The User To Proceed With The Plan

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ActivityFactor extends JFrame implements ActionListener {
    JButton next, back, home;
    String user;
    JRadioButton sedentary, lightlyActive, moderatelyActive, veryActive, extraActive;
    ButtonGroup activityGroup;

    ActivityFactor(String user){
        this.user = user;

        // Initialize buttons
        next = new JButton("Next");
        back = new JButton("Back");
        home = new JButton("Home");
        JPanel body = new JPanel();
        JPanel header = new JPanel();

        // Setup the main frame
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(850, 500);
        this.setLayout(null);
        this.setLocationRelativeTo(null);

        // Setup body panel
        body.setLayout(null);
        body.setBounds(0, 0, 850, 500);
        body.setBackground(Color.DARK_GRAY);

        // Setup header panel
        header.setLayout(null);
        header.setBounds(0, 0, 850, 65);
        header.setBackground(Color.LIGHT_GRAY);

        // Configure navigation buttons
        next.setBounds(715, 15, 110, 35);
        next.setFont(new Font("Arial", Font.PLAIN, 14));
        next.setFocusable(false);
        next.setBackground(Color.WHITE);
        next.addActionListener(this);

        home.setBounds(30, 15, 110, 35);
        home.setFont(new Font("Arial", Font.PLAIN, 14));
        home.setFocusable(false);
        home.setBackground(Color.WHITE);
        home.addActionListener(this);

        back.setBounds(150, 15, 110, 35);
        back.setFont(new Font("Arial", Font.PLAIN, 14));
        back.setFocusable(false);
        back.setBackground(Color.WHITE);
        back.addActionListener(this);

        // Add navigation buttons to header
        header.add(next);
        header.add(home);
        header.add(back);


        JLabel title = new JLabel("Select Your Activity Level");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setBounds(270, 100, 400, 30);

        sedentary = new JRadioButton("Sedentary (Little or no exercise)");
        lightlyActive = new JRadioButton("Lightly Active (1–3 days/week)");
        moderatelyActive = new JRadioButton("Moderately Active (3–5 days/week)");
        veryActive = new JRadioButton("Very Active (6–7 days/week)");
        extraActive = new JRadioButton("Extra Active (Physical job or intense exercise)");

        // Set fonts and colors
        JRadioButton[] allButtons = {sedentary, lightlyActive, moderatelyActive, veryActive, extraActive};
        int y = 150;
        for (JRadioButton rb : allButtons) {
            rb.setFont(new Font("Arial", Font.PLAIN, 16));
            rb.setForeground(Color.WHITE);
            rb.setBackground(Color.DARK_GRAY);
            rb.setBounds(250, y, 400, 30);
            y += 40;
        }

        // Group radio buttons
        activityGroup = new ButtonGroup();
        activityGroup.add(sedentary);
        activityGroup.add(lightlyActive);
        activityGroup.add(moderatelyActive);
        activityGroup.add(veryActive);
        activityGroup.add(extraActive);

        // Add to body
        body.add(title);
        body.add(sedentary);
        body.add(lightlyActive);
        body.add(moderatelyActive);
        body.add(veryActive);
        body.add(extraActive);
        body.add(header);

        this.add(body);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == home) {
            try {
                new MainPage(this.user);
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            dispose();
        } else if (e.getSource() == back) {
            new CaloriePlan(this.user);
            dispose();
        } else if (e.getSource() == next) {
            // Determine which activity was selected
            double activityFactor = 1.2; // default sedentary
            if (lightlyActive.isSelected()) activityFactor = 1.375;
            else if (moderatelyActive.isSelected()) activityFactor = 1.55;
            else if (veryActive.isSelected()) activityFactor = 1.725;
            else if (extraActive.isSelected()) activityFactor = 1.9;

            // You can pass this factor to the next screen
            System.out.println("Selected Activity Factor: " + activityFactor);
            createConnection(activityFactor);
            new RateOfLoss(this.user);
            dispose();
        }
    }

    void createConnection(double activityFactor){
        try {

            Connection con = Database.getConnection();

            // Fixed SQL query - proper INSERT syntax
            String input = "UPDATE weightLoss SET ActivityFactor = ? Where Username = ? ";
            PreparedStatement pstmt = con.prepareStatement(input);
            pstmt.setDouble(1, activityFactor);
            pstmt.setString(2, this.user);

            pstmt.executeUpdate();

            // Close resources
            pstmt.close();
            con.close();

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }


}
