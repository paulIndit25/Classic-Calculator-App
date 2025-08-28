package com.paul.classiccalculator

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import net.objecthunter.exp4j.ExpressionBuilder
import org.mozilla.javascript.Context
import org.mozilla.javascript.Scriptable

class CalViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(CalUiState())
    val uiState: StateFlow<CalUiState> = _uiState.asStateFlow()

    fun onButtonClick(symbol: String){
        when(symbol){
            "AC" -> {
                _uiState.update{currentState ->
                    currentState.copy(computationField ="", resultField = "")
                }
            }
            "clean" -> {
                val currentExpression=_uiState.value.computationField
                if(currentExpression.isNotEmpty()){
                    _uiState.update { currentState ->
                        currentState.copy(computationField = currentExpression.dropLast(1))
                    }
                }

            }
            "=" -> {
                val expression=_uiState.value.computationField
                val result=calculateResult(expression)
                _uiState.update { currentState ->
                    currentState.copy(resultField = result.toString())
                }
            }
            else -> {
                val newExpression=_uiState.value.computationField+symbol
                _uiState.update { currentState ->
                    currentState.copy(computationField=newExpression)
                }
            }
        }
    }

    fun calculateResult(equation : String) : String{
        val context : Context = Context.enter()
        context.optimizationLevel = -1
        val scriptable : Scriptable = context.initStandardObjects()
        var finalResult = context.evaluateString(scriptable,equation,"Javascript",1,null).toString()
        if(finalResult.endsWith(".0")){
            finalResult = finalResult.replace(".0","")
        }
        return finalResult
    }

    fun toggleTheme() {
        _uiState.update { currentState ->
            currentState.copy(darkMode = !currentState.darkMode)
        }
    }




}






































