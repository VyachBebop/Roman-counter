import java.util.Scanner;

//        Пользователь вводит число (1 - 3999)
//        I - 1
//        V - 5
//        X - 10
//        L - 50
//        C - 100
//        D - 500
//        M - 1000

//        Пример  10 -> X
//        6 -> VI

public class Main {
    public static void main(String[] args) {
        toRoman(114);

    }

    public static String toRoman(int num) {
        String result = "";

        String[] arrStr = {"M", "D", "C","L", "X","V","I"};
        int[] arrNum =    {1000, 500, 100, 50, 10, 5, 1};


        for (int i = 0; i < arrNum.length; i++) {
            if (num >= arrNum[i]) {
                result += arrStr[i];
                num -= arrNum[i];
                i--;
            }
        }
        System.out.println(result);
        return result;
    }
}
