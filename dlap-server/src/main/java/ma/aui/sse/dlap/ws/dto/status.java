package ma.aui.sse.dlap.ws.dto;

public class status {
    private int c200;
    private int c400;
    private int c500;

    public status() {}
    public status(int c200, int c400, int c500) {
        this.c200 = c200;
        this.c400 = c400;
        this.c500 = c500;
    }

    public int getC200() { return c200; }
    public void setC200(int c200) { this.c200 = c200; }

    public int getC400() { return c400; }
    public void setC400(int c400) { this.c400 = c400; }

    public int getC500() { return c500; }
    public void setC500(int c500) { this.c500 = c500; }
}