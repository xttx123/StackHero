package chinen.young.rect;

import java.util.Random;

public final class CreateRectTest {
    private static final class Draws extends Random {
        private static final long serialVersionUID = 1L;
        private final int[] values;
        private int index;

        Draws(int first, int second) {
            values = new int[] {first, second};
        }

        @Override
        public int nextInt(int bound) {
            int value = values[index++];
            assert value >= 0 && value < bound : "draw outside requested range";
            return value;
        }
    }

    private static void check(int[] edges) {
        assert edges.length == 2;
        assert 100 <= edges[0] && edges[0] < edges[1] && edges[1] < 300
            : "invalid platform: " + edges[0] + ", " + edges[1];
    }

    public static void main(String[] args) {
        if (!CreateRectTest.class.desiredAssertionStatus()) {
            throw new IllegalStateException("Run this test with java -ea");
        }
        int[][] counts = new int[200][200];
        for (int first = 0; first < 200; first++) {
            for (int second = 0; second < 199; second++) {
                int[] edges = CreateRect.createRect(new Draws(first, second));
                check(edges);
                counts[edges[0] - 100][edges[1] - 100]++;
            }
        }
        for (int left = 0; left < 200; left++) {
            for (int right = left + 1; right < 200; right++) {
                assert counts[left][right] == 2 : "unequal coverage: " + left + ", " + right;
            }
        }
        check(CreateRect.createRect());
        System.out.println("CreateRect passed: 39800 draws, 19900 distinct positive-width platforms.");
    }
}
