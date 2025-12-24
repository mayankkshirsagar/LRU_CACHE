//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LRUCache lruCache = new LRUCache(5);
        lruCache.getFromCache("1");
        lruCache.getFromCache("2");
        lruCache.getFromCache("3");
        lruCache.getFromCache("4");
        lruCache.getFromCache("5");
        lruCache.printData();
    }
}