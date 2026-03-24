import java.io.*;
import java.util.*;

public class Main {

    static final String FILE = "List.txt";

    static void saveData(HashMap<String, Player> players,
                         HashMap<String, Coach> coaches,
                         HashMap<String, Sport> sports) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE))) {
            for (Sport s : sports.values())
                writer.println("SPORT," + s.getSport());

            for (Player p : players.values()) {
                StringBuilder sb = new StringBuilder();
                for (Sport s : p.getSports()) {
                    if (sb.length() > 0) sb.append(";");
                    sb.append(s.getSport());
                }
                writer.println("PLAYER," + p.getPlayerId() + "," + p.getName() + "," + p.getJerseyNumber() + "," + sb);
            }

            for (Coach c : coaches.values()) {
                StringBuilder sb = new StringBuilder();
                for (Sport s : c.getSports()) {
                    if (sb.length() > 0) sb.append(";");
                    sb.append(s.getSport());
                }
                writer.println("COACH," + c.getCoachId() + "," + c.getName() + "," + c.getPosition() + "," + sb);
            }
        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }

    static void loadData(HashMap<String, Player> players,
                         HashMap<String, Coach> coaches,
                         HashMap<String, Sport> sports) {
        File file = new File(FILE);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                switch (parts[0]) {
                    case "SPORT" -> sports.put(parts[1], new Sport(parts[1]));

                    case "PLAYER" -> {
                        Player p = new Player(parts[1], parts[2], parts[3]);
                        if (parts.length > 4 && !parts[4].isEmpty())
                            for (String sName : parts[4].split(";")) {
                                sports.putIfAbsent(sName, new Sport(sName));
                                p.addSport(sports.get(sName));
                            }
                        players.put(parts[1], p);
                    }

                    case "COACH" -> {
                        Coach c = new Coach(parts[1], parts[2], parts[3]);
                        if (parts.length > 4 && !parts[4].isEmpty())
                            for (String sName : parts[4].split(";")) {
                                sports.putIfAbsent(sName, new Sport(sName));
                                c.addSport(sports.get(sName));
                            }
                        coaches.put(parts[1], c);
                    }
                }
            }
            System.out.println("Data loaded successfully!");
        } catch (IOException e) {
            System.out.println("Error loading: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        HashMap<String, Player> players = new HashMap<>();
        HashMap<String, Coach> coaches = new HashMap<>();
        HashMap<String, Sport> sports = new HashMap<>();
        Scanner scanner = new Scanner(System.in);

        loadData(players, coaches, sports);

        int choice;
        do {
            System.out.println("\n ===== SPORT REGISTRATION SYSTEM =====");
            System.out.println("1. Register Player");
            System.out.println("2. Register Coach");
            System.out.println("3. Search Sports");
            System.out.println("4. Display Sports");
            System.out.println("5. Remove Sport");
            System.out.println("6. Remove Player");
            System.out.println("7. Remove Coach");
            System.out.println("8. Exit");
            System.out.println("Enter Choice");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.println("Enter Player ID: ");
                    String pId = scanner.nextLine();
                    if (players.containsKey(pId)) {
                        System.out.println("Error: Player ID already registered.");
                    } else {
                        System.out.println("Enter Player Name: ");
                        String name = scanner.nextLine();
                        System.out.println("Enter Jersey Number: ");
                        String jN = scanner.nextLine();
                        System.out.println("Enter Sport: ");
                        String sportName = scanner.nextLine();

                        if (!sports.containsKey(sportName))
                            sports.put(sportName, new Sport(sportName));

                        Player player = new Player(pId, name, jN);
                        player.addSport(sports.get(sportName));
                        players.put(pId, player);

                        saveData(players, coaches, sports);
                        System.out.println("Player added Successfully!");
                    }
                }

                case 2 -> {
                    System.out.println("Enter Coach ID: ");
                    String cId = scanner.nextLine();
                    if (coaches.containsKey(cId)) {
                        System.out.println("Error: Coach ID already registered.");
                    } else {
                        System.out.println("Enter Coach Name: ");
                        String name = scanner.nextLine();
                        System.out.println("Enter Position: ");
                        String position = scanner.nextLine();
                        System.out.println("Enter Sport: ");
                        String sportName = scanner.nextLine();

                        if (!sports.containsKey(sportName))
                            sports.put(sportName, new Sport(sportName));

                        Coach coach = new Coach(cId, name, position);
                        coach.addSport(sports.get(sportName));
                        coaches.put(cId, coach);

                        saveData(players, coaches, sports);
                        System.out.println("Coach added Successfully!");
                    }
                }

                case 3 -> {
                    System.out.println("Enter sport to search: ");
                    String searchSport = scanner.nextLine();
                    if (sports.containsKey(searchSport)) {
                        Sport s = sports.get(searchSport);
                        System.out.println("\nSport: " + s.getSport());
                        System.out.println("Coach: ");
                        for (Coach c : coaches.values())
                            if (c.getSports().contains(s))
                                System.out.println("- " + c.getName() + " (" + c.getPosition() + ")");
                        System.out.println("\nPlayer: ");
                        for (Player p : players.values())
                            if (p.getSports().contains(s))
                                System.out.println("- " + p.getName() + " - " + p.getJerseyNumber());
                    } else {
                        System.out.println("Sport not found.");
                    }
                }

                case 4 -> {
                    if (sports.isEmpty()) {
                        System.out.println("No sports available.");
                    } else {
                        for (Sport s : sports.values()) {
                            System.out.println("------------------------");
                            System.out.println("\nSport: " + s.getSport());
                            System.out.println("Coach: ");
                            for (Coach c : coaches.values())
                                if (c.getSports().contains(s))
                                    System.out.println("- " + c.getName() + " (" + c.getPosition() + ")");
                            System.out.println("\nPlayer: ");
                            for (Player p : players.values())
                                if (p.getSports().contains(s))
                                    System.out.println("- " + p.getName() + " - " + p.getJerseyNumber());
                        }
                    }
                }

                case 5 -> {
                    System.out.println("Enter Sport Name to Remove: ");
                    String sportName = scanner.nextLine();
                    if (sports.containsKey(sportName)) {
                        Sport s = sports.get(sportName);
                        for (Player p : players.values()) p.getSports().remove(s);
                        for (Coach c : coaches.values()) c.getSports().remove(s);
                        sports.remove(sportName);

                        saveData(players, coaches, sports);
                        System.out.println("Sport removed Successfully!");
                    } else {
                        System.out.println("Sport not Found");
                    }
                }

                case 6 -> {
                    System.out.println("Enter Player ID to Remove: ");
                    String pId = scanner.nextLine();
                    if (players.containsKey(pId)) {
                        players.remove(pId);
                        saveData(players, coaches, sports);
                        System.out.println("Player removed Successfully!");
                    } else {
                        System.out.println("Player ID not Found");
                    }
                }

                case 7 -> {
                    System.out.println("Enter Coach ID to Remove: ");
                    String cId = scanner.nextLine();
                    if (coaches.containsKey(cId)) {
                        coaches.remove(cId);
                        saveData(players, coaches, sports);
                        System.out.println("Coach removed Successfully!");
                    } else {
                        System.out.println("CoachID not Found");
                    }
                }

                case 8 -> System.out.println("Exiting System...");
                default -> System.out.println("Invalid Choice");
            }

        } while (choice != 8);

        scanner.close();
    }
}