
public class DNA {

	public float[][] inputHidden;
	public float[][] hiddenOutput;
	public int mRate;
	public float energy, maxEnergy, maxHealth, defence, damage, regenRate;

	public DNA(float[][] chromosomeIH, float[][] chromosomeHO, int mRate, float maxHealth, float defence, float damage, float maxEnergy, float regenRate) {
		this.inputHidden = chromosomeIH; // an array containing an array for each input, with the weight for each hidden node from that input
		this.hiddenOutput = chromosomeHO; // an array containing an array for each hidden node, with the weight for each output from that hidden node
		this.mRate = mRate;
		this.maxHealth = maxHealth;
		this.defence = defence;
		this.damage = damage;
		this.regenRate = regenRate;
	}
}
