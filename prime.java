class prime{
    public static void main(String[] args) {
        int num = 10;
        int counter=0;
        for(int i=1; i<=num; i++)
        {
        if(num % i==0){
            counter = counter+1;
        }
        }
        if(counter == 2){
            System.out.println("prime number");
        }
        else{
            System.out.println("not prime learn by shrihari logic ");
        }
        }
}

