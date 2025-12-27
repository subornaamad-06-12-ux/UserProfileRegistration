package com.example.job2

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.job2.R.id.profileCountText
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ProfileListActivity : AppCompatActivity() {

    private lateinit var profileViewModel: UserProfileViewModel
    private lateinit var profileAdapter: ProfileAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profilelist)

        profileViewModel = ViewModelProvider(this)[UserProfileViewModel::class.java]

        val recyclerView = findViewById<RecyclerView>(R.id.profileRecyclerView)
        val profileCountText = findViewById<TextView>(profileCountText)
        val addProfileBtn = findViewById<FloatingActionButton>(R.id.addProfileBtn)

        profileAdapter = ProfileAdapter()
        recyclerView.adapter = profileAdapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        profileViewModel.getUserProfiles().observe(this) { profiles ->
            profileAdapter.submitList(profiles)
            profileCountText.text = "Total Profiles: ${profiles.size}"
        }

        profileAdapter.setOnItemClickListener { userProfile ->
            val intent = Intent(this, ProfileDetailActivity::class.java)
            intent.putExtra("USER_PROFILE", userProfile)
            startActivity(intent)
        }

        profileAdapter.setOnDeleteClickListener { userProfile ->
            profileViewModel.deleteUserProfile(userProfile)
        }

        profileAdapter.setOnUpdateClickListener { userProfile ->
            val intent = Intent(this, UpdateProfileActivity::class.java)
            intent.putExtra("USER_PROFILE", userProfile)
            startActivity(intent)
        }

        addProfileBtn.setOnClickListener {
            startActivity(Intent(this, AddProfileActivity::class.java))
        }
    }
}
