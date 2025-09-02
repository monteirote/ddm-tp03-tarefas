package com.unisanta.tp03_parte2

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class TarefaAdapter(
    private val tarefas: MutableList<Tarefa>,
    private val aoCompletarTarefa: (Tarefa, Int) -> Unit
) : RecyclerView.Adapter<TarefaAdapter.TaskViewHolder>() {

    class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tituloTextView: TextView = itemView.findViewById(R.id.textViewTitle)
        val descricaoTextView: TextView = itemView.findViewById(R.id.textViewDescription)
        val completarButton: Button = itemView.findViewById(R.id.buttonComplete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.tarefa_item, parent, false)
        return TaskViewHolder(view)
    }

    override fun getItemCount(): Int = tarefas.size

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val tarefa = tarefas[position]

        holder.tituloTextView.text = tarefa.titulo
        holder.descricaoTextView.text = tarefa.descricao

        atualizarAparencia(holder, tarefa)

        holder.completarButton.setOnClickListener {
            aoCompletarTarefa(tarefa, position)
        }
    }

    private fun atualizarAparencia(holder: TaskViewHolder, tarefa: Tarefa) {
        if (tarefa.estaFeita) {
            holder.tituloTextView.paintFlags = holder.tituloTextView.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            holder.descricaoTextView.paintFlags = holder.descricaoTextView.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            holder.completarButton.text = "Desfazer"
            val corConcluida = ContextCompat.getColor(holder.itemView.context, android.R.color.darker_gray)
            holder.tituloTextView.setTextColor(corConcluida)
        } else {
            holder.tituloTextView.paintFlags = holder.tituloTextView.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            holder.descricaoTextView.paintFlags = holder.descricaoTextView.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            holder.completarButton.text = "Concluir"

            val attrs = intArrayOf(android.R.attr.textColorPrimary)
            val typedArray = holder.itemView.context.obtainStyledAttributes(attrs)
            val corPadrao = typedArray.getColor(0, 0)
            typedArray.recycle()
            holder.tituloTextView.setTextColor(corPadrao)
        }
    }

    fun adicionarTarefa(tarefa: Tarefa) {
        tarefas.add(tarefa)
        notifyItemInserted(tarefas.size - 1)
    }
}
