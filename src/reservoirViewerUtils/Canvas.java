package reservoirViewerUtils;

import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JComponent;
import java.util.ArrayList;

public class Canvas extends JComponent {
    
    private ArrayList<Formas> formas = new ArrayList<>();
    private Dimension tamanho;
    
    public void adicionar(Formas f){
        formas.add(f);
    }
    
    public void remover(int i){
        if (i < formas.size()) {formas.remove(i);}
    }
    
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        for (Formas f : formas) {
            f.draw(g);
        }
    }
    
    public void setPreferredSize(int x, int y){
        tamanho = new Dimension(x,y);
    }
    
    @Override
    public Dimension getPreferredSize(){
        return tamanho;
    }
    
    @Override
    public Dimension getMinimumSize(){
        return tamanho;
    }
}
