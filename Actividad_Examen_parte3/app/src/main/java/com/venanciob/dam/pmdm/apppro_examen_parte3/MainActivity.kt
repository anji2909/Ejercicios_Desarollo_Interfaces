package com.venanciob.dam.pmdm.apppro_examen_parte3


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.venanciob.dam.pmdm.apppro_examen_parte3.navigation.GelatoApp
import com.venanciob.dam.pmdm.apppro_examen_parte3.ui.theme.GelatoDiAnjiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
<<<<<<< HEAD
            GelatoDiAnjiTheme {
                GelatoApp()
=======
            AnjiTheme() {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    Box(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                    ) {

                        pantallaPrincipal()



                    }


                }
>>>>>>> 5110432 (estructura inicial del repositorio de Interfaces)
            }
        }
    }
}