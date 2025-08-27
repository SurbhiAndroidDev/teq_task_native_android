import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.android_app.R
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

class Draweractivity : AppCompatActivity() {
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_draweractivity)

        // Initialize the DrawerLayout and NavigationView
        drawerLayout = findViewById(R.id.drawer_layout)
        navigationView = findViewById(R.id.navigation_view)

        // Here you would add code to handle navigation item clicks
        // For example:
        // navigationView.setNavigationItemSelectedListener { menuItem ->
        //     when (menuItem.itemId) {
        //         R.id.nav_payment -> {
        //             // Handle payment click
        //             true
        //         }
        //         // Add other menu items here
        //         else -> false
        //     }
        // }
    }
}
