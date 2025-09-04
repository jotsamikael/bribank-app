package com.example.bribank

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.QuestionAnswer
import androidx.compose.material.icons.filled.QuestionMark
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.bribank.data.repository.RemoteConfigurationRepository
import com.example.bribank.ui.coreservices.duplicata.DuplicatesScreen
import com.example.bribank.ui.coreservices.duplicata.DuplicatesViewModel
import com.example.bribank.ui.coreservices.enrolment.EnrolmentScreen
import com.example.bribank.ui.coreservices.enrolment.EnrolmentViewModel
import com.example.bribank.ui.coreservices.journal.JournalScreen
import com.example.bribank.ui.coreservices.sale.SalesScreen
import com.example.bribank.ui.coreservices.sale.SalesViewModel
import com.example.bribank.ui.coreservices.sale.cardpayment.CardPaymentScreen
import com.example.bribank.ui.coreservices.sale.cardpayment.CardPaymentViewModel
import com.example.bribank.ui.coreservices.sale.qrpayment.QrPayementScreen
import com.example.bribank.ui.coreservices.sale.qrpayment.QrPaymentViewModel
import com.example.bribank.ui.coreservices.sale.qrpayment.generateQRCode.GenerateQRCodeScreen
import com.example.bribank.ui.coreservices.sale.qrpayment.generateQRCode.GenerateQRCodeViewModel
import com.example.bribank.ui.coreservices.sale.qrpayment.scanQRCode.ScanQRCodeScreen
import com.example.bribank.ui.coreservices.sale.qrpayment.scanQRCode.ScanQRCodeViewModel
import com.example.bribank.ui.coreservices.sale.walletpayment.WalletPaymentScreen
import com.example.bribank.ui.coreservices.sale.walletpayment.WalletViewModel
import com.example.bribank.ui.home.HomeScreen
import com.example.bribank.ui.home.HomeViewModel
import com.example.bribank.ui.login.LoginFormScreen
import com.example.bribank.ui.login.LoginFormViewModel
import com.example.bribank.ui.remoteconfiguration.RemoteConfigurationScreen
import com.example.bribank.ui.remoteconfiguration.RemoteConfigurationViewModel
import com.example.bribank.ui.remoteconfiguration.SuccessfulRemoteConfigurationScreen
import com.example.bribank.ui.theme.BribankTheme
import com.example.bribank.ui.theme.primaryLight
import com.example.bribank.utils.Destinations
import com.example.bribank.utils.checkFirstLaunch
import com.example.bribank.utils.checkRemoteConfigExist
import com.example.bribank.domain.model.DrawerMenuItem
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.example.bribank.domain.model.ConnectionStatus
import com.example.bribank.utils.connectionStatus.ConnectionStatusBadge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.LaunchedEffect
import com.example.bribank.ui.components.generalComponents.FooterComposable
import com.example.bribank.ui.coreservices.enrolment.EnrolmentPageSelectionScreen
import com.example.bribank.ui.coreservices.enrolment.enrolmentList.EnrolmentListScreen
import com.example.bribank.ui.coreservices.enrolment.enrolmentList.EnrolmentListViewModel
import com.example.bribank.utils.connectionStatus.ConnectionStatusViewModel
import com.example.bribank.ui.profile.ProfileScreen
import com.example.bribank.ui.profile.ProfileViewModel
import com.example.shop.ui.coreservices.journal.JournalViewModel


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var remoteConfigurationRepository: RemoteConfigurationRepository // Inject the repository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()
        enableEdgeToEdge()
        setContent {
            BribankTheme {

                val navController = rememberNavController()
                // Check if it's the first launch
                //val isFirstLaunch = checkFirstLaunch(this)
                val isFirstLaunch = checkFirstLaunch(this)

                //Check if a remote config is present in db
                val isRemoteConfigExist = checkRemoteConfigExist(remoteConfigurationRepository);

                //val isRemoteConfigExist = true;

                // Set start destination based on whether it's the first launch and remote config exist
                val startDestination = if (isFirstLaunch) {
                    Destinations.RemoteConfigurationScreen.toString()
                } else if (!isFirstLaunch && !isRemoteConfigExist) {
                    Destinations.RemoteConfigurationScreen.toString()

                } else {
                    Destinations.HomeScreen.toString()
                }

                //Navigation
                NavHost(navController = navController, startDestination = startDestination) {

                    //NavGraphBuilder: add the destination to the nav graph
                    composable(route = Destinations.HomeScreen.toString()) {
                        MainUi(navController)
                    }

                    //login screen
                    composable(route = Destinations.LoginScreen.toString()) {
                        val loginFormViewModel: LoginFormViewModel =
                            hiltViewModel()

                        LoginFormScreen(loginFormViewModel, navController)
                    }
                    //remote config screen
                    composable(route = Destinations.RemoteConfigurationScreen.toString()) {
                        val remoteConfigurationViewModel: RemoteConfigurationViewModel =
                            hiltViewModel()

                        RemoteConfigurationScreen(remoteConfigurationViewModel, navController)
                    }

                    /*composable(
                        route = Destinations.ProcessingRemoteConfigurationScreen.toString() + "/{serverIp}/{merchantCode}/{securityKey}",
                        arguments = listOf(

                            navArgument("serverIp") {
                                type = NavType.StringType; defaultValue = ""
                            },
                            navArgument("serverPort") {
                                type = NavType.StringType; defaultValue = ""
                            },
                            navArgument("securityKey") {
                                type = NavType.StringType; defaultValue = ""
                            },

                            )
                    ) { backStackEntry ->
                        val serverIp = backStackEntry.arguments?.getString("serverIp", "")
                        val serverPort = backStackEntry.arguments?.getString("serverPort", "")
                        val securityKey = backStackEntry.arguments?.getString("securityKey", "")
                        val procesingRemoteConfigurationViewModel: ProcesingRemoteConfigurationViewModel =
                            hiltViewModel()

                        ProcesingRemoteConfigurationScreen(
                            procesingRemoteConfigurationViewModel,
                            navController,
                            serverIp!!,
                            serverPort?.toInt()!!,
                            securityKey!!
                        )
                    }*/

                    //successful config screen
                    composable(route = Destinations.SuccessfulRemoteConfigurationScreen.toString()) {
                        SuccessfulRemoteConfigurationScreen(navController)
                    }

                    //enrolment  selection screen
                    composable(route = Destinations.EnrolmentPageSelectionScreen.toString()) {
                        EnrolmentPageSelectionScreen(navController)
                    }

                    //enrolment  screen
                    composable(route = Destinations.EnrolmentScreen.toString()) {
                        val enrolmentViewModel: EnrolmentViewModel = hiltViewModel()
                        EnrolmentScreen(enrolmentViewModel, navController)
                    }

                    //enrolment  screen
                    composable(route = Destinations.EnrolmentListScreen.toString()) {
                        val enrolmentListViewModel: EnrolmentListViewModel = hiltViewModel()
                        EnrolmentListScreen(enrolmentListViewModel, navController)
                    }

                    //sales  screen
                    composable(route = Destinations.SaleScreen.toString()) {
                        val salesViewModel: SalesViewModel = hiltViewModel()
                        SalesScreen(salesViewModel, navController)
                    }

                    //duplicates  screen
                    composable(route = Destinations.DuplicataScreen.toString()) {
                        val duplicatesViewModel: DuplicatesViewModel = hiltViewModel()
                        DuplicatesScreen(duplicatesViewModel, navController)
                    }

                    //journal  screen
                    composable(route = Destinations.JournalScreen.toString()) {
                        val journalViewModel: JournalViewModel = hiltViewModel()
                        JournalScreen(journalViewModel, navController)
                    }

                    //card payment  screen
                    composable(route = Destinations.CardPaymentScreen.toString()) {
                        val cardPaymentViewModel: CardPaymentViewModel = hiltViewModel()
                        CardPaymentScreen(cardPaymentViewModel, navController)
                    }

                    //qr payment  screen
                    composable(route = Destinations.QrPaymentScreen.toString()) {
                        val qrPaymentViewModel: QrPaymentViewModel = hiltViewModel()
                        QrPayementScreen(qrPaymentViewModel, navController)
                    }

                    //scan qr   screen
                    composable(route = Destinations.ScanQRCodeScreen.toString()) {
                        val scanQRCodeViewModel: ScanQRCodeViewModel = hiltViewModel()
                        ScanQRCodeScreen(scanQRCodeViewModel, navController)
                    }

                    //generate qr   screen
                    composable(route = Destinations.GenerateQRCodeScreen.toString()) {
                        val generateQRCodeViewModel : GenerateQRCodeViewModel = hiltViewModel()
                        GenerateQRCodeScreen(generateQRCodeViewModel, navController)
                    }

                    //card payment  screen
                    composable(route = Destinations.WalletPaymentScreen.toString()) {
                        val walletViewModel: WalletViewModel = hiltViewModel()
                        WalletPaymentScreen(walletViewModel, navController)
                    }

                    composable(route = Destinations.ProfileScreen.toString()) {
                        val profileViewModel: ProfileViewModel = hiltViewModel()

                        ProfileScreen(profileViewModel,navController)
                    }


                }


            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainUi(navController: NavController) {

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val homeViewModel: HomeViewModel = hiltViewModel()
    val connectionStatusViewModel: ConnectionStatusViewModel = hiltViewModel()

     // Collect connection status
     val connectionStatus by connectionStatusViewModel.connectionStatus.collectAsState()
    
     // Check connection status periodically
     LaunchedEffect(Unit) {
         connectionStatusViewModel.checkConnectionStatus()
     }

    var selectedItemIndex by rememberSaveable {
        mutableStateOf(0)
    }

    ModalNavigationDrawer(
        drawerContent = {
            ModalDrawerSheet {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp)
                ) {
                    Row(verticalAlignment = Alignment.Bottom) {
                        Image(
                            painter = painterResource(R.drawable.icon), contentDescription = "logo",
                            Modifier.width(25.dp)
                        )
                        Text(
                            text = "Bribank",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = primaryLight
                        )
                    }

                }
                PrepareDrawerMenu().forEachIndexed { index, drawerMenuItem ->
                    NavigationDrawerItem(
                        label = {
                            Text(
                                text = drawerMenuItem.label,
                                style = MaterialTheme.typography.titleMedium
                            )
                        },
                        selected = index == selectedItemIndex,
                        onClick = {
                            //assign index to selected
                            selectedItemIndex = index
                            //move to
                            navController.navigate(drawerMenuItem.destination)
                            //close drawer
                            scope.launch {
                                drawerState.close()
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (index == selectedItemIndex) {
                                    drawerMenuItem.selectedIcon
                                } else {
                                    drawerMenuItem.unselectedIcon
                                }, contentDescription = drawerMenuItem.label
                            )
                        },
                        badge = {
                            drawerMenuItem.badgeCount?.let {
                                Text(text = drawerMenuItem.badgeCount.toString())
                            }
                        }
                    )
                }
            }
        },
        drawerState = drawerState
    ) {
        Scaffold(
            topBar = {
                //top header
                TopAppBar(title = {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 16.dp, top = 8.dp)
                    ) {

                        //logo
                        Row(verticalAlignment = Alignment.Bottom) {
                            Image(
                                painter = painterResource(R.drawable.icon),
                                contentDescription = "logo",
                                Modifier.width(30.dp)
                            )

                            Text(
                                text = stringResource(R.string.app_name),
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = primaryLight
                            )
                        }
                        ConnectionStatusBadge(
                            connectionStatus = connectionStatus,
                            userIcon = Icons.Filled.AccountCircle,
                            onUserIconClick = {
                                if (connectionStatus == ConnectionStatus.AUTHENTICATED) {
                                    navController.navigate(Destinations.ProfileScreen.toString())
                                } else {
                                    navController.navigate(Destinations.LoginScreen.toString())
                                }
                            }
                        )
                    }
                },
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch {
                                drawerState.open()
                            }
                        }) {
                            Icon(imageVector = Icons.Filled.Menu, contentDescription = "menu")

                        }
                    })
            },
             bottomBar = {
                 FooterComposable()
             },
        ) {
            Column(
                modifier = Modifier
                    .padding(it)
                    .fillMaxSize()
                    .background(Color.White)
                    .verticalScroll(
                        rememberScrollState()
                    )
            ) {
                HomeScreen(homeViewModel = homeViewModel, navController)
            }
        }
    }


}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HeaderComponent() {


}

fun PrepareBottomMenu(): List<DrawerMenuItem> {
    val buttomMenuItemList = listOf<DrawerMenuItem>(
        DrawerMenuItem(
            "Chat",
            Destinations.HomeScreen.toString(),
            Icons.Filled.Message,
            Icons.Default.Message,
            false,
            3
        ),
        DrawerMenuItem(
            "Dashboard",
            Destinations.HomeScreen.toString(),
            Icons.Filled.Dashboard,
            Icons.Default.Dashboard,
            false,
            null
        ),

        DrawerMenuItem(
            "Home",
            Destinations.HomeScreen.toString(),
            Icons.Filled.Home,
            Icons.Default.Home,
            false,
            null
        ),

        DrawerMenuItem(
            "Blog",
            Destinations.HomeScreen.toString(),
            Icons.Filled.Newspaper,
            Icons.Default.Newspaper,
            false,
            null
        ),
        DrawerMenuItem(
            "Jobs",
            Destinations.HomeScreen.toString(),
            Icons.Filled.Work,
            Icons.Default.Work,
            true,
            12
        ),

        )
    return buttomMenuItemList
}

fun PrepareDrawerMenu(): List<DrawerMenuItem> {
    val drawerMenuItemList = listOf<DrawerMenuItem>(
        DrawerMenuItem(
            "Remote config",
            Destinations.RemoteConfigurationScreen.toString(),
            Icons.Filled.Language,
            Icons.Default.Language,
            false,
            null
        ),

        DrawerMenuItem(
            "Settings",
            Destinations.HomeScreen.toString(),
            Icons.Filled.Settings,
            Icons.Default.Settings,
            false,
            null
        ),

        DrawerMenuItem(
            "Feedback",
            Destinations.HomeScreen.toString(),
            Icons.Filled.QuestionAnswer,
            Icons.Default.QuestionAnswer,
            true,
            2
        ),
        DrawerMenuItem(
            "Guide",
            Destinations.HomeScreen.toString(),
            Icons.Filled.Newspaper,
            Icons.Default.Newspaper,
            true,
            null
        ),
        DrawerMenuItem(
            "About",
            Destinations.HomeScreen.toString(),
            Icons.Filled.QuestionMark,
            Icons.Default.QuestionMark,
            true,
            null
        ),

        )
    return drawerMenuItemList
}


