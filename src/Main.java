import java.util.Arrays;
import java.util.Random;

public class Main {
    public static int[] hats;
    public static int[] answers;

    public static void init(){
        Random random = new Random();
        int hatsNum = random.nextInt(100);
        int redHats = random.nextInt(hatsNum);
        int blueHats = hatsNum - redHats;
        hats = new int[hatsNum];
        answers = new int[hatsNum];
        int redCount = 0;
        int blueCount = 0;
        for(int i = 0; i < hatsNum; i++){
            boolean token = random.nextBoolean();
            if(token && redCount < redHats){
                hats[i] = 1;
                redCount++;
            } else if(blueCount < blueHats){
                blueCount++;
            } else {
                redCount++;
            }
        }
    }

    public static boolean redIsOdd(int start){
        int redCount = 0;
        for(int i = start - 1; i >= 0; i--){
            if(hats[i] == 1){
                redCount++;
            }
        }
        return redCount % 2 != 0;
    }

    public static void answer(){
        boolean lastAnswer = redIsOdd(hats.length - 1);
        answers[hats.length - 1] = lastAnswer ? 1 : 0;
        int changes = 0;
        for(int i = hats.length - 2; i > 0; i--){
            boolean isOdd = redIsOdd(i);
            if(isOdd == lastAnswer){
                answers[i] = 0;
            } else {
                answers[i] = 1;
                lastAnswer = isOdd;
                changes++;
            }
        }

        if(changes % 2 == 0){
            answers[0] = answers[answers.length - 1];
        } else {
            answers[0] = Math.abs(answers[answers.length - 1] - 1);
        }
    }

    public static boolean check(){
        for(int i = 0; i < hats.length - 1; i++){
            if (answers[i] != hats[i]){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args){
            init();
            answer();
        System.out.println(check());
        System.out.println(Arrays.toString(hats));
        System.out.println(Arrays.toString(answers));
    }
}
