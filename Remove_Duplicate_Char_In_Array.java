import java.util.HashSet;

public class Remove_Duplicate_Char_In_Array {
    public static void main(String[] args) {

        char[] arr = {'a', 'b', 'c', 'a', 'd', 'b', 'e'};
        
        HashSet<Character> uniqueChars = new HashSet<>();
        
        for (char c : arr) {
            uniqueChars.add(c);
        
        }
        System.out.println(uniqueChars);
    }
}
