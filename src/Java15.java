    import java.util.Scanner;
    public class Java15 {
        public static void main(String[] args){
            // Converting decimal into binary numbers.
            System.out.println("Enter the number:" );
            Scanner sc=new Scanner(System.in);
            int num = sc.nextInt();


            int reminder;
            int binary=0;
            int place=1;

            while(num>0){
                reminder=num%2;
                num=num/2;

                binary = binary + (place*reminder);
                place =place*10;
            }

            System.out.println(binary);
        }
    }
