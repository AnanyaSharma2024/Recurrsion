public class power {
    public static void main(String[] args) {
        int number = 5; 
        int power = 3;
        System.out.println(power(number, power));
    }
    public static int power(int num, int pow){
        //base case
        if(pow == 0){
            return 1;
        }
        int powerAns = power(num, pow - 1);
        return powerAns * num;
    }
}

