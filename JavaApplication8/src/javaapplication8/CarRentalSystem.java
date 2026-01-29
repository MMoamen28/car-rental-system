package javaapplication8;

import javax.swing.*;
import java.awt.*; 
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;  

public class CarRentalSystem extends JFrame {

    private JPanel mainPanel, ownerPanel, renterPanel;
    private JButton ownerButton, renterButton, backButtonOwner, backButtonRenter, addCarButton, deleteCarButton, editCarButton;
    private DefaultListModel<String> carListModel;
    private JList<String> carList;
    private Inventory<Car> cars;
    private ArrayList<Rental> rentals;
    private DefaultListModel<String> rentalListModel;
    private JList<String> rentalList;

    public CarRentalSystem() {
        initializeUI();

        setVisible(true);
    }

    private void initializeUI() {
        setTitle("Car Rental System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        cars = new Inventory<>(); 
        rentals = new ArrayList<>();
        cars.addItem(new Car("BMW", 100));
        cars.addItem(new Car("Lancer", 80));
        cars.addItem(new Car("Mercedes", 120));

        mainPanel = new JPanel(new GridLayout(3, 1));
        ownerPanel = new JPanel(new BorderLayout());
        renterPanel = new JPanel(new GridLayout(10, 2));

        ownerButton = new JButton("Owner");
        renterButton = new JButton("Renter");
        backButtonOwner = new JButton("Back");
        backButtonRenter = new JButton("Back");
        addCarButton = new JButton("Add Car");
        deleteCarButton = new JButton("Delete Car");
        editCarButton = new JButton("Edit Car");

        carListModel = new DefaultListModel<>();
        carList = new JList<>(carListModel);
        updateCarList();

        rentalListModel = new DefaultListModel<>();
        rentalList = new JList<>(rentalListModel);
        updateRentalList();

        JLabel titleLabel = new JLabel("Welcome to Car Rental System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel);

        mainPanel.add(ownerButton);
        mainPanel.add(renterButton);

        add(mainPanel);

        ownerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showOwnerUI();
            }
        });

        renterButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showRenterUI();
            }
        });

        backButtonOwner.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showMainMenu();
            }
        });

        backButtonRenter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showMainMenu();
            }
        });

        addCarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addCar();
            }
        });

        deleteCarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteCar();
            }
        });

        editCarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editCar();
            }
        });

        setVisible(true);
    }

    private void showOwnerUI() {
        getContentPane().removeAll();
        ownerPanel.removeAll();

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addCarButton);
        buttonPanel.add(deleteCarButton);
        buttonPanel.add(editCarButton);

        ownerPanel.add(new JScrollPane(carList), BorderLayout.WEST);
        ownerPanel.add(buttonPanel, BorderLayout.NORTH);
        ownerPanel.add(backButtonOwner, BorderLayout.SOUTH);

        JLabel rentalInfoLabel = new JLabel("Rental Information:");
        ownerPanel.add(rentalInfoLabel, BorderLayout.CENTER);
        ownerPanel.add(new JScrollPane(rentalList), BorderLayout.EAST);

        add(ownerPanel);

        revalidate();
        repaint();
    }

    private void showRenterUI() {
        getContentPane().removeAll();
        renterPanel.removeAll();

        renterPanel.setLayout(new GridLayout(14, 2));

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField(20);
        JLabel phoneNumberLabel = new JLabel("Phone Number:");
        JTextField phoneNumberField = new JTextField(20);
        JLabel carLabel = new JLabel("Select Car:");
        JComboBox<String> carComboBox = new JComboBox<>(getCarNames());

        JLabel priceLabel = new JLabel("Price per Day:");
        JLabel priceDisplayLabel = new JLabel();

        
        if (carComboBox.getItemCount() > 0) {
            priceDisplayLabel.setText("$" + cars.getItems().get(0).getPrice());
        }

        JLabel rentalPeriodLabel = new JLabel("Rental Period:");
        JComboBox<String> rentalPeriodComboBox = new JComboBox<>(new String[]{"Day", "Month", "Year"});

        JLabel numberOfUnitsLabel = new JLabel("Number of Units:");
        JTextField numberOfUnitsField = new JTextField(20);

        JLabel paymentMethodLabel = new JLabel("Payment Method:");
        JComboBox<String> paymentMethodComboBox = new JComboBox<>(new String[]{"Cash", "Credit Card"});

     
        JLabel creditCardLabel = new JLabel("Credit Card Information:");
        JLabel creditCardNumberLabel = new JLabel("Card Number:");
        JTextField creditCardNumberField = new JTextField(20);
        JLabel expirationDateLabel = new JLabel("Expiration Date:");
        JTextField expirationDateField = new JTextField(20);
        JLabel cvvLabel = new JLabel("CVV:");
        JTextField cvvField = new JTextField(10);
        
        creditCardLabel.setVisible(false);
        creditCardNumberLabel.setVisible(false);
        creditCardNumberField.setVisible(false);
        expirationDateLabel.setVisible(false);
        expirationDateField.setVisible(false);
        cvvLabel.setVisible(false);
        cvvField.setVisible(false);

        JButton rentButton = new JButton("Rent");

        renterPanel.add(nameLabel);
        renterPanel.add(nameField);
        renterPanel.add(phoneNumberLabel);
        renterPanel.add(phoneNumberField);
        renterPanel.add(carLabel);
        renterPanel.add(carComboBox);
        renterPanel.add(priceLabel);
        renterPanel.add(priceDisplayLabel);
        renterPanel.add(rentalPeriodLabel);
        renterPanel.add(rentalPeriodComboBox);
        renterPanel.add(numberOfUnitsLabel);
        renterPanel.add(numberOfUnitsField);
        renterPanel.add(paymentMethodLabel);
        renterPanel.add(paymentMethodComboBox);
        renterPanel.add(creditCardLabel);
        renterPanel.add(new JLabel());
        renterPanel.add(creditCardNumberLabel);
        renterPanel.add(creditCardNumberField);
        renterPanel.add(expirationDateLabel);
        renterPanel.add(expirationDateField);
        renterPanel.add(cvvLabel);
        renterPanel.add(cvvField);
        renterPanel.add(rentButton);
        renterPanel.add(backButtonRenter);

      
        paymentMethodComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedPaymentMethod = (String) paymentMethodComboBox.getSelectedItem();
                if (selectedPaymentMethod.equals("Credit Card")) {
                    // Show credit card information fields
                    creditCardLabel.setVisible(true);
                    creditCardNumberLabel.setVisible(true);
                    creditCardNumberField.setVisible(true);
                    expirationDateLabel.setVisible(true);
                    expirationDateField.setVisible(true);
                    cvvLabel.setVisible(true);
                    cvvField.setVisible(true);
                } else {
                    // Hide credit card information fields
                    creditCardLabel.setVisible(false);
                    creditCardNumberLabel.setVisible(false);
                    creditCardNumberField.setVisible(false);
                    expirationDateLabel.setVisible(false);
                    expirationDateField.setVisible(false);
                    cvvLabel.setVisible(false);
                    cvvField.setVisible(false);
                }
            }
        });

        carComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = carComboBox.getSelectedIndex();
                if (selectedIndex >= 0) {
                    priceDisplayLabel.setText("$" + cars.getItems().get(selectedIndex).getPrice());
                }
            }
        });

        rentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();
                String phoneNumber = phoneNumberField.getText().trim();
                int selectedIndex = carComboBox.getSelectedIndex();
                String selectedCarName = (String) carComboBox.getSelectedItem();
                String rentalPeriod = (String) rentalPeriodComboBox.getSelectedItem();
                String numberOfUnitsText = numberOfUnitsField.getText().trim();
                String paymentMethod = (String) paymentMethodComboBox.getSelectedItem();

               
                if (name.isEmpty() || phoneNumber.isEmpty() || selectedIndex == -1 || numberOfUnitsText.isEmpty() || paymentMethod == null || (paymentMethod.equals("Credit Card") && (creditCardNumberField.getText().trim().isEmpty() || expirationDateField.getText().trim().isEmpty() || cvvField.getText().trim().isEmpty()))) {
                    JOptionPane.showMessageDialog(null, "Please fill in all fields before renting a car.");
                } else {
                    int numberOfUnits = Integer.parseInt(numberOfUnitsText);
                    int totalPrice = 0;

                    if (selectedIndex >= 0) {
                        Car selectedCar = cars.getItems().get(selectedIndex);

                        if (selectedCar.isRented()) {
                            JOptionPane.showMessageDialog(null, "Sorry, the selected car is not available for rent.");
                            return;
                        }

                        int unitPrice = selectedCar.getPrice();
                        switch (rentalPeriod) {
                            case "Day":
                                totalPrice = unitPrice * numberOfUnits;
                                break;
                            case "Month":
                                totalPrice = unitPrice * 30 * numberOfUnits; // Assuming 30 days in a month
                                break;
                            case "Year":
                                totalPrice = unitPrice * 365 * numberOfUnits; // Assuming 365 days in a year
                                break;
                        }

                       
                        rentals.add(new Rental(name, phoneNumber, selectedCarName, numberOfUnits + " " + rentalPeriod, totalPrice, paymentMethod));
                        updateRentalList();

                       
                        selectedCar.setRented(true);

                        
                        String rentalInfo = "Rental Successful!\nName: " + name + "\nPhone Number: " + phoneNumber
                                + "\nSelected Car: " + selectedCarName + "\nRental Period: " + rentalPeriod
                                + "\nNumber of Units: " + numberOfUnits + "\nPayment Method: " + paymentMethod
                                + "\nTotal Price: $" + totalPrice;
                        JOptionPane.showMessageDialog(null, rentalInfo);
                    } else {
                        JOptionPane.showMessageDialog(null, "Please select a car to rent.");
                    }
                }
            }
        });

        add(renterPanel);

        revalidate();
        repaint();
    }

    private void showMainMenu() {
        getContentPane().removeAll();
        mainPanel.removeAll();

        
        JLabel titleLabel = new JLabel("Welcome to Car Rental System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel);

        mainPanel.setLayout(new GridLayout(3, 1)); 
        mainPanel.add(ownerButton);
        mainPanel.add(renterButton);

        add(mainPanel);

        revalidate();
        repaint();
    }

    private void updateCarList() {
        carListModel.clear();
        for (Car car : cars.getItems()) {
            carListModel.addElement(car.getName() + " - $" + car.getPrice() + "/day (Available: " + (car.isAvailable() ? "Yes" : "No") + ")");
        }
    }

    private void updateRentalList() {
        rentalListModel.clear();
        for (Rental rental : rentals) {
            rentalListModel.addElement(rental.toString());
        }
    }

    private String[] getCarNames() {
        List<Car> carItems = cars.getItems(); 
        String[] carNames = new String[carItems.size()]; 
        for (int i = 0; i < carItems.size(); i++) {
            carNames[i] = carItems.get(i).getName();
        }
        return carNames;
    }

    private void addCar() {
        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();
        Object[] message = {
            "Car Name:", nameField,
            "Price per Day:", priceField
        };

        int option = JOptionPane.showConfirmDialog(null, message, "Add Car", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String name = nameField.getText();
            int price;
            try {
                price = Integer.parseInt(priceField.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid price. Please enter a number.");
                return;
            }

            cars.addItem(new Car(name, price));
            updateCarList();
        }
    }

    private void deleteCar() {
        int selectedIndex = carList.getSelectedIndex();
        if (selectedIndex != -1) {
            cars.removeItem(cars.getItems().get(selectedIndex));
            updateCarList();
        } else {
            JOptionPane.showMessageDialog(null, "Please select a car to delete.");
        }
    }

    private void editCar() {
        int selectedIndex = carList.getSelectedIndex();
        if (selectedIndex != -1) {
            Car selectedCar = cars.getItems().get(selectedIndex);
            JTextField nameField = new JTextField(selectedCar.getName());
            JTextField priceField = new JTextField(String.valueOf(selectedCar.getPrice()));
            Object[] message = {
                "Car Name:", nameField,
                "Price per Day:", priceField
            };

            int option = JOptionPane.showConfirmDialog(null, message, "Edit Car", JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION) {
                String name = nameField.getText();
                int price;
                try {
                    price = Integer.parseInt(priceField.getText());
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Invalid price. Please enter a number.");
                    return;
                }

                selectedCar.setName(name);
                selectedCar.setPrice(price);
                updateCarList();
            }
        } else {
            JOptionPane.showMessageDialog(null, "Please select a car to edit.");
        }
    }

    public static void main(String[] args) {
        new CarRentalSystem();
    }
}
