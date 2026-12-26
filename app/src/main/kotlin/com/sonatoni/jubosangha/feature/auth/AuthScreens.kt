package com.sonatoni.jubosangha.feature.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.sonatoni.jubosangha.R
import com.sonatoni.jubosangha.core.ui.ScreenScaffold

@Composable
fun MemberLoginScreen(isBn: Boolean, onLoginUnavailable: () -> Unit, onRegister: () -> Unit, onBack: () -> Unit) {
    var identity by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }

    ScreenScaffold(title = if (isBn) "সদস্য লগইন" else "Member Login", onBack = onBack) {
        Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Spacer(Modifier.height(8.dp))
            Image(painterResource(R.drawable.sonatoni_main_emblem), null, Modifier.size(120.dp, 150.dp))
            OutlinedTextField(value = identity, onValueChange = { identity = it; message = null }, modifier = Modifier.fillMaxWidth(), label = { Text(if (isBn) "ইমেইল বা ফোন" else "Email or phone") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email), singleLine = true)
            OutlinedTextField(value = password, onValueChange = { password = it; message = null }, modifier = Modifier.fillMaxWidth(), label = { Text(if (isBn) "পাসওয়ার্ড" else "Password") }, singleLine = true, visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password), trailingIcon = { IconButton(onClick = { passwordVisible = !passwordVisible }) { Icon(if (passwordVisible) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility, contentDescription = if (passwordVisible) "Hide password" else "Show password") } })
            Button(modifier = Modifier.fillMaxWidth(), onClick = {
                message = when {
                    identity.isBlank() || password.isBlank() -> if (isBn) "সব ঘর পূরণ করুন।" else "Please fill all fields."
                    password.length < 8 -> if (isBn) "পাসওয়ার্ড কমপক্ষে ৮ অক্ষরের হতে হবে।" else "Password must be at least 8 characters."
                    else -> { onLoginUnavailable(); if (isBn) "সাইন-ইন ব্যাকএন্ড এখনো সংযুক্ত নয়।" else "Sign-in backend is not configured." }
                }
            }) { Text(if (isBn) "লগইন" else "Login") }
            TextButton(onClick = onRegister) { Text(if (isBn) "নতুন সদস্য নিবন্ধন" else "Register as member") }
            message?.let { Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium) }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
fun MemberRegistrationScreen(isBn: Boolean, onRegisterUnavailable: () -> Unit, onBack: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var identity by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }

    ScreenScaffold(title = if (isBn) "সদস্য নিবন্ধন" else "Member Registration", onBack = onBack) {
        Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedTextField(value = name, onValueChange = { name = it; message = null }, modifier = Modifier.fillMaxWidth(), label = { Text(if (isBn) "পূর্ণ নাম" else "Full name") }, singleLine = true)
            OutlinedTextField(value = identity, onValueChange = { identity = it; message = null }, modifier = Modifier.fillMaxWidth(), label = { Text(if (isBn) "ইমেইল বা ফোন" else "Email or phone") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email), singleLine = true)
            OutlinedTextField(value = password, onValueChange = { password = it; message = null }, modifier = Modifier.fillMaxWidth(), label = { Text(if (isBn) "পাসওয়ার্ড" else "Password") }, singleLine = true, visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password), trailingIcon = { IconButton(onClick = { passwordVisible = !passwordVisible }) { Icon(if (passwordVisible) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility, contentDescription = if (passwordVisible) "Hide password" else "Show password") } })
            OutlinedTextField(value = confirm, onValueChange = { confirm = it; message = null }, modifier = Modifier.fillMaxWidth(), label = { Text(if (isBn) "পাসওয়ার্ড নিশ্চিত করুন" else "Confirm password") }, singleLine = true, visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password))
            Button(modifier = Modifier.fillMaxWidth(), onClick = {
                message = when {
                    name.isBlank() || identity.isBlank() || password.isBlank() || confirm.isBlank() -> if (isBn) "সব ঘর পূরণ করুন।" else "Please fill all fields."
                    password.length < 8 -> if (isBn) "পাসওয়ার্ড কমপক্ষে ৮ অক্ষরের হতে হবে।" else "Password must be at least 8 characters."
                    password != confirm -> if (isBn) "পাসওয়ার্ড মিলছে না।" else "Passwords do not match."
                    else -> { onRegisterUnavailable(); if (isBn) "নিবন্ধন ব্যাকএন্ড এখনো সংযুক্ত নয়।" else "Registration backend is not configured." }
                }
            }) { Text(if (isBn) "নিবন্ধন" else "Register") }
            message?.let { Text(it, color = if (it.contains("backend") || it.contains("ব্যাকএন্ড") || it.contains("সংযুক্ত")) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.error) }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
fun AdminLoginScreen(isBn: Boolean, onLoginUnavailable: () -> Unit, onBack: () -> Unit) {
    var identity by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }

    ScreenScaffold(title = if (isBn) "অ্যাডমিন লগইন" else "Admin Login", onBack = onBack) {
        Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedTextField(value = identity, onValueChange = { identity = it; message = null }, modifier = Modifier.fillMaxWidth(), label = { Text(if (isBn) "অ্যাডমিন ইমেইল বা ফোন" else "Admin email or phone") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email), singleLine = true)
            OutlinedTextField(value = password, onValueChange = { password = it; message = null }, modifier = Modifier.fillMaxWidth(), label = { Text(if (isBn) "পাসওয়ার্ড" else "Password") }, singleLine = true, visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password), trailingIcon = { IconButton(onClick = { passwordVisible = !passwordVisible }) { Icon(if (passwordVisible) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility, contentDescription = if (passwordVisible) "Hide password" else "Show password") } })
            Button(modifier = Modifier.fillMaxWidth(), onClick = {
                message = when {
                    identity.isBlank() || password.isBlank() -> if (isBn) "সব ঘর পূরণ করুন।" else "Please fill all fields."
                    password.length < 8 -> if (isBn) "পাসওয়ার্ড কমপক্ষে ৮ অক্ষরের হতে হবে।" else "Password must be at least 8 characters."
                    else -> { onLoginUnavailable(); if (isBn) "নিরাপদ অ্যাডমিন ব্যাকএন্ড এখনো সংযুক্ত নয়।" else "Secure admin backend is not configured." }
                }
            }) { Text(if (isBn) "নিরাপদ লগইন" else "Secure login") }
            message?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            Text(if (isBn) "এই স্ক্রিন কোনো ভূমিকা বা প্রশাসনিক অধিকার দেয় না।" else "This screen does not grant any role or administrative privilege.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
