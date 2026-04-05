/*
Student Name: Stefan Nikolov
Project: CMSC 330 Project 1
Date: 2026-04-05
Description: Contains the Text class for Project 1 scene parsing/drawing functionality.
*/

// CMSC 330 Advanced Programming Languages
// Project 1
// UMGC CITE
// April 2026

import java.awt.*;

// Class that defines a text image object

class Text extends Image {

    private Point point;
    private String text;

    // Constructor that initializes the text location and value

    public Text(Color color, Point point, String text) {
        super(color);
        this.point = point;
        this.text = text;
    }

    // Draws text at the specified location

    @Override
    public void draw(Graphics graphics) {
        colorDrawing(graphics);
        graphics.drawString(text, point.x, point.y);
    }
}

