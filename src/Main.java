import javax.swing.*;
import java.awt.*;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Taxi Service");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);
            frame.setLayout(new BorderLayout());

            JTextArea resultArea = new JTextArea();
            resultArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(resultArea);
            frame.add(scrollPane, BorderLayout.CENTER);

            JButton dispatcherListButton = new JButton("Список диспетчерів");
            JButton avgCostButton = new JButton("Середня вартість");
            JButton clientsButton = new JButton("Клієнти, що очікують");
            JButton clientsByTimeButton = new JButton("Клієнти до часу");
            JButton popularAddressButton = new JButton("Популярна адреса");
            JButton urgentRideButton = new JButton("Термінова поїздка");
            JButton addDispatcherButton = new JButton("Додати диспетчера");
            JButton addClientButton = new JButton("Додати клієнта");

            JPanel panel = new JPanel();
            panel.setLayout(new GridLayout(8, 1, 5, 5));
            panel.add(dispatcherListButton);
            panel.add(avgCostButton);
            panel.add(clientsButton);
            panel.add(clientsByTimeButton);
            panel.add(popularAddressButton);
            panel.add(urgentRideButton);
            panel.add(addDispatcherButton);
            panel.add(addClientButton);
            frame.add(panel, BorderLayout.WEST);

            TaxiService taxiService = new TaxiService();

            // Виведення списку диспетчерів
            dispatcherListButton.addActionListener(e -> {
                if (taxiService.getDispatchers().isEmpty()) {
                    resultArea.setText("Список диспетчерів порожній.");
                } else {
                    StringBuilder result = new StringBuilder("Список диспетчерів:\n\n");
                    for (Dispatcher dispatcher : taxiService.getDispatchers()) {
                        result.append("Диспетчер: ").append(dispatcher.getName()).append("\n");
                        result.append("Телефон: ").append(dispatcher.getPhone()).append("\n");
                        result.append("Фірма: ").append(dispatcher.getCompany()).append("\n\n");
                    }
                    resultArea.setText(result.toString());
                }
            });

            // Середня вартість
            avgCostButton.addActionListener(e -> {
                double avgCost = taxiService.getAverageCost();
                resultArea.setText("Середня вартість поїздки: " + Math.round(avgCost));
            });

            // Список клієнтів, що очікують таксі
            clientsButton.addActionListener(e -> {
                if (taxiService.getClients().isEmpty()) {
                    resultArea.setText("Список клієнтів порожній.");
                } else {
                    StringBuilder result = new StringBuilder("Список клієнтів, які очікують таксі:\n\n");
                    for (Client client : taxiService.getClients()) {
                        result.append("ID: ").append(client.getRideId()).append("\n");
                        result.append("Клієнт: ").append(client.getName()).append("\n");
                        result.append("Час подачі: ").append(client.getPickupTime()).append("\n");
                        result.append("Адреса відправлення: ").append(client.getPickupAddress()).append("\n");
                        result.append("Адреса прибуття: ").append(client.getDestinationAddress()).append("\n");
                        result.append("Вартість: ").append(client.getCost()).append("\n\n");
                    }
                    resultArea.setText(result.toString());
                }
            });

            // Клієнти до часу
            clientsByTimeButton.addActionListener(e -> {
                String time = JOptionPane.showInputDialog(frame, "Введіть час (наприклад, 10:00):");
                if (time != null) {
                    StringBuilder result = new StringBuilder("Клієнти, що очікують таксі до " + time + ":\n\n");
                    for (Client client : taxiService.getClientsWaitingForTaxi(time)) {
                        result.append("ID: ").append(client.getRideId()).append("\n");
                        result.append("Клієнт: ").append(client.getName()).append("\n");
                        result.append("Час подачі: ").append(client.getPickupTime()).append("\n");
                        result.append("Адреса відправлення: ").append(client.getPickupAddress()).append("\n");
                        result.append("Адреса прибуття: ").append(client.getDestinationAddress()).append("\n");
                        result.append("Вартість: ").append(client.getCost()).append("\n\n");
                    }
                    resultArea.setText(result.toString());
                }
            });

            // Популярна адреса
            popularAddressButton.addActionListener(e -> {
                String address = taxiService.getMostPopularPickupAddress();
                resultArea.setText("Адреса відправлення, яку замовляють частіше інших:\n" + address);
            });

            // Термінова поїздка
            urgentRideButton.addActionListener(e -> {
                Client urgentRide = taxiService.getMostUrgentRide();
                if (urgentRide != null) {
                    StringBuilder result = new StringBuilder("Найбільш термінова поїздка:\n\n");
                    result.append("ID: ").append(urgentRide.getRideId()).append("\n");
                    result.append("Клієнт: ").append(urgentRide.getName()).append("\n");
                    result.append("Час подачі: ").append(urgentRide.getPickupTime()).append("\n");
                    result.append("Адреса відправлення: ").append(urgentRide.getPickupAddress()).append("\n");
                    result.append("Адреса прибуття: ").append(urgentRide.getDestinationAddress()).append("\n");
                    result.append("Вартість: ").append(urgentRide.getCost()).append("\n");
                    resultArea.setText(result.toString());
                } else {
                    resultArea.setText("Немає доступних термінових поїздок.");
                }
            });

            // Додавання диспетчера
            addDispatcherButton.addActionListener(e -> {
                String name = JOptionPane.showInputDialog(frame, "Ім'я диспетчера:");
                String company = JOptionPane.showInputDialog(frame, "Назва компанії:");

                // Встановлення значення для телефону за замовчуванням
                String phone = JOptionPane.showInputDialog(frame, "Телефон диспетчера (без префіксу +380):", "+380");

                // Додаємо префікс +380 автоматично
                if (phone != null && !phone.startsWith("+380")) {
                    phone = "+380" + phone.replaceAll("[^0-9]", ""); // Очищаємо всі символи, окрім цифр
                }

                // Перевірка на пусті рядки
                if (name == null || name.trim().isEmpty() || company == null || company.trim().isEmpty() || phone == null || phone.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Всі поля повинні бути заповнені!");
                    return;
                }

                // Перевірка формату номеру телефону (приклад для українських номерів)
                String phoneRegex = "^\\+380\\d{9}$";
                if (!Pattern.matches(phoneRegex, phone)) {
                    JOptionPane.showMessageDialog(frame, "Невірний формат телефону! Введіть номер у форматі +380123456789");
                    return;
                }

                Dispatcher dispatcher = new Dispatcher(name, phone, company);
                taxiService.addDispatcher(dispatcher);
                JOptionPane.showMessageDialog(frame, "Диспетчер доданий успішно!");
            });

            // Додавання клієнта
            addClientButton.addActionListener(e -> {
                try {
                    String rideIdStr = JOptionPane.showInputDialog(frame, "ID поїздки:");
                    if (rideIdStr == null || rideIdStr.trim().isEmpty()) {
                        JOptionPane.showMessageDialog(frame, "ID поїздки не може бути порожнім!");
                        return;
                    }
                    int rideId = Integer.parseInt(rideIdStr);

                    String name = JOptionPane.showInputDialog(frame, "Ім'я клієнта:");
                    if (name == null || name.trim().isEmpty() || !name.matches("[a-zA-Zа-яА-Я ]+")) {
                        JOptionPane.showMessageDialog(frame, "Ім'я клієнта повинно містити лише букви!");
                        return;
                    }

                    String pickupTime = JOptionPane.showInputDialog(frame, "Час подачі (HH:mm):");
                    if (pickupTime == null || !pickupTime.matches("^([01]?\\d|2[0-3]):[0-5]\\d$")) {
                        JOptionPane.showMessageDialog(frame, "Час подачі повинен бути у форматі HH:mm!");
                        return;
                    }

                    String pickupAddress = JOptionPane.showInputDialog(frame, "Адреса відправлення:");
                    if (pickupAddress == null || pickupAddress.trim().length() < 5) {
                        JOptionPane.showMessageDialog(frame, "Адреса відправлення повинна бути заповнена і містити більше 5 символів!");
                        return;
                    }

                    String destinationAddress = JOptionPane.showInputDialog(frame, "Адреса прибуття:");
                    if (destinationAddress == null || destinationAddress.trim().length() < 5) {
                        JOptionPane.showMessageDialog(frame, "Адреса прибуття повинна бути заповнена і містити більше 5 символів!");
                        return;
                    }

                    double cost = Double.parseDouble(JOptionPane.showInputDialog(frame, "Вартість поїздки:"));
                    if (cost <= 0) {
                        JOptionPane.showMessageDialog(frame, "Вартість поїздки повинна бути більше 0!");
                        return;
                    }

                    Client client = new Client(rideId, name, pickupTime, pickupAddress, destinationAddress, cost);
                    taxiService.addClient(client);

                    JOptionPane.showMessageDialog(frame, "Клієнта додано!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Невірний формат для ID поїздки або вартості!");
                }
            });

            frame.setVisible(true);
        });
    }
}
