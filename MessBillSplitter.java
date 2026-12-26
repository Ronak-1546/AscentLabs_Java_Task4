import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class MessBillSplitter {
    static class Expense {
        String payer;
        long paise;
        String reason;

        Expense(String payer, long paise, String reason) {
            this.payer = payer;
            this.paise = paise;
            this.reason = reason;
        }
    }

    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> members = new ArrayList<>();
    static ArrayList<Expense> expenses = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("===== MESS BILL SPLITTER =====");
        addMembers();

        while (true) {
            System.out.println("\n1. Add expense  2. Show expenses  3. Who owes whom  4. Exit");
            String choice = ask("Choice: ");

            if (choice.equals("1")) {
                addExpense();
            } else if (choice.equals("2")) {
                showExpenses();
            } else if (choice.equals("3")) {
                settle();
            } else if (choice.equals("4")) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    static String ask(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    static void addMembers() {
        System.out.println("Enter member names, then press Enter on an empty line.");
        while (true) {
            String name = ask("Name: ");
            if (name.isEmpty()) {
                if (members.size() >= 2) {
                    return;
                }
                System.out.println("Add at least 2 members.");
            } else if (findMember(name) != null) {
                System.out.println("Name already added.");
            } else {
                members.add(name);
            }
        }
    }

    static String findMember(String name) {
        for (String member : members) {
            if (member.equalsIgnoreCase(name)) {
                return member;
            }
        }
        return null;
    }

    static void addExpense() {
        String payer = findMember(ask("Who paid? "));
        if (payer == null) {
            System.out.println("No such member.");
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(ask("Amount: "));
        } catch (NumberFormatException e) {
            System.out.println("Enter a valid number.");
            return;
        }
        long paise = Math.round(amount * 100);
        if (paise <= 0) {
            System.out.println("Amount must be positive.");
            return;
        }

        expenses.add(new Expense(payer, paise, ask("For what? ")));
        System.out.println("Expense added.");
    }

    static void showExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses yet.");
            return;
        }
        for (Expense e : expenses) {
            System.out.println(e.payer + " paid " + rupees(e.paise) + " for " + e.reason);
        }
    }

    static HashMap<String, Long> calculateBalances() {
        HashMap<String, Long> balances = new HashMap<>();
        for (String member : members) {
            balances.put(member, 0L);
        }

        for (Expense e : expenses) {
            balances.put(e.payer, balances.get(e.payer) + e.paise);
            long share = e.paise / members.size();
            long extra = e.paise % members.size();
            for (int i = 0; i < members.size(); i++) {
                long owed = share + (i < extra ? 1 : 0);
                balances.put(members.get(i), balances.get(members.get(i)) - owed);
            }
        }
        return balances;
    }

    static void settle() {
        HashMap<String, Long> balances = calculateBalances();
        boolean anyPayment = false;

        for (String debtor : members) {
            for (String creditor : members) {
                long debt = -balances.get(debtor);
                long credit = balances.get(creditor);
                if (debt > 0 && credit > 0) {
                    long payment = Math.min(debt, credit);
                    System.out.println(debtor + " owes " + creditor + " " + rupees(payment));
                    balances.put(debtor, balances.get(debtor) + payment);
                    balances.put(creditor, credit - payment);
                    anyPayment = true;
                }
            }
        }

        if (!anyPayment) {
            System.out.println("Everyone is settled up.");
        }
    }

    static String rupees(long paise) {
        return String.format("Rs. %.2f", paise / 100.0);
    }
}
