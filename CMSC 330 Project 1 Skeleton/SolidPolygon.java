/*
Student Name: Stefan Nikolov
Project: CMSC 330 Project 1
Date: 2026-04-05
Description: Contains the SolidPolygon class for Project 1 scene parsing/drawing functionality.
*/

// CMSC 330 Advanced Programming Languages
// Project 1
// UMGC CITE
// April 2026

import java.awt.*;

// Class that defines all solid polygons

class SolidPolygon extends Polygon_ {

    // Constructor that calls super constructor

    public SolidPolygon(Color color, int vertexCount) {
        super(color, vertexCount);
    }

    // Draws solid polygon

    @Override
    public void drawPolygon(Graphics graphics, Polygon polygon) {
        graphics.fillPolygon(polygon);
    }
}

