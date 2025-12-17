class Demo{
public static void main(String [] args){
    int num = 1023;
    int n = num;
    int rem = 0;
    Boolean isfound = false;
       while(n>0){
        rem = n%10;
          if(rem==0){
            isfound = true;
                break;
            }
            n = n/10;
          }if(isfound){
           System.out.print("Duck Nummber");
       }else{
             System.out.print("Not Duck");
             }
           }
         }