package com.example.myapplication.ui.theme.screens

import androidx.compose.runtime.Composable

import androidx.compose.ui.tooling.preview.Preview

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import com.example.myapplication.ui.theme.Screens.HomeMenuPrincipal
import com.example.myapplication.ui.theme.Screens.HomeScreenCompacta
import com.example.myapplication.ui.theme.utils.observeWindowSizeClass

@Composable
fun HomeScreen2(){
    val windowSizeClass = observeWindowSizeClass()
    when (windowSizeClass.widthSizeClass){
        WindowWidthSizeClass.Compact -> HomeScreenCompacta()
    }
}


@Preview(name="Compact", widthDp = 360, heightDp = 800)
@Composable
fun PreviewCompact(){
    HomeScreenCompacta()
}

@Preview(name="MenuPrincipal", widthDp = 360, heightDp = 800)
@Composable
fun HomeMenuCompact(){
    HomeMenuPrincipal()
}