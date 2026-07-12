
import java.util.*;

class User{
    String name;
    int barrowed;
    List<Books> list;
    User(String name){
        this.name=name;
        this.barrowed=5;
        this.list=new ArrayList<>();
    }
}
class Books{
    String title;
    String author;
    int count;
    boolean available;
    Books(String title,String author,int count,boolean available){
        this.title=title;
        this.author=author;
        this.count=count;
        this.available=available;
    }
}
class LibManagementSys{
    List<Books>booksList;
    List<User>userList;
    LibManagementSys(){
        this.booksList=new ArrayList<>();
        this.userList=new ArrayList<>();
    }
    public void addBooks(Books b){
        for(Books b1:booksList){
            if(b1.title.equalsIgnoreCase(b.title)){
                b1.count++;
                System.out.println("The Book "+b1.title+" is Already available so Add count :"+b1.count);
                return;
            }
            booksList.add(b);
            System.out.println("The Books added Succesfully"+b.title);
            return;
        }
    }
    public void updateBooks(String bookTitle,int count){

    }
}
class Main{
    public static void main(String[] args) {

    }
}