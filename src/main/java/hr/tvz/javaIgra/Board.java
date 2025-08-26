package hr.tvz.javaIgra;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Board {
    private static final Map<Integer, double[]> player1Positions = new HashMap<>();
    private static final Map<Integer, double[]> player2Positions = new HashMap<>();
    private static final Set<Integer> diamondFields = new HashSet<>();
    private static final Map<Integer, Integer> setbackFields = new HashMap<>();

    static {
        int[] diamonds = {5, 9, 13, 16, 20, 24, 28, 30, 34, 36, 40, 42, 46, 50, 52};
        for (int pos : diamonds) {
            diamondFields.add(pos);
        }
    }

    static {
        int[] setbackPositions = {5, 9, 13, 16, 20, 24, 28, 30, 34, 36, 40, 42, 46, 50, 52};
        for (int i = 0; i < setbackPositions.length; i++) {
            setbackFields.put(setbackPositions[i], i);
        }
    }

    static {
        player1Positions.put(0, new double[]{661, 338});
        player1Positions.put(1, new double[]{714, 341});
        player1Positions.put(2, new double[]{763, 309});
        player1Positions.put(3, new double[]{731, 273});
        player1Positions.put(4, new double[]{670, 263});
        player1Positions.put(5, new double[]{597, 273});
        player1Positions.put(6, new double[]{560, 299});
        player1Positions.put(7, new double[]{574, 358});
        player1Positions.put(8, new double[]{628, 399});
        player1Positions.put(9, new double[]{696, 402});
        player1Positions.put(10, new double[]{761, 387});
        player1Positions.put(11, new double[]{819, 352});
        player1Positions.put(12, new double[]{840, 297});
        player1Positions.put(13, new double[]{826, 239});
        player1Positions.put(14, new double[]{781, 196});
        player1Positions.put(15, new double[]{719, 179});
        player1Positions.put(16, new double[]{653, 178});
        player1Positions.put(17, new double[]{588, 191});
        player1Positions.put(18, new double[]{531, 221});
        player1Positions.put(19, new double[]{494, 266});
        player1Positions.put(20, new double[]{478, 321});
        player1Positions.put(21, new double[]{492, 381});
        player1Positions.put(22, new double[]{536, 428});
        player1Positions.put(23, new double[]{595, 463});
        player1Positions.put(24, new double[]{669, 474});
        player1Positions.put(25, new double[]{744, 473});
        player1Positions.put(26, new double[]{811, 446});
        player1Positions.put(27, new double[]{868, 411});
        player1Positions.put(28, new double[]{901, 356});
        player1Positions.put(29, new double[]{918, 293});
        player1Positions.put(30, new double[]{902, 235});
        player1Positions.put(31, new double[]{873, 185});
        player1Positions.put(32, new double[]{819, 148});
        player1Positions.put(33, new double[]{760, 125});
        player1Positions.put(34, new double[]{691, 119});
        player1Positions.put(35, new double[]{626, 125});
        player1Positions.put(36, new double[]{562, 138});
        player1Positions.put(37, new double[]{506, 166});
        player1Positions.put(38, new double[]{454, 200});
        player1Positions.put(39, new double[]{421, 249});
        player1Positions.put(40, new double[]{400, 303});
        player1Positions.put(41, new double[]{401, 365});
        player1Positions.put(42, new double[]{421, 424});
        player1Positions.put(43, new double[]{465, 476});
        player1Positions.put(44, new double[]{520, 514});
        player1Positions.put(45, new double[]{588, 541});
        player1Positions.put(46, new double[]{663, 553});
        player1Positions.put(47, new double[]{741, 551});
        player1Positions.put(48, new double[]{815, 532});
        player1Positions.put(49, new double[]{881, 494});
        player1Positions.put(50, new double[]{929, 446});
        player1Positions.put(51, new double[]{964, 388});
        player1Positions.put(52, new double[]{977, 323});
        player1Positions.put(53, new double[]{980, 124});

        player2Positions.put(0, new double[]{696, 338});
        player2Positions.put(1, new double[]{755, 363});
        player2Positions.put(2, new double[]{802, 317});
        player2Positions.put(3, new double[]{766, 270});
        player2Positions.put(4, new double[]{704, 264});
        player2Positions.put(5, new double[]{633, 286});
        player2Positions.put(6, new double[]{599, 328});
        player2Positions.put(7, new double[]{611, 385});
        player2Positions.put(8, new double[]{665, 422});
        player2Positions.put(9, new double[]{733, 437});
        player2Positions.put(10, new double[]{805, 417});
        player2Positions.put(11, new double[]{861, 381});
        player2Positions.put(12, new double[]{883, 321});
        player2Positions.put(13, new double[]{864, 268});
        player2Positions.put(14, new double[]{814, 224});
        player2Positions.put(15, new double[]{755, 203});
        player2Positions.put(16, new double[]{687, 206});
        player2Positions.put(17, new double[]{626, 215});
        player2Positions.put(18, new double[]{570, 244});
        player2Positions.put(19, new double[]{529, 291});
        player2Positions.put(20, new double[]{514, 350});
        player2Positions.put(21, new double[]{530, 404});
        player2Positions.put(22, new double[]{569, 465});
        player2Positions.put(23, new double[]{630, 495});
        player2Positions.put(24, new double[]{704, 503});
        player2Positions.put(25, new double[]{783, 499});
        player2Positions.put(26, new double[]{852, 475});
        player2Positions.put(27, new double[]{905, 434});
        player2Positions.put(28, new double[]{940, 380});
        player2Positions.put(29, new double[]{953, 316});
        player2Positions.put(30, new double[]{938, 258});
        player2Positions.put(31, new double[]{913, 210});
        player2Positions.put(32, new double[]{860, 172});
        player2Positions.put(33, new double[]{795, 150});
        player2Positions.put(34, new double[]{732, 147});
        player2Positions.put(35, new double[]{662, 147});
        player2Positions.put(36, new double[]{600, 164});
        player2Positions.put(37, new double[]{543, 189});
        player2Positions.put(38, new double[]{492, 226});
        player2Positions.put(39, new double[]{461, 276});
        player2Positions.put(40, new double[]{439, 332});
        player2Positions.put(41, new double[]{440, 394});
        player2Positions.put(42, new double[]{458, 452});
        player2Positions.put(43, new double[]{500, 503});
        player2Positions.put(44, new double[]{558, 544});
        player2Positions.put(45, new double[]{626, 566});
        player2Positions.put(46, new double[]{704, 583});
        player2Positions.put(47, new double[]{781, 574});
        player2Positions.put(48, new double[]{858, 553});
        player2Positions.put(49, new double[]{922, 514});
        player2Positions.put(50, new double[]{970, 471});
        player2Positions.put(51, new double[]{1007, 410});
        player2Positions.put(52, new double[]{1013, 349});
        player2Positions.put(53, new double[]{1020, 124});
    }

    public static boolean isDiamondField(int position) {
        return diamondFields.contains(position);
    }

    public static boolean isSetbackField(int position) {
        return setbackFields.containsKey(position);
    }

    public static int getSetbackValue(int position) {
        return setbackFields.getOrDefault(position, 0);
    }

    public static double[] getPosition(int position, boolean isPlayerOne) {
        return isPlayerOne ? player1Positions.getOrDefault(position, new double[]{50, 500}) :
                player2Positions.getOrDefault(position, new double[]{70, 520});
    }
}
