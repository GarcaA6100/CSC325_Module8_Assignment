// this is the abstract factory interface
// its the blueprint every factory has to follow. each factory below (professional, casual, party)
// implements this and only makes ONE style, so you can't end up mixing pieces that don't match

public interface GarmentFactory {
    Top createTop();
    Pants createPants();
    Shoes createShoes();
}
