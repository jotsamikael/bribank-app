package com.example.bribank.ui.coreservices.duplicata

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.bribank.ui.components.generalComponents.NoItemFound

@Composable
fun DuplicatesScreen(duplicatesViewModel: DuplicatesViewModel = hiltViewModel(), navController: NavController){
    NoItemFound("Not available")

}