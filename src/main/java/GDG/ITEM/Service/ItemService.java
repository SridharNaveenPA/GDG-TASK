package GDG.ITEM.Service;

import GDG.ITEM.*;
import java.util.*;
import GDG.ITEM.Repository.ItemRepository;
import GDG.ITEM.Entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ItemService {
    @Autowired
    ItemRepository repo;



    public List<Item> getAllItems(){
        return repo.findAll();
    }

    public Item getItemID(Long id) throws ItemNotFoundException{
        return repo.findById(id).orElseThrow(() -> new ItemNotFoundException("Item with id " + id + " not found"));
    }

    public Item createItem(Item i){
        return repo.save(i);
    }

    public Item updateItem(Long id,Item i) throws ItemNotFoundException{
        Item x = repo.findById(id).orElse(null);
        if(x==null){
            throw new ItemNotFoundException("Item Not found");
        }
        else{
            x.setName(i.getName());
            x.setAvailability(i.isAvailability());
            x.setPrice(i.getPrice());
            x.setCategory(i.getCategory());
        }
        return x;
    }

    public String deleteItem(Long id){
        repo.deleteById(id);
        return "Deleted Successfully";
    }

}

