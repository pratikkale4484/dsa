class insertionsearch{
    public static int pratik(int arr[],int key){

    
   for(int i=0; i<arr.length; i++){
   if(arr[i] == key){
        return i;
    }
}
         return -1 ;
    }
    public static void main(String args[]){
        int arr[]={10,20,25,40};
         int key=250;
         int result = pratik(arr,key);

         if(result == -1){
            System.out.println("not found");
        
         }
         else{
            System.out.println(" found at index .." + result);
         }
    }
}