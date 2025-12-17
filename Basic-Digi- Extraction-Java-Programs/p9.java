class Demo{
  public static void main(String[] args){
    int num = 121;
    int n = num;
    int rem = 0;
    int rev = 0;  
     while(n>0){
        rem = n%10;
        rev = rev*10+rem;
        n = n/10;
}
      if(num==rev){
      System.out.println("Palindrome");
    }else{
      System.out.println("Not palindrome");
    }
  }
}
