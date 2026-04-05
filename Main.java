
//Ex week2-D1
import java.util.Arrays;
import java.util.ArrayList;



//Q1
/*
public class Main {
    public static void main(String[] args) {
        int[] numbers = {50, -20, 0, 30, 40, 60, 10};
        if (numbers.length >= 2) {
            int firstElement = numbers[0];
            int lastElement = numbers[numbers.length - 1];
            System.out.println(firstElement == lastElement);

        } else {
            System.out.println("المصفوفة قصيرة يجب أن تحتوي على عنصرين على الأقل");
        }
    }
}

 */
//Q2
/*
public class Main {
    public static void main(String[] args) {
        int[] numbers = {1, 4, 17, 7, 25, 3, 100};
        double sum = 0;

        for (int num : numbers) {
            sum += num;
        }
        double averege = sum / numbers.length;
        System.out.println("The averege of the said array is " + averege);

        System.out.print("The numbers in the said array that are greater than the average are:");
        for (int num : numbers) {
            if (num > averege) {
                System.out.print(num + " ");
            }
        }
    }
}


 */
//Q3
/*
public class Main {
    public static void main(String[] args) {
        int[] numbers = {20, 30, 40};
        int first = numbers[0];


        int last = numbers[numbers.length - 1];


        int max;
        if (first > last) {
            max = first;
        } else {
            max = last;
        }

        System.out.println("Larger value between first and last element: " + max);
    }
}

 */
//Q4
/*
public class Main {
    public static void main(String[] args) {
        int[] originalArray = {20, 30, 40};
        System.out.println("Original Array: " + Arrays.toString(originalArray));
        int firstIndex = 0;
        int lastIndex = originalArray.length - 1;


        int box = originalArray[firstIndex]; // ال20 في البوكس مؤقتا
        originalArray[firstIndex] = originalArray[lastIndex]; // نقلت ال 40 لمكان ال20
        originalArray[lastIndex] = box; // أخذت الـ 20 من الصندوق المؤقت لمكان الـ 40

        System.out.println("New array after swapping the first and last elements: " + Arrays.toString(originalArray));
    }
}

 */
//Q5
/*

public class Main {
    public static void main(String[] args) {
        int[] numbers = {2,3,40, 1,5,9,4,10,7};

        ArrayList<Integer> oddList = new ArrayList<>();
        ArrayList<Integer> evenList = new ArrayList<>();
        for (int n : numbers) {
            if (n % 2 != 0) {
                oddList.add(n);
            } else {
                evenList.add(n);
            }
        }
        // دمج الاري وترتيبهها
        oddList.addAll(evenList);
        System.out.println("Rsult: " + oddList);
    }
}

 */
//Q6

/*
public class Main {
    public static void main(String[] args) {
        int[] array1 = {2, 3, 6, 6, 4};
        int[] array2 = {2, 3, 6, 6, 4};
        boolean isequal = Arrays.equals(array1, array2);
        System.out.println(isequal);
    }
}

 */