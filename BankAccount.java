package Bank;

public class BankAccount {
    private int id;
    private String name;
    private int balance = 0;
    private String cccd;

    public BankAccount() {
        this.id = 0;
        this.name = "";
        this.balance = 0;
        this.cccd = "";
    }
    public BankAccount(String name, String cccd) {
        setName(name);
        setCccd(cccd);
        setBalance(0);
    }

    // Getter
    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getBalance() {
        return this.balance;
    }

    public String getCCCD() {
        return this.cccd;
    }

    // Setter
    public void setId(int id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setCccd(String cccd) {
        this.cccd = cccd;
    }
    public void setBalance(int balance) {
        this.balance = balance;
    }
    public void deposit(int amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Gui tien thanh cong!");
        }
        else {
            System.out.println("So tien nap vao khong hop le!");
        }
    }

    public void withdraw(int amount) {
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            System.out.println("Rut tien thanh cong!");
        }
        else {
            System.out.println("So tien rut ra khong hop le!");
        }
    }

    public void display() {
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Balance: " + getBalance());
        System.out.println("CCCD: " + getCCCD());
    }
}
