package com.example.myapplication.ui.theme.utils

import androidx.activity.compose.LocalActivityResultRegistryOwner
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
@Composable
fun observeWindowSizeClass(): WindowSizeClass {
    return calculateWindowSizeClass(LocalActivityResultRegistryOwner.current as android.app.Activity)
}