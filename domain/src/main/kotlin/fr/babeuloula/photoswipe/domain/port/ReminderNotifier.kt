package fr.babeuloula.photoswipe.domain.port

import fr.babeuloula.photoswipe.domain.model.MediaItem
import java.time.LocalDate

/**
 * Notification du rappel quotidien (SPEC §3.6). Implémentée dans `:app`, qui connaît ses textes,
 * son canal de notification et l'écran à ouvrir.
 */
interface ReminderNotifier {
    /**
     * Annonce les [toSortCount] médias à trier du jour [dayToSort] (toujours positif), le plus récent
     * qui en a encore ; un appui ouvre sa pile. [isToday] dit si ce jour est aujourd'hui, sinon c'est
     * un jour à rattraper, nommé dans le titre. [years] (années des souvenirs de ce jour) et
     * [preview] (un souvenir à montrer en vignette) enrichissent le texte quand ils sont connus
     * (ADR 0025).
     */
    fun notify(
        toSortCount: Int,
        dayToSort: LocalDate,
        isToday: Boolean = true,
        years: IntRange? = null,
        preview: MediaItem? = null,
    )
}
