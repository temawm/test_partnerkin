package com.partnerkin.test.feature_calendar.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.partnerkin.test.core.domain.usecase.GetConferencesUseCase
import com.partnerkin.test.feature_calendar.presentation.intent.ConferenceListScreenIntent
import com.partnerkin.test.feature_calendar.presentation.state.ConferenceListScreenState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.Dispatcher
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

class ConferenceListViewModel(
    private val getConferencesUseCase: GetConferencesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ConferenceListScreenState())
    val state: StateFlow<ConferenceListScreenState> = _state

    private val _screenState = MutableStateFlow(ScreenState.LOADING)
    val screenState: StateFlow<ScreenState> = _screenState


    fun process(intent: ConferenceListScreenIntent) {
        when (intent) {
            is ConferenceListScreenIntent.LoadConferences -> loadConferences()
            is ConferenceListScreenIntent.Refresh -> loadConferences(intent.page)
        }
    }

    private fun loadConferences(page: Int = 1, pageSize: Int = 5) {
        _screenState.value = ScreenState.LOADING
        viewModelScope.launch(Dispatchers.IO) {
            _state.value = _state.value.copy(error = null)
            val result = getConferencesUseCase(page, pageSize)
            result.fold(
                onSuccess = { list ->
                    _state.value = _state.value.copy(
                        conferences = list
                    )
                    _screenState.value = ScreenState.SUCCESS
                },
                onFailure = { throwable ->
                    _state.value = _state.value.copy(
                        error = throwable.message ?: "Неизвестная ошибка"
                    )
                    _screenState.value = ScreenState.ERROR
                }
            )
        }
    }

    fun formatMonthYearFromIso(isoDate: String?): String? {
        val formatted = try {
            val ld = LocalDate.parse(isoDate)

            val monthLower = ld.format(DateTimeFormatter.ofPattern("LLLL", Locale("ru")))

            val month = monthLower.replaceFirstChar { ch ->
                if (ch.isLowerCase()) ch.titlecase(Locale("ru")) else ch.toString()
            }

            "$month, ${ld.year}"
        } catch (e: Exception) {
            null
        }
        return formatted

    }

    fun formatDayMonthShort(isoDate: String?): Pair<String?,String>? {
            val formatted = try {
                val ld = LocalDate.parse(isoDate)
                val day = ld.dayOfMonth.toString()
                val month = ld.month.name.take(3)
                day to month
            } catch (e: Exception) {
                null
            }
            return formatted
    }


}

enum class ScreenState {
    LOADING,
    SUCCESS,
    ERROR
}