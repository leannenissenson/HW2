package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	// TODO: add the fields:
	//       - an array of Collectibles (it may be larger than the number of items actually stored)
	//       - an int that counts how many items are actually stored

	Collectible[] ArrayInventory; 
	int InventoryAmount; 

	public NaiveInventory() {
		this.InventoryAmount = 0; 
		this.ArrayInventory = new Collectible[INITIAL_CAPACITY]; 
	}

	@Override
	public void collect(Collectible collectible) {
		int CurrCapacity = this.ArrayInventory.length; 
		if(this.InventoryAmount==CurrCapacity) {
			Collectible[] ArrayInventoryAdded = new Collectible[CurrCapacity*2];  
			for (int i=0; i<CurrCapacity; i++) {
				ArrayInventoryAdded[i] = this.ArrayInventory[i]; 

			}
			ArrayInventoryAdded[CurrCapacity] = collectible;
		this.ArrayInventory = ArrayInventoryAdded; 
		this.InventoryAmount = CurrCapacity + 1; 
		}
		else {
			this.ArrayInventory[this.InventoryAmount]=collectible; 
			this.InventoryAmount++; 

		}
		
	}

	@Override
	public float getTotalWeight() {
		float TotalWeight = 0.f; 
		for (int i=0; i<this.InventoryAmount; i++) {
			TotalWeight = TotalWeight + this.ArrayInventory[i].getWeight(); 
		}
		return TotalWeight; 
	}

	@Override
	public int getCurrentCount() {
		return this.InventoryAmount; 
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return this.ArrayInventory; 
	}
}
