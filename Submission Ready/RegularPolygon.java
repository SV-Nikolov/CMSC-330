/*
Student Name: Stefan Nikolov
Project: CMSC 330 Project 1
Date: 2026-04-05
Description: Contains the RegularPolygon class for Project 1 scene parsing/drawing functionality.
*/

// CMSC 330 Advanced Programming Languages
// Project 1
// UMGC CITE
// April 2026

import java.awt.*;

// Class that defines a regular solid polygon

class RegularPolygon extends SolidPolygon {

    // Constructor that initializes the vertices of the regular polygon

    public RegularPolygon(Color color, int sides, Point center, int radius) {
        super(color, sides);
        int[] x_points = new int[sides];
        int[] y_points = new int[sides];
        for (int i = 0; i < sides; i++) {
            double angle = (2 * Math.PI * i) / sides;
            x_points[i] = center.x + (int) Math.round(radius * Math.cos(angle));
            y_points[i] = center.y + (int) Math.round(radius * Math.sin(angle));
        }
        createPolygon(x_points, y_points);
    }
}

