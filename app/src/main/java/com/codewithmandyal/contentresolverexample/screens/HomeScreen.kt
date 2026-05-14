package com.codewithmandyal.contentresolverexample.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onContacts: () -> Unit,
    onGallery: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Button(
            onClick = {
                onContacts()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Open Contacts")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                onGallery()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Open Gallery")
        }
    }

}