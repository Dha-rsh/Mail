package com.mailbackend.service;

import java.util.List;
import com.mailbackend.dao.MailDao;
import com.mailbackend.dto.MailDTO;
import com.mailbackend.model.Mail;
public class MailService {
    MailDao md=new MailDao();
    public boolean addMail(Mail m)
    {
         return md.addMail(m);
    }
    public Mail getMailById(int id) {
        return md.getMailById(id);
    }
    public boolean deleteMail(int id) {
        return md.deleteMail(id);
    }
     public boolean markAsRead(int id) {
        return md.markAsRead(id);
     }
     public int getRec(String mail)
     {
        return md.getRec(mail);
     }
     public List<MailDTO> getMailsByUserId(int userId) {
        return md.getMailsByUserId(userId);
     }
     public List<MailDTO> getSentMail(int userId)
     {
      return md.getSentMail(userId);
     }
    
    
}
