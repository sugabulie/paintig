package org.example.controller.action;

import org.example.model.Factory.ShapeFactory;
import org.example.model.Model;
import org.example.model.MyShape;

import java.awt.*;
import java.awt.geom.Point2D;

public class ActionDraw extends Action {

    private Point firstPoint;

    public ActionDraw(Model model) {
        this.model = model;
        shapeFactory = ShapeFactory.getInstance();
    }

    private final Model model;
    private final ShapeFactory shapeFactory;

    @Override
    public void mousePressed(Point point) {
        firstPoint = point;
        MyShape shape = shapeFactory.createShape();
        model.addShape(shape);
    }

    @Override
    public void mouseDragged(Point point) {
        model.changeShape(firstPoint, point);
    }

}
