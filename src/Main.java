//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LRUCache lruCache = new LRUCache(5);
        lruCache.getFromCache2("1");
        lruCache.getFromCache2("2");
        lruCache.getFromCache2("3");
        lruCache.getFromCache2("4");
        lruCache.getFromCache2("5");
        lruCache.printData();
    }
}