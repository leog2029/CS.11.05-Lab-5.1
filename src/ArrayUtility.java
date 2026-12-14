public class ArrayUtility {

    public static void print(int[] array) {
        if (array == null || array.length==0){
            System.out.println();
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i<array.length; i++){
            if (i>0){
                sb.append(", ");
            }
            sb.append(array[i]);
        }
        System.out.println(sb.toString());
    }

    public static int sum(int[] array) {
        if (array == null || array.length==0){
            return 0;
        }
        int total = 0;
        for(int i = 0; i < array.length; i++){
            total = total + array[i];
        }
        return total;
    }

    public static double average(int[] array) {
        if (array == null || array.length==0){
            return 0.0;
        }
        double average = (double) sum(array) / array.length;
        long rounded = (long) (average * 100.0);
        return rounded/100.0;
    }

    public static int minimum(int[] array) {
        if (array == null || array.length==0){
            return 0;
        }
        int min = array[0];
        for(int i =0; i<array.length;i++){
            if(array[i] < min){
                min = array[i];
            }
        }
        return min;
    }

    public static int maximum(int[] array) {
        if (array == null || array.length==0){
            return 0;
        }
        int max = array[0];
        for(int i =0; i<array.length;i++){
            if(array[i] > max){
                max = array[i];
            }
        }
        return max;
    }

    public static int evenCount(int[] array) {
        if (array == null || array.length==0){
            return 0;
        }
        int count = 0;
        for (int value : array){
            if(value % 2 ==0){
                count++;
            }
        }
        return count;
    }

    public static int[] reverseOne(int[] array) {
        if (array == null) {
            return null;
        }
        int[] reversed = new int[array.length];
        for(int i=0;i<array.length;i++){
            reversed[i] = array[array.length - 1 -i];
        }
        return reversed;
    }

    public static void reverseTwo(int[] array) {
        if(array == null){
            return;
        }
        for(int i=0;i<array.length/2;i++){
            int opp = array.length-1-i;
            int temp = array[i];
            array[i] = array[opp];
            array[opp] = temp;
        }

    }

    public static boolean linearSearchInt(int[] array, int num) {
        if(array == null) {
            return false;
        }
        for (int i=0; i < array.length; i++){
            if(array[i]==num){
                return true;
            }
        }
        return false;
    }

    public static boolean linearSearchString(String[] array, String str) {
        if(array == null) {
            return false;
        }
        for (int i=0;i<array.length;i++){
            if(str == null){
                if(array[i]==null){
                    return true;
                }
            }else if(str.equals(array[i])){
                return true;
            }
        }
        return false;
    }

    public static void multiplyByTwo(int[] array) {
        if(array == null) {
            return;
        }
        for (int i=0;i<array.length;i++){
            array[i] = array[i] * 2;
        }

    }

    public static void multiplyByN(int[] array, int n) {
        if(array == null) {
            return;
        }
        for (int i=0;i<array.length;i++){
            array[i] = array[i] * n;
        }

    }

    public static String toString(int[] array) {
        if(array==null) {
            return null;
        }
        if(array.length == 0){
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i =0; i <array.length;i++){
            if(i>0){
                sb.append(", ");
            }
            sb.append(array[i]);
        }
        return sb.toString();
    }

    public static boolean twoSum(int[] array, int num) {
        if (array == null || array.length < 2) {
            return false;
        }
        for(int i =0; i<array.length;i++){
            for(int j = i+1; j < array.length;j++){
                if(array[i]+ array[j] == num){
                    return true;
                }
            }
        }
        return false;
    }

    public static void shiftRight(int[] array) {
        if(array == null || array.length <=1){
            return;
        }
        int last = array[array.length-1];
        for(int i=array.length-1; i > 0;i--){
            array[i]= array[i-1];
        }
        array[0] = last;

    }

    public static void shiftLeft(int[] array) {
        if(array == null || array.length <=1){
            return;
        }
        int first = array[0];
        for(int i=0;i<array.length-1;i++){
            array[i]= array[i+1];
        }
        array[array.length-1] = first;

    }

    public static void shiftRightNTimes(int[] array, int n) {
        if(array == null || array.length <= 1 || n == 0){
            return;
        }
        int len = array.length;
        int k = n % len;
        if(k<0){
            k = k + len;
        }
        for(int i =0; i<k;i++){
            shiftRight(array);
        }

    }

    public static void shiftLeftNTimes(int[] array, int n) {
        if(array == null || array.length <= 1 || n == 0){
            return;
        }
        int len = array.length;
        int k = n % len;
        if(k<0){
            k = k + len;
        }
        for(int i =0; i<k;i++){
            shiftLeft(array);
        }

    }


}
