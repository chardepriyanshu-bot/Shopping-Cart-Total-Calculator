class ShoppingCartTotalCalulator 
{
	double price;
	int quantity;
	
	public static void totalCalculator(ShoppingCartTotalCalulator product){
		
		double total=product.price*product.quantity;
		System.out.println("Total: Rs."+total);
	}
	
}
public class ShoppingUser
{
	public static void main(String[] args) 
	{
		ShoppingCartTotalCalulator product=new ShoppingCartTotalCalulator();
		product.price=4000;
		product.quantity=3;
		ShoppingCartTotalCalulator.totalCalculator(product);
	}
}
