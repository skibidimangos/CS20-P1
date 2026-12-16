import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class ItemDrops {
	
	public static Random random;
	
	public enum Rarity {
		COMMON(1),
		RARE(2),
		EPIC(3),
		LEGENDARY(4);
		
		private final int code;
		
		Rarity(int code) {
			
			this.code = code;
			
		}
		
	    public static Rarity fromCode(int code) {
	    	
	        for (Rarity rarity : values()) {
	        	
	            if (rarity.code == code) {
	            	
	                return rarity;
	                
	            }
	            
	        }
	        throw new IllegalArgumentException("Unknown status code: " + code);
	    }
	}
	
	public static class Item {
		
		private String name;
		
		private Rarity rarity;
		
		public Item(String name, Rarity rarity ) {
			
			this.name = name;
			
			this.rarity = rarity;

		}
		
		public String getName() {
			
			return this.name;
			
		}
		
		
	}
	
	public static class RarityCategory {
		
		private ArrayList<Item> items;
		
		private int percentChance;
		
		public RarityCategory(
				ArrayList<Item> items, 
				int percentChance
				) {
			
			this.items = items;
			
			this.percentChance = percentChance;
			
		}
		
		
	}

	public static void main(String[] args) {
		
		RarityCategory Common = new RarityCategory(
			(ArrayList<Item>) List.of(
						new Item("Rusty Sword", Rarity.COMMON),
						new Item("Dagger", Rarity.COMMON),
						new Item("Spear", Rarity.COMMON)
			),
			
			65
		);
				
		RarityCategory Rare = new RarityCategory(
				(ArrayList<Item>) List.of(
							new Item("Sword", Rarity.RARE),
							new Item("Dagger", Rarity.RARE),
							new Item("Spear", Rarity.RARE)
				),
				
				20
				
		);
		
		RarityCategory Epic = new RarityCategory(
				(ArrayList<Item>) List.of(
							new Item("Sword", Rarity.EPIC),
							new Item("Dagger", Rarity.EPIC),
							new Item("Spear", Rarity.EPIC)
				),
				
				10
				
		);
		
		RarityCategory Legendary = new RarityCategory(
				(ArrayList<Item>) List.of(
							new Item("Sword", Rarity.LEGENDARY),
							new Item("Dagger", Rarity.LEGENDARY),
							new Item("Spear", Rarity.LEGENDARY)
				),
				
				5
				
		);
		
		int roll = random.nextInt(1, 101);
		
		
					

	}



}
