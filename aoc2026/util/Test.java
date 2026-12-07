package aoc2026.util;

public class Test {
    // public static boolean test(String name, String target, String actual)
    // {
    //     if (!actual.equals(target))
    //     {
    //         System.out.println(String.format("Test \"%s\" FAIL. Expected %s got %s", name, target, actual));
    //         return false;
    //     }
    //     else
    //     {
    //         System.out.println(String.format("Test \"%s\" PASS", name));
    //         return true;
    //     }
    // }

    static final String ANSI_RESET = "\u001B[0m";
    static final String ANSI_RED = "\u001B[31m";
    static final String ANSI_GREEN = "\u001B[32m";
 
    public static <T, A> boolean test(String name, T target, A actual)
    {
        if (!actual.equals(target))
        {
            System.out.println(String.format("Test \"%s\" %sFAIL%s. Expected %s got %s", name, ANSI_RED, ANSI_RESET, target, actual));
            return false;
        }
        else
        {
            System.out.println(String.format("Test \"%s\" %sPASS%s", name, ANSI_GREEN, ANSI_RESET));
            return true;
        }
    }
}
