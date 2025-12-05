package it.unibo.mvc;

import it.unibo.mvc.api.DrawNumberController;
import it.unibo.mvc.api.DrawNumberView;
import it.unibo.mvc.controller.DrawNumberControllerImpl;
import it.unibo.mvc.model.DrawNumberImpl;
import it.unibo.mvc.view.DrawNumberStandardOutputView;
import it.unibo.mvc.view.DrawNumberSwingView;

import java.lang.reflect.Constructor;

/**
 * Application entry-point.
 */
public final class LaunchApp {

    private static final String SWING_VIEW = "it.unibo.mvc.view.DrawNumberSwingView";
    private static final String CLI_VIEW = "it.unibo.mvc.view.DrawNumberStandardOutputView";


    private LaunchApp() { }

    /**
     * Runs the application.
     *
     * @param args ignored
     * @throws ClassNotFoundException if the fetches class does not exist
     * @throws NoSuchMethodException if the 0-ary constructor do not exist
     * @throws InvocationTargetException if the constructor throws exceptions
     * @throws InstantiationException if the constructor throws exceptions
     * @throws IllegalAccessException in case of reflection issues
     * @throws IllegalArgumentException in case of reflection issues
     */
    public static void main(final String... args) {
        try {
            final var model = new DrawNumberImpl();
            final DrawNumberController app = new DrawNumberControllerImpl(model);

            final Class<?> swingClass = Class.forName(SWING_VIEW);
            final Class<?> cliClass = Class.forName(CLI_VIEW);

            final Constructor<?> swingConstructor = swingClass.getConstructor();
            final Constructor<?> cliConstructor = cliClass.getConstructor();

            for ( int i=0; i<3; i++ ) {
                app.addView((DrawNumberView) swingConstructor.newInstance(args));
                app.addView((DrawNumberView) cliConstructor.newInstance(args));
            }
        } catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
