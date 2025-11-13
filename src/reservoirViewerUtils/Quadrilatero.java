package reservoirViewerUtils;
import java.awt.*;
import java.awt.geom.GeneralPath;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public class Quadrilatero implements Formas {
    private Point2D.Double p1,p2;
    private Color corBorda = null;
    private Color corFundo = null;
    private Color corEscrita = null;
    private String escrita = null;
    
    public Quadrilatero(Point2D.Double p1,Point2D.Double p2){
        this.p1 = p1;
        this.p2 = p2;
    }
    
    @Override
    public void draw(Graphics g){
         Graphics2D g2 = (Graphics2D) g;
        if (null != getCorBorda()){
            g2.setColor(getCorBorda());
            g2.draw(new Rectangle2D.Double(p1.x,p1.y,p2.x,p2.y));
        }
        
        if (null != getCorFundo()){
            g2.setColor(getCorFundo());
            g2.fill(new Rectangle2D.Double(p1.x,p1.y,p2.x,p2.y));
        }
        
        if (null != getEscrita()){
            if (null != getCorEscrita()){
            g2.setColor(getCorEscrita());
            g2.drawString(escrita, (int)p1.x, (int)p1.y);
        }
        }
        
    }
    /**
     * @return the p1
     */
    public Point2D.Double getP1() {
        return p1;
    }

    /**
     * @param p1 the p1 to set
     */
    public void setP1(Point2D.Double p1) {
        this.p1 = p1;
    }

    /**
     * @return the p2
     */
    public Point2D.Double getP2() {
        return p2;
    }

    /**
     * @param p2 the p2 to set
     */
    public void setP2(Point2D.Double p2) {
        this.p2 = p2;
    }

    /**
     * @return the corBorda
     */
    public Color getCorBorda() {
        return corBorda;
    }

    /**
     * @param corBorda the corBorda to set
     */
    public void setCorBorda(Color corBorda) {
        this.corBorda = corBorda;
    }

    /**
     * @return the corFundo
     */
    public Color getCorFundo() {
        return corFundo;
    }

    /**
     * @param corFundo the corFundo to set
     */
    public void setCorFundo(Color corFundo) {
        this.corFundo = corFundo;
    }

    /**
     * @return the escrita
     */
    public String getEscrita() {
        return escrita;
    }

    /**
     * @param escrita the escrita to set
     */
    public void setEscrita(String escrita) {
        this.escrita = escrita;
    }

    /**
     * @return the corEscrita
     */
    public Color getCorEscrita() {
        return corEscrita;
    }

    /**
     * @param corEscrita the corEscrita to set
     */
    public void setCorEscrita(Color corEscrita) {
        this.corEscrita = corEscrita;
    }
}
