import os
import json

def process_geo_files():
    # Get all files in the current directory running the script
    current_dir = os.getcwd()
    files = [f for f in os.listdir(current_dir) if f.endswith('.geo.json')]

    if not files:
        print("No '.geo.json' files found in this directory.")
        return

    print(f"Found {len(files)} file(s). Starting processing...")

    for file_name in files:
        try:
            with open(file_name, 'r', encoding='utf-8') as f:
                data = json.load(f)

            modified = False

            # Traverse the Bedrock geometry JSON structure safely
            if "minecraft:geometry" in data and isinstance(data["minecraft:geometry"], list):
                for geometry in data["minecraft:geometry"]:
                    if "bones" in geometry and isinstance(geometry["bones"], list):
                        for bone in geometry["bones"]:
                            if "cubes" in bone and isinstance(bone["cubes"], list):
                                for cube in bone["cubes"]:
                                    if "size" in cube and isinstance(cube["size"], list) and len(cube["size"]) == 3:
                                        
                                        # Check and replace any 0 values with 0.01
                                        for i in range(3):
                                            if cube["size"][i] == 0:
                                                cube["size"][i] = 0.01
                                                modified = True

            # Only write back to disk if changes were actually made
            if modified:
                with open(file_name, 'w', encoding='utf-8') as f:
                    json.dump(data, f, indent=4)
                print(f" -> Fixed zero-size dimensions in: {file_name}")
            else:
                print(f" -> No zero-size dimensions found in: {file_name}")

        except Exception as e:
            print(f" [!] Error processing {file_name}: {e}")

if __name__ == "__main__":
    process_geo_files()