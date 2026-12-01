import org.apache.activemq.broker.BrokerService;

public class BrokerStarter {
    public static void main(String[] args) {
        try {
            BrokerService broker = new BrokerService();

            broker.addConnector("tcp://0.0.0.0:61616");

            broker.start();

            System.out.println(" Broker ActiveMQ démarré avec succès sur le port 61616...");
            System.out.println("Appuyez sur Entrée pour arrêter le broker.");

            System.in.read();

            broker.stop();

        } catch (Exception e) {
            System.err.println("Erreur lors du démarrage du broker : " + e.getMessage());
            e.printStackTrace();
        }
    }
}