public class Environment {
	public int width, height;
	boolean walls;
	public float foodC;
	public Tile[][] grid;
	public Environment(int width, int height, boolean walls, float foodC) {
		grid = new Tile[width][height]; // entire environment is stored sideways for easy indexing, but will be displayed vertically
		this.width = width;
		this.height = height;
		this.walls = walls;
		this.foodC = foodC % 1;

		for (int i = 0; i < width; i++) {
			for (int j = 0; j < height; j++) {
				if (Math.random() < foodC) {
					grid[i][j] = new Tile(i, j, 0, 0);
					grid[i][j].producer = true;
				} else {
					grid[i][j] = new Tile(i, j, 0, 0);
				}
			}
		}
	}
}
