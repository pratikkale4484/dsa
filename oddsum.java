public class oddsum {
    public static void printoddsum(){
        int sum =0;
        for(int i=1; i<=11; i++)
        {
            if(i % 2 != 0)
            {
                sum +=i;
            }
        }
        System.out.print(sum +"odd number  ");
    }
    public static void main(String[] args) {
        printoddsum();
    }
 
}
