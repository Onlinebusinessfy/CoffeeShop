package com.example.coffeeshop

import android.R
import android.annotation.SuppressLint
import android.graphics.Paint
import android.os.Bundle
import android.text.Layout
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.Alignment.Companion
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.coffeeshop.ui.theme.CoffeeShopTheme
import org.intellij.lang.annotations.JdkConstants

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CoffeeShopTheme {
                CoffeeShop()
            }
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CoffeeShop() {
    val orden = remember { mutableStateListOf<String>() }

    val lattePrecio = 30.0
    val capuchinoPrecio = 20.0
    val americanoPrecio = 15.0

    val latteCantidad = orden.count { it == "Latte" }
    val capuchinoCantidad = orden.count { it == "Capuchino" }
    val americanoCantidad = orden.count { it == "Americano" }

    val total = orden.sumOf {
        when (it) {
            "Latte" -> lattePrecio
            "Capuchino" -> capuchinoPrecio
            "Americano" -> americanoPrecio
            else -> 0.0
        }
    }

    Scaffold(topBar = {
        TopAppBar(title={Text("Special Menu")})
    }){padding ->
        Column(modifier = Modifier
            .padding(padding)
            .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Escoge tu cafe especial",
                style = MaterialTheme.typography.headlineSmall
            )
            Card() {
                Row(modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Column{
                        Text(
                            text = "Latte",
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "$lattePrecio $$"
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        FilledIconButton(
                            onClick = {
                                if (orden.contains("Latte"))
                                    orden.remove("Latte")
                            }
                        ) {
                            Text("-")
                        }
                        Text(
                            text = "$latteCantidad",
                            modifier = Modifier.width(40.dp),
                            textAlign = TextAlign.Center
                        )
                        FilledIconButton(
                            onClick = {
                                orden.add("Latte")
                            }
                        ) {
                            Text("+")
                        }
                    }
                }
            }
            Card() {
                Row(modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Column{
                        Text(
                            text = "Capuchino",
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "$capuchinoPrecio $$"
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        FilledIconButton(
                            onClick = {
                                if (orden.contains("Capuchino"))
                                    orden.remove("Capuchino")
                            }
                        ) {
                            Text("-")
                        }
                        Text(
                            text = "$capuchinoCantidad",
                            modifier = Modifier.width(40.dp),
                            textAlign = TextAlign.Center
                        )
                        FilledIconButton(
                            onClick = {
                                orden.add("Capuchino")
                            }
                        ) {
                            Text("+")
                        }
                    }
                }
            }
            Card() {
                Row(modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Column{
                        Text(
                            text = "Americano",
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "$americanoPrecio $$"
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        FilledIconButton(
                            onClick = {
                                if (orden.contains("Americano"))
                                    orden.remove("Americano")
                            }
                        ) {
                            Text("-")
                        }
                        Text(
                            text = "$americanoCantidad",
                            modifier = Modifier.width(40.dp),
                            textAlign = TextAlign.Center
                        )
                        FilledIconButton(
                            onClick = {
                                orden.add("Americano")
                            }
                        ) {
                            Text("+")
                        }
                    }
                }
            }
            HorizontalDivider()
            Text(
                text = "Resumen del pedido",
                style = MaterialTheme.typography.titleLarge
            )
            if(latteCantidad > 0)
                Row(modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Text(
                        text = "Latte",
                        modifier = Modifier.weight(.1f)
                    )
                    Text(
                        text = "x $latteCantidad",
                        modifier = Modifier.weight(.3f)
                    )
                    Text(
                        text = "$latteCantidad x $${"%.2f".format(lattePrecio)}",
                        modifier = Modifier.weight(.4f)
                    )
                }
            if(capuchinoCantidad > 0)
                Row(modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Text(
                        text = "Capuchino",
                        modifier = Modifier.weight(.1f)
                    )
                    Text(
                        text = "x $capuchinoCantidad",
                        modifier = Modifier.weight(.3f)
                    )
                    Text(
                        text = "$capuchinoCantidad x $${"%.2f".format(capuchinoPrecio)}",
                        modifier = Modifier.weight(.4f)
                    )
                }
            if(americanoCantidad > 0)
                Row(modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Text(
                        text = "Americano",
                        modifier = Modifier.weight(.1f)
                    )
                    Text(
                        text = "x $americanoCantidad",
                        modifier = Modifier.weight(.3f)
                    )
                    Text(
                        text = "$americanoCantidad x $${"%.2f".format(americanoPrecio)}",
                        modifier = Modifier.weight(.4f)
                    )
                }
            HorizontalDivider()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Articluos",
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${orden.size}"
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ){
                Text(
                    text = "Total",
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${"%.2f".format(total)} $$",
                )
            }
            Spacer(
                modifier = Modifier.weight(1f)
            )
            Button(
                onClick = {
                    orden.clear()
                },
                modifier = Modifier.fillMaxSize(),
                enabled = orden.isNotEmpty()
            ) {
                Text("Enviar Orden")
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun CoffeeShopPreview() {
    CoffeeShopTheme() {
        CoffeeShop()
    }
}