package org.example.controller.action;

import java.awt.*;

public interface AppAction {
    void mousePressed(Point point);
    void mouseDragged(Point point);

    public abstract void  execute();

    public abstract void unexecute();
}
