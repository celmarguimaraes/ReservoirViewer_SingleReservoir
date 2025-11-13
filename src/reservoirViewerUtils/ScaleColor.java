/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reservoirViewerUtils;

import javafx.scene.paint.Color;

/**
 *
 * @author Kleyton
 */
public class ScaleColor {
    final double min;
    final double max;
    
    public ScaleColor () {
        this(-5.0, 5.0);
    }
    
    public ScaleColor (double min, double max) {
        this.min = min;
        this.max = max;
    }
    
    private double getColor(boolean blue) {
        if (blue) {
            return 240;
        }
        return 0;
    }
    
    public double getScaledValue(double value, boolean blue) {
        if (blue) {
            return (value > max) ? 1 : value/max;
        }
        return (value < min) ? 1 : value/min;
    }
    
    public Color getColorObj(double valueInScale) {
        boolean blue = (valueInScale > 0);
        return Color.hsb(this.getColor(blue), this.getScaledValue(valueInScale, blue), 1);
    }
    
    public Color getColorObjScale(double valueInScale, double cmax, double cmin) {
        double test = 0;
        double color = 0;
        boolean blue = (valueInScale > 0);
        if (blue) {
            color = cmax;
            test = (valueInScale > max) ? 1 : valueInScale/max;
        } else {
            color = cmin;
            test = (valueInScale < min) ? 1 : valueInScale/min;
        }
        return Color.hsb(color, test, 1);
    }
    
}
