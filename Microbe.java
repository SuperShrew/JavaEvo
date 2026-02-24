public class Microbe {

	private DNA dna; 
	private Brain brain;
	private Environment world;
	public int x, y;
	public float health;
	
	public Microbe(Environment env, DNA geneticCode, int x, int y) {
		this.world = env;
		this.x = x;
		this.y = y;
		this.dna = geneticCode;
		this.health = this.dna.maxHealth;
	}
	
	public void tick() {
		int radius = 2; // radius of tiles to view
		float fN = 0, fS = 0, fE = 0, fW = 0, wN = 0, wS = 0, wE = 0, wW = 0, mN = 0, mS = 0, mE = 0, mW = 0; // f = foodscent, w = wallscent, m = microbescent. NESW are directions
		float[] inputs = new float[15]; // inputs for the neural network
		for (int i = -radius; i <= radius; i++) { // x coord (relative to microbe)
			for (int j = -radius; j <= radius; j++) { // y coord (relative to microbe)
				if (i == 0 && j == 0) continue; // dont check microbe's tile
				int envX = (this.x + i + world.width) % world.width; // calculate real coordinates, with accounting for taurus world (wrapping around the edges)
				int envY = (this.y + j + world.height) % world.height;
				if (this.world.grid[envX][envY].isFood) { // if selected tile is food
					float dist = abs(i) + abs(j); // manhattan distance
					float strength = 1.0f/dist; // scent strength

					if (j<0) fN += strength*abs(j)/dist; // dividing by distance again makes it the inverse square rule
					if (j>0) fS += strength*abs(j)/dist; // both of these are checking if y of food is bigger than or less than the microbe y, and selecting north/south depending

					if (i<0) fW += strength*abs(i)/dist; // same as above but for x coord
					if (i>0) fE += strength*abs(i)/dist;

				} else if (this.world.grid[envX][envY].isWall) { // same as previous but for walls
					float dist = abs(i) + abs(j);
					float strength = 1.0f/dist;

					if (j<0) wN += strength*abs(j)/dist;
					if (j>0) wS += strength*abs(j)/dist;

					if (i<0) wW += strength*abs(i)/dist;
					if (i>0) wE += strength*abs(i)/dist;

				}
				if (this.world.grid[envX][envY].containsMicrobe) { // same as previous but for microbes
					float dist = abs(i) + abs(j);
					float strength = 1.0f/dist;

					if (j<0) mN += strength*abs(j)/dist;
					if (j>0) mS += strength*abs(j)/dist;

					if (i<0) mW += strength*abs(i)/dist;
					if (i>0) mE += strength*abs(i)/dist;
					
				}
				
			}
		}
		inputs[0] = (float)Math.tanh(fN); // adding the values to the input array for the neural network (tanh normalises the value to be between -1.0 and 1.0)
		inputs[1] = (float)Math.tanh(fE);
		inputs[2] = (float)Math.tanh(fS);
		inputs[3] = (float)Math.tanh(fW);
		inputs[4] = (float)Math.tanh(wN);
		inputs[5] = (float)Math.tanh(wE);
		inputs[6] = (float)Math.tanh(wS);
		inputs[7] = (float)Math.tanh(wW);
		inputs[8] = (float)Math.tanh(mN);
		inputs[9] = (float)Math.tanh(mE);
		inputs[10] = (float)Math.tanh(mS);
		inputs[11] = (float)Math.tanh(mW);
		inputs[12] = (float)(this.health/dna.maxHealth);
		inputs[13] = (float)Math.tanh(dna.energy/dna.maxEnergy);
		inputs[14] = (float)1; // bias
		
		int[] vector = this.brain.tick(inputs); // feed into neural network to calculate movement vector

		this.move(vector[0], vector[1]);

		
	}

	void move(int nX, int nY) {
		if (!this.world.grid[nX][nY].containsMicrobe && !this.world.grid[nX][nY].isWall) { // make sure new coordinates are not already occupied
			world.grid[this.x][this.y].containsMicrobe = false;
			world.grid[this.x][this.y].containedMicrobe = null;
			world.grid[nX][nY].containsMicrobe = true;
			world.grid[nX][nY].containedMicrobe = this;
			this.x = nX;
			this.y = nY;
		} else if (!this.world.grid[this.x][nY].containsMicrobe && !this.world.grid[this.x][nY].isWall) { // allow sliding if change in just x or just y results in a valid move
			world.grid[this.x][this.y].containsMicrobe = false;
			world.grid[this.x][this.y].containedMicrobe = null;
			world.grid[this.x][nY].containsMicrobe = true;
			world.grid[this.x][nY].containedMicrobe = this;
			this.y = nY;
		} else if (!this.world.grid[nX][this.y].containsMicrobe && !this.world.grid[nX][this.y].isWall) {
			world.grid[this.x][this.y].containsMicrobe = false;
			world.grid[this.x][this.y].containedMicrobe = null;
			world.grid[nX][this.y].containsMicrobe = true;
			world.grid[nX][this.y].containedMicrobe = this;
			this.x = nX;
		}
	}

	void drawSelf(processing.core.PApplet p, float x, float y, float size) {
		float bodySize = size*0.6f;
		int[] bodyColour = new int[]{this.dna.mRate*10, (int)this.dna.maxHealth*10, (int)this.dna.defence*10};
		boolean spikes = false;
		boolean armour = false;
		if (dna.damage > 3.0f) { spikes = true; }
		if (dna.defence > 3.0f) { armour = true; }
		
		p.fill(200, 20, 20);;
		p.ellipse(x+size*0.05f, y+size*0.05f, size*0.9f, size*0.9f);
		p.fill(bodyColour[0], bodyColour[1], bodyColour[2]);
		p.ellipse(x+size*0.2f, y+size*0.2f, bodySize, bodySize);
	}

	float abs(float n) { // helper function
		return Math.abs(n);
	}
	
}
