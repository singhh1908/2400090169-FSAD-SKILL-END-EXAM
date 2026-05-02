package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.List;

public class ClientDemo
{
  public static void main(String[] args)
  {
    Configuration cfg=new Configuration();
    cfg.configure();

    SessionFactory sf=cfg.buildSessionFactory();
    Session s=sf.openSession();

    Transaction t=s.beginTransaction();

    // INSERT
    Booking b=new Booking(1,"Room","2026","Booked");
    s.save(b);

    t.commit();

    // VIEW ALL (HQL)
    Query q=s.createQuery("from Booking");
    List<Booking> list=q.list();

    for(Booking x:list)
    {
      System.out.println(x.getId()+" "+x.getName()+" "+x.getDate()+" "+x.getStatus());
    }

    s.close();
    sf.close();
  }
}