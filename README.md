# TC and TR Loot Tables

A Fabric mod for Minecraft Java Edition 26.4.1 that allows editing and customisation of loot tables for:

- Suspicious sand
- Suspicious gravel
- Vaults
- Ominous vaults

The mod exposes all relevant loot-table variants, including the different archaeology loot tables used by suspicious sand and suspicious gravel depending on the structure where they generated, and the nested trial-chamber reward loot tables used by vaults and ominous vaults.

## Usage

1. Start a single-player world (the editor currently requires the integrated server).
2. Press **F8** to open the **Loot Table Editor**.
3. Use the top button to cycle through the available loot tables.
4. Edit the JSON in the text box.
5. Press **Save** to apply the changes and write them to the config folder.
6. Press **Reload** to reload saved overrides from disk.

Overrides are stored in the Fabric config directory under `tctrloottables/loot_tables/`.

## Setup

For setup instructions, please see the [Fabric Documentation page](https://docs.fabricmc.net/develop/getting-started/creating-a-project#setting-up) related to the IDE that you are using.

## License

This project is available under the MIT license.
