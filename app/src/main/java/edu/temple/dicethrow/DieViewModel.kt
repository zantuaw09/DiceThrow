package edu.temple.dicethrow

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlin.random.Random

class DieViewModel : ViewModel() {

    private var dieSides = 6
    private var myRoll : MutableLiveData<Int> = MutableLiveData()

    fun setSides(numSides: Int) {
        if (numSides > 0)
            dieSides = numSides
    }

    fun rollDie() {
        myRoll.value = (Random.nextInt(dieSides) + 1)
    }

    fun getMyRoll() : LiveData<Int> {
        return myRoll
    }
}