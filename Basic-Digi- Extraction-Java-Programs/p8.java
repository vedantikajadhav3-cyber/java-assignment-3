class Demo{
  public static void main(String[]args){
    int num = 12345;
    int rem = 0;
    int n = num;
    int rev = 0;
    int mid = 0; 
    n = n / 10;  // now n = 1234
    while(n > 9){
     rem = n % 10;
     rev = rev * 10 + rem;
     n = n / 10;
    }
    while(rev > 0){
    rem = rev % 10;
    mid = mid * 10 + rem;
    rev = rev / 10;
    }
    System.out.println(mid);
  } 
}
