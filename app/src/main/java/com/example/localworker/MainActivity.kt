package com.example.localworker

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.google.firebase.database.*

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            var currentScreen by remember {
                mutableStateOf("login")
            }

            var isKannada by remember {
                mutableStateOf(false)
            }

            Surface(
                modifier = Modifier.fillMaxSize()
            ) {

                when (currentScreen) {

                    "login" -> {

                        LoginScreen(
                            isKannada = isKannada,

                            onLanguageChange = {
                                isKannada = it
                            },

                            onWorkerLogin = {
                                currentScreen = "worker"
                            },

                            onUserLogin = {
                                currentScreen = "user"
                            }
                        )
                    }

                    "worker" -> {
                        WorkerRegistrationScreen(
                            isKannada = isKannada
                        )
                    }

                    "user" -> {
                        UserWorkerListScreen(
                            isKannada = isKannada
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LoginScreen(
    isKannada: Boolean,
    onLanguageChange: (Boolean) -> Unit,
    onWorkerLogin: () -> Unit,
    onUserLogin: () -> Unit
) {

    var phone by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text =
                if (isKannada)
                    "ಲೋಕಲ್ ವರ್ಕರ್ ಆಪ್"
                else
                    "Local Worker App",

            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                if (isKannada)
                    "ಕನ್ನಡ"
                else
                    "Kannada"
            )

            Switch(
                checked = isKannada,
                onCheckedChange = {
                    onLanguageChange(it)
                }
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = phone,
            onValueChange = {
                phone = it
            },

            label = {
                Text(
                    if (isKannada)
                        "ಫೋನ್ ಸಂಖ್ಯೆ"
                    else
                        "Phone Number"
                )
            },

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                onWorkerLogin()
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                if (isKannada)
                    "ಕಾರ್ಮಿಕ ಲಾಗಿನ್"
                else
                    "Worker Login"
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                onUserLogin()
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                if (isKannada)
                    "ಬಳಕೆದಾರ ಲಾಗಿನ್"
                else
                    "User Login"
            )
        }
    }
}

@Composable
fun WorkerRegistrationScreen(
    isKannada: Boolean
) {

    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var skill by remember { mutableStateOf("") }
    var area by remember { mutableStateOf("") }
    var rate by remember { mutableStateOf("") }
    var rating by remember { mutableStateOf("") }
    var experience by remember { mutableStateOf("") }
    var imageUrl by remember { mutableStateOf("") }
    var available by remember { mutableStateOf(false) }

    val database = FirebaseDatabase.getInstance().reference
    val context = LocalContext.current
    val activity = context as android.app.Activity

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        item {

            Text(
                text =
                    if (isKannada)
                        "ಕಾರ್ಮಿಕರ ನೋಂದಣಿ"
                    else
                        "Worker Registration",

                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = {
                    Text(
                        if (isKannada) "ಹೆಸರು"
                        else "Name"
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = {
                    Text(
                        if (isKannada) "ಫೋನ್ ಸಂಖ್ಯೆ"
                        else "Phone Number"
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = skill,
                onValueChange = { skill = it },
                label = {
                    Text(
                        if (isKannada) "ಕೆಲಸದ ಕೌಶಲ್ಯ"
                        else "Skill"
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = area,
                onValueChange = { area = it },
                label = {
                    Text(
                        if (isKannada) "ಪ್ರದೇಶ"
                        else "Area"
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = rate,
                onValueChange = { rate = it },
                label = {
                    Text(
                        if (isKannada) "ದಿನಸಿ ವೇತನ"
                        else "Daily Rate"
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = rating,
                onValueChange = { rating = it },
                label = {
                    Text(
                        if (isKannada) "ರೇಟಿಂಗ್"
                        else "Rating"
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = experience,
                onValueChange = { experience = it },
                label = {
                    Text(
                        if (isKannada) "ಅನುಭವ"
                        else "Experience"
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = imageUrl,
                onValueChange = { imageUrl = it },
                label = {
                    Text(
                        if (isKannada) "ಫೋಟೋ URL"
                        else "Photo URL"
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    if (isKannada)
                        "ಲಭ್ಯವಿದೆ"
                    else
                        "Available"
                )

                Switch(
                    checked = available,
                    onCheckedChange = {
                        available = it
                    }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {

                    val workerId =
                        database.child("workers").push().key!!

                    val worker = Worker(
                        workerId,
                        name,
                        phone,
                        skill,
                        area,
                        rate,
                        rating,
                        experience,
                        imageUrl,
                        available
                    )

                    database.child("workers")
                        .child(workerId)
                        .setValue(worker)

                    Toast.makeText(
                        context,
                        if (isKannada)
                            "ಕಾರ್ಮಿಕರನ್ನು ಉಳಿಸಲಾಗಿದೆ"
                        else
                            "Worker Saved Successfully",
                        Toast.LENGTH_SHORT
                    ).show()
                },

                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    if (isKannada)
                        "ಉಳಿಸಿ"
                    else
                        "Save Worker"
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    activity.finish()
                },
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    if (isKannada)
                        "ಹಿಂದೆ ಹೋಗಿ"
                    else
                        "Back"
                )
            }
        }
    }
}

@Composable
fun UserWorkerListScreen(
    isKannada: Boolean
) {

    var searchText by remember {
        mutableStateOf("")
    }

    val database = FirebaseDatabase.getInstance().reference
    val context = LocalContext.current
    val activity = context as android.app.Activity

    val workerList = remember {
        mutableStateListOf<Worker>()
    }

    LaunchedEffect(Unit) {

        database.child("workers")
            .addValueEventListener(object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    workerList.clear()

                    for (workerSnapshot in snapshot.children) {

                        val worker =
                            workerSnapshot.getValue(Worker::class.java)

                        if (worker != null) {
                            workerList.add(worker)
                        }
                    }
                }

                override fun onCancelled(error: DatabaseError) {

                }
            })
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text =
                if (isKannada)
                    "ಲಭ್ಯವಿರುವ ಕಾರ್ಮಿಕರು"
                else
                    "Available Workers",

            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = searchText,
            onValueChange = {
                searchText = it
            },

            label = {
                Text(
                    if (isKannada)
                        "ಹೆಸರು / ಕೆಲಸ / ಪ್ರದೇಶ ಹುಡುಕಿ"
                    else
                        "Search Name / Skill / Area"
                )
            },

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {

            items(
                workerList.filter {

                    it.name.contains(searchText, true) ||
                            it.skill.contains(searchText, true) ||
                            it.area.contains(searchText, true)
                }
            ) { worker ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {

                        AsyncImage(
                            model = worker.imageUrl,
                            contentDescription = "Worker Image",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text("Name: ${worker.name}")
                        Text("Phone: ${worker.phone}")
                        Text("Skill: ${worker.skill}")
                        Text("Area: ${worker.area}")
                        Text("Rate: ₹${worker.rate}")
                        Text("Rating: ${worker.rating}")
                        Text("Experience: ${worker.experience}")

                        Spacer(modifier = Modifier.height(10.dp))

                        Button(
                            onClick = {

                                val intent = Intent(
                                    Intent.ACTION_DIAL,
                                    Uri.parse("tel:${worker.phone}")
                                )

                                context.startActivity(intent)
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {

                            Text(
                                if (isKannada)
                                    "ಕರೆ ಮಾಡಿ"
                                else
                                    "Call Worker"
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                activity.finish()
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                if (isKannada)
                    "ಹಿಂದೆ ಹೋಗಿ"
                else
                    "Back"
            )
        }
    }
}