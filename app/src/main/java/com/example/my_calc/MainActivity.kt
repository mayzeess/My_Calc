package com.example.my_calc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.my_calc.ui.theme.My_CalcTheme
import androidx.compose.ui.text.TextStyle

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            My_CalcTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CompCalc(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun CompCalc(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "main") {
        composable(route =  "main") {
            CalcMain(navController,
                modifier)
        }
        composable(route = "result/{res}"){ backStackEntry ->
            val res = backStackEntry.arguments?.getString("res") ?: "Ошибка"
            CalcResult(res,navController, modifier)
        }
    }
}


@Composable
fun CalcResult(res: String, navController: NavController,
               modifier: Modifier = Modifier) {
    Column (horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
        modifier = modifier.fillMaxSize())
    {
        Spacer(modifier = Modifier.height(350.dp))
        Text(text = "Результат: $res", fontSize = 24.sp)
        Spacer(modifier = Modifier.height(30.dp))
        Button(onClick = {navController.popBackStack()},
            modifier = Modifier.width(150.dp)
                .height(50.dp), colors =
                ButtonDefaults.buttonColors(containerColor = Color.Red))
        {
            Text(text = "Назад", fontSize = 24.sp)
        }

    }
}

@Composable
fun CalcMain(navController: NavController, modifier: Modifier = Modifier) {
    var op1 by remember { mutableStateOf("") }
    var op2 by remember { mutableStateOf("") }
    var selectedOp by remember { mutableStateOf<String?>(null) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,//все по центру по горизонтали
        verticalArrangement = Arrangement.Top, //элементы идут сверху вниз
        modifier = modifier
            .fillMaxSize()
            .padding(25.dp)//отступ от краёв экрана
    ) {
        Text(text = "Калькулятор", fontSize = 24.sp)
        Spacer(modifier = Modifier.height(100.dp))//расстояние между заголовком и первым TextField


        TextField(value = op1, onValueChange = { op1 = it },
            textStyle = TextStyle(fontSize = 24.sp))

        Text(text = selectedOp ?: " ", fontSize = 24.sp)


        TextField(value = op2, onValueChange = { op2 = it },
            textStyle = TextStyle(fontSize = 24.sp))

        Spacer(modifier = Modifier.height(50.dp))//расстояние между первым и вторым TextField


        Spacer(modifier = Modifier.height(15.dp))//расстояние перед кнопками

        // Контейнер для кнопок (2 ряда по 2 кнопки)
        Column(
            verticalArrangement = Arrangement.spacedBy(20.dp),//расстояние между рядами
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Первый ряд кнопок
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),//расстояние между кнопками в ряду
                modifier = Modifier.fillMaxWidth()
            ) {
                CalcButton("1")
                {
                    if (selectedOp == null) op1 += "1"
                    else op2 += "1"
                }
                CalcButton("2")
                {
                    if (selectedOp == null) op1 += "2"
                    else op2 += "2"
                }
                CalcButton("3")
                {
                    if (selectedOp == null) op1 += "3"
                    else op2 += "3"
                }
                CalcButton("+", color = Color(5, 26, 136, 255))
                {
                    selectedOp = "+"
                }
            }

            //второй ряд кнопок
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),//расстояние МЕЖДУ кнопками в ряду
                modifier = Modifier.fillMaxWidth()
            ) {
                CalcButton("4")
                {
                    if (selectedOp == null) op1 += "4"
                    else op2 += "4"
                }
                CalcButton("5")
                {
                    if (selectedOp == null) op1 += "5"
                    else op2 += "5"
                }
                CalcButton("6")
                {
                    if (selectedOp == null) op1 += "6"
                    else op2 += "6"
                }
                CalcButton("-", color = Color(5, 26, 136, 255))
                {
                    selectedOp = "-"
                }
            }

            //третий ряд кнопок
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),//расстояние между кнопками в ряду
                modifier = Modifier.fillMaxWidth()
            ) {
                CalcButton("7")
                {
                    if (selectedOp == null) op1 += "7"
                    else op2 += "7"
                }
                CalcButton("8")
                {
                    if (selectedOp == null) op1 += "8"
                    else op2 += "8"
                }
                CalcButton("9")
                {
                    if (selectedOp == null) op1 += "9"
                    else op2 += "9"
                }
                CalcButton("*", color = Color(5, 26, 136, 255))
                {
                    selectedOp = "*"
                }
            }

            //четвертый ряд кнопок
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),//расстояние между кнопками в ряду
                modifier = Modifier.fillMaxWidth()
            ) {
                CalcButton("C", color = Color(5, 26, 136, 255))
                {
                    op1 = ""
                    op2 = ""
                    selectedOp = null
                }
                CalcButton("0")
                {
                    if (selectedOp == null) op1 += "0"
                    else op2 += "0"
                }
                CalcButton(".", color = Color(5, 26, 136, 255))
                {
                    if (selectedOp == null && !op1.contains(".")) op1 += "."
                    else if (selectedOp != null && !op2.contains(".")) op2 += "."
                }
                CalcButton("/", color = Color(5, 26, 136, 255))
                {
                    selectedOp = "/"
                }
            }

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.End),//расстояние между кнопками в ряду
            modifier = Modifier.fillMaxWidth()){
            CalcButton("=", modifier = Modifier.width(150.dp)
                .height(80.dp), color = Color(134, 0, 59, 255)
            )
            {
                val res = when (selectedOp) {
                    "+" -> safeCalculate(op1, op2) { a, b -> a + b }
                    "-" -> safeCalculate(op1, op2) { a, b -> a - b }
                    "*" -> safeCalculate(op1, op2) { a, b -> a * b }
                    "/" -> safeCalculate(op1, op2) { a, b -> if (b == 0f) null else a / b }
                    else -> "Ошибка: оператор не выбран"
                }
                navController.navigate("result/$res")
            }
        }
        }
    }
}

@Composable
fun CalcButton(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Color(159, 70, 236, 255),
    onClick: () -> Unit
){
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = color,
            contentColor = Color.White
        ),
        modifier = modifier.then(Modifier.width(80.dp).height(80.dp))
    )
    {Text(text = text, fontSize = 24.sp)}
}

fun safeCalculate(
    op1: String,
    op2: String,
    operation: (Float, Float) -> Float?
): String {
    val a = op1.toFloatOrNull()
    val b = op2.toFloatOrNull()

    return when {
        a == null || b == null -> "Ошибка: некорректный ввод"
        b == 0f -> "Ошибка: деление на 0"
        else -> {
            val result = operation(a, b)
            result?.toString() ?: "Ошибка"
        }
    }
}