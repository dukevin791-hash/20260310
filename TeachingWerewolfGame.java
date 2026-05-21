import java.util.Random;
import java.util.Scanner;

class Player {

    String name;
    String role;
    boolean alive;

    public Player(String name) {
        this.name = name;
        this.alive = true;
    }
}

public class TeachingWerewolfGame {

    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    static Player[] players;
    static int playerCount;

    public static void main(String[] args) {

        System.out.println("=== Werewolf Game ===");

        setupPlayers();
        assignRoles();
        gameLoop();
    }

    // 建立玩家
    public static void setupPlayers() {

        System.out.print("請輸入玩家數量：");
        playerCount = scanner.nextInt();
        scanner.nextLine();

        players = new Player[playerCount];

        for (int i = 0; i < playerCount; i++) {

            System.out.print("輸入玩家名字：");
            String name = scanner.nextLine();

            players[i] = new Player(name);
        }
    }

    // 分配角色
    public static void assignRoles() {

        int werewolfIndex = random.nextInt(playerCount);

        for (int i = 0; i < playerCount; i++) {

            if (i == werewolfIndex) {
                players[i].role = "Werewolf";
            } else {
                players[i].role = "Villager";
            }
        }

        System.out.println("\n角色分配完成");

        for (int i = 0; i < playerCount; i++) {

            System.out.println(
                    players[i].name + " 的角色是 " + players[i].role);
        }
    }

    // 遊戲主迴圈
    public static void gameLoop() {

        boolean gameOver = false;

        while (!gameOver) {

            nightPhase();

            gameOver = checkWinCondition();

            if (gameOver) {
                break;
            }

            dayPhase();

            gameOver = checkWinCondition();
        }
    }

    // 夜晚
    public static void nightPhase() {

        System.out.println("\n=== 夜晚 ===");

        int werewolf = findWerewolf();

        if (!players[werewolf].alive) {
            return;
        }

        showAlivePlayers();

        System.out.print("狼人請選擇要殺的人：");
        int target = scanner.nextInt() - 1;

        while (target == werewolf || !players[target].alive) {

            System.out.println("不能選這個玩家！");
            target = scanner.nextInt() - 1;
        }

        players[target].alive = false;

        System.out.println(players[target].name + " 被狼人殺死了！");
    }

    // 白天投票
    public static void dayPhase() {

        System.out.println("\n=== 白天投票 ===");

        showAlivePlayers();

        System.out.print("請輸入要投票出局的人：");
        int target = scanner.nextInt() - 1;

        while (!players[target].alive) {

            System.out.println("此玩家已死亡！");
            target = scanner.nextInt() - 1;
        }

        players[target].alive = false;

        System.out.println(players[target].name + " 被投票出局！");
    }

    // 顯示存活玩家
    public static void showAlivePlayers() {

        System.out.println("\n存活玩家：");

        for (int i = 0; i < playerCount; i++) {

            if (players[i].alive) {

                System.out.println(
                        (i + 1) + ". " + players[i].name);
            }
        }
    }

    // 找狼人
    public static int findWerewolf() {

        for (int i = 0; i < playerCount; i++) {

            if (players[i].role.equals("Werewolf")) {
                return i;
            }
        }

        return -1;
    }

    // 勝利條件
    public static boolean checkWinCondition() {

        int werewolfAlive = 0;
        int villagerAlive = 0;

        for (int i = 0; i < playerCount; i++) {

            if (players[i].alive) {

                if (players[i].role.equals("Werewolf")) {
                    werewolfAlive++;
                } else {
                    villagerAlive++;
                }
            }
        }

        if (werewolfAlive == 0) {

            System.out.println("\n平民獲勝！");
            return true;
        }

        if (werewolfAlive >= villagerAlive) {

            System.out.println("\n狼人獲勝！");
            return true;
        }

        return false;
    }
}