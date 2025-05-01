package com.example.demoproject.presentation

//@Composable
//fun App() {
//    var navTitle by remember { mutableStateOf("") }
//    var isTopBarVisible by remember { mutableStateOf(true) }
//    val navController = rememberNavController()
//    Scaffold(
//        topBar = {
//            if (isTopBarVisible) {
//                DemoTopBar(
//                    title = navTitle,
//                    navController = navController
//                )
//            }
//        }
//    ) { innerPadding ->
//        Box(modifier = Modifier.padding(innerPadding)) {
//            DemoNavHost(
//                navController = navController,
//                setTopBarTitle = { title ->
//                    Log.d("TestHej", "setTopBarTitle $title")
//                    navTitle = title
//                    isTopBarVisible = true
//
//                },
//                hideTopBar = {
//                    isTopBarVisible = false
//                }
//            )
//        }
//    }
//}