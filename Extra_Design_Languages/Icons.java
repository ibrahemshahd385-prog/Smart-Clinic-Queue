/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * EXTRA  : Design + Arabic / English (not one of the 5 data-structure parts)
 * File   : Icons.java
 *
 * Small icons for the side menu, drawn with lines and shapes
 * (so the project needs no image files).
 */
import java.awt.*;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;
import javax.swing.Icon;

public class Icons implements Icon {

    static final int PERSON = 0, TICKET = 1, DOCTOR = 2, SCREEN = 3, LOGO = 4, LOCK = 5, CLOCK = 6,
                     MOON = 7, SUN = 8, GLOBE = 9;

    int type;
    Color color;
    int size;

    public Icons(int type, Color color, int size) {
        this.type = type;
        this.color = color;
        this.size = size;
    }

    public int getIconWidth() {
        return size;
    }

    public int getIconHeight() {
        return size;
    }

    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D g2 = (Graphics2D) g.create();
        Theme.smooth(g2);
        g2.translate(x, y);
        g2.scale(size / 20.0, size / 20.0);              // every icon is drawn on a 20 x 20 grid
        g2.setColor(color);
        g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        if (type == PERSON) {                            // head + shoulders
            g2.draw(new Ellipse2D.Double(6.5, 2.5, 7, 7));
            Path2D body = new Path2D.Double();
            body.moveTo(3, 18);
            body.curveTo(3, 12.5, 17, 12.5, 17, 18);
            g2.draw(body);
        } else if (type == TICKET) {                     // ticket with two side notches
            Area t = new Area(new RoundRectangle2D.Double(2, 5, 16, 10, 3, 3));
            t.subtract(new Area(new Ellipse2D.Double(0.5, 8.5, 3, 3)));
            t.subtract(new Area(new Ellipse2D.Double(16.5, 8.5, 3, 3)));
            g2.draw(t);
            g2.setStroke(new BasicStroke(1.4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 1, new float[] {1.5f, 2}, 0));
            g2.drawLine(12, 7, 12, 13);
        } else if (type == DOCTOR) {                     // medical cross
            Path2D cross = new Path2D.Double();
            cross.moveTo(7.5, 2.5);
            cross.lineTo(12.5, 2.5);
            cross.lineTo(12.5, 7.5);
            cross.lineTo(17.5, 7.5);
            cross.lineTo(17.5, 12.5);
            cross.lineTo(12.5, 12.5);
            cross.lineTo(12.5, 17.5);
            cross.lineTo(7.5, 17.5);
            cross.lineTo(7.5, 12.5);
            cross.lineTo(2.5, 12.5);
            cross.lineTo(2.5, 7.5);
            cross.lineTo(7.5, 7.5);
            cross.closePath();
            g2.draw(cross);
        } else if (type == SCREEN) {                     // TV screen on a stand
            g2.draw(new RoundRectangle2D.Double(2, 3, 16, 10.5, 3, 3));
            g2.draw(new java.awt.geom.Line2D.Double(10, 13.5, 10, 16.5));
            g2.draw(new java.awt.geom.Line2D.Double(6.5, 17, 13.5, 17));
        } else if (type == LOCK) {                       // padlock
            g2.draw(new RoundRectangle2D.Double(4, 9, 12, 9, 3, 3));
            Path2D arc = new Path2D.Double();
            arc.moveTo(6.5, 9);
            arc.lineTo(6.5, 6.5);
            arc.curveTo(6.5, 2, 13.5, 2, 13.5, 6.5);
            arc.lineTo(13.5, 9);
            g2.draw(arc);
        } else if (type == CLOCK) {                      // clock = "my turn"
            g2.draw(new Ellipse2D.Double(2.5, 2.5, 15, 15));
            g2.draw(new java.awt.geom.Line2D.Double(10, 6, 10, 10));
            g2.draw(new java.awt.geom.Line2D.Double(10, 10, 13, 12));
        } else if (type == LOGO) {                       // filled cross for the logo
            g2.fillRoundRect(8, 3, 4, 14, 2, 2);
            g2.fillRoundRect(3, 8, 14, 4, 2, 2);
        } else if (type == MOON) {                       // moon = dark look
            Area moon = new Area(new Ellipse2D.Double(3, 3, 14, 14));
            moon.subtract(new Area(new Ellipse2D.Double(7.5, 0.5, 12, 12)));
            g2.draw(moon);
        } else if (type == SUN) {                        // sun = light look
            g2.draw(new Ellipse2D.Double(6.5, 6.5, 7, 7));
            for (int i = 0; i < 8; i++) {
                double a = i * Math.PI / 4;
                g2.draw(new java.awt.geom.Line2D.Double(10 + 5.8 * Math.cos(a), 10 + 5.8 * Math.sin(a),
                        10 + 8 * Math.cos(a), 10 + 8 * Math.sin(a)));
            }
        } else if (type == GLOBE) {                      // globe = language
            g2.draw(new Ellipse2D.Double(2.5, 2.5, 15, 15));
            g2.draw(new Ellipse2D.Double(6.5, 2.5, 7, 15));
            g2.draw(new java.awt.geom.Line2D.Double(2.5, 10, 17.5, 10));
        }
        g2.dispose();
    }
}
