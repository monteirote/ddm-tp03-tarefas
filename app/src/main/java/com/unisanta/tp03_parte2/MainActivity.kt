package com.unisanta.tp03_parte2

import android.os.Bundle
import android.widget.EditText
import android.widget.LinearLayout
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var taskAdapter: TarefaAdapter
    private val listaDeTarefas = mutableListOf<Tarefa>()
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerViewTasks)
        val fab: FloatingActionButton = findViewById(R.id.fabAddTask)

        configurarRecyclerView()

        fab.setOnClickListener {
            mostrarDialogoAdicionarTarefa()
        }
    }

    private fun configurarRecyclerView() {
        taskAdapter = TarefaAdapter(listaDeTarefas) { tarefa, posicao ->
            tarefa.estaFeita = !tarefa.estaFeita
            taskAdapter.notifyItemChanged(posicao)
        }
        recyclerView.adapter = taskAdapter
        recyclerView.layoutManager = LinearLayoutManager(this)
    }

    private fun mostrarDialogoAdicionarTarefa() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Adicionar Nova Tarefa")

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        val padding = (16 * resources.displayMetrics.density).toInt()
        layout.setPadding(padding, padding, padding, padding)

        val tituloInput = EditText(this)
        tituloInput.hint = "Título da Tarefa"
        layout.addView(tituloInput)

        val descricaoInput = EditText(this)
        descricaoInput.hint = "Descrição"
        layout.addView(descricaoInput)

        builder.setView(layout)

        builder.setPositiveButton("Confirmar") { _, _ ->
            val titulo = tituloInput.text.toString().trim()
            val descricao = descricaoInput.text.toString().trim()

            if (titulo.isNotEmpty()) {
                val novaTarefa = Tarefa(titulo, descricao)
                taskAdapter.adicionarTarefa(novaTarefa)
                recyclerView.scrollToPosition(taskAdapter.itemCount - 1)
            }
        }
        builder.setNegativeButton("Cancelar", null)

        builder.create().show()
    }
}

