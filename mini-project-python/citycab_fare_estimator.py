def calculate_fare(km, vehicle_type, hour):

    pricing_tiers = {
        'Economy': 10,
        'Premium': 18,
        'SUV': 25
    }
    
    if vehicle_type not in pricing_tiers:
        return "Service Not Available"
        
    base_price_per_km = pricing_tiers[vehicle_type]
    subtotal = km * base_price_per_km
    
    if 17 <= hour <= 20:
        final_price = subtotal * 1.5
    else:
        final_price = subtotal
        
    return final_price


def display_price_receipt(km, vehicle_type, hour):

    print("=" * 40)
    print("         CITYCAB RIDE RECEIPT")
    print("=" * 40)
    print(f"Trip Distance     : {km} km")
    print(f"Vehicle Selection : {vehicle_type}")
    print(f"Pickup Time       : {hour}:00")
    print("-" * 40)
    
    fare_result = calculate_fare(km, vehicle_type, hour)
    
    if isinstance(fare_result, str):
        print(f"SYSTEM ALERT      : {fare_result}")
    else:
        if 17 <= hour <= 20:
            print("Pricing Note      : *Peak Surge (1.5x) Applied*")
            
        print(f"TOTAL ESTIMATE    : ${fare_result:.2f}")
    print("=" * 40, "\n")


if __name__ == "__main__":

    print("--- CityCab Interactive Fare Estimator ---")
    try:
        user_km = float(input("Enter distance traveled (in km): "))
        print("\nVehicle Type Options:")
        print("1. Economy")
        print("2. Premium")
        print("3. SUV")
        vehicle_choice = input("Select a vehicle (1/2/3): ").strip()
        
        vehicle_map = {'1': 'Economy', '2': 'Premium', '3': 'SUV'}
        user_vehicle = vehicle_map.get(vehicle_choice, "Unknown")
            
        user_hour = int(input("Enter start hour (0 to 23): "))
        
        if 0 <= user_hour <= 23:
            print("\nCalculating fare...\n")
            display_price_receipt(user_km, user_vehicle, user_hour)
        else:
            print("\nError: Hour must be between 0 and 23.")
            
    except ValueError:
        print("\nError: Invalid input. Distance and hour must be numerical values.")
