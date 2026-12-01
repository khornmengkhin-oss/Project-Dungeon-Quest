/*
 * Dungeon Quest - The Floodgate Key
 * Assigned team member: San Seavy
 * Responsibility: Dungeon map, player movement, tile interactions
 */

public class DungeonMap {

    static int row = 1;
    static int column = 1;
    static int keys = 0;
    static int steps = 0;
    static boolean escaped = false;

    // The dungeon map. Each string represents one row.
    static char[][] map = {
        "##########".toCharArray(),
        "#..E.....#".toCharArray(),
        "#.######.#".toCharArray(),
        "#P.M.....#".toCharArray(),
        "#.###.##.#".toCharArray(),
        "#...#....#".toCharArray(),
        "#####.##.#".toCharArray(),
        "#P..M..###".toCharArray(),
        "#......BK#".toCharArray(),
        "##########".toCharArray()
    };

    // Display the map and player.
    static void showMap() {
        System.out.println();

        for (int r = 0; r < map.length; r++) {
            for (int c = 0; c < map[r].length; c++) {
                if (r == row && c == column) {
                    System.out.print('@');
                } else {
                    System.out.print(map[r][c]);
                }
            }
            System.out.println();
        }

        DungeonQuest.showStatus();
    }

   