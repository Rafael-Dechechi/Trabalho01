package com.example.trabalho01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
//import androidx.compose.material.icons.filled.Upload
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.trabalho01.ui.theme.Trabalho01Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Trabalho01Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF0F0F0F) // fundo escuro
                ) {
                    TelaYoutubeConfig()
                }
            }
        }
    }
}

@Composable
fun TelaYoutubeConfig() {
    Row(modifier = Modifier.fillMaxSize()) {
        // MENU LATERAL
        Column(
            modifier = Modifier
                .width(200.dp)
                .fillMaxHeight()
                .background(Color(0xFF1C1C1C))
                .padding(16.dp)
        ) {
            Text(
                text = "Configurações",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            Text("Conta", color = Color.White, fontSize = 14.sp, modifier = Modifier.padding(6.dp))
            Text("Notificações", color = Color.LightGray, fontSize = 14.sp, modifier = Modifier.padding(6.dp))
            Text("Reprodução e desempenho", color = Color.LightGray, fontSize = 14.sp, modifier = Modifier.padding(6.dp))
            Text("Privacidade", color = Color.LightGray, fontSize = 14.sp, modifier = Modifier.padding(6.dp))
            Text("Apps conectados", color = Color.LightGray, fontSize = 14.sp, modifier = Modifier.padding(6.dp))
            Text("Faturamento e pagamentos", color = Color.LightGray, fontSize = 14.sp, modifier = Modifier.padding(6.dp))
            Text("Configurações avançadas", color = Color.LightGray, fontSize = 14.sp, modifier = Modifier.padding(6.dp))
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .padding(16.dp)
        ) {
            // TOPO COM ÍCONES
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Pesquisar",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp).padding(end = 16.dp)
                )
                Icon(
                    imageVector = Icons.Filled.AddCircle,
                    contentDescription = "Upload",
                    tint = Color.White,
                    modifier = Modifier
                        .size(24.dp)
                        .padding(end = 16.dp)
                )
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = "Notificações",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp).padding(end = 16.dp)
                )
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(Color.Gray),
                    contentAlignment = Alignment.Center
                ) {
                    Text("R", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // BLOCO PRINCIPAL
            Text(
                text = "Conta",
                fontSize = 20.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            Text(
                text = "Escolha como quer aparecer e o que será exibido para você no YouTube",
                fontSize = 16.sp,
                color = Color.White,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = "Conectado como rafael",
                fontSize = 14.sp,
                color = Color.LightGray,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Divider(color = Color.Gray.copy(alpha = 0.5f))

            Text(
                text = "Seu canal do YouTube",
                fontSize = 18.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
            )
            Text(
                text = "Esta é sua presença pública no YouTube. É preciso ter um canal para enviar seus próprios vídeos, fazer comentários ou criar playlists.",
                fontSize = 14.sp,
                color = Color.LightGray,
                lineHeight = 18.sp,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            Text(
                text = "Criar um canal",
                fontSize = 14.sp,
                color = Color(0xFF3EA6FF),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Divider(color = Color.Gray.copy(alpha = 0.5f))

            Text(
                text = "Sua conta",
                fontSize = 18.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
            )
            Text(
                text = "Você faz login no YouTube com sua Conta do Google",
                fontSize = 14.sp,
                color = Color.LightGray,
                lineHeight = 18.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TelaYoutubeConfigPreview() {
    Trabalho01Theme {
        TelaYoutubeConfig()
    }
}
