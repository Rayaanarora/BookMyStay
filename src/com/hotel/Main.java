package com.hotel;

import com.hotel.model.*;
import com.hotel.service.*;

public class Main {

    public static void main(String[] args) {

        // Create room objects
        Room single = new SingleRoom();
        Room doub = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Inventory (from UC3)
        RoomInventory inventory = new RoomInventory();

        // Search Service (NEW)
        RoomSearchService searchService = new RoomSearchService();

        // Perform search (read-only)
        searchService.searchAvailableRooms(inventory, single, doub, suite);
    }
}