package Bank;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<String> IdLists = new HashSet<>();
        HashMap<Integer, BankAccount> accounts = new HashMap<>();
        int t = sc.nextInt();
        sc.nextLine(); // Consume newline
        for (int i = 1; i <= t; i++) {
            System.out.print("\nEnter your choice (1 Tao account, 2 Gui tien, 3 Rut tien): ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    BankAccount account = null;
                    System.out.println("---Tao tai khoan---");
                    System.out.println("Nhap ten: ");
                    String name = sc.nextLine();
                    System.out.println("Nhap CCCD: ");
                    String cccd = sc.nextLine();
                    while (IdLists.contains(cccd)) {
                        System.out.println("CCCD da ton tai, vui long nhap lai!");
                        System.out.println("Nhap CCCD: ");
                        cccd = sc.nextLine();
                    }
                    account = new BankAccount(name, cccd);
                    account.setId(i);
                    IdLists.add(cccd);
                    System.out.println("Tai khoan da duoc tao thanh cong!");
                    account.display();
                    accounts.put(account.getId(), account);
                    break;
                case 2:
                    System.out.println("---Gui tien---");
                    System.out.print("Nhap ID tai khoan: ");
                    int id = sc.nextInt();
                    if (!accounts.containsKey(id)) {
                        System.out.println("Tai khoan khong ton tai!");
                        break;
                    } else {
                        System.out.print("Nhap so tien can gui: ");
                        int depositAmount = sc.nextInt();
                        sc.nextLine();
                        BankAccount account1 = accounts.get(id);
                        account1.deposit(depositAmount);
                        accounts.put(id, account1);
                        break;
                    }
                case 3:
                    System.out.println("---Rut tien---");
                    System.out.print("Nhap ID tai khoan: ");
                    int id2 = sc.nextInt();
                    if (!accounts.containsKey(id2)) {
                        System.out.println("Tai khoan khong ton tai!");
                        break;
                    } else {
                        BankAccount account2 = accounts.get(id2);
                        int priceBefore = account2.getBalance();
                        while(account2.getBalance() == priceBefore) {
                            System.out.print("Nhap so tien can rut: ");
                            int withdrawAmount = sc.nextInt();
                            account2.withdraw(withdrawAmount);
                        }
                        accounts.put(id2, account2);
                        break;
                    }

                default:
                    break;
            }
        }
        sc.close();
    }
}