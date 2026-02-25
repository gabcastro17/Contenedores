package me.gabrielacastro.contenedores

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import me.gabrielacastro.contenedores.ui.theme.ContenedoresTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

        }
    }
}
    @Composable
    @Preview(showSystemUi = true)
    fun ContentScreen(){
        Column(
            modifier = Modifier.background(Color.Gray).padding(18.dp).fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally) {

            Row(
                modifier = Modifier.background(Color.Cyan).fillMaxWidth().padding(18.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Inicio", modifier = Modifier.background(Color.Yellow).padding(18.dp))
                Text("Perfil", modifier = Modifier.background(Color.Blue).padding(18.dp))
                Text("Configuracion", modifier = Modifier.background(Color.Red).padding(18.dp))
            }
            Text(text = "gaby", modifier = Modifier.background(Color.Yellow).padding(18.dp))
            Text(text = "gaby", modifier = Modifier.background(Color.Yellow).padding(18.dp))
            Text(text = "gaby", modifier = Modifier.background(Color.Yellow).padding(18.dp))

        }


    }
@Composable
@Preview(showSystemUi = true)
    fun actividadclase() {


        Column(
            modifier = Modifier.fillMaxWidth().fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center

        )

        {
            val painter = painterResource(R.drawable.chulito)
            Image(
                painter = painter, contentDescription = null,
                modifier = Modifier.width(200.dp).clip(CircleShape).height(200.dp))
            Text(text = "Tareas completadas", fontSize = 20.sp)
            Text(text = "Bien hecho", fontSize = 15.sp)
        }
}
@Composable
@Preview(showSystemUi = true)
fun actividadclase2(){

}



