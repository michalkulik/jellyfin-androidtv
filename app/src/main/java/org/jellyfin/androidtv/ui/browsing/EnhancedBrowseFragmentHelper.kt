package org.jellyfin.androidtv.ui.browsing

import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import org.jellyfin.androidtv.preference.LibraryPreferences
import org.jellyfin.androidtv.preference.PreferencesRepository
import java.util.function.Consumer

fun EnhancedBrowseFragment.loadLibraryPreferences(
	preferencesRepository: PreferencesRepository,
	preferencesId: String,
	onLoaded: Consumer<LibraryPreferences>,
) {
	lifecycleScope.launch {
		onLoaded.accept(preferencesRepository.loadLibraryPreferences(preferencesId))
	}
}
