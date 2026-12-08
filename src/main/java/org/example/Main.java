import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import org.example.Entity.Student;

void main()
{
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("hibernate_lab");
    EntityManager em = emf.createEntityManager();
    EntityTransaction tx = em.getTransaction();

//    tx.begin();
//
//    Student s = new Student(22, "Ali");
//
//    System.out.println(em.contains(s)); // false
//
//    em.persist(s);
//    //flush
//
//    System.out.println(em.contains(s)); // true
//
//    System.out.println(s.getId()); // 1
//
//    tx.commit();
//
//    System.out.println(s.getId()); // 1

//    tx.begin();
//
//    Student s1 = em.find(Student.class, 1);
//    Student s2 = em.find(Student.class, 1);
//
//    System.out.println(s1 == s2); // true same ref
//
//    System.out.println(em.contains(s1)); // true
//
//    tx.commit();
//
//    tx.begin();
//
//    Student s = em.find(Student.class, 1);
//
//    em.detach(s);
//
//    System.out.println(em.contains(s)); // false
//
//
//    tx.commit();

    tx.begin();

    Student student = new Student(24,"ali");
    em.persist(student);

    tx.commit();
    tx.begin();
    Student student1 = new Student(24,"ali");
    em.persist(student1);

    tx.commit();




}

