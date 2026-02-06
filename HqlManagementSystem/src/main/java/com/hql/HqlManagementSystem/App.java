package com.hql.HqlManagementSystem;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.hql.HqlManagementSystem.entity.Product;

/**
 * Hello world!
 */
public class App {
	static Scanner sc=new Scanner(System.in);
	static void addProduct() {
		SessionFactory factory=new Configuration().configure().buildSessionFactory();
        Session session=factory.openSession();
        
        Transaction tx=session.beginTransaction();
        
        System.out.println("Enter Product Name:");
        String pname=sc.next();
        System.out.println("Enter Product Prise:");
        int prise=sc.nextInt();
        System.out.println("Enter Product Quantity:");
        int qty=sc.nextInt();
        Product p1=new Product(pname,qty,prise);
        session.save(p1);
        tx.commit();
        System.out.println("Product Details stored successfully");
        	
	}
	static void  viewProducts(){
		SessionFactory factory=new Configuration().configure().buildSessionFactory();
        Session session=factory.openSession();
        
        Transaction tx=session.beginTransaction();
        
        Query<Product>pp=session.createQuery("from Product",Product.class);
		List<Product>product=pp.list();
		for(Product pr:product) {
			System.out.println(pr.getpId()+" "+pr.getpName()+" "+pr.getPrise()+" "+pr.getQty());
		}
	}
	
	static void updateProduct() {

	    SessionFactory factory = new Configuration()
	                                .configure()
	                                .buildSessionFactory();
	    Session session = factory.openSession();
	    Transaction tx = session.beginTransaction();

	    System.out.println("Enter Product Id:");
	    int pid = sc.nextInt();

	    System.out.println("Enter Product Name:");
	    String pname = sc.next();

	    System.out.println("Enter Quantity:");
	    int qty = sc.nextInt();

	    System.out.println("Enter Price:");
	    int price = sc.nextInt();

	    Query query = session.createQuery(
	        "update Product set pname = :pn, qty = :qt, prise = :pr where pid = :id"
	    );

	    query.setParameter("pn", pname);
	    query.setParameter("qt", qty);
	    query.setParameter("pr", price);
	    query.setParameter("id", pid);

	    int rows = query.executeUpdate();

	    tx.commit();
	    

	    if (rows > 0) {
	        System.out.println("✅ Product updated successfully");
	    } else {
	        System.out.println("❌ Product not found");
	    }
	}

	static void deleteProduct() {
		 SessionFactory factory = new Configuration()
                 .configure()
                 .buildSessionFactory();
		 Session session = factory.openSession();
		 Transaction tx = session.beginTransaction();

		 System.out.println("Enter Product Id:");
		 int pid = sc.nextInt();
		 Query query=session.createQuery("delete from Product where pid= :pid");
		 query.setParameter("pid", pid);
		 int result=query.executeUpdate();
		 tx.commit();
		 if (result > 0) {
			 System.out.println("✅ Product deleted successfully");
		 } 	else {
			 	System.out.println("❌ Product not found");
}
	}
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int ch;
         while(true) {
        	 System.out.println("1.Add Product");
        	 System.out.println("2.Read All Product Details");
        	 System.out.println("3.Update  Product Details");
        	 System.out.println("4.Delete Product Details");
        	 System.out.println("5.Exit");
        	 
        	 System.out.println("Enter choice");
        	 ch=sc.nextInt();
        	 switch(ch) {
        	 case 1 -> addProduct();
        	 case 2 -> viewProducts();
        	 case 3 -> updateProduct();
        	 case 4 -> deleteProduct();
        	 case 5 -> System.out.println("Exit..."); 
			 default -> System.out.println("Wrong choice");
        		
        	 }
         }
    }
}
