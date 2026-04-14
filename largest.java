import java.util.Arrays;
public class largest {
    public static void main(String[] args) {
        int [] arr = {87,67,82,95,21};
        int largest =   Arrays.stream(arr).max().getAsInt();
         System.out.print(largest);
    }
    
}
