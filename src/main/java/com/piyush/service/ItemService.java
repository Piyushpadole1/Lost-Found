package com.piyush.service;

import com.piyush.entity.Item;

public interface ItemService {
	public Item findItemById(Long id);
	public Item createItem(Item item);
	public Item updateItem(Long id, Item item);
	public void deleteItem(Long id);
}
