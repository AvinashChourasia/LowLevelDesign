package composite;

class FileItem implements FileSystem{

    private String name;

    public FileItem(String name){
        this.name = name;
    }

    public void show(){
        System.out.println("File: " + name);
    }

}