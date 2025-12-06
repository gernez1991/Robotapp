
package com.example.robotshop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material3.Surface
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.robotshop.data.AppDatabase
import com.example.robotshop.data.BuyerRepository
import com.example.robotshop.ui.BuyerFormScreen
import com.example.robotshop.ui.BuyerViewModel
import com.example.robotshop.ui.HomeScreen
import com.example.robotshop.ui.theme.RobotShopTheme

class MainActivity : ComponentActivity() {
    @Suppress("UNCHECKED_CAST")
    private fun provideBuyerViewModel(): BuyerViewModel {
        val db = AppDatabase.getInstance(this)
        val repo = BuyerRepository(db.buyerDao())
        return BuyerViewModel(repo)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RobotShopTheme {
                Surface {
                    val nav = rememberNavController()
                    val buyerVm: BuyerViewModel = viewModel(factory = object : ViewModelProvider.Factory {
                        override fun <T : ViewModel> create(modelClass: Class<T>): T {
                            return provideBuyerViewModel() as T
                        }
                    })

                    NavHost(navController = nav, startDestination = "home") {
                        composable("home") {
                            HomeScreen(onAddBuyer = { nav.navigate("buyerForm") })
                        }
                        composable("buyerForm") {
                            BuyerFormScreen(vm = buyerVm, onSaved = { nav.popBackStack() })
                        }
                    }
                }
            }
        }
    }
}
