package com.legacy.portal.web;

import com.legacy.portal.entity.UserAccount;
import com.legacy.portal.entity.UserSubmission;
import com.legacy.portal.service.PortalService;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;

@ManagedBean
@SessionScoped
public class LoginBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @EJB
    private PortalService portalService;

    private String username;
    private String password;
    private UserAccount currentUser;
    private List<UserSubmission> submissions = new ArrayList<UserSubmission>();

    public String login() {
        UserAccount user = portalService.authenticate(username, password);
        if (user == null) {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Login failed", "Invalid username or password."));
            return null;
        }

        currentUser = user;
        submissions = portalService.findSubmissionsForUser(user.getId());
        password = null;
        return "/landing.xhtml?faces-redirect=true";
    }

    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "/login.xhtml?faces-redirect=true";
    }

    public void ensureAuthenticated() throws IOException {
        if (currentUser == null) {
            FacesContext.getCurrentInstance().getExternalContext().redirect("login.xhtml");
        }
    }

    public void refreshSubmissions() {
        if (currentUser != null) {
            submissions = portalService.findSubmissionsForUser(currentUser.getId());
        }
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserAccount getCurrentUser() {
        return currentUser;
    }

    public List<UserSubmission> getSubmissions() {
        return submissions;
    }
}
