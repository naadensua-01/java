public class Practice{
  public static int addition(int a, int b){
    return a+b;
  }
  public int subtract(int a, int b){
    return a-b;
  }
  
    public static void main(String[] args){
    Practice buzz= new Practice();
    System.out.println(addition(4,6));
    System.out.println(buzz.subtract(7,6));
    }

}