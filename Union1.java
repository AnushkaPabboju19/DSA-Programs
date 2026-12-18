class Union1 {
    public static void main(String[] anu) {

        int arr1[] = {1, 2, 3, 4, 5};
        int arr2[] = {4, 5, 6, 7, 8};

        int result[] = new int[arr1.length + arr2.length];
        int index = 0;

        for (int i = 0; i < arr1.length; i++) {
            result[index] = arr1[i];
            index++;
        }

        for (int i = 0; i < arr2.length; i++) {

            int count = 0;

            for (int j = 0; j < index; j++) {
                if (result[j] == arr2[i]) {
                    count++;
                    
                }
            }

            if (count == 0) {
                result[index] = arr2[i];
                index++;
            }
        }

        for (int i = 0; i < index; i++) {
            System.out.println(result[i]);
        }
    }
}