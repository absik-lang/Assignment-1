import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        LockerRoom room;
        try {
            room = new LockerRoom(n);
            for (int i = 0; i < n; i++) {
                int size = scanner.nextInt();
                room.addLocker(size);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        room.printLockers();


        while (scanner.hasNext()) {
            String command = scanner.next();
            if (command.equalsIgnoreCase("exit")) {
                break;
            }
            try {
                switch (command) {
                    case "put" -> {
                        String name = scanner.next();
                        int bagSize = scanner.nextInt();
                        Student s = new Student(name, bagSize);
                        Locker assigned = room.put(s);
                        System.out.println(name + " -> locker " + assigned.getNumber()
                                + " (" + assigned.getSize() + " l)");
                    }
                    case "take" -> {
                        String name = scanner.next();
                        Locker freed = room.take(name);
                        System.out.println(name + " took bag from locker " + freed.getNumber());
                    }
                    case "where" -> {
                        String name = scanner.next();
                        Locker found = room.where(name);
                        System.out.println(name + ": locker " + found.getNumber());
                    }
                    case "report" -> room.printReport();
                    default -> {
                        System.out.println("Error: unknown command " + command);
                        scanner.nextLine();
                    }
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error: invalid input");
                scanner.nextLine();
            }
        }
    }
}