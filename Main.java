import java.util.*;

public class Main {
    static class Person {
        String name;
        double balance;
        Person(String name) { this.name = name; }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Person> people = new ArrayList<>();

        System.out.println("=== Java Expense Splitter ===");
        System.out.print("Number of participants: ");
        int count = readPositiveInt(sc);

        for (int i = 0; i < count; i++) {
            System.out.print("Participant " + (i + 1) + " name: ");
            people.add(new Person(sc.nextLine().trim()));
        }

        System.out.print("Number of expenses: ");
        int expenseCount = readNonNegativeInt(sc);

        for (int i = 0; i < expenseCount; i++) {
            System.out.println("\nExpense " + (i + 1));
            System.out.print("Description: ");
            String description = sc.nextLine().trim();

            System.out.print("Amount: ");
            double amount = readPositiveDouble(sc);

            System.out.println("Who paid?");
            for (int j = 0; j < people.size(); j++)
                System.out.println((j + 1) + ". " + people.get(j).name);
            int payerIndex = readChoice(sc, people.size()) - 1;

            double share = amount / people.size();
            for (Person person : people) person.balance -= share;
            people.get(payerIndex).balance += amount;

            System.out.printf("Recorded '%s' for %.2f%n", description, amount);
        }

        System.out.println("\n--- Net balances ---");
        for (Person p : people)
            System.out.printf("%s: %+.2f%n", p.name, p.balance);

        System.out.println("\n--- Suggested settlements ---");
        settle(people);
        sc.close();
    }

    static void settle(List<Person> people) {
        List<Person> debtors = new ArrayList<>(), creditors = new ArrayList<>();
        for (Person p : people) {
            if (p.balance < -0.005) debtors.add(new Person(p.name));
            if (p.balance > 0.005) creditors.add(new Person(p.name));
        }
        for (Person p : debtors)
            p.balance = people.stream().filter(x -> x.name.equals(p.name)).findFirst().orElseThrow().balance;
        for (Person p : creditors)
            p.balance = people.stream().filter(x -> x.name.equals(p.name)).findFirst().orElseThrow().balance;

        int d = 0, c = 0;
        while (d < debtors.size() && c < creditors.size()) {
            double amount = Math.min(-debtors.get(d).balance, creditors.get(c).balance);
            System.out.printf("%s pays %s: %.2f%n",
                    debtors.get(d).name, creditors.get(c).name, amount);
            debtors.get(d).balance += amount;
            creditors.get(c).balance -= amount;
            if (Math.abs(debtors.get(d).balance) < 0.005) d++;
            if (Math.abs(creditors.get(c).balance) < 0.005) c++;
        }
        if (d == 0 && c == 0) System.out.println("No settlements needed.");
    }

    static int readPositiveInt(Scanner sc) {
        while (true) {
            int n = readNonNegativeInt(sc);
            if (n > 0) return n;
            System.out.print("Enter a number greater than zero: ");
        }
    }

    static int readNonNegativeInt(Scanner sc) {
        while (true) {
            try {
                int n = Integer.parseInt(sc.nextLine().trim());
                if (n >= 0) return n;
            } catch (NumberFormatException ignored) {}
            System.out.print("Enter a valid non-negative whole number: ");
        }
    }

    static int readChoice(Scanner sc, int max) {
        while (true) {
            int n = readNonNegativeInt(sc);
            if (n >= 1 && n <= max) return n;
            System.out.print("Choose a number from 1 to " + max + ": ");
        }
    }

    static double readPositiveDouble(Scanner sc) {
        while (true) {
            try {
                double n = Double.parseDouble(sc.nextLine().trim());
                if (Double.isFinite(n) && n > 0) return n;
            } catch (NumberFormatException ignored) {}
            System.out.print("Enter an amount greater than zero: ");
        }
    }
}
