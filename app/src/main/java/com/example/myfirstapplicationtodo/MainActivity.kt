package com.example.myfirstapplicationtodo

import android.os.Bundle
import android.os.FileUtils
import android.util.Log.*
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.io.File
import java.io.IOException
import java.nio.charset.Charset



class MainActivity : AppCompatActivity() {
       var ListOfTasks = mutableListOf<String>()
       lateinit var adapter: TaskItemAdapter
       override fun onCreate(savedInstanceState: Bundle?) {
           super.onCreate(savedInstanceState)
           enableEdgeToEdge()
           setContentView(R.layout.activity_main)

           var onLongClickListener = object : TaskItemAdapter.OnLongClickListener {
               override fun onItemLonCliked(position: Int) {
                   //1 remove the item from de list
                   ListOfTasks.removeAt(position)
                   saveItems()
                   //2-notify the adapter that our data set has changed
                   adapter.notifyDataSetChanged()
               }

           }

           //Let 's detect when the user clicks on the add button
//        findViewById<Button>(R.id.button).setOnClickListener {
//           //code in here is going to be executed when the user clicks on a button
//            Log.i("caren ","user clicked on button ")
//
//        }

           ListOfTasks.add("Do Laundry")
           ListOfTasks.add("Go for a walk ")


           loadItems()
           //look up recyclerview in layout
           val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
           // Create adapter passing in the sample user data
           adapter = TaskItemAdapter(ListOfTasks, onLongClickListener)
           // // Attach the adapter to the recyclerview to populate items
           recyclerView.adapter = adapter
           // Set layout manager to position the items
           recyclerView.layoutManager = LinearLayoutManager(this)


           //set up the button and input field, so that the user can enter a task and add it to the list
           val inputTexField = findViewById<EditText>(R.id.addTaskField)
           //Get a reference to the button

           //Set than set on OnClickListener
           findViewById<Button>(R.id.button).setOnClickListener {
               //1-Go the text the user has inputted into @+id/addTaskField
               //val userInputtedTask=findViewById<EditText>(R.id.addTaskField).text.toString()
               val userInputtedTask = inputTexField.text.toString()
               //2-Add the string to our list of task
               ListOfTasks.add(userInputtedTask)
               // notify the adapter that our data has been
               adapter.notifyItemInserted(ListOfTasks.size - 1)
               // 3 Reset text field
               //findViewById<EditText>(R.id.addTaskField).setText("")
               inputTexField.setText("")
           }

       }
       // save the data that the user has inputted

       //Save by writing and reading

       //create a method to get the file we need
       // get the file we need
       fun getdataFile(): File {
           //Every line is going to represent a specific task in our list of task
           return File(filesDir, "data.txt")

       }

       //load the items by reading every line data file
       fun loadItems() {
           try {
               ListOfTasks= FileUtils.ReadLines (getdataFile(), Charset.defaultCharset())
           } catch (ioException: IOException){
               ioException.printStackTrace()
           }

       }

       //Save items by writing then into our data file
       fun saveItems() {
           try {

               FileUtils.WriteLines (getdataFile(),ListOfTasks)
           }catch (ioException: IOException){
            ioException.printStackTrace()

           }


       }
   }

