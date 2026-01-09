package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Post postOne = new Post();
        Post postTwo = null;

        postOne.setPid(2);
        postOne.setStatus(PostStatus.PUBLISHED);
        postOne.setTitle("Writing Springboot is interesting!!!");

        Author authorOne = new Author();

        authorOne.setAid(1);
        authorOne.setEmail("henrynnamani12304@gmail.com");
        authorOne.setName("Henry Nnamani");

        authorOne.setPosts(Arrays.asList(postOne));
        postOne.setAuthor(authorOne);

        SessionFactory sf = (SessionFactory) new Configuration().addAnnotatedClass(Post.class).addAnnotatedClass(Author.class).configure().buildSessionFactory();

        Session session = sf.openSession();

        Transaction transaction = session.beginTransaction();

        session.persist(authorOne);
        session.persist(postOne);

//        postTwo = session.find(Post.class, 1);

//        System.out.println(postTwo);

        // Creating post
//        session.persist(postOne);

        // Reading post
//        postTwo = session.find(Post.class, 2);

        // Update post
//        session.merge(postOne);

        // delete post
//        session.remove(postTwo);

//        session.persist(authorOne);

        transaction.commit();
        session.close();
        sf.close();

        System.out.println();
    }
}
