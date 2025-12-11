package org.example;
import java.util.*;
class Book
{
    int id;
    String title;
    String author;

    public  Book(int id,String title,String author){
        this.id=id;
        this.title=title;
        this.author=author;
    }
    public void display(){
        System.out.println("Id:"+id+"\nTitle:"+title+"\nAuthor:"+author);
    }
}
class Library{
    ArrayList<Book>books=new ArrayList<>();

    public void addbook(Book b){
        books.add(b);
        System.out.println("Book added successfully:"+b.title);
    }
    public void removebook(int id){
        for(Book b : books){
            if(b.id==id){
                books.remove(b);
                System.out.println("Book removed :"+b.title);
                return;
            }
        }
        System.out.println("Book Not found");
    }
    public void searchbook(String title){
        for(Book b :books){
            if(b.title.equalsIgnoreCase(title)){
                b.display();
                return;
            }
        }
        System.out.println("Book Not found");
    }
    public void displayall(){
        if(books.isEmpty()) {
            System.out.println("Books is Not Available");
            return;
        }
        System.out.println("-------Books List------");
        for(Book b:books){
            b.display();
        }
    }
}
public class Main {
    public static void main(String[] args) {
          Library lib=new Library();
          Book b1=new Book(101,"Java","prathiv");
          Book b2=new Book(102,"python","Rajkumar");
          Book b3=new Book(103,"C","Kavin");
          lib.addbook(b1);
          lib.addbook(b2);
          lib.addbook(b3);
          lib.displayall();
          lib.removebook(101);
          lib.searchbook("ava");
          lib.displayall();
    }
}
