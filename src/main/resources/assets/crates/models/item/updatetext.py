import os
import json

# Define the new asset path for the textures (using standard forward slashes for JSON/Minecraft compatibility)
NEW_BASE_PATH = "resources/assets/crates/textures/item/crate_items/"

def update_json_textures():
    # Get the directory where this script is running
    current_dir = os.path.dirname(os.path.abspath(__file__))
    
    updated_count = 0

    print("Scanning for JSON files...")

    for file_name in os.listdir(current_dir):
        if file_name.lower().endswith('.json'):
            file_path = os.path.join(current_dir, file_name)
            
            try:
                # 1. Read and parse the JSON file
                with open(file_path, 'r', encoding='utf-8') as f:
                    data = json.load(f)
                
                # Check if the file has a "textures" block
                if "textures" in data and isinstance(data["textures"], dict):
                    modified = False
                    
                    # 2. Iterate through and update each texture entry
                    for texture_key, old_path in data["textures"].items():
                        if isinstance(old_path, str):
                            # Extract just the file name (e.g., "aether_crate")
                            texture_file = os.path.basename(old_path)
                            
                            # Build the new path
                            new_path = f"{NEW_BASE_PATH}{texture_file}"
                            
                            # Assign back to JSON object
                            data["textures"][texture_key] = new_path
                            modified = True
                    
                    # 3. Save the modified JSON back to the file
                    if modified:
                        with open(file_path, 'w', encoding='utf-8') as f:
                            json.dump(data, f, indent=4)
                        print(f" Successfully updated paths in: {file_name}")
                        updated_count += 1
                        
            except json.JSONDecodeError:
                print(f"❌ Skipped: {file_name} (Invalid JSON format)")
            except Exception as e:
                print(f"❌ Error processing {file_name}: {e}")

    print(f"\nDone! Total files updated: {updated_count}")

if __name__ == "__main__":
    update_json_textures()