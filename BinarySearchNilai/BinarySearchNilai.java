public class BinarySearchNilai {

    public static int binarySearch(int[] data, int key) {
        int low = 0;
        int high = data.length - 1;
        int langkah = 0;

        while (low <= high) {
            langkah++;
            int mid = (low + high) / 2;

            System.out.println("Langkah " + langkah +
                    " -> Low=" + low +
                    ", Mid=" + mid +
                    ", High=" + high +
                    ", Nilai=" + data[mid]);

            if (data[mid] == key) {
                System.out.println("Jumlah langkah pencarian: " + langkah);
                return mid;
            } else if (key < data[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        System.out.println("Jumlah langkah pencarian: " + langkah);
        return -1;
    }

    public static void main(String[] args) {
        int[] nilaiMahasiswa = {55, 60, 65, 70, 75, 80, 85, 90};
        int cari = 75;

        int hasil = binarySearch(nilaiMahasiswa, cari);

        if (hasil != -1) {
            System.out.println("Status: Nilai ditemukan");
            System.out.println("Indeks ditemukan: " + hasil);
        } else {
            System.out.println("Status: Nilai tidak ditemukan");
        }
    }
}
