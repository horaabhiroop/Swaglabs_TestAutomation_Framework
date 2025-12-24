package datamodel;

/**
 * Data model class to hold user test data including credentials and user details.
 */
public class UserTestData {
    private Credentials credentials;
    private UserDetails user_details;

    public Credentials getCredentials() {
        return credentials;
    }

    public void setCredentials(Credentials credentials) {
        this.credentials = credentials;
    }

    public UserDetails getUser_details() {
        return user_details;
    }

    public void setUser_details(UserDetails user_details) {
        this.user_details = user_details;
    }

    @Override
    public String toString() {
        return "UserTestData{" +
                "credentials=" + credentials +
                ", user_details=" + user_details +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserTestData that = (UserTestData) o;
        if (credentials != null ? !credentials.equals(that.credentials) : that.credentials != null) return false;
        return user_details != null ? user_details.equals(that.user_details) : that.user_details == null;
    }

    @Override
    public int hashCode() {
        int result = credentials != null ? credentials.hashCode() : 0;
        result = 31 * result + (user_details != null ? user_details.hashCode() : 0);
        return result;
    }
}
