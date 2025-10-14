package edu.temple.dicethrow

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import kotlin.random.Random

class DieFragment : Fragment() {

    val DIESIDE = "sidenumber"
    val ROLLEDNUM = "rollednumber"

    lateinit var dieTextView: TextView

    var dieSides: Int = 6

    var myRoll = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // previously existing Bundle state (savedInstanceState)
        savedInstanceState?.let {
            it.getInt(ROLLEDNUM).run {
                myRoll = this
            }
        }

        // start-up state
        arguments?.let {
            it.getInt(DIESIDE).run {
                dieSides = this
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_die, container, false).apply {
            dieTextView = findViewById(R.id.dieTextView)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if (myRoll == 0)
            rollDie()
        else
            updateView(myRoll)

    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(ROLLEDNUM, myRoll)
    }

    fun rollDie() {
        myRoll = (Random.nextInt(dieSides) + 1)
        updateView(myRoll)
    }

    private fun updateView(value: Int) {
        dieTextView.text = value.toString()
    }

    // factory method: creates a Bundle that contains an Int -> set as the "arguments" property of DieFragment
    companion object {
        fun newInstance(sides: Int) = DieFragment().apply {
            arguments = Bundle().apply {
                putInt(DIESIDE, sides)
            }
        }
    }
}