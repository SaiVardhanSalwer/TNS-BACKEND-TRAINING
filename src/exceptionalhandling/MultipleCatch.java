package exceptionalhandling;

public class MultipleCatch {
    public static void main(String[] args) {
        try {
            String str = "123a";
            int num = Integer.parseInt(str); // NumberFormatException
            int[] arr = {1, 2, 3};
            System.out.println(arr[5]); // ArrayIndexOutOfBoundsException
        } 
        catch (NumberFormatException e) {
            System.out.println("Invalid number format!");
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index out of range!");
        } 
        catch (Exception e) {
            System.out.println("Common Error: " + e.getMessage());
        }
    }
}

