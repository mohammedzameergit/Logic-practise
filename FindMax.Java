public class FindMax{
    int[] sample={ 11, 4, 77, 2, 9 };
    // find the lowest value from this without using the inbuild method

    public FindMax(){
      int least =sample[0];
      System.out.println("let first value be the lowest one  "+ least);
      for(int n : sample){
        System.out.println(n);
      }
      System.out.println("now let print the value in ");
      for(int attemp=0;attemp<sample.length;attemp++){
         if(sample[attemp]<least){
            least=sample[attemp];
         }
      }
      System.out.println("lowest_Value of the array is "+least);
    }
    public static void main(String[] args){
        System.out.println("find the max of the number");
        FindMax obj= new FindMax();

    }
}
