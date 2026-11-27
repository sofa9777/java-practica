public interface Renewable {
    void renew();

    default void autoRenewInfo() {
        System.out.println("[Автопродление]: По умолчанию автопродление подписки включено.");
    }
}
