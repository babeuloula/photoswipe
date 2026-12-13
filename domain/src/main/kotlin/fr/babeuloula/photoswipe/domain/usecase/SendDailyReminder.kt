package fr.babeuloula.photoswipe.domain.usecase

import fr.babeuloula.photoswipe.domain.port.ReminderNotifier
import kotlinx.coroutines.flow.first

/**
 * Rappel quotidien (SPEC §3.6) : compte les médias à trier sur toute la fenêtre de revue, et
 * n'envoie la notification que s'il en reste, pour ne pas déranger pour rien. La notification
 * annonce le jour le plus récent qui a encore des médias à trier (aujourd'hui, sinon un jour à
 * rattraper) : son nombre, ses années, sa vignette, et un appui ouvre sa pile. Elle ne cumule pas
 * les autres jours de la fenêtre, que la pile ouverte ne montrerait pas (PS-192).
 *
 * Sans accès aux médias, la galerie paraît vide : rien n'est envoyé.
 */
class SendDailyReminder(
    private val getReviewDays: GetReviewDays,
    private val notifier: ReminderNotifier,
) {
    /** Envoie la notification s'il reste des médias à trier ; renvoie leur nombre sur toute la fenêtre. */
    suspend operator fun invoke(): Int {
        val days = getReviewDays().first()
        val toSort = days.sumOf { it.remainingCount }
        // Jours d'aujourd'hui au plus ancien : la pile ouverte est la plus récente qui reste à trier.
        days.firstOrNull { it.remainingCount > 0 }?.let { day ->
            notifier.notify(
                toSortCount = day.remainingCount,
                dayToSort = day.date,
                isToday = day.date == days.first().date,
                years = day.years,
                preview = day.previews.firstOrNull(),
            )
        }
        return toSort
    }
}
