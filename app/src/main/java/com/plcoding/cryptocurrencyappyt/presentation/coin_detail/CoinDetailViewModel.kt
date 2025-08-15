package com.plcoding.cryptocurrencyappyt.presentation.coin_detail

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.plcoding.cryptocurrencyappyt.common.Constatnts.PARAM_COIN_ID
import com.plcoding.cryptocurrencyappyt.common.Resource
import com.plcoding.cryptocurrencyappyt.domain.use_case.get_coin.GetCoinUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class CoinDetailViewModel @Inject constructor(
    private val getCoinUseCase: GetCoinUseCase,
    private val savedStateHandle: SavedStateHandle
) :
    ViewModel() {

    private val _vmState = mutableStateOf(CoinDetailState())//to prevent change it in composable
    val mState = _vmState

    init {
        savedStateHandle.get<String>(PARAM_COIN_ID)?.let {
            getCoins(it)
        }
    }

    private fun getCoins(coinId: String) {
        getCoinUseCase(coinId).onEach { result ->
            when (result) {
                is Resource.Success -> {
                    _vmState.value = CoinDetailState(coin = result.data )
                }

                is Resource.Error -> {
                    _vmState.value = CoinDetailState(error = result.message ?: "An unexpected")
                }

                is Resource.Loading -> {
                    _vmState.value = CoinDetailState(isLoading = true)
                }
            }
        }.launchIn(viewModelScope)
    }

}