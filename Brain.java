public class Brain {

	private DNA dna;
	public Brain(DNA dna) {
		this.dna = dna;
	}

	public int[] tick(float[] inputs) { // deciding function
		float[] hiddenNodes = new float[8]; // to store values for hidden node layer
		float[] outputs = new float[2]; // to store output values
		for (int i = 0; i < dna.inputHidden.length; i++) { // iterates through all inputs
			for (int x = 0; x < hiddenNodes.length; x++) { // iterates through the weight to each specific hidden node in the input
				hiddenNodes[x] += inputs[i]*dna.inputHidden[i][x]; // adds the value of the input*weight to the hidden node's value
			}
		}
		for (int i = 0; i < hiddenNodes.length; i++) {
			hiddenNodes[i] = (float)Math.tanh(hiddenNodes[i]); // normalising all the hidden nodes (prevent overpowering numbers)
		}
		for (int i = 0; i < dna.hiddenOutput.length; i++) {
			for (int x = 0; x < outputs.length; x++) {
				outputs[x] += hiddenNodes[i]*dna.hiddenOutput[i][x]; // the same as the first for loops but calculating the outputs based on the hidden node's values and weights
			}
		}
		for (int i = 0; i < outputs.length; i++) {
			outputs[i] = (float)Math.tanh(outputs[i]); // normalisng the outputs to be between -1.0 and 1.0
		}

		int vX = 0; int vY = 0; // vector variables
		
		if (outputs[0] > 0.5) vX = 1; // x vector is positive if bigger than 0.5
		else if (outputs[0] < -0.5) vX = -1; // and negative if lower than -0.5
		// this gives it a 1.0 range of standing still in the x axis, which could be useful to conserve energy

		if (outputs[1] > 0.5) vY = 1; // same as previous but for y vector
		else if (outputs[1] < -0.5) vY = -1;
		
		return new int[]{vX, vY}; // return the vectors
	}
}
