import view.GamePanel;

public class GameLoop implements Runnable{

    private static final int UPS = 60;
    private static final long NS_PER_TICK = 1000_000_000L / UPS;
    private static final int MAX_CATCHUP = 5;

    private final GamePanel gamePanel;
    private Thread thread;
    private volatile boolean running = false;

    public GameLoop(GamePanel gamePanel) {
        this.gamePanel = gamePanel;
    }

    public void start() {
        if (running) return;
        running = true;
        thread = new Thread(this);
        thread.start();
    }

    public void stop() {
        running = false;
    }

    @Override
    public void run() {
        long previousTime = System.nanoTime();
        long lag = 0;

        while (running) {
            long now = System.nanoTime();
            previousTime = now;

            int updates = 0;
            while (lag >= NS_PER_TICK && updates < MAX_CATCHUP) {
                gamePanel.update();
                lag -= NS_PER_TICK;
                updates++;
            }

            if (updates == MAX_CATCHUP) {
                lag = 0;
            }

            gamePanel.repaint();
            long sleepMs = (NS_PER_TICK - lag) / 1_000_000;
            try {
                Thread.sleep(Math.max(sleepMs, 1));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
