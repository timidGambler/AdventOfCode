package aoc2026.Day2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

import aoc2026.util.Test;

public class Solver {
    public static void main(String[] args)
    {
        boolean working = true;
        working &= aoc2026.util.Test.test("o", 1, part1(new Scanner("o"), false));
        working &= aoc2026.util.Test.test("y", 2, part1(new Scanner("y"), false));
        working &= aoc2026.util.Test.test("oy", 2, part1(new Scanner("oy"), false));
        working &= aoc2026.util.Test.test("r", 6, part1(new Scanner("r"), false));
        working &= aoc2026.util.Test.test("roygbv", 11, part1(new Scanner("roygbv"), false));
        working &= aoc2026.util.Test.test("vbgyor", 30, part1(new Scanner("vbgyor"), false));
        working &= aoc2026.util.Test.test("vvvvvv", 35, part1(new Scanner("vvvvvv"), false));
        System.out.println("******");

        if (working && args.length > 0)
            System.out.println(String.format("Ans: %s", part1(args[0], false)));

        // boolean working = true;
        // working &= aoc2026.util.Test.test("example", "193050", part2("example.txt"));
        // System.out.println("******");

        // if (working && args.length > 0)
        //     System.out.println(String.format("Ans: %s", part2(args[0])));
    }

    static Integer part1(String name, boolean verbose)
    {
        File f = new File("./aoc2026/Day2/" + name);
        try (Scanner reader = new Scanner(f))
        {
            if (verbose)
                System.out.println("Using file " + name);

            return part1(reader, verbose);
        }
        catch (FileNotFoundException e)
        {
            System.out.println(e);
            return -1;
        }
    }
    static Integer part1(Scanner reader, boolean verbose)
    {
        // use this to make next() operate on individual characters
        reader.useDelimiter("");

        final String waypoints = "roygbv";
        Integer position = 0;
        Integer dist = 0;

        while (reader.hasNext())
        {
            String c = reader.next();
            Integer i = waypoints.indexOf(c);

            if (i > position)
            {
                dist += i - position;
            }
            else
            {
                dist += i - position + waypoints.length();
            }
            position = i;
        }

        return dist;
    }

    static Integer part2(String name, boolean verbose)
    {
        File f = new File("./aoc2026/Day2/" + name);
        try (Scanner reader = new Scanner(f))
        {
            if (verbose)
                System.out.println("Using file " + name);

            return part2(reader, verbose);
        }
        catch (FileNotFoundException e)
        {
            System.out.println(e);
            return -1;
        }
    }
    static Integer part2(Scanner reader, boolean verbose)
    {
        // use this to make next() operate on individual characters
        reader.useDelimiter("");

        final String waypoints = "roygbv";
        Integer position = 0;
        Integer dist = 0;

        while (reader.hasNext())
        {
            String c = reader.next();
            Integer i = waypoints.indexOf(c);

            if (i > position)
            {
                dist += i - position;
            }
            else
            {
                dist += i - position + waypoints.length();
            }
            position = i;
        }

        return dist;
    }
}
