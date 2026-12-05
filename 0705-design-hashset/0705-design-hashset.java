
class MyHashSet {

    boolean[] arr;

    public MyHashSet() {

        arr = new boolean[1000001];

    }

    // Add key
    public void add(int key) {

        arr[key] = true;

    }

    // Remove key
    public void remove(int key) {

        arr[key] = false;

    }

    // Check whether key exists
    public boolean contains(int key) {

        return arr[key];

    }
}
