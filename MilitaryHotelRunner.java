class MilitaryHotelRunner{
	public static void main(String[] current){
		MilitaryHotel hotel = new MilitaryHotel();
		hotel.hotelId = 101;
		hotel.hotelName = "Army Residency";
		hotel.hotelLocation = "Mangalore";
		hotel.totalRooms = 50;
		hotel.roomPricePerNight = 2500.75;
		hotel.isRoomAvailable = true;
		hotel.hasWifi = true;
		hotel.hasParking = true;
		hotel.checkInTime = "12:00 PM";
		hotel.checkOutTime = "11:00 AM";
		System.out.println("The hotel id is: " +hotel.hotelId);
		System.out.println("The hotel name is: " +hotel.hotelName);
		System.out.println("The hotel location is: " +hotel.hotelLocation);
		System.out.println("Total rooms available: " +hotel.totalRooms);
		System.out.println("Room price per night: " +hotel.roomPricePerNight);
		System.out.println("Is room available: " +hotel.isRoomAvailable);
		System.out.println("Has WiFi: " +hotel.hasWifi);
		System.out.println("Has Parking: " +hotel.hasParking);
		System.out.println("Check-in time: " +hotel.checkInTime);
		System.out.println("Check-out time: " +hotel.checkOutTime);
	}
}