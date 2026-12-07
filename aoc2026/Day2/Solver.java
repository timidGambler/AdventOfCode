package aoc2026.Day2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

import aoc2026.util.Test;

public class Solver {

    final static String basePath = "./aoc2026/Day2/";
    final static String waypoints = "roygbv";

    public static void main(String[] args)
    {
        // boolean working = true;
        // working &= Test.test("o", 1, part1(new Scanner("o"), false));
        // working &= Test.test("y", 2, part1(new Scanner("y"), false));
        // working &= Test.test("oy", 2, part1(new Scanner("oy"), false));
        // working &= Test.test("r", 6, part1(new Scanner("r"), false));
        // working &= Test.test("roygbv", 11, part1(new Scanner("roygbv"), false));
        // working &= Test.test("vbgyor", 30, part1(new Scanner("vbgyor"), false));
        // working &= Test.test("vvvvvv", 35, part1(new Scanner("vvvvvv"), false));
        // System.out.println("******");

        // if (working && args.length > 0)
        //     System.out.println(String.format("Ans: %s", part1(basePath + args[0], false)));

        boolean working = true;
        working &= Test.test("o", 1, both(new Scanner("o"), false));
        working &= Test.test("y", 2, both(new Scanner("y"), false));
        working &= Test.test("r", 6, both(new Scanner("r"), false));
        working &= Test.test("or", "ro", part2(new Scanner("or"), false));
        working &= Test.test("vrvbvg", "rvvvbg", part2(new Scanner("vrvbvg"), false));
        working &= Test.test("groovyyoyo", 55, both(new Scanner("groovyyoyo"), false));
        working &= Test.test("roygbvroygbvroygbv", 103, both(new Scanner("roygbvroygbvroygbv"), false));
        working &= Test.test("roygbvroygbvroygbv_file", 103, both(basePath + "example.txt", false));
        System.out.println("******");

        if (working && args.length > 0)
        {
            System.out.println(String.format("Ans: %s", both(basePath + args[0], false)));
        }
    }

    static Integer part1(String filePath, boolean verbose)
    {
        File f = new File(filePath);
        try (Scanner reader = new Scanner(f))
        {
            return part1(reader, verbose);
        }
        catch (FileNotFoundException e)
        {
            System.out.println(e);
            return null;
        }
    }

    static Integer part1(Scanner reader, boolean verbose)
    {
        // use this to make next() operate on individual characters
        reader.useDelimiter("");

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

    static String part2(Scanner reader, boolean verbose)
    {
        String scannerContents = scanWholeFile(reader);
        Character[] letters = scannerContents.chars().mapToObj(c -> (char)c).toArray(Character[]::new);

        if (verbose)
            System.out.println(String.format("Unsorted: %s", CharArrToStr(letters)));
        final String costs = "rvbgyo";
        Arrays.sort(letters, new Comparator<Character>() {
            public int compare(Character a, Character b)
            {
                Integer iA = costs.indexOf(a);
                Integer iB = costs.indexOf(b);
                int r = Integer.compare(iA, iB);
                return r;
            }
        });

        String str = CharArrToStr(letters);
        if (verbose)
            System.out.println(String.format("Sorted: %s", str));
        return str;
    }

    static Integer both(String filePath, boolean verbose)
    {
        File f = new File(filePath);
        try (Scanner reader = new Scanner(f))
        {
            return both(reader, verbose);
        }
        catch (FileNotFoundException e)
        {
            System.out.println(e);
            return null;
        }
    }

    static Integer both(Scanner reader, boolean verbose)
    {
        String sorted = part2(reader, verbose);
        return part1(new Scanner(sorted), verbose);
    }

    static String CharArrToStr(Character[] characters)
    {
        StringBuilder sb = new StringBuilder();
        for (Character ch : characters)
            sb.append(ch);
        return  sb.toString();
    }

    static String scanWholeFile(Scanner reader)
    {
        StringBuilder sb = new StringBuilder();
        while (reader.hasNextLine())
            sb.append(reader.nextLine());
        return sb.toString();
    }
}
