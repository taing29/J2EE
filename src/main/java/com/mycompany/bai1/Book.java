/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai1;

import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

/**
 *
 * @author tainguyen
 */
public class Book {
    
    private int id;
    private String title;
    private String author;
    private long price;
    
    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPrice(long price) {
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public long getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Book{" + "id=" + id + ", title=" + title + ", author=" + author + ", price=" + price + '}';
    }

    public Book(int id, String title, String author, long price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public Book() {
    }
    
    public void input(){
        Scanner x = new Scanner(System.in);
        System.out.print("Nhap ma sach: ");
        this.id = Integer.parseInt(x.nextLine());
        System.out.print("Nhap ten sach: ");
        this.title = x.nextLine();
        System.out.print("Nhap tac gia: ");
        this.author = x.nextLine();
        System.out.print("Nhap gia: ");
        this.price = x.nextLong();
    }
    
    public void output(){
        String msg = """
                     Ma sach = %d, Ten sach = %s, Tac gia = %s, Gia = %d""".formatted(id, title, author, price);
        System.out.println(msg);
    }
    
    public static void main(String[] args){
        List<Book> listBook = new ArrayList<>();
        Scanner x = new Scanner(System.in);
        String msg = """
                     Chuong trinh quan ly sach
                        1. Them 1 cuon sach
                        2. Xoa 1 cuon sach
                        3. Thay doi sach
                        4. Xuat thong tin toan bo sach
                        5. Tim sach
                        6. Lay sach toi da theo gia
                        7. Tim kiem tac gia
                        0. Thoat
                     Chon chuc nang: """;
        
        int chon = 0;
        do{
            System.out.printf(msg);
            chon = x.nextInt();
            switch(chon){
                case 1 ->{
                    Book newBook = new Book();
                    newBook.input();
                    listBook.add(newBook);
                    System.out.println("Them sach thanh cong !");
                }
                case 2 ->{
                    System.out.print("Nhap vao ma sach can xoa: ");
                    int bookId = x.nextInt();
                    Book find = listBook.stream().filter(p -> p.id == bookId).findFirst().orElseThrow();
                    listBook.remove(find);
                    System.out.println("Da xoa thanh cong !");
                }
                case 3 ->{
                    System.out.print("Nhap vao ma sach can sua: ");
                    int bookId = x.nextInt();
                    Book find = listBook.stream().filter(p -> p.id == bookId).findFirst().orElseThrow();
                    find.input();
                    System.out.println("Da sua thanh cong !");
                }
                case 4 ->{
                    System.out.println("\n Xuat thong tin sach:");
                    listBook.forEach(p -> p.output());
                }
                case 5 ->{
                    System.out.println("\n Xuat thong tin sach lap trinh:");
                    List<Book> listFind = listBook.stream()
                            .filter(p -> p.title.toLowerCase()
                            .contains("lap trinh")).toList();
                    listFind.forEach(p -> p.output());
                }
                case 6 ->{
                    Scanner s = new Scanner(System.in);
                    
                    System.out.print("Nhap so luong sach: ");
                    int k = s.nextInt();
                    System.out.print("Nhap gia toi da cua sach: ");
                    long p = s.nextLong();
                    
                    List<Book> listFind = listBook.stream()
                            .filter(z -> z.price <= p)
                            .limit(k)
                            .toList();
                    
                    listFind.forEach(y -> y.output());
                }
                case 7->{
                    Scanner sc = new Scanner(System.in);

                    System.out.print("Nhap danh sach tac gia (cach nhau boi dau ','): ");
                    String input = sc.nextLine();

                    Set<String> authorSet = Arrays.stream(input.split(","))
                        .map(String::trim)
                        .collect(Collectors.toSet());

                    System.out.println("Cac sach cua tac gia da nhap");
                    listBook.stream()
                        .filter(b -> authorSet.contains(b.getAuthor()))
                        .forEach(Book::output);
                }
            }
        }while(chon!=0);
    }
}