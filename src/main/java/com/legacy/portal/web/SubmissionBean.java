package com.legacy.portal.web;

import com.legacy.portal.service.PortalService;
import java.io.IOException;
import java.io.Serializable;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;

@ManagedBean
@ViewScoped
public class SubmissionBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private PortalService portalService;

    @ManagedProperty(value = "#{loginBean}")
    private LoginBean loginBean;

    private String subject;
    private String category = "GENERAL";
    private String priority = "MEDIUM";
    private String details;

    public void onLoad() throws IOException {
        loginBean.ensureAuthenticated();
    }

    public String submit() {
        portalService.submitForUser(
            loginBean.getCurrentUser().getId(),
            subject,
            category,
            priority,
            details
        );

        loginBean.refreshSubmissions();
        FacesContext.getCurrentInstance().addMessage(null,
            new FacesMessage(FacesMessage.SEVERITY_INFO, "Submitted", "Your form was submitted successfully."));

        clearForm();
        return "/landing.xhtml?faces-redirect=true";
    }

    private void clearForm() {
        subject = null;
        category = "GENERAL";
        priority = "MEDIUM";
        details = null;
    }

    public void setLoginBean(LoginBean loginBean) {
        this.loginBean = loginBean;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }
}
