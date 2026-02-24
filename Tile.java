
public class Tile {

	protected int[] coords = new int[2];
	public boolean isFood, isWall;
	public int foodAmount;
	public boolean containsMicrobe;
	public Microbe containedMicrobe;
	public boolean producer = false;
	
	public Tile(int x, int y, int state, int foodAmount) {
		coords = new int[]{x, y};
		switch (state) {
			case 0:
				isFood = false;
				isWall = false;
				break;
			case 1:
				isFood = false;
				isWall = true;
				break;
			case 2:
				isFood = true;
				isWall = false;
				break;
		}
		this.foodAmount = foodAmount;
	}

	public int[] getCoords() {
		return coords;
	}
}
