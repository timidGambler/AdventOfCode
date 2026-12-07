package aoc2026.Day1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

import aoc2026.util.Test;

public class Solver {
    public static void main(String[] args)
    {
        // boolean working = true;
        // working &= aoc2026.util.Test.test("example", "186276", part1("example.txt"));
        // System.out.println("******");

        // if (working && args.length > 0)
        //     System.out.println(String.format("Ans: %s", part1(args[0])));

        boolean working = true;
        working &= aoc2026.util.Test.test("example", "193050", part2("example.txt"));
        System.out.println("******");

        if (working && args.length > 0)
            System.out.println(String.format("Ans: %s", part2(args[0])));
    }

    static String part1(String name) { return part1(name, false); }
    static String part1(String name, boolean verbose)
    {
        File f = new File("./aoc2026/Day1/" + name);
        try (Scanner reader = new Scanner(f))
        {
            if (verbose)
                System.out.println("Using file " + name);

            HashMap<Integer,Integer> counts = new HashMap<Integer,Integer>();
            Integer biggest = -1;
            Integer bigger = -1;
            Integer big = -1;
            while (reader.hasNextLine())
            {
                Integer i = Integer.parseInt(reader.nextLine());
                counts.put(i, counts.getOrDefault(i, 0) + 1);

                if (verbose)
                    System.out.println(String.format("%s: %s", i, counts.get(i)));
            }

            // looping twice is easier than accounting for each new line potentially moving things both down as well as up in the rankings
            for (Integer key : counts.keySet())
            {
                if (biggest == -1 || counts.get(key) > counts.get(biggest))
                {
                    big = bigger;
                    bigger = biggest;
                    biggest = key;
                }
                else if ((bigger == -1 || counts.get(key) > counts.get(bigger)) && key != biggest)
                {
                    big = bigger;
                    bigger = key;
                }
                else if ((big == -1 || counts.get(key) > counts.get(big)) && key != bigger && key != biggest)
                {
                    big = key;
                }
            }
            
            Integer ans = biggest * bigger * big;
            if (verbose)
            {
                System.out.println(String.format("Biggest: %s with %s\nBigger: %s with %s\nBig: %s with %s", biggest, counts.get(biggest), bigger, counts.get(bigger), big, counts.get(big)));
                System.out.println("Mult'd IDs: " + ans);
            }
            return "" + ans;
        }
        catch (FileNotFoundException e)
        {
            System.out.println(e);
            return "-1";
        }
    }

    static String part2(String name) { return part2(name, false); }
    static String part2(String name, boolean verbose)
    {
        File f = new File("./aoc2026/Day1/" + name);
        try (Scanner reader = new Scanner(f))
        {
            if (verbose)
                System.out.println("Using file " + name);

            HashMap<Integer,Integer> counts = new HashMap<Integer,Integer>();
            Integer smallest = -1;
            Integer smaller = -1;
            Integer small = -1;
            while (reader.hasNextLine())
            {
                Integer i = Integer.parseInt(reader.nextLine());
                counts.put(i, counts.getOrDefault(i, 0) + 1);
            }

            // looping twice is easier than accounting for each new line potentially moving things both down as well as up in the rankings
            for (Integer key : counts.keySet())
            {
                if (verbose)
                    System.out.println(String.format("%s: %s", key, counts.get(key)));

                if (smallest == -1 || counts.get(key) < counts.get(smallest))
                {
                    small = smaller;
                    smaller = smallest;
                    smallest = key;
                }
                else if ((smaller == -1 || counts.get(key) < counts.get(smaller)) && key != smallest)
                {
                    small = smaller;
                    smaller = key;
                }
                else if ((small == -1 || counts.get(key) < counts.get(small)) && key != smaller && key != smallest)
                {
                    small = key;
                }
            }
            
            Integer ans = smallest * smaller * small;
            if (verbose)
            {
                System.out.println(String.format("Smallest: %s with %s\nSmaller: %s with %s\nSmall: %s with %s", smallest, counts.get(smallest), smaller, counts.get(smaller), small, counts.get(small)));
                System.out.println("Mult'd IDs: " + ans);
            }
            return "" + ans;
        }
        catch (FileNotFoundException e)
        {
            System.out.println(e);
            return "-1";
        }
    }
}
