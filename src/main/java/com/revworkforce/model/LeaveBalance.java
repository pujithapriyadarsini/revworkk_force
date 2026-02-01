package com.revworkforce.model;

public class LeaveBalance {

    private int cl;
    private int sl;
    private int pl;

    public LeaveBalance(int cl, int sl, int pl) {
        this.cl = cl;
        this.sl = sl;
        this.pl = pl;
    }

    public int getCl() { return cl; }
    public int getSl() { return sl; }
    public int getPl() { return pl; }
}

