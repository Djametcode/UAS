class HashTable {
    private String[] table;
    private int size;

    public HashTable(int size) {
        this.size = size;
        table = new String[size];
    }

    private int hash(String key) {
        return key.charAt(0) % size;
    }

    public void insert(String key) {
        int index = hash(key);
        int startIndex = index;

        while (table[index] != null) {
            index = (index + 1) % size;
            if (index == startIndex) {
                System.out.println("HashTable penuh, tidak bisa memasukkan: " + key);
                return;
            }
        }
        table[index] = key;
    }

    public void display() {
        System.out.println("Isi Hash Table:");
        for (int i = 0; i < size; i++) {
            System.out.println("Index " + i + " : " + table[i]);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        HashTable ht = new HashTable(8);

        String[] data = {"Anting", "Baju", "Celana", "Gelas", 
                         "Gunting", "Handphone", "Buku", "Garpu"};

        for (String item : data) {
            ht.insert(item);
        }

        ht.display();
    }
}
