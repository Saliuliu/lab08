package it.unibo.mvc.view;

import javax.swing.JFrame;
import it.unibo.mvc.api.DrawNumberController;
import it.unibo.mvc.api.DrawNumberView;
import it.unibo.mvc.api.DrawResult;

public class DrawNumberStandardOutputView implements DrawNumberView{

    private DrawNumberController controller;
    private final JFrame frame = new JFrame("main frame");

    @Override
    public void setController(DrawNumberController observer) {
        this.controller = observer;
    }

    @Override
    public void start() {
        this.frame.setVisible(true);
    }

    @Override
    public void result(DrawResult res) {
        switch (res) {
            case YOURS_HIGH, YOURS_LOW -> {
                System.out.println(res.getDescription());
                return;
            }
            case YOU_WON -> System.out.println(res.getDescription() + ": a new game starts!");
            case YOU_LOST -> System.out.println(res.getDescription() + ": a new game starts!");
        }
        controller.resetGame();
    }

     
}