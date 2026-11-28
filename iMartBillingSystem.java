import java.util.*;
class iMartBillingSystem{
	public static void main(String args[]){
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("======================================================================================");
		System.out.println("                                                                                 ");
		System.out.println("__          __  _                            _          _ __  __            _");
		System.out.println("\\ \\        / / | |                          | |        (_)  \\/  |          | |");
		System.out.println(" \\ \\  /\\  / /__| | ___ ___  _ __ ___   ___  | |_ ___     _| \\  / | __ _ _ __| |_");
		System.out.println("  \\ \\/  \\/ / _ \\ |/ __/ _ \\| '_ ` _ \\ / _ \\ | __/ _ \\   | | |\\/| |/ _` | '__| __|");
		System.out.println("   \\  /\\  /  __/ | (_| (_) | | | | | |  __/ | || (_) |  | | |  | | (_| | |  | |_");
		System.out.println("    \\/  \\/ \\___|_|\\___\\___/|_| |_| |_|\\___|  \\__\\___/   |_|_|  |_|\\__,_|_|   \\__|");
		System.out.println("                                                                                      ");
		System.out.println("======================================================================================");
		
		System.out.print("Enter customer phone number : ");
		String phoneNumber = input.next();
		
		System.out.print('\n');
		
		System.out.print("Enter customer Name :");
		String name = input.next();
		
		System.out.println("======================================================================================");
		
		System.out.print('\n');
		
		System.out.print("Basmathi Qty(kg) -  ");
		int basmathiQty = input.nextInt();
		
		System.out.println();
		
		System.out.print("Dhal Qty(kg) -  ");
		int dhalQty = input.nextInt();
		
		System.out.println();
		
		System.out.print("Sugar Qty(kg) -  ");
		int sugarQty = input.nextInt();
		
		System.out.println();
		
		System.out.print("Highland Qty -   ");
		int highlandQty = input.nextInt();
		
		System.out.println();
		
		System.out.print("Yoghurt Qty -   ");
		int yoghurtQty = input.nextInt();
		
		System.out.println();
		
		System.out.print("Flour Qty(kg) -   ");
		int flourQty = input.nextInt();
		
		System.out.println();
		
		System.out.print("Soap Qty -   ");
		int soapQty = input.nextInt();
		
		System.out.println();
		
		double basmathiUnitPrice = 250.00;
		double dhalUnitPrice = 180.00;
		double sugarUnitPrice = 150.00;
		double highlandUnitPrice = 1200.00;
		double yoghurtUnitPrice = 50.00;
		double flourUnitPrice = 120.00;
		double soapUnitPrice = 160.00;
		
		double basmathiPrice = basmathiUnitPrice * basmathiQty;
		double dhalPrice = dhalUnitPrice * dhalQty;
		double sugarPrice = sugarUnitPrice * sugarQty;
		double highlandPrice = highlandUnitPrice * highlandQty;
		double yoghurtPrice = yoghurtUnitPrice * yoghurtQty;
		double flourPrice = flourUnitPrice * flourQty;
		double soapPrice = soapUnitPrice * soapQty;
		
		double total = basmathiPrice + dhalPrice + sugarPrice + highlandPrice + yoghurtPrice + flourPrice + soapPrice;

		double discount = total * 0.1;
		
		double netTotal = total - discount;

        System.out.println("+--------------------------------------------------------------------------+");
        System.out.println("|                                                                          |");
        System.out.println("|                 _ __  __          _____ _______                          |");
        System.out.println("|                (_)  \\/  |   /\\   |  __ \\__   __|                         |");
        System.out.println("|                 _| \\  / |  /  \\  | |__) | | |                            |");
        System.out.println("|                | | |\\/| | / /\\ \\ |  _  /  | |                            |");
        System.out.println("|                | | |  | |/ ____ \\| | \\ \\  | |                            |");
        System.out.println("|                |_|_|  |_/_/    \\_\\_|  \\_\\ |_|                            |");
        System.out.println("|                      225,Galle Road,Panadura.                            |");
        System.out.println("|                                                                          |");
        System.out.println("+--------------------------------------------------------------------------+");
		System.out.printf ("|                       # Tel  : %-41s |\n", phoneNumber);
		System.out.printf ("|                       # Name : %-41s |\n", name);
		System.out.println("+--------------------------------------------------------------------------+");
		System.out.println("|                |      Qty       |      Unit Price      |      Price      |");
		System.out.println("+----------------+----------------+----------------------+-----------------+");
		System.out.printf ("|   #Basmathi    |       %-9d|        %-14.2f|       %-10.2f|\n", basmathiQty, basmathiUnitPrice, basmathiPrice);                
		System.out.printf ("|   #Dhal        |       %-9d|        %-14.2f|       %-10.2f|\n", dhalQty, dhalUnitPrice, dhalPrice);   
		System.out.printf ("|   #Sugar       |       %-9d|        %-14.2f|       %-10.2f|\n", sugarQty, sugarUnitPrice, sugarPrice);   
		System.out.printf ("|   #highland    |       %-9d|        %-14.2f|       %-10.2f|\n", highlandQty, highlandUnitPrice, highlandPrice);  
		System.out.printf ("|   #yoghurt     |       %-9d|        %-14.2f|       %-10.2f|\n", yoghurtQty, yoghurtUnitPrice, yoghurtPrice);   
		System.out.printf ("|   #flour       |       %-9d|        %-14.2f|       %-10.2f|\n", flourQty, flourUnitPrice, flourPrice);   
		System.out.printf ("|   #Soap        |       %-9d|        %-14.2f|       %-10.2f|\n", soapQty, soapUnitPrice, soapPrice); 
		System.out.println("+----------------+----------------+----------------------+-----------------+");  
		System.out.printf ("|                                 |      Total           |       %-10.2f|\n", total);
		System.out.printf ("|                                 |      Discount(10%%)  |       %-11.2f|\n", discount);
		System.out.printf ("|                                 |      Price           |       %-10.2f|\n", netTotal);
		System.out.printf ("+---------------------------------+----------------------+-----------------+");  
		
	
	}
} 
