public class Linear_Search {
    public static void main(String[] args) {
        int[] num = {1, 2, 3, 4, 5};
        int target = 3;
        int index = -1;

        for (int i = 0; i < num.length; i++) {
            if (num[i] == target) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found");
        }
    }
}
