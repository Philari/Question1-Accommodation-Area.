package com.speke.spekeapartments;

import java.util.Scanner;

public class SpekeApartments {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GymArea gym = new GymArea();
        SwimmingArea pool = new SwimmingArea();
        Object activeArea = null;

        while (true) {
            System.out.println("Menu:");
            System.out.println("S – Select active area (G = Gym, P = Swimming).");
            System.out.println("W – Prompt for an integer n and add n occupants to the active area.");
            System.out.println("X – Prompt for an integer n and remove n occupants; the count must not go below zero.");
            System.out.println("Y – Prompt for a light number (1–3) and switch ON that light in the active area (accept only 1, 2, or 3).");
            System.out.println("Z – Prompt for a light number (1–3) and switch OFF that light in the active area.");
            System.out.println("R – Report status (area name, occupants, light states).");
            System.out.println("Q – Quit the program.");
            System.out.print("Enter choice: ");
            String choice = scanner.nextLine().toUpperCase().trim();
            if (choice.isEmpty()) {
                System.out.println("Invalid choice.");
                continue;
            }
            char cmd = choice.charAt(0);

            switch (cmd) {
                case 'S':
                    boolean validSelect = false;
                    while (!validSelect) {
                        System.out.print("Select area (G for Gym, P for Swimming): ");
                        String areaChoice = scanner.nextLine().toUpperCase().trim();
                        if (areaChoice.equals("G")) {
                            activeArea = gym;
                            System.out.println("Active area set to Gym.");
                            validSelect = true;
                        } else if (areaChoice.equals("P")) {
                            activeArea = pool;
                            System.out.println("Active area set to Swimming.");
                            validSelect = true;
                        } else {
                            System.out.println("Invalid selection. Try again.");
                        }
                    }
                    break;
                case 'W':
                case 'X':
                case 'Y':
                case 'Z':
                case 'R':
                    if (activeArea == null) {
                        System.out.println("No active area selected.");
                        break;
                    }
                    if (cmd == 'R') {
                        if (activeArea instanceof GymArea) {
                            System.out.println(((GymArea) activeArea).getStatus());
                        } else {
                            System.out.println(((SwimmingArea) activeArea).getStatus());
                        }
                        break;
                    }

                    int num = 0;
                    boolean validInput = false;
                    while (!validInput) {
                        if (cmd == 'W' || cmd == 'X') {
                            System.out.print("Enter integer n (>= 0): ");
                        } else {
                            System.out.print("Enter light number (1-3): ");
                        }
                        String input = scanner.nextLine().trim();
                        try {
                            num = Integer.parseInt(input);
                            if (cmd == 'W' || cmd == 'X') {
                                if (num < 0) {
                                    System.out.println("n must be >= 0. Try again.");
                                    continue;
                                }
                            } else {
                                if (num < 1 || num > 3) {
                                    System.out.println("Light number must be 1, 2, or 3. Try again.");
                                    continue;
                                }
                            }
                            validInput = true;
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid integer. Try again.");
                        }
                    }

                    if (activeArea instanceof GymArea) {
                        GymArea gymArea = (GymArea) activeArea;
                        if (cmd == 'W') {
                            gymArea.addOccupants(num);
                        } else if (cmd == 'X') {
                            gymArea.removeOccupants(num);
                        } else if (cmd == 'Y') {
                            gymArea.turnOnLight(num);
                        } else if (cmd == 'Z') {
                            gymArea.turnOffLight(num);
                        }
                    } else {
                        SwimmingArea swimmingArea = (SwimmingArea) activeArea;
                        if (cmd == 'W') {
                            swimmingArea.addOccupants(num);
                        } else if (cmd == 'X') {
                            swimmingArea.removeOccupants(num);
                        } else if (cmd == 'Y') {
                            swimmingArea.turnOnLight(num);
                        } else if (cmd == 'Z') {
                            swimmingArea.turnOffLight(num);
                        }
                    }
                    break;
                case 'Q':
                    System.out.println("Exiting program.");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
