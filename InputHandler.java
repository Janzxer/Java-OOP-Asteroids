
import javax.swing.*;
import java.awt.event.*;
import java.util.List;

public class InputHandler {

    private GameState gameState;
    private Ship ship;
    private List<Projectile> projectiles;
    private Timer fireTimer;
    private long lastFireTime;
    private boolean mouseHeld = false;
    private final int FIRE_COOLDOWN_MS = 333;
    private GamePanel panel;

    public InputHandler(GamePanel panel, GameState gameState) {
        this.panel = panel;
        this.gameState = gameState;

        this.ship = gameState.getShip();
        this.projectiles = gameState.getProjectiles();

        setupKeyBindings();
        setupMouseControls();
        setupFireTimer();
    }

    private boolean canFire() {
        return System.currentTimeMillis() - lastFireTime >= FIRE_COOLDOWN_MS;
    }

    public void setupKeyBindings() {
        InputMap inputMap = panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = panel.getActionMap();

        inputMap.put(KeyStroke.getKeyStroke("LEFT"), "rotateLeft");

        actionMap.put("rotateLeft", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ship.rotateLeft(0.1);
                panel.repaint();
            }
        }
        );

        inputMap.put(KeyStroke.getKeyStroke("RIGHT"), "rotateRight");
        actionMap.put("rotateRight", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ship.rotateRight(0.1);
                panel.repaint();
            }
        }
        );

        inputMap.put(KeyStroke.getKeyStroke("SPACE"), "fire");

        actionMap.put("fire", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (canFire()) {
                    lastFireTime = System.currentTimeMillis();
                    projectiles.add(ship.fire());
                    panel.repaint();
                }
            }
        }
        );

        inputMap.put(KeyStroke.getKeyStroke("ENTER"), "restart");

        actionMap.put("restart", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (gameState.isGameOver()) {
                    gameState.resetGame();
                }
            }
        }
        );
    }

    private void setupMouseControls() {
        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (e.getButton() == MouseEvent.BUTTON1) {
                    mouseHeld = true;

                    if (canFire()) {
                        lastFireTime = System.currentTimeMillis();
                        projectiles.add(ship.fire());
                        panel.repaint();
                    }
                    fireTimer.start();
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (e.getButton() == MouseEvent.BUTTON1) {
                    mouseHeld = false;
                    fireTimer.stop();
                }
            }
        }
        );

        panel.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                rotateShipToMouse(e.getX(), e.getY());
                panel.repaint();
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                rotateShipToMouse(e.getX(), e.getY());
                panel.repaint();
            }
        }
        );
    }

    private void rotateShipToMouse(int mouseX, int mouseY) {
        double dx = mouseX - ship.getPositionX();
        double dy = mouseY - ship.getPositionY();
        double angle = Math.atan2(dy, dx);
        ship.setAngle(angle);
    }

    private void setupFireTimer() {
        fireTimer = new Timer(FIRE_COOLDOWN_MS, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (mouseHeld) {
                    lastFireTime = System.currentTimeMillis();
                    projectiles.add(ship.fire());
                    panel.repaint();
                }
            }
        }
        );
        fireTimer.setRepeats(true);
    }
}
