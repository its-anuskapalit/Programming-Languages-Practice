/*parent=i/2
Lchild=2i, Rchild=2i+1
height=log n*/

//import java.util.ArrayList;
//
//class Heap<T extends Comparable<T>> {
//
//    private ArrayList<T> list;
//
//    public Heap() {
//        list = new ArrayList<>();
//    }
//
//    private void swap(int first, int second) {
//        T temp = list.get(first);
//        list.set(first, list.get(second));
//        list.set(second, temp);
//    }
//
//    private int parent(int index) {
//        return (index - 1) / 2;
//    }
//
//    private int left(int index) {
//        return index * 2 + 1;
//    }
//
//    private int right(int index) {
//        return index * 2 + 2;
//    }
//
//    public void insert(T value) {
//        list.add(value);
//        upheap(list.size() - 1);
//    }
//
//    private void upheap(int index) {
//        if(index == 0) {
//            return;
//        }
//        int p = parent(index);
//        if(list.get(index).compareTo(list.get(p)) < 0) {
//            swap(index, p);
//            upheap(p);
//        }
//    }
//
//    public T remove() throws Exception {
//        if (list.isEmpty()) {
//            throw new Exception("Removing from an empty heap!");
//        }
//
//        T temp = list.get(0);
//        T last = list.remove(list.size() - 1);
//        if (!list.isEmpty()) {
//            list.set(0, last);
//            downheap(0);
//        }
//
//        return temp;
//    }
//
//    private void downheap(int index) {
//        int min = index;
//        int left = left(index);
//        int right = right(index);
//
//        if(left < list.size() && list.get(min).compareTo(list.get(left)) > 0) {
//            min = left;
//        }
//
//        if(right < list.size() && list.get(min).compareTo(list.get(right)) > 0) {
//            min = right;
//        }
//
//        if(min != index) {
//            swap(min, index);
//            downheap(min);
//        }
//    }
//
//    public ArrayList<T> heapSort() throws Exception {
//        ArrayList<T> data = new ArrayList<>();
//        while(!list.isEmpty()) {
//            data.add(this.remove());
//        }
//        return data;
//    }
//
//    public static void main(String[] args) {
//        try {
//            Heap<Integer> heap = new Heap<>();
//            heap.insert(5);
//            heap.insert(2);
//            heap.insert(8);
//            heap.insert(1);
//            heap.insert(10);
//
//            System.out.println("Heap Sorted Elements: " + heap.heapSort());
//        } catch (Exception e) {
//            System.out.println("Error: " + e.getMessage());
//        }
//    }
//}

//Hashing
//import java.util.*;
//class HashMapFinal<K, V> {
//    ArrayList<LinkedList<Entity>> list;
//
//    private int size = 0;
//
//    private float lf = 0.5f;
//
//    public HashMapFinal() {
//        list = new ArrayList<>();
//        for (int i = 0; i < 10; i++) {
//            list.add(new LinkedList<>());
//        }
//    }
//
//    public void put(K key, V value) {
//        int hash = Math.abs(key.hashCode() % list.size());
//
//        LinkedList<Entity> entities = list.get(hash);
//
//        for (Entity entity : entities) {
//            if (entity.key.equals(key)) {
//                entity.value = value;
//                return;
//            }
//        }
//
//        if ((float) (size) / list.size() > lf) {
//            reHash();
//        }
//
//        entities.add(new Entity(key, value));
//
//        size++;
//    }
//
//    private void reHash() {
//        System.out.println("We are now rehashing!");
//
//        ArrayList<LinkedList<Entity>> old = list;
//        list = new ArrayList<>();
//
//        size = 0;
//
//        for (int i = 0; i < old.size() * 2; i++) {
//            list.add(new LinkedList<>());
//        }
//
//        for (LinkedList<Entity> entries : old) {
//            for (Entity entry : entries) {
//                put(entry.key, entry.value);
//            }
//        }
//    }
//
//    public V get(K key) {
//        int hash = Math.abs(key.hashCode() % list.size());
//        LinkedList<Entity> entities = list.get(hash);
//        for (Entity entity : entities) {
//            if (entity.key.equals(key)) {
//                return entity.value;
//            }
//        }
//        return null;
//    }
//
//    public void remove(K key) {
//        int hash = Math.abs(key.hashCode() % list.size());
//        LinkedList<Entity> entities = list.get(hash);
//
//        Entity target = null;
//
//        for (Entity entity : entities) {
//            if (entity.key.equals(key)) {
//                target = entity;
//                break;
//            }
//        }
//
//        entities.remove(target);
//        size--;
//    }
//
//    public boolean containsKey(K key) {
//        return get(key) != null;
//    }
//
//    @Override
//    public String toString() {
//        StringBuilder builder = new StringBuilder();
//        builder.append("{");
//        for (LinkedList<Entity> entities : list) {
//            for (Entity entity : entities) {
//                builder.append(entity.key);
//                builder.append(" = ");
//                builder.append(entity.value);
//                builder.append(" , ");
//            }
//        }
//        builder.append("}");
//
//        return builder.toString();
//    }
//
//    private class Entity {
//        K key;
//        V value;
//
//        public Entity(K key, V value) {
//            this.key = key;
//            this.value = value;
//        }
//    }
//
//
//    public class heap {
//        public static void main(String[] args) {
//            HashMapFinal<String, Integer> map = new HashMapFinal<>();
//
//            map.put("Apple", 10);
//            map.put("Banana", 20);
//            map.put("Cherry", 30);
//
//            System.out.println("Map: " + map);
//
//            System.out.println("Get Banana: " + map.get("Banana"));
//
//            map.remove("Apple");
//
//            System.out.println("After removing Apple: " + map);
//
//            System.out.println("Contains Cherry? " + map.containsKey("Cherry"));
//            System.out.println("Contains Apple? " + map.containsKey("Apple"));
//        }
//    }
//}