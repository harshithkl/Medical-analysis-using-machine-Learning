package campus.lostfound.interfaces;

import campus.lostfound.exception.InvalidInputException;
import campus.lostfound.exception.ItemNotFoundException;
import campus.lostfound.model.Item;
import java.util.ArrayList;

/**
 * Interface defining search operations for campus lost and found records.
 */
public interface Searchable {

    ArrayList<Item> searchByName(String name) throws InvalidInputException;

    ArrayList<Item> searchByCategory(String category) throws InvalidInputException;

    Item searchById(String itemId) throws InvalidInputException, ItemNotFoundException;
}
