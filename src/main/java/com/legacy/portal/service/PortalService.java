package com.legacy.portal.service;

import com.legacy.portal.entity.UserAccount;
import com.legacy.portal.entity.UserSubmission;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;

@Stateless
public class PortalService {

    @PersistenceContext(unitName = "legacyPortalPU")
    private EntityManager entityManager;

    public UserAccount authenticate(String username, String password) {
        try {
            return entityManager.createNamedQuery("UserAccount.findByCredentials", UserAccount.class)
                .setParameter("username", username)
                .setParameter("password", password)
                .getSingleResult();
        } catch (NoResultException ignored) {
            return null;
        }
    }

    public List<UserSubmission> findSubmissionsForUser(Long userId) {
        if (userId == null) {
            return new ArrayList<UserSubmission>();
        }

        return entityManager.createNamedQuery("UserSubmission.findByUserId", UserSubmission.class)
            .setParameter("userId", userId)
            .getResultList();
    }

    public UserSubmission submitForUser(Long userId, String subject, String category, String priority, String details) {
        UserAccount user = entityManager.find(UserAccount.class, userId);
        if (user == null) {
            throw new IllegalArgumentException("User not found for submission");
        }

        UserSubmission submission = new UserSubmission();
        submission.setUser(user);
        submission.setSubject(subject);
        submission.setCategory(category);
        submission.setPriority(priority);
        submission.setDetails(details);
        submission.setCreatedAt(new Date());
        entityManager.persist(submission);
        return submission;
    }
}
