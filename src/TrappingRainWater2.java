import java.util.*;
class TrappingRainWater2{
    private static class Cell {
        int row;
        int col;
        int height;
        Cell(int row, int col, int height) {
            this.row = row;
            this.col = col;
            this.height = height;
        }
    }
    public int trapRainWater(int[][] heightMap) {
        if (heightMap == null || heightMap.length < 3 || heightMap[0].length < 3) {
            return 0;
        }
        int m = heightMap.length;
        int n = heightMap[0].length;
        boolean[][] visited = new boolean[m][n];
        PriorityQueue<Cell> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a.height, b.height));
        for (int r = 0; r < m; r++) {
            offerCell(heightMap, visited, minHeap, r, 0);
            offerCell(heightMap, visited, minHeap, r, n - 1);
        }
        for (int c = 1; c < n - 1; c++) {
            offerCell(heightMap, visited, minHeap, 0, c);
            offerCell(heightMap, visited, minHeap, m - 1, c);
        }
        int totalWater = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!minHeap.isEmpty()) {
            Cell curr = minHeap.poll();
            for (int[] dir : dirs) {
                int nr = curr.row + dir[0];
                int nc = curr.col + dir[1];
                if (nr < 0 || nr >= m || nc < 0 || nc >= n || visited[nr][nc]) {
                    continue;
                }
                visited[nr][nc] = true;
                int neighborHeight = heightMap[nr][nc];
                if (neighborHeight < curr.height) {
                    totalWater += curr.height - neighborHeight;
                }
                minHeap.offer(new Cell(nr, nc, Math.max(neighborHeight, curr.height)));
            }
        }
        return totalWater;
    }
    private void offerCell(int[][] heightMap, boolean[][] visited, PriorityQueue<Cell> minHeap, int r, int c) {
        if (!visited[r][c]) {
            visited[r][c] = true;
            minHeap.offer(new Cell(r, c, heightMap[r][c]));
        }
    }
}