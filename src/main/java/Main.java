public class Main {
    static void main() {
        TelegramAPI telegram = new TelegramAPI();

        ServicioMensajeria mensaje = new TelegramAdapter(telegram);

        mensaje.enviarMensaje("Elizabeth Roberta", "Muchas gracias," +
                "no llame nosotros la llamamos");
    }
}
