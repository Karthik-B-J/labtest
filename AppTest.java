public class AppTest{
  public static void main(String[] args){
    int a=10;
    int b=40;
    int sum=a+b;
    System.out.println("value of a:"+a);
    System.out.println("value of b:"+b);
    System.out.println("Calculated sum:"+sum);
    if(sum==50){
      System.out.println("Test passed");
    }else{
      throw new RuntimeException("Test Failed");
    }
  }
}
