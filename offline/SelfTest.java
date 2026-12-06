package com.rondachealert;
import java.awt.*;
import java.awt.image.BufferedImage;
public class SelfTest {
    static int assertions = 0;
    static void check(boolean b) { assertions++; if(!b) throw new AssertionError("Assertion " + assertions + " failed"); }
    public static void main(String[] args) {
        check(BashState.from(false,true)==BashState.HIDDEN);
        check(BashState.from(false,null)==BashState.HIDDEN);
        check(BashState.from(true,null)==BashState.UNKNOWN);
        check(BashState.from(true,false)==BashState.CHARGING);
        check(BashState.from(true,true)==BashState.READY);
        BufferedImage a = image(BashState.READY,0,true), b = image(BashState.READY,600,true);
        check(a.getRGB(23,5)!=b.getRGB(23,5));
        check(image(BashState.READY,0,false).getRGB(23,5)==image(BashState.READY,600,false).getRGB(23,5));
        check(image(BashState.HIDDEN,0,true).getRGB(23,5)==0);
        check(image(BashState.UNKNOWN,0,true).getRGB(23,5)==image(BashState.UNKNOWN,600,true).getRGB(23,5));
        check(image(BashState.CHARGING,0,true).getRGB(23,5)==image(BashState.CHARGING,600,true).getRGB(23,5));
        check(BashState.fromCharges(false,20)==BashState.HIDDEN);
        check(BashState.fromCharges(true,null)==BashState.UNKNOWN);
        check(BashState.fromCharges(true,-1)==BashState.UNKNOWN);
        check(BashState.fromCharges(true,21)==BashState.UNKNOWN);
        check(BashState.fromCharges(true,0)==BashState.CHARGING);
        check(BashState.fromCharges(true,9)==BashState.CHARGING);
        check(BashState.fromCharges(true,10)==BashState.READY);
        check(BashState.fromCharges(true,19)==BashState.READY);
        check(BashState.fromCharges(true,20)==BashState.FULL);
        check(BashState.fromCharges(true,0)==BashState.CHARGING);
        check(BashState.READY.isReady());
        check(BashState.FULL.isReady());
        check(!BashState.CHARGING.isReady());
        check(!BashState.UNKNOWN.isReady());
        check(!BashState.HIDDEN.isReady());
        BufferedImage fullBright = image(BashState.FULL,0,true);
        BufferedImage fullDim = image(BashState.FULL,600,true);
        check(fullBright.getRGB(23,5)!=fullDim.getRGB(23,5));
        check(image(BashState.FULL,0,false).getRGB(23,5)==image(BashState.FULL,600,false).getRGB(23,5));
        check(isRed(fullBright.getRGB(23,5)));
        check(!isRed(a.getRGB(23,5)));
        check(redPixels(fullBright, 48, 10, 210, 35)>0);
        check(redPixels(a, 48, 10, 210, 35)==0);
        check(textDifference(fullBright,fullDim)>0);
        check(textDifference(image(BashState.FULL,0,false),image(BashState.FULL,600,false))==0);
        check(BashState.fromCharges(true,19)==BashState.READY);
        check(BashState.fromCharges(true,10)==BashState.READY);
        check(BashState.fromCharges(true,9)==BashState.CHARGING);
        System.out.println("PASS: " + assertions + " state, charge and rendering assertions.");
    }
    static boolean isRed(int rgb) {
        Color c = new Color(rgb,true);
        return c.getRed() > 120 && c.getRed() > 2*c.getGreen() && c.getRed() > 2*c.getBlue();
    }
    static int redPixels(BufferedImage i,int x1,int y1,int x2,int y2) {
        int count = 0;
        for(int y=y1;y<y2;y++) for(int x=x1;x<x2;x++) if(isRed(i.getRGB(x,y))) count++;
        return count;
    }
    static int textDifference(BufferedImage a, BufferedImage b) {
        int count=0;
        for(int y=10;y<35;y++) for(int x=48;x<210;x++) if(a.getRGB(x,y)!=b.getRGB(x,y)) count++;
        return count;
    }
    static BufferedImage image(BashState s,long time,boolean pulse) {
        BufferedImage i = new BufferedImage(BashRenderer.WIDTH,BashRenderer.HEIGHT,BufferedImage.TYPE_INT_ARGB);
        Graphics2D g=i.createGraphics(); BashRenderer.draw(g,s,time,pulse); g.dispose(); return i;
    }
}
