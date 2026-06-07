package com.example.listapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.listapp.ui.theme.ListAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ListAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ListApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
data class Task(val text: String, val isDone: Boolean = false)

@Composable
fun ListApp(modifier: Modifier = Modifier) {
    var newTaskText by remember { mutableStateOf("") }
    val tasks = remember { mutableStateListOf<Task>() }


    Column(modifier = modifier.padding(16.dp)) {
        TextField(
            value = newTaskText,
            onValueChange = {newTaskText = it}



        )

        Button(
            onClick = {
                if (newTaskText.isNotBlank()) {
                    tasks.add(Task(newTaskText))
                    newTaskText = ""
                }
            }
        ) {
            Text("Add")
        }

        LazyColumn() {
            itemsIndexed(tasks) { index, task ->
                Row {
                    Text(task.text,
                        style = TextStyle(
                            textDecoration =  if (task.isDone) TextDecoration.LineThrough else
                                TextDecoration.None,
                            color = if (task.isDone) Color.Gray else Color.Unspecified
                        ),
                        modifier = Modifier.weight(1f).clickable {
                            tasks[index] = task.copy(isDone = !task.isDone)



                        },


                        )
                    Button(onClick = {tasks.removeAt(index)}) {
                        Text("Delete")
                    }

                }

            }

        }

    }



}
