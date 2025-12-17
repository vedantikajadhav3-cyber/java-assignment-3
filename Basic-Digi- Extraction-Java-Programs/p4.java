class Demo{
public static void main(String [] args){
    int num = 1234;
    int product = 1;
    int rem = 0;
    int n = num; 
       while(n>0){
            rem = n%10;
            product = product * rem;
            n = n/10;
           }
           System.out.print(product);
       }
     }