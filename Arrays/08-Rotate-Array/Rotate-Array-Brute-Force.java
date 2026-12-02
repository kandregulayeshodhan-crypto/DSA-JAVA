static void rotateRight(int arr[], int k) {
    int n = arr.length;
    k = k % n;

    int[] temp = new int[k];

    // Store last k elements
    for (int i = 0; i < k; i++) {
        temp[i] = arr[n - k + i];
    }

    // Shift remaining elements right
    for (int i = n - k - 1; i >= 0; i--) {
        arr[i + k] = arr[i];
    }

    // Copy temp at beginning
    for (int i = 0; i < k; i++) {
        arr[i] = temp[i];
    }
}
