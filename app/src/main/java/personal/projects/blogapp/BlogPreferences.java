package personal.projects.blogapp;

import android.content.Context;
import android.content.SharedPreferences;

public class BlogPreferences {

    private final String KEY_LOGIN_STATE = "key_login_state";

    public SharedPreferences preferences;

    public BlogPreferences(Context context) {
            preferences = context.getSharedPreferences("blog_prefs", Context.MODE_PRIVATE);

    }

    public boolean isLoggedIn() {
        return preferences.getBoolean(KEY_LOGIN_STATE, false);
    }

    public void setIsLoggedIn() {
        preferences.edit().putBoolean(KEY_LOGIN_STATE, true).apply();
    }

    public void setIsLoggedOut() {
        preferences.edit().putBoolean(KEY_LOGIN_STATE, false).apply();
    }
}
