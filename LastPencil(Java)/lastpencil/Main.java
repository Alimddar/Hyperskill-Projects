package lastpencil;
import java.util.Scanner;
import java.util.Random;

class Pencil {
    private int pencilCount;
    private String playerName;

    public String getPlayerName() {
        return this.playerName;
    }

    public int getPencilCount() {
        return this.pencilCount;
    }

    public void setPencilCount(int pencilCount) {
        this.pencilCount = pencilCount;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public boolean isValidPlayer(String playerName) {
        return playerName.equals("John") || playerName.equals("Jack");
    }

    public void changePlayerName() {
        this.playerName = this.playerName.equals("John") ? "Jack" : "John";
    }

    public String getOtherPlayerName() {
        return this.playerName.equals("John") ? "Jack" : "John";
    }

//    public boolean isValidPencilTake(String input) {
//        return input.equals("1") || input.equals("2") || input.equals("3");
//    }

    public boolean isNumeric(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public void changePencilCount(int subtract) {
        this.pencilCount -= subtract;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Pencil pencil = new Pencil();
        Random random = new Random();

        System.out.println("How many pencils would you like to use:");
        while (true) {
            String pencilInput = input.nextLine();

            if (!pencil.isNumeric(pencilInput)) {
                System.out.println("The number of pencils should be numeric");
                continue;
            }

            int count = Integer.parseInt(pencilInput);

            if (count <= 0) {
                System.out.println("The number of pencils should be positive");
                continue;
            }

            pencil.setPencilCount(count);
            break;
        }

        System.out.println("Who will be the first (John, Jack):");
        while (true) {
            String playerInput = input.nextLine();

            if (!pencil.isValidPlayer(playerInput)) {
                System.out.println("Choose between 'John' and 'Jack'");
                continue;
            }

            pencil.setPlayerName(playerInput);
            break;
        }

        for (int i = 0; i < pencil.getPencilCount(); i++) {
            System.out.print("|");
        }
        System.out.println();

        while (pencil.getPencilCount() > 0) {
            System.out.println(pencil.getPlayerName() + "'s turn!");

            int pencilsToTake;

            if (pencil.getPlayerName().equals("Jack")) {
                if (pencil.getPencilCount() % 4 == 0) {
                    pencilsToTake = 3;
                } else if (pencil.getPencilCount() % 4 == 3) {
                    pencilsToTake = 2;
                } else if (pencil.getPencilCount() % 4 == 2) {
                    pencilsToTake = 1;
                } else {
                    if (pencil.getPencilCount() >= 3) {
                        pencilsToTake = random.nextInt(3) + 1;
                    } else {
                        pencilsToTake = random.nextInt(pencil.getPencilCount()) + 1;
                    }
                }
                System.out.println(pencilsToTake);
                pencil.changePencilCount(pencilsToTake);
            } else {
                while (true) {
                    String userInput = input.nextLine();

                    if (!userInput.equals("1") && !userInput.equals("2") && !userInput.equals("3")) {
                        System.out.println("Possible values: '1', '2' or '3'");
                        continue;
                    }

                    pencilsToTake = Integer.parseInt(userInput);

                    if (pencilsToTake > pencil.getPencilCount()) {
                        System.out.println("Too many pencils were taken");
                        continue;
                    }

                    pencil.changePencilCount(pencilsToTake);
                    break;
                }
            }

            for (int i = 0; i < pencil.getPencilCount(); i++) {
                System.out.print("|");
            }
            if (pencil.getPencilCount() > 0) {
                System.out.println();
                pencil.changePlayerName();
            }
        }

        System.out.println();
        System.out.println(pencil.getOtherPlayerName() + " won!");

        input.close();
    }
}