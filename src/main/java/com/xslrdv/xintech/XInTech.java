/*
 * X in Tech - The core foundation for the X in Tech modular series - a balanced, industrial-style tech ecosystem where you install only the modules you want.
 * Copyright (C) 2026 xslrdv
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published
 * by the Free Software Foundation, version 3 of the License.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package com.xslrdv.xintech;

import com.xslrdv.xintech.registry.ModRecipes;
import com.xslrdv.xintech.registry.ModBlocks;
import com.xslrdv.xintech.registry.ModCreativeTabs;
import com.xslrdv.xintech.registry.ModItems;

import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(XInTech.MODID)
public class XInTech {
    public static final String MODID = "xintech";

    public XInTech(IEventBus modEventBus) {
        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
        ModRecipes.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
    }
    
    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }
}
