package com.partnerkin.test.feature_conference_detail.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.partnerkin.test.core.domain.usecase.GetConferenceDetailUseCase
import com.partnerkin.test.feature_calendar.presentation.intent.ConferenceListScreenIntent
import com.partnerkin.test.feature_calendar.presentation.viewmodel.ScreenState
import com.partnerkin.test.feature_conference_detail.domain.models.RelatedEvent
import com.partnerkin.test.feature_conference_detail.presentation.intent.ConferenceDetailScreenIntent
import com.partnerkin.test.feature_conference_detail.presentation.state.ConferenceDetailState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ConferenceDetailViewModel(
    private val getConferenceDetailUseCase: GetConferenceDetailUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(ConferenceDetailState())
    val state: StateFlow<ConferenceDetailState> = _state.asStateFlow()


    private val _screenState = MutableStateFlow(ScreenState.LOADING)
    val screenState: StateFlow<ScreenState> = _screenState

    fun process(intent: ConferenceDetailScreenIntent) {
        when (intent) {
            is ConferenceDetailScreenIntent.LoadConferences -> loadConference()
            is ConferenceDetailScreenIntent.Refresh -> loadConference()
        }
    }


    private fun loadConference() {
        _screenState.value = ScreenState.LOADING
        viewModelScope.launch(Dispatchers.IO) {
            _state.update { it.copy(error = null) }

            getConferenceDetailUseCase()
                .onSuccess { conference ->
                    _state.update {
                        it.copy(
                            conference = conference,
                            error = null,
                        )
                    }
                    _screenState.value = ScreenState.SUCCESS
                }
                .onFailure { error ->
                    _state.update {
                        it.copy(
                            error = error.message ?: "Произошла ошибка"
                        )
                    }
                    _screenState.value = ScreenState.ERROR

                }
        }
    }

    // Мокал, как мог, в апи этого нет :(
    fun generateRelatedEvents(): List<RelatedEvent> {
        return listOf(
            RelatedEvent(1, "ЛАС-ВЕГАС ЯHB '24", 5.0, "las-vegas-rhb-24"),
            RelatedEvent(2, "ЛАС-ВЕГАС ЯHB '24", null, "las-vegas-rhb-24-2"),
            RelatedEvent(3, "ЛАС-ВЕГАС ЯHB '23", 8.3, "las-vegas-rhb-23")
        )
    }

    fun generateKeyFeatures(): List<String> {
        return listOf(
            "программа, нацеленная на удовлетворение ваших потребностей и интересов;",
            "лучшие спикеры — знания и опыт экспертов помогут погрузиться в мир Ethereum глубже;",
            "глобальная аудитория — взаимодействие с участниками мероприятия, включая 20 тысяч посетителей;",
            "общественные мероприятия — участие в демонстрационном дне и мастер-классах, чтобы еще глубже погрузиться в мир Ethereum."
        )
    }

    fun generateTargetAudience(): List<String> {
        return listOf(
            "разработчики и программисты, интересующиеся блокчейном и Ethereum;",
            "предприниматели, исследующие возможности в области децентрализованных приложений;",
            "инвесторы, ищущие новые перспективы в индустрии криптовалют;",
            "активисты, стремящиеся к развитию сообщества Ethereum."
        )
    }
}