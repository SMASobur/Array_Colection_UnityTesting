package se.lexicon;

public class FindMax {
    int[] num ={5, 2, 8, 0,569, 9, 3,58,8,98};

    public void run(){
        maxNumber();
        minNumber();
    }

    private void maxNumber(){
        int max = num[0];

        for (int i=1; i<num.length; i++){
            if (num[i]>max){
                max=num[i];
            }
        }
        System.out.println("Max valu is: "+max);
    }

    private void minNumber(){
        int min =num[0];

        for (int i =1; i<num.length;i++){
            if (num[i]<min){
                min=num[i];
            }
        }
        System.out.println("Min value is: "+min);
    }
}
