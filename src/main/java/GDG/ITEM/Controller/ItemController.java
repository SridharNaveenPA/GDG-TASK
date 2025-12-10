package GDG.ITEM.Controller;

import GDG.ITEM.Service.ItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import GDG.ITEM.Entity.Item;

@RestController
@RequestMapping("/item")
public class ItemController {

    private final ItemService service;

    public ItemController(ItemService service) {
        this.service = service;
    }


    @GetMapping
    public List<Item> getAllItems(){
        return service.getAllItems();
    }

    @GetMapping("/{id}")
    public Item getItemID(@PathVariable Long id){

            return service.getItemID(id);

    }

    @PostMapping
    public Item createItem(@RequestBody Item i){
        return service.createItem(i);
    }

    @PutMapping("/{id}")
    public Item updateitem(@PathVariable Long id , @RequestBody Item i){

            return service.updateItem(id, i);

    }

    @DeleteMapping("/{id}")
    public String deleteItem(@PathVariable Long id){
        return service.deleteItem(id);
    }
}
