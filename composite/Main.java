package composite;

public class Main {
    
    public static void main(String[] args) {
        
        // if i want to basically create a hierarchial structure, then i can use composite design pattern. 
        // here we are treating individual objects and composition of objects uniformly.
        // Ex. file systems, menus, org charts, arithmetic operations.

        Directory root = new Directory("Root");
        root.add(new FileItem("file1.txt"));
        Directory subdir = new Directory("SubFolder");
        subdir.add(new FileItem("file2.txt"));
        root.add(subdir);
        root.show();

    }
}
