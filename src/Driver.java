// this is the driver class to test everything and make sure it works
// buildOutfit() doesn't care if it's making a professional, casual, or party outfit
// it just takes whatever factory you give it and asks for a top, pants, and shoes
// so if we wanted to add like an "athletic" style later
// we would just make 3 new classes and 1 new factory
// and not have to touch this file at all

public class Driver {
    public static void main(String[] args) {
        System.out.println("=== Professional Outfit ===");
        buildOutfit(new ProfessionalGarmentFactory());

        System.out.println("\n=== Casual Outfit ===");
        buildOutfit(new CasualGarmentFactory());

        System.out.println("\n=== Party Outfit ===");
        buildOutfit(new PartyGarmentFactory());
    }

    // Give this method any factory, and it builds a matching outfit from it
    private static void buildOutfit(GarmentFactory factory) {
        Top top = factory.createTop();
        Pants pants = factory.createPants();
        Shoes shoes = factory.createShoes();

        System.out.println(top.describe());
        System.out.println(pants.describe());
        System.out.println(shoes.describe());
    }
}
