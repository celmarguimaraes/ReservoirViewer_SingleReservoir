/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package reservoirViewerXmlParser;

import java.io.Serializable;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "chart")
public class Chart implements Serializable{
//    @XmlAttribute(name = "type")
    private String type;
//    @XmlAttribute(name = "layoutCurve")
    private String layoutCurve;
//    @XmlAttribute(name = "colorMax")
    private String colorMax;
//    @XmlAttribute(name = "colorMin")
    private String colorMin;
//    @XmlAttribute(name = "dimensaoX1")
    private String dimensaoX1;
//    @XmlAttribute(name = "dimensaoY1")
    private String dimensaoY1;
//    @XmlAttribute(name = "dimensaoX2")
    private String dimensaoX2;
//    @XmlAttribute(name = "dimensaoY2")
    private String dimensaoY2;
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLayoutCurve() {
        return layoutCurve;
    }

    public void setLayoutCurve(String layoutCurve) {
        this.layoutCurve = layoutCurve;
    }
    
    public String getColorMax() {
        return colorMax;
    }

    public void setColorMax(String colorMax) {
        this.colorMax = colorMax;
    }
    
    public String getColorMin() {
        return colorMin;
    }

    public void setColorMin(String colorMin) {
        this.colorMin = colorMin;
    }
    
    public String getDimensaoX1() {
        return dimensaoX1;
    }

    public void setDimensaoX1(String dimensaoX1) {
        this.dimensaoX1 = dimensaoX1;
    }
    
    public String getDimensaoY1() {
        return dimensaoY1;
    }

    public void setDimensaoY1(String dimensaoY1) {
        this.dimensaoY1 = dimensaoY1;
    }
    
    public String getDimensaoX2() {
        return dimensaoX2;
    }

    public void setDimensaoX2(String dimensaoX2) {
        this.dimensaoX2 = dimensaoX2;
    }
    
    public String getDimensaoY2() {
        return dimensaoY2;
    }

    public void setDimensaoY2(String dimensaoY2) {
        this.dimensaoY2 = dimensaoY2;
    }
    
    @Override
    public String toString() {
        return "Chart ["
                + "type= " + type
                + ", layoutCurve= " + layoutCurve
                + "]";
    }

}
