package tests;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;

import java.util.Optional;

public class ScreenshotOnFailure implements TestWatcher {

    @Override
    public void testFailed(
            ExtensionContext context,
            Throwable cause
    ) {

        Object testInstance =
                context.getRequiredTestInstance();

        if (testInstance instanceof BaseTest baseTest) {

            String testName = context
                    .getDisplayName()
                    .replaceAll("[^a-zA-Z0-9-_]", "_");

            baseTest.takeScreenshot(testName);
        }
    }
}