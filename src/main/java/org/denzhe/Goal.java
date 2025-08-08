package org.denzhe;

public class Goal {
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }
    private String title;
    private String user;
    public Goal(String title,String user){
        this.title = title;
        this.user = user;
    }
}
