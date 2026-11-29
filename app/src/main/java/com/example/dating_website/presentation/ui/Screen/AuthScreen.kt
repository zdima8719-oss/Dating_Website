package com.example.dating_website.presentation.ui.Screen



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Password
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.Visibility
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dating_website.presentation.ViewModel.AuthState
import com.example.dating_website.presentation.ViewModel.AuthViewModel


@Composable
fun AuthScreen(
    authViewModel: AuthViewModel= viewModel(),
    onAuthSuccess: () -> Unit,
    onRegisterProfile:()->Unit// Коллбэк для перехода на главный экран
    ){
    var login by remember { mutableStateOf("")}
    var password by remember { mutableStateOf("") }
    var isPasswordVisible by remember { mutableStateOf(false) }
    var isLoginMode by remember { mutableStateOf(true) }//true-вход / false -регистрация

    val state by authViewModel.state.collectAsState()

    LaunchedEffect(state){
        if(state is AuthState.Success && isLoginMode)
            onAuthSuccess()
        if(state is AuthState.Success && !isLoginMode)
            onRegisterProfile()
    }

    val gradient=Brush.verticalGradient(
        colors = listOf(Color(0xFF380625),Color(0xFF680724))
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient),
        contentAlignment=Alignment.Center) {
        Column (modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally)
        {
            Icon(
                imageVector = Icons.Default.Favorite,
                contentDescription = null,
                tint=Color.Red,
                modifier = Modifier.size(64.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text=if(isLoginMode) "Добро пожаловать!" else "Создать аккаунт",
                color=Color.White,
                fontSize=28.sp,
                fontWeight=FontWeight.Bold
            )
            Text(
                text = if (isLoginMode) "Войдите, чтобы найти любовь" else "Зарегистрируйтесь, чтобы начать",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 14.sp,
                textAlign = TextAlign.Center

            )
            Spacer(modifier = Modifier.height(32.dp))

            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.1f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column (
                    modifier = Modifier
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ){ OutlinedTextField(
                    value = login,
                    onValueChange = { login = it },
                    label = { Text("Логин") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = Color.Green,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                        focusedLabelColor = Color.White,
                        unfocusedLabelColor = Color.White.copy(alpha = 0.7f),
                        cursorColor = Color.White
                    )
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Пароль") },
                        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null)},
                        trailingIcon = {
                            IconButton(onClick = {isPasswordVisible=!isPasswordVisible}) {
                                Icon(
                                    imageVector = if(isPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                    contentDescription = null
                                )
                            }
                        },
                        visualTransformation = if(isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = Color.Green,
                            unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                            focusedLabelColor = Color.White,
                            unfocusedLabelColor = Color.White.copy(alpha = 0.7f),
                            cursorColor = Color.White
                        )


                    )
                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = {
                            if(isLoginMode){
                                authViewModel.onEnterClick(login, password)
                            }
                            else{
                                authViewModel.onRegisterClick(login, password)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFA50027),
                            contentColor = Color.White
                        ),
                        enabled = state !is AuthState.Loading
                    ) {
                        if (state is AuthState.Loading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                color = Color(0xFF4A3AFF),
                                strokeWidth = 2.dp
                            )
                        }else{
                            Text(
                                text = if (isLoginMode) "Войти" else "Зарегистрироваться",
                                fontWeight = FontWeight.Bold,
                                fontSize = (20.sp)
                            )
                        }
                    }

                    if(state is AuthState.Error){
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = (state as AuthState.Error).message,
                            color = Color(0xFFFF6B6B),
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center
                        )

                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))

            TextButton(
                onClick = {
                    isLoginMode =!isLoginMode
                }
            ) {
                Text(
                    text = if (isLoginMode) "Нет аккаунта? Зарегистрироваться" else "Уже есть аккаунт? Войти",
                    color = Color.White,
                    fontSize = 14.sp
                    )
            }

        }
    }
}
