package com.piyush.service;


import org.springframework.stereotype.Service;

import com.piyush.entity.Item;
import com.piyush.exception.ItemNotFoundException;
import com.piyush.repository.ItemRepository;

@Service
public class ItemServiceImpl implements ItemService {

	
	final private ItemRepository itemRepo;
	
	public ItemServiceImpl(ItemRepository itemRepo) {
		this.itemRepo=itemRepo;
	}
	
	@Override
	public Item findItemById(Long id) {
		Item item = itemRepo.findById(id).orElseThrow(()-> new ItemNotFoundException("Item not found"));
		return item;
	}

	@Override
	public Item createItem(Item item) {
		return itemRepo.save(item);
	}

	@Override
	public Item updateItem(Long id, Item item) {
		Item it = itemRepo.findById(id).orElseThrow(()->new ItemNotFoundException("Item Not Found"));
		it.setCategory(item.getCategory());
		it.setDescription(item.getDescription());
		it.setLocation(item.getLocation());
		it.setEventDate(item.getEventDate());
		it.setStatus(item.getStatus());
		it.setTitle(item.getTitle());
		it.setType(item.getType());
		return itemRepo.save(it);
	}

	@Override
	public void deleteItem(Long id) {
		Item item =itemRepo.findById(id).orElseThrow(()->new ItemNotFoundException("Item Not Found"));
		itemRepo.delete(item);
	}

}
