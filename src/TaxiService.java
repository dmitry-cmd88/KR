import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class TaxiService {
    private List<Dispatcher> dispatchers;
    private List<Client> clients;

    public TaxiService() {
        this.dispatchers = loadDispatchers();
        this.clients = loadClients();
    }

    private List<Dispatcher> loadDispatchers() {
        List<Dispatcher> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("dispatchers.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                list.add(Dispatcher.fromString(line));
            }
        } catch (IOException e) {
            System.out.println("Не вдалося завантажити диспетчерів: " + e.getMessage());
        }
        return list;
    }

    private List<Client> loadClients() {
        List<Client> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("clients.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                list.add(Client.fromString(line));
            }
        } catch (IOException e) {
            System.out.println("Не вдалося завантажити клієнтів: " + e.getMessage());
        }
        return list;
    }

    public void saveDispatchers() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("dispatchers.txt"))) {
            for (Dispatcher dispatcher : dispatchers) {
                bw.write(dispatcher.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Не вдалося зберегти диспетчерів: " + e.getMessage());
        }
    }

    public void saveClients() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("clients.txt"))) {
            for (Client client : clients) {
                bw.write(client.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Не вдалося зберегти клієнтів: " + e.getMessage());
        }
    }

    public List<Dispatcher> getDispatchers() {
        return dispatchers;
    }

    public List<Client> getClients() {
        return clients;
    }

    public double getAverageCost() {
        return clients.stream().mapToDouble(Client::getCost).average().orElse(0.0);
    }

    public List<Client> getClientsWaitingForTaxi(String time) {
        return clients.stream()
                .filter(client -> client.getPickupTime().compareTo(time) <= 0)
                .collect(Collectors.toList());
    }

    public String getMostPopularPickupAddress() {
        Map<String, Long> frequencyMap = clients.stream()
                .collect(Collectors.groupingBy(Client::getPickupAddress, Collectors.counting()));
        return frequencyMap.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Немає популярної адреси");
    }

    public Client getMostUrgentRide() {
        return clients.stream()
                .min(Comparator.comparing(Client::getPickupTime))
                .orElse(null);
    }

    public void addDispatcher(Dispatcher dispatcher) {
        dispatchers.add(dispatcher);
        saveDispatchers();
    }

    public void addClient(Client client) {
        clients.add(client);
        saveClients();
    }
}