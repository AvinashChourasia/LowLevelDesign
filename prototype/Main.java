package prototype;

public class Main {
    public static void main(String[] args) {

        // Create new objects by copying existing ones (cloning) instead of creating from scratch.
        // when to use - 
        // 1. When object creation is costly (e.g., database, network).
        // 2. When you want to avoid subclassing and instead copy existing state.
        // Ex. create a game containing multiple soldier, so create one soldier with all functionality and clone it.

        Soldier s = new Soldier("rifle",100);
        // Soldier s = new Soldier("rifle",40);

        Soldier s1 = (Soldier) s.clone();
        Soldier s2 = (Soldier) s.clone();

        System.out.println(s1);
        System.out.println(s2);

    }
}
