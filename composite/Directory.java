package composite;

import java.util.*;

class Directory implements FileSystem{

    private String name;
    private List<FileSystem> items = new ArrayList<>();

    public Directory(String name){
        this.name = name;
    }

    public void add(FileSystem item){
        items.add(item);
    }

    public void show(){
        System.out.println("Directory: " + name);
        for(FileSystem item : items){
            item.show();
        }
    }
    
}
