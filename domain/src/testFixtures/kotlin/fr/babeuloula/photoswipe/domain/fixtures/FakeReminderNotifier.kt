package fr.babeuloula.photoswipe.domain.fixtures

import fr.babeuloula.photoswipe.domain.model.MediaItem
import fr.babeuloula.photoswipe.domain.port.ReminderNotifier
import java.time.LocalDate

/** [ReminderNotifier] en mémoire : retient chaque notification envoyée, dans l'ordre. */
class FakeReminderNotifier : ReminderNotifier {
    /**
     * Notification envoyée.
     *
     * @property toSortCount nombre de médias annoncés.
     * @property dayToSort jour dont la pile s'ouvre.
     * @property isToday `true` si ce jour est aujourd'hui, `false` pour un jour à rattraper.
     * @property years années des souvenirs de ce jour, si elles sont connues.
     * @property preview souvenir montré en vignette, s'il y en a un.
     */
    data class Sent(
        val toSortCount: Int,
        val dayToSort: LocalDate,
        val isToday: Boolean = true,
        val years: IntRange? = null,
        val preview: MediaItem? = null,
    )

    /** Notifications envoyées. */
    val sent: List<Sent> get() = notifications.toList()

    private val notifications = mutableListOf<Sent>()

    override fun notify(
        toSortCount: Int,
        dayToSort: LocalDate,
        isToday: Boolean,
        years: IntRange?,
        preview: MediaItem?,
    ) {
        require(toSortCount > 0) { "a reminder must announce media to sort: $toSortCount" }
        notifications += Sent(toSortCount, dayToSort, isToday, years, preview)
    }
}
