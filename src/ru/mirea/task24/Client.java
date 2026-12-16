package ru.mirea.task24;

public final class Client {
    private Chair chair;

    public void setChair(Chair chair) {
        this.chair = chair;
    }

    public void sit() {
        if (chair == null) {
            System.out.println("Сначала выберите стул");
            return;
        }
        chair.sit();
    }

    public void sit(Chair chair) {
        setChair(chair);
        sit();
    }
}
