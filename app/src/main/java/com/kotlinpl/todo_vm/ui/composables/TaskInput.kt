package com.kotlinpl.todo_vm.ui.composables

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun TaskInput(
    textInput: String,
    onValueChange: (String) -> Unit,
    onSubmit: (String) -> Unit,
    modifier: Modifier = Modifier
) {

    TextField(
        value = textInput,
        onValueChange = { input: String ->
            onValueChange(input)
        },
        modifier = modifier,
        trailingIcon = {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Search Icon",
                modifier = Modifier
                    .clickable(
                        onClick = {
                            onSubmit(textInput)
                        }
                    )
            )
        }
    )
}

@Preview
@Composable
fun TaskInputPreview() {
    var input by remember { mutableStateOf("") }

    TaskInput(
        textInput = input,
        onValueChange = { userInput ->
            input = userInput
        },
        onSubmit = { input ->
            Log.d("Preview", input)
        }
    )
}

