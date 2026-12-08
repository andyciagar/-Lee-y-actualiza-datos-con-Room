package com.example.leeyactualizadatosconroom.ui

import android.app.Application
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.leeyactualizadatosconroom.data.AppContainer
import com.example.leeyactualizadatosconroom.data.AppDataContainer
import com.example.leeyactualizadatosconroom.ui.home.HomeViewModel
import com.example.leeyactualizadatosconroom.ui.item.ItemDetailsViewModel
import com.example.leeyactualizadatosconroom.ui.item.ItemEditViewModel
import com.example.leeyactualizadatosconroom.ui.item.ItemEntryViewModel

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            HomeViewModel(inventoryContainer().itemsRepository)
        }
        initializer {
            ItemEntryViewModel(inventoryContainer().itemsRepository)
        }
        initializer {
            ItemDetailsViewModel(
                this.createSavedStateHandle(),
                inventoryContainer().itemsRepository
            )
        }
        initializer {
            ItemEditViewModel(
                this.createSavedStateHandle(),
                inventoryContainer().itemsRepository
            )
        }
    }
}

private var appContainer: AppContainer? = null

fun CreationExtras.inventoryContainer(): AppContainer {
    val application = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as Application
    return appContainer ?: AppDataContainer(application).also { appContainer = it }
}
