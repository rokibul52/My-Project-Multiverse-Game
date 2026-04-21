import java.util.Scanner;
import java.util.Random;

public class Multiverse {
    public static void main(String[] args) {
        Profile signup = null;
        Scanner input = new Scanner(System.in);
        Options opt = new Options();

        while (true) {
            opt.showMenu();
            int choice = input.nextInt();
            input.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.println("\n--- Sign Up ---");
                    System.out.print("Enter name: ");
                    String name = input.nextLine();
                    System.out.print("Enter phone: ");
                    String phone = input.nextLine();
                    System.out.print("Enter age: ");
                    int age = input.nextInt();
                    input.nextLine();
                    System.out.print("Enter password: ");
                    String password = input.nextLine();

                    signup = new Profile(name, phone, age, password);
                    System.out.println("Account Done!");
                    break;

                case 2:
                    if (signup == null) {
                        System.out.println("No account! Sign up first.");
                        break;
                    }
                    System.out.println("\n--- Log In ---");
                    System.out.print("Enter phone: ");
                    String pIn = input.nextLine();
                    System.out.print("Enter password: ");
                    String passIn = input.nextLine();

                    if (signup.getPhoneCheck().equals(pIn) && signup.getPassCheck().equals(passIn)) {
                        System.out.println("Login Success!");
                        
                        boolean inGameMenu = true;
                        while (inGameMenu) {
                            System.out.println("\n--- Select Game ---");
                            System.out.println("1. Zombie Land");
                            System.out.println("2. Space Trip");
                            System.out.println("3. Log Out");
                            System.out.print("Choice: ");
                            int gameChoice = input.nextInt();
                            input.nextLine();

                            if (gameChoice == 1) {
                                ZombieWorld zw = new ZombieWorld();
                                zw.start(input);
                            } else if (gameChoice == 2) {
                                SpaceWorld sw = new SpaceWorld();
                                sw.start(input);
                            } else if (gameChoice == 3) {
                                inGameMenu = false;
                                System.out.println("Logging out...");
                            } else {
                                System.out.println("Invalid choice!");
                            }
                        }
                    } else {
                        System.out.println("Wrong phone or password!");
                    }
                    break;

                case 3:
                    if (signup != null) signup.showProfile();
                    else System.out.println("No data.");
                    break;

                case 4:
                    System.out.println("Exit! Bye.");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}

class Profile {
    private String name, phone, password;
    private int age;

    Profile(String n, String p, int a, String pw) {
        this.name = n; this.phone = p; this.age = a; this.password = pw;
    }
    public String getPhoneCheck() 
    { return phone; }
    public String getPassCheck() 
    { return password; }
    public void showProfile() {
        System.out.println("\n--- Profile ---");
        System.out.println("Name: " + name + "\nPhone: " + phone + "\nAge: " + age);
    }
}

class Universe {
    String worldName;
    int health;
    Random rand = new Random();

    Universe(String name, int hp) {
        this.worldName = name;
        this.health = hp;
    }

    void showStatus() {
        System.out.println("\n--- World: " + worldName + " ---");
        System.out.println("Health: " + health);
    }
}

class ZombieWorld extends Universe {
    ZombieWorld() { super("Zombie Land", 100); }

    void start(Scanner sc) {
        showStatus();
        while (health > 0) {
            System.out.println("\n1. Fight  2. Heal  3. Back");
            System.out.print("Action: ");
            int action = sc.nextInt();

            if (action == 3) {
                System.out.println("Returning to game list...");
                break;
            }

            if (action == 1) System.out.println("You hit the zombie!");
            else if (action == 2) {
                health += 15;
                System.out.println("Healed! Health: " + health);
            }

            int move = rand.nextInt(3);
            if (move == 0) {
                int dmg = 20 + rand.nextInt(10);
                health -= dmg;
                System.out.println("Zombie bit you! Lost " + dmg + " HP.");
            } else {
                System.out.println("Zombie missed!");
            }

            if (health <= 0) System.out.println("You died!");
        }
    }
}

class SpaceWorld extends Universe {
    int air = 100;

    SpaceWorld() { super("Space Trip", 100); }

    void start(Scanner sc) {
        showStatus();
        while (health > 0 && air > 0) {
            System.out.println("\nHP: " + health + " | Air: " + air + "%");
            System.out.println("1. Find Items  2. Refill Air  3. Back");
            System.out.print("Action: ");
            int act = sc.nextInt();

            if (act == 3) {
                System.out.println("Returning to game list...");
                break;
            }

            if (act == 1) {
                if (rand.nextBoolean()) {
                    System.out.println("You found a gift!");
                } else {
                    System.out.println("A big rock hit your ship!");
                    health -= 25;
                }
            } else if (act == 2) {
                air = 100;
                System.out.println("Air Refilled!");
            }

            air -= 10; 

            if (air <= 0) System.out.println("No Air! Game Over.");
            if (health <= 0) System.out.println("Ship Broken! Game Over.");
        }
    }
}

class Options {
    void showMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Sign Up\n2. Log In\n3. Profile\n4. Exit");
        System.out.print("Choice: ");
    }
}