package se.lexicon;

public class FindMaxAndMin {
    int[] num ={5, 2, 8, 569, 9, 3,58,8,98};

    public void run(){
        maxNumber(num);
        minNumber(num);
    }

    public static int maxNumber(int[] num){
        if (num.length == 0) throw new IllegalArgumentException("Array is empty");

        int max = num[0];

        for (int i=1; i<num.length; i++){
            if (num[i]>max){
                max=num[i];
            }
        }
        System.out.println("Max value is: "+max);
        return max;
    }

    public static int minNumber(int[] num){

        if (num.length == 0) throw new IllegalArgumentException("Array is empty");

        int min =num[0];

        for (int i =1; i<num.length;i++){
            if (num[i]<min){
                min=num[i];
            }
        }
        System.out.println("Min value is: "+min);
        return min;
    }
}
