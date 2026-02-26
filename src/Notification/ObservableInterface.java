package Notification;

public interface ObservableInterface {
    void add(observerInterface obj);

    void remove(observerInterface obj);

    void change(int val);

    void update();
}
