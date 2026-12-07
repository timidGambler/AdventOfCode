package aoc2026.util;

public class Test {
    public static boolean test(String name, String target, String actual)
    {
        if (!actual.equals(target))
        {
            System.out.println(String.format("Test \"%s\" FAIL. Expected %s got %s", name, target, actual));
            return false;
        }
        else
        {
            System.out.println(String.format("Test \"%s\" PASS", name));
            return true;
        }
    }
}
