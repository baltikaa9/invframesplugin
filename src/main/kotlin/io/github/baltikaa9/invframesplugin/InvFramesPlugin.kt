package io.github.baltikaa9.invframesplugin

import org.bukkit.plugin.java.JavaPlugin

class InvFramesPlugin : JavaPlugin() {
    override fun onEnable() {
        server.pluginManager.registerEvents(FrameListener(), this)
        logger.info("Плагин InvFramesPlugin активирован! 🚀")
    }

    override fun onDisable() {
        logger.info("Плагин InvFramesPlugin выключен. 🛑")
    }
}
