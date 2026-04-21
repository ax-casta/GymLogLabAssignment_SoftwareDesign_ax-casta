package com.example.hw04_gymlog_v300;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.openActionBarOverflowOrOptionsMenu;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isAssignableFrom;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import android.view.View;
import android.widget.EditText;

import androidx.test.espresso.UiController;
import androidx.test.espresso.ViewAction;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.hamcrest.Matcher;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class EspressoTest {

    @Rule
    public ActivityScenarioRule<LoginActivity> activityRule =
            new ActivityScenarioRule<>(LoginActivity.class);

    @Test
    public void loginAddLogLogoutLoginStillSeeLog() {
        onView(withId(R.id.userNameLoginEditText)).perform(setText("admin1"));
        onView(withId(R.id.passwordLoginEditText)).perform(setText("admin1"));
        onView(withId(R.id.loginButton)).perform(click());

        onView(withId(R.id.exerciseInputEditText)).perform(setText("Bench Press"));
        onView(withId(R.id.weightInputEditText)).perform(setText("225"));
        onView(withId(R.id.repInputEditText)).perform(setText("8"));
        onView(withId(R.id.logButton)).perform(click());

        onView(withText("Bench Press")).check(matches(isDisplayed()));

        openActionBarOverflowOrOptionsMenu(
                InstrumentationRegistry.getInstrumentation().getTargetContext()
        );

        onView(withText("Logout")).perform(click());
        onView(withText("Logout")).perform(click());

        onView(withId(R.id.userNameLoginEditText)).perform(setText("admin1"));
        onView(withId(R.id.passwordLoginEditText)).perform(setText("admin1"));
        onView(withId(R.id.loginButton)).perform(click());

        onView(withText("Bench Press")).check(matches(isDisplayed()));
    }

    private static ViewAction setText(final String value) {
        return new ViewAction() {
            @Override
            public Matcher<View> getConstraints() {
                return isAssignableFrom(EditText.class);
            }

            @Override
            public String getDescription() {
                return "Set text directly";
            }

            @Override
            public void perform(UiController uiController, View view) {
                EditText editText = (EditText) view;
                editText.setText(value);
            }
        };
    }
}
