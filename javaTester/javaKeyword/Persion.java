package javaKeyword;

public interface Persion {
    public void showName();
    public abstract void showCity();
    public default void showAddress(){};
}
