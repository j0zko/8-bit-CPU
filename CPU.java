import java.io.PrintStream;

public class CPU {
  public static final int A = 0;
  public static final int B = 1;
  private int a = 0;
  private int b = 0;
  private int ip = 0;
  private int sp = 0;
  private boolean flag = false;
  private boolean running = true;

  public void incSp() {
    sp++;
    if (sp == 64) {
      sp = 0;
    }
  }

  public void decSp() {
    if (sp == 0) {
      sp = 64;
    }
    sp--;
  }

  public void incIp() {
    ip++;
    if (ip == 64) {
      ip = 0;
    }
  }

  public void decIp() {
    if (ip == 0) {
      ip = 64;
    }
    ip++;
  }

  public int getA() {
    return a;
  }

  public void setA(int a) {
    this.a = a;
  }

  public int getB() {
    return b;
  }

  public void setB(int b) {
    this.b = b;
  }

  public int getIp() {
    return ip;
  }

  public void setIp(int ip) {
    this.ip = ip;
  }

  public int getSp() {
    return sp;
  }

  public void setSp(int sp) {
    this.sp = sp;
  }

  public boolean isFlag() {
    return flag;
  }

  public void setFlag(boolean flag) {
    this.flag = flag;
  }

  public boolean isRunning() {
    return running;
  }

  public void setRunning(boolean running) {
    this.running = running;
  }

  public void print(PrintStream out) {
    out.println("A: " + a);
    out.println("B: " + b);
    out.println("IP: " + ip);
    out.println("SP: " + sp);
    out.println("Flag: " + flag);
    out.println("Running: " + running);
  }

}
