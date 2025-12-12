import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        int nums[];
//        nums = new int[5];
//        nums[0] = 1;
//        nums[1] = 2;
//        nums[2] = 3;
//        nums[3] = 4;
//        nums[4] = 5;
//        int [] nums2 = {6, 7, 8, 9, 10};
//
//        int nums3[] = {11, 12, 13, 14, 15};
//        int [] nums4 = new int []{16, 17, 18, 19, 20};
//
//        System.out.println(nums[0]);
//        System.out.println(nums2.length);
//        System.out.println(Arrays.toString(nums3));
//        System.out.println(Arrays.toString(nums4));
//        String names[] = {"Bilbo", "Frodo", "Sam", "Pippin", "Gandalf"};
//        String [] names2 = {"Gimli", "Boromir", "Legolas", "Aragorn", "Gollum"};
//        System.out.println(Arrays.toString(names));
//        System.out.println(names2[3]);
//        double [] nums5 = {1.1, 1.2, 1.3, 1.4, 1.5};
//        System.out.println(Arrays.toString(nums5));
//        for (int i = 0; i < nums2.length; i++) {
//            if (nums2[i] % 2 == 0) {
//                System.out.println(nums2[i]);
//            }
//        }
//        int nums[][] = {
//                {1, 2, 3},//0
//                //{0,1,2}
//                {4, 5, 6},//1
//                //{0,1,2}
//                {7, 8, 9}//2
//                //{0,1,2}
//        };
//        System.out.println(nums[0][0]);
//        System.out.println(nums[1][1]);
//        System.out.println(nums[2][2]);
//
//        int[][] nums2 = {{1, 2}, {3, 4, 5}, {6, 7, 8, 9}, {10}};
//        int sum = 0;
//        System.out.println(Arrays.deepToString(nums2));
//        for (int i = 0; i < nums2.length; i++) {
//            //System.out.println(Arrays.toString(nums2[i]));
//            for (int j = 0; j < nums2[i].length; j++) {
//                //System.out.println(nums2[i][j]);
//                if (nums2[i][j] % 2 != 0) {
//                    sum += nums2[i][j];
//                }
//            }
//
//        }
//        System.out.println(sum);
//        int [] nums2 = {167, -2, 16, -90, 99, 85, 12, -30, 0, -1};
//        Arrays.sort(nums2);
//        System.out.println(Arrays.toString(nums2));
//        int nums3[] = Arrays.copyOf(nums2, 4);
//        System.out.println(Arrays.toString(nums3));
//        String names[] = {"Bilbo", "Frodo", "Sam", "Pippin", "Gandalf"};
//        String names2[] = Arrays.copyOf(names, names.length);
//        System.out.println(Arrays.toString(names2));
        int nums[][] = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int nums2[][] = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
//        System.out.println(nums == nums2);//не для ссылок
//        System.out.println(nums.equals(nums2));
        System.out.println(Arrays.deepEquals(nums, nums2));


    }
}
