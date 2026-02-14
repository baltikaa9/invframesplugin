package io.github.baltikaa9.invframesplugin

import org.bukkit.Sound
import org.bukkit.entity.ItemFrame
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerInteractEntityEvent

class FrameListener : Listener {
    @EventHandler
    fun onFrameInteract(event: PlayerInteractEntityEvent) {
        val entity = event.rightClicked

        if (entity is ItemFrame) {
            val player = event.player

            if (player.isSneaking) {
                event.isCancelled = true

                entity.isVisible = !entity.isVisible

                player.sendMessage("Видимость рамки изменена!")
                player.playSound(player.location, Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 1f)
            }
        }
    }
}