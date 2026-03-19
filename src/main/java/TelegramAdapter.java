public class TelegramAdapter implements ServicioMensajeria{
    private TelegramAPI telegram;

    public TelegramAdapter(TelegramAPI telegram) {
    }


    public void TelegramAdapter(TelegramAPI telegram) {
        this.telegram = telegram;
    }

    @Override
    public void enviarMensaje(String destinatario, String texto) {
        //Traducción String a long
        Long chatId = Long.parseLong(destinatario);
        telegram.sendTelegramMessage( chatId,"texto", true);
    }
}
