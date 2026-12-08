package aoc2026.Day3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import aoc2026.util.Test;

public class Solver {

    final static String basePath = "./aoc2026/Day3/";

    public static void main(String[] args)
    {
        int part = 0;
        if (args.length > 0)
        {
            if (args[0].equals("1"))
                part = 1;
            else if (args[0].equals("2"))
                part = 2;
        }
        
        if (part == 0 || part == 1)
            part1();
        if (part == 0 || part == 2)
            part2();
    }

    static void part1()
    {
        System.out.println(String.format("Part1:"));
        boolean working = true;
        working &= Test.test("1a.txt", 1, part1Sln(basePath + "ex1/1a.txt", false));
        working &= Test.test("1b.txt", 1, part1Sln(basePath + "ex1/1b.txt", false));
        working &= Test.test("1c.txt", 1, part1Sln(basePath + "ex1/1c.txt", false));
        working &= Test.test("1d.txt", 1, part1Sln(basePath + "ex1/1d.txt", false));
        working &= Test.test("2a.txt", 2, part1Sln(basePath + "ex1/2a.txt", false));
        working &= Test.test("2b.txt", 2, part1Sln(basePath + "ex1/2b.txt", false));
        working &= Test.test("2c.txt", 2, part1Sln(basePath + "ex1/2c.txt", false));
        working &= Test.test("2d.txt", 2, part1Sln(basePath + "ex1/2d.txt", false));
        working &= Test.test("5a.txt", 5, part1Sln(basePath + "ex1/5a.txt", false));
        working &= Test.test("30a.txt", 30, part1Sln(basePath + "ex1/30a.txt", false));
        
        System.out.println("******");
        if (working)
            System.out.println(String.format("Part1 Ans: %s", part1Sln(basePath + "input.txt", false)));
    }

    static void part2()
    {
        System.out.println(String.format("Part2:"));
        boolean working = true;
        working &= Test.test("1a.txt", 1, part2Sln(basePath + "ex2/1a.txt", false));
        working &= Test.test("1b.txt", 1, part2Sln(basePath + "ex2/1b.txt", false));
        working &= Test.test("1c.txt", 1, part2Sln(basePath + "ex2/1c.txt", false));
        working &= Test.test("1d.txt", 1, part2Sln(basePath + "ex2/1d.txt", false));
        working &= Test.test("5a.txt", 5, part2Sln(basePath + "ex2/5a.txt", false));
        working &= Test.test("6b.txt", 6, part2Sln(basePath + "ex2/6a.txt", false));
        working &= Test.test("6b.txt", 6, part2Sln(basePath + "ex2/6b.txt", false));
        working &= Test.test("196a.txt", 196, part2Sln(basePath + "ex2/196a.txt", false));

        System.out.println("******");
        if (working)
            System.out.println(String.format("Part2 Ans: %s", part2Sln(basePath + "input.txt", false)));
    }

    static Integer part1Sln(String filePath, boolean verbose)
    {
        File f = new File(filePath);
        try (Scanner reader = new Scanner(f))
        {
            return part1Sln(reader, verbose);
        }
        catch (FileNotFoundException e)
        {
            System.out.println(e);
            return null;
        }
    }

    static Integer part1Sln(Scanner reader, boolean verbose)
    {
        ArrayList<String> trees = new ArrayList<>();
        while (reader.hasNextLine()) {
            trees.add(reader.nextLine());
        }
        
        int squares = 0;
        for (int y = 0; y < trees.size(); y++)
        {
            for (int x = 0; x < trees.get(y).length(); x++)
            {
                if (trees.get(y).charAt(x) == '#')
                    squares += squares(trees, x, y);
            }
        }

        return squares;
    }

    static Integer part2Sln(String filePath, boolean verbose)
    {
        File f = new File(filePath);
        try (Scanner reader = new Scanner(f))
        {
            return part2Sln(reader, verbose);
        }
        catch (FileNotFoundException e)
        {
            System.out.println(e);
            return null;
        }
    }

    static Integer part2Sln(Scanner reader, boolean verbose)
    {
        ArrayList<String> trees = new ArrayList<>();
        while (reader.hasNextLine()) {
            trees.add(reader.nextLine());
        }
        
        int squares = 0;
        for (int y = 0; y < trees.size(); y++)
        {
            for (int x = 0; x < trees.get(y).length(); x++)
            {
                if (trees.get(y).charAt(x) == '#')
                    squares += rotSquares(trees, x, y);
            }
        }

        return squares;
    }

    static int squares(ArrayList<String> trees, int tl_x, int tl_y)
    {
        int squares = 0;    
        for (int x = tl_x + 1; x < trees.get(tl_y).length(); x++)
        {
            if (tl_y + x - tl_x < trees.size()
                && trees.get(tl_y).charAt(tl_x) == '#' // top left
                && trees.get(tl_y).charAt(x) == '#' // top right
                && trees.get(tl_y + x - tl_x).charAt(tl_x) == '#' // bottom left
                && trees.get(tl_y + x - tl_x).charAt(x) == '#') // bottom right
                squares++;
        }
        return squares;
    }

    static int rotSquares(ArrayList<String> trees, int tl_x, int tl_y)
    {
        int squares = 0;    
        for (int offset1 = 1; offset1 < trees.get(tl_y).length() - tl_x; offset1++)
        {
            for (int offset2 = 0; offset2 < trees.size() - tl_y; offset2++)
            {
                int tr_x = tl_x + offset1;
                int tr_y = tl_y + offset2;

                int bl_x = tl_x - offset2;
                int bl_y = tl_y + offset1;

                int br_x = tr_x - offset2;
                int br_y = tr_y + offset1;

                // do validity here to make moving it into the for loops later easier
                if (tr_x >= trees.get(tl_y).length()
                    || br_x >= trees.get(tl_y).length()
                    || bl_x < 0
                    || tr_y >= trees.size()
                    || br_y >= trees.size()
                    || bl_y < 0)
                    continue;
                
                if (trees.get(tl_y).charAt(tl_x) == '#' // top left
                    && trees.get(tr_y).charAt(tr_x) == '#' // top right
                    && trees.get(bl_y).charAt(bl_x) == '#' // bottom left
                    && trees.get(br_y).charAt(br_x) == '#') // bottom right
                squares++;
            }

            
        }
        return squares;
    }
}
