package com.shop.servlet;

public class Product {
    private int pid;
    private String pname;
    private String ptype;
    private String pinfo;
    private double pprice;
    private String pquantity;
    private byte[] image; // for image blob

    public Product() {}

    public Product(int pid, String pname, String ptype, String pinfo, double pprice, String pquantity, byte[] image) {
        this.pid = pid;
        this.pname = pname;
        this.ptype = ptype;
        this.pinfo = pinfo;
        this.pprice = pprice;
        this.pquantity = pquantity;
        this.image = image;
    }

    public int getPid() { return pid; }
    public void setPid(int pid) { this.pid = pid; }

    public String getPname() { return pname; }
    public void setPname(String pname) { this.pname = pname; }

    public String getPtype() { return ptype; }
    public void setPtype(String ptype) { this.ptype = ptype; }

    public String getPinfo() { return pinfo; }
    public void setPinfo(String pinfo) { this.pinfo = pinfo; }

    public double getPprice() { return pprice; }
    public void setPprice(double pprice) { this.pprice = pprice; }

    public String getPquantity() { return pquantity; }
    public void setPquantity(String pquantity) { this.pquantity = pquantity; }

    public byte[] getImage() { return image; }
    public void setImage(byte[] image) { this.image = image; }
}
