package task2;

public class Main {
    public static void main(String[] args){
        int[] array = {1, 2, 3, -4};
        System.out.println("Min " + ArrayStat.findMin(array));
        System.out.println("Max " + ArrayStat.findMax(array));
        System.out.println("Average " + ArrayStat.calculateAvg(array));

        int[] array1 = {};
        System.out.println("Min " + ArrayStat.findMin(array1));
        System.out.println("Max " + ArrayStat.findMax(array1));
        System.out.println("Average " + ArrayStat.calculateAvg(array1));
    }

}
