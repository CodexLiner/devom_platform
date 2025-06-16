package com.devom.app

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.devom.Project
import com.devom.network.NetworkClient
import com.devom.utils.Application.isLoggedIn
import com.devom.utils.Application.loaderState
import com.devom.utils.Application.loginState
@Composable
internal fun App() {
    Text("Hello Devom")
    Project.document.getDocumentsUseCase
}