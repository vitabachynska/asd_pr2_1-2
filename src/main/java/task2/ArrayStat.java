package task2;
class ArrayStat{
    private static void checkArray(int[] array){
        if(array.length == 0 || array == null)
            throw new IllegalArgumentException("Масив не може бути пустим");
    }
    public static int findMin(int[] array){
        checkArray(array);
        int min = array[0];
        for (int i=1; i< array.length; i++){
            if(min>array[i])
                min = array[i];
        }
        return min;

    }
    public static int findMax(int[] array){
        checkArray(array);
        int max = array[0];
        for (int i=1; i< array.length; i++){
            if(max<array[i])
                max = array[i];
        }
        return max;

    }
    public static double calculateAvg(int[] array){
        checkArray(array);
        int sum = 0;
        for (int i=0; i< array.length; i++){
            sum+=array[i];
        }
        double average = (double) sum/array.length;
        return average;

    }
}
