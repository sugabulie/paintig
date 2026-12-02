package org.example.controller.action;

import org.example.model.Model;
import org.example.model.MyShape;

import java.awt.*;
import java.awt.geom.Point2D;

public class ActionMove extends Action {
    private final Model model;
    private MyShape movingShape;
    private Point lastPoint;

    public ActionMove(Model model) {
        this.model = model;
    }

@Override
    public void mousePressed(Point point) {
        findShape(point);
        lastPoint = point;
    }
@Override
    public void mouseDragged(Point point) {

        if (movingShape != null && lastPoint != null) {
            double dx = point.getX() - lastPoint.getX();
            double dy = point.getY() - lastPoint.getY();
            model.moveShape(movingShape, dx, dy);
            lastPoint = point;
        }
    }
    public void findShape(Point point) {
        movingShape = null;
        if (model.shapeList.isEmpty()) {
            return;
        }
        for (int i = 0; i < model.shapeList.size(); i++){
            MyShape shape = model.shapeList.get(i);
            if (isCursorOnShape(shape, point)) {
                movingShape=shape;
            }
        }
    }
    private boolean isCursorOnShape(MyShape shape, Point point) {
        if (shape == null || point == null) {
            return false;
        }

        boolean checkX = shape.getFirstPoint().getX() < point.x
                && shape.getSecondPoint().getX() > point.x
                ||
                shape.getFirstPoint().getX() > point.x
                        && shape.getSecondPoint().getX() < point.x;
        boolean checkY = shape.getFirstPoint().getY() < point.y
                && shape.getSecondPoint().getY() > point.y
                ||
                shape.getFirstPoint().getY() > point.y
                        && shape.getSecondPoint().getY() < point.y;
        return checkY && checkX;
    }
}
