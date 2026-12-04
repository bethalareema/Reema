package com.snakeandladder;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class SnakeandLaddre {
	


    static Scanner sc = new Scanner(System.in);

    public static void startGame(List<Player> playerlist) {

        HashMap<Integer, Integer> ladders = new HashMap<>();
        ladders.put(4, 14);
        ladders.put(9, 31);
        ladders.put(20, 38);
        ladders.put(28, 84);

        HashMap<Integer, Integer> snakes = new HashMap<>();
        snakes.put(17, 7);
        snakes.put(54, 34);
        snakes.put(93, 73);
        snakes.put(99, 78);

        Random random = new Random();

        while (true) {

            for (Player p : playerlist) {

                System.out.println(p.name + " turn. Press Enter");
                sc.nextLine();

                int dice = random.nextInt(6) + 1;
                System.out.println("Dice: " + dice);

                int newPosition = p.position + dice;

                if (newPosition <= 100) {
                    p.position = newPosition;
                }

                if (ladders.containsKey(p.position)) {
                    p.position = ladders.get(p.position);
                    System.out.println("Ladder! Move up.");
                }

                if (snakes.containsKey(p.position)) {
                    p.position = snakes.get(p.position);
                    System.out.println("Snake! Move down.");
                }

                System.out.println(p.name + " position: " + p.position);

                if (p.position == 100) {
                    System.out.println(p.name + " won the game!");
                    return;
                }
            }
        }
    }

    class Player {

        String name;
        int position = 0;

        Player(String name) {
            this.name = name;
        }
    }

    public static void main(String[] args) {

        SnakeandLaddre game = new SnakeandLaddre();

        List<Player> playerlist = new ArrayList<>();

        Player p1 = game.new Player("harsha");
        Player p2 = game.new Player("ramya");

        playerlist.add(p1);
        playerlist.add(p2);

        startGame(playerlist);
    }
}

	
