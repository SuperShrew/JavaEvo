import processing.core.PApplet;
import java.util.ArrayList;

public class Main extends PApplet{
	
	ArrayList<Microbe> microbes = new ArrayList<Microbe>();
	Environment env = new Environment(25, 25, false, 0.1f);
	float[][] chromosomeIH = new float[15][8];
	float[][] chromosomeHO = new float[8][2];
	float zoom = 1;

	public void settings() {
		size(700,700);
	}
	
	public void setup() {
		ellipseMode(CORNER);
		for (int i = 0; i < 15; i++) {
			for (int j = 0; j < 8; j++) {
				chromosomeIH[i][j] = (float)Math.random()*2.0f - 1.0f;
				System.out.println(chromosomeIH[i][j]);
				try {
					Thread.sleep(5); // Pause for 100 milliseconds
				} catch (InterruptedException e) {
    					Thread.currentThread().interrupt();
				}
			}
		}
		for (int i = 0; i < 8; i++) {
			for (int j = 0; j < 2; j++) {
				chromosomeHO[i][j] = (float)Math.random()*2.0f - 1.0f;
				System.out.println(chromosomeHO[i][j]);
				try {
					Thread.sleep(100); // Pause for 100 milliseconds
				} catch (InterruptedException e) {
    					Thread.currentThread().interrupt();
				}
			}
		}

		DNA firstDna = new DNA(chromosomeIH, chromosomeHO, 2, 7.3f, 6.1f, 8.9f, 12.4f, 9.1f);
		
		microbes.add(new Microbe(env, firstDna, 4, 5));
		env.grid[4][5].containsMicrobe = true;
		env.grid[4][5].containedMicrobe = microbes.get(0);
	}

	public void update() {
		//for (int i = 0; i < microbes.size(); i++) {
			//microbes.get(i).tick();
		//}
	}

	public void draw() {
		update();
		background(0);
		float tileSize = (float)(700/env.width)*zoom;
		for (int i = 0; i < env.width; i++) {
			for (int j = 0; j < env.height; j++) {
				if (env.grid[i][j].isWall) {
					fill(50);
				} else if (env.grid[i][j].producer) {
					fill(30, 64+env.grid[i][j].foodAmount*2, 30);
				} else {
					fill(150);
				}
				stroke(200);
				rect(i*tileSize, j*tileSize, tileSize, tileSize);
				if (env.grid[i][j].containsMicrobe) {
					env.grid[i][j].containedMicrobe.drawSelf(this, (i*tileSize), (j*tileSize), (tileSize));
					//System.out.println("rendering microbe");
				}
			}
		}
	}
	
	public static void main(String[] args) {
		PApplet.main("Main");
	}
}
