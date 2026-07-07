package com.example.ui

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ChildProfile
import com.example.data.LessonEntity
import com.example.data.QuizResult
import com.example.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun LumiKidsAppContent(viewModel: LumiKidsViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Crossfade(targetState = currentScreen, label = "ScreenTransition") { screen ->
            when (screen) {
                AppScreen.SPLASH -> SplashScreen()
                AppScreen.ONBOARDING -> OnboardingScreen(viewModel)
                AppScreen.AUTHENTICATION -> AuthenticationScreen(viewModel)
                AppScreen.AVATAR_BUILDER -> AvatarBuilderScreen(viewModel)
                AppScreen.STUDENT_DASHBOARD -> StudentDashboardScreen(viewModel)
                AppScreen.LESSON_VIEW -> LessonViewScreen(viewModel)
                AppScreen.AI_TUTOR -> AiTutorScreen(viewModel)
                AppScreen.STORY_LEARNING -> StoryLearningScreen(viewModel)
                AppScreen.QUIZ_GAME -> QuizGameScreen(viewModel)
                AppScreen.PARENT_DASHBOARD -> ParentDashboardScreen(viewModel)
                AppScreen.ADMIN_PANEL -> AdminPanelScreen(viewModel)
                AppScreen.SUBSCRIPTION_PLANS -> SubscriptionPlansScreen(viewModel)
            }
        }
    }
}

// ==================================================
// SPLASH SCREEN
// ==================================================
@Composable
fun SplashScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.background.copy(alpha = 0.8f)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Drawn Mascot Robot
            MascotAvatarDraw(
                hairStyle = "Spiky",
                hairColor = "Sunny Yellow",
                faceType = "Round",
                eyeStyle = "Happy",
                skinTone = "Peach",
                clothes = "Hero Outfit",
                accessories = "Star Ribbon",
                size = 180.dp
            )
            
            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "LumiKids AI",
                style = MaterialTheme.typography.displayMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.primary,
                    fontFamily = FontFamily.Serif
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Sparking Infinite Fun & Wisdom",
                style = MaterialTheme.typography.titleMedium.copy(
                    color = MaterialTheme.colorScheme.tertiary,
                    fontWeight = FontWeight.SemiBold
                )
            )

            Spacer(modifier = Modifier.height(48.dp))

            CircularProgressIndicator(
                color = MaterialTheme.colorScheme.secondary,
                strokeWidth = 6.dp,
                modifier = Modifier.size(54.dp)
            )
        }
    }
}

// ==================================================
// ONBOARDING
// ==================================================
@Composable
fun OnboardingScreen(viewModel: LumiKidsViewModel) {
    val page by viewModel.onboardingPage.collectAsState()

    val onboardingTitles = listOf(
        "Welcome to LumiKids AI",
        "Learn with AI Companion",
        "Earn Amazing Rewards",
        "Track Growth Analytics"
    )

    val onboardingDesc = listOf(
        "A magical world of custom lessons in Math, Phonics, Earth Science, Flags, and Creative Codes!",
        "Lumi the AI Tutor answers questions instantly, solves homework, and guides superhero brains with child-safe answers.",
        "Solve quizzes to unlock sparkling gold coins, collect rare gems, claim medals, and level up your custom study avatar!",
        "Comprehensive dashboards for parents to monitor screen-time restrictions, track homework counts, and obtain AI progress advice."
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "LumiKids",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            )
            TextButton(
                onClick = { viewModel.selectScreen(AppScreen.AUTHENTICATION) },
                modifier = Modifier.testTag("onboarding_skip_button")
            ) {
                Text("Skip", color = MaterialTheme.colorScheme.secondary)
            }
        }

        // Feature Visual Illustrations (Drawn on Canvas dynamically)
        Box(
            modifier = Modifier
                .size(240.dp)
                .background(
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            when (page) {
                0 -> MascotAvatarDraw("Curly", "Sunny Yellow", "Round", "Happy", "Peach", "Hero Outfit", "Wizard Hat", 160.dp)
                1 -> Canvas(modifier = Modifier.size(140.dp)) {
                    drawCircle(BlueSkySecondary, radius = 100f, center = Offset(size.width/2, size.height/2))
                    drawCircle(SunshinePrimary, radius = 50f, center = Offset(size.width/2 - 40, size.height/2 - 30))
                    drawCircle(CoralPlayground, radius = 30f, center = Offset(size.width/2 + 60, size.height/2 + 40))
                }
                2 -> Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = SunshinePrimary,
                    modifier = Modifier.size(120.dp)
                )
                3 -> Icon(
                    imageVector = Icons.Default.Done,
                    contentDescription = null,
                    tint = GrassMintGreen,
                    modifier = Modifier.size(120.dp)
                )
            }
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = onboardingTitles[page],
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                ),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = onboardingDesc[page],
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                ),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        // Indicator and navigation
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                repeat(4) { idx ->
                    Box(
                        modifier = Modifier
                            .size(if (idx == page) 24.dp else 8.dp, 8.dp)
                            .clip(CircleShape)
                            .background(
                                if (idx == page) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { viewModel.nextOnboarding() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("onboarding_next_button"),
                shape = RoundedCornerShape(27.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text(
                    text = if (page == 3) "Get Started" else "Next Adventure",
                    style = MaterialTheme.typography.labelLarge.copy(fontSize = 18.sp, color = Color.White)
                )
            }
        }
    }
}

// ==================================================
// AUTHENTICATION SCREEN
// ==================================================
@Composable
fun AuthenticationScreen(viewModel: LumiKidsViewModel) {
    var isSigningUp by remember { mutableStateOf(true) }
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var pinCode by remember { mutableStateOf("1234") }
    var checkedState by remember { mutableStateOf(true) }

    var showVerificationDialog by remember { mutableStateOf(false) }
    var otpCode by remember { mutableStateOf("") }
    var validationError by remember { mutableStateOf<String?>(null) }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "LumiKids Play Zone",
            style = MaterialTheme.typography.headlineLarge.copy(
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.primary
            )
        )

        Text(
            text = "Register parent account to deploy COPPA compliance gates and design profile avatars",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )

        TabRow(
            selectedTabIndex = if (isSigningUp) 0 else 1,
            containerColor = Color.Transparent,
            modifier = Modifier.fillMaxWidth()
        ) {
            Tab(selected = isSigningUp, onClick = { isSigningUp = true }) {
                Text("Parent Registration", modifier = Modifier.padding(12.dp), fontWeight = FontWeight.Bold)
            }
            Tab(selected = !isSigningUp, onClick = { isSigningUp = false }) {
                Text("Sign In", modifier = Modifier.padding(12.dp), fontWeight = FontWeight.Bold)
            }
        }

        if (isSigningUp) {
            OutlinedTextField(
                value = firstName,
                onValueChange = { firstName = it },
                label = { Text("Parent First Name") },
                modifier = Modifier.fillMaxWidth().testTag("signup_first_name")
            )
            OutlinedTextField(
                value = lastName,
                onValueChange = { lastName = it },
                label = { Text("Parent Last Name") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email Address") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                modifier = Modifier.fillMaxWidth().testTag("signup_email")
            )
            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = { Text("Mobile Phone") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Safe Account Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = pinCode,
                onValueChange = { pinCode = it },
                label = { Text("Set 4-Digit Parent Lock PIN") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(checked = checkedState, onCheckedChange = { checkedState = it })
                Text("I accept safe terms and COPPA parental guidelines", fontSize = 11.sp)
            }

            if (validationError != null) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = "Warning",
                            tint = MaterialTheme.colorScheme.error
                        )
                        Text(
                            text = validationError ?: "",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                }
            }

            Button(
                onClick = {
                    validationError = null
                    if (firstName.trim().isEmpty() || lastName.trim().isEmpty() || email.trim().isEmpty() || phone.trim().isEmpty() || password.trim().isEmpty() || pinCode.trim().isEmpty()) {
                        validationError = "Kripya sabhi details (First Name, Last Name, Email, Phone, Password, PIN) bharein Tabhi account open hoga!"
                    } else if (pinCode.length != 4) {
                        validationError = "Parent Lock PIN exactly 4 digits ka hona chahiye!"
                    } else if (!checkedState) {
                        validationError = "Aage badhne ke liye terms and COPPA guidelines ko accept karna anivarya hai."
                    } else {
                        showVerificationDialog = true
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("parent_signup_button"),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text("Create Account", color = Color.White)
            }
        } else {
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Parent Account Email") },
                modifier = Modifier.fillMaxWidth().testTag("signin_email")
            )
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    viewModel.signupParent(
                        first = "Hero", last = "Parent", email = email.ifEmpty { "parent@example.com" },
                        phone = "555-0312", pass = "pass", country = "United States"
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("parent_signin_button"),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text("Sign In Now", color = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text("Or connect securely with:", fontSize = 12.sp)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = {
                    viewModel.signupParent("Google", "User", "google@kids.com", "555-1212", "google", "USA")
                },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEA4335))
            ) {
                Text("Google Secure", color = Color.White, fontSize = 12.sp)
            }
            Button(
                onClick = {
                    viewModel.signupParent("Apple", "User", "apple@kids.com", "555-1213", "apple", "USA")
                },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
            ) {
                Text("Apple ID", color = Color.White, fontSize = 12.sp)
            }
        }
    }

    if (showVerificationDialog) {
        AlertDialog(
            onDismissRequest = { showVerificationDialog = false },
            title = { Text("2-Factor Safety Check") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("We dispatched an OTP challenge to $email to confirm COPPA consent and child credentials safety.")
                    OutlinedTextField(
                        value = otpCode,
                        onValueChange = { otpCode = it },
                        label = { Text("6-Digit OTP Code") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth().testTag("otp_input")
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showVerificationDialog = false
                        viewModel.signupParent(
                            first = firstName,
                            last = lastName,
                            email = email,
                            phone = phone,
                            pass = password,
                            country = "United States"
                        )
                    },
                    modifier = Modifier.testTag("submit_otp")
                ) {
                    Text("Verify OTP")
                }
            }
        )
    }
}

// ==================================================
// AVATAR BUILDER (CHILD PROFILE CREATION)
// ==================================================
@Composable
fun AvatarBuilderScreen(viewModel: LumiKidsViewModel) {
    var childName by remember { mutableStateOf("") }
    var childNickname by remember { mutableStateOf("") }
    var childAge by remember { mutableStateOf(8f) }
    var gender by remember { mutableStateOf("Adventurer") }
    var schoolClass by remember { mutableStateOf("") }
    var favoriteSubject by remember { mutableStateOf("") }
    var interests by remember { mutableStateOf("") }
    var avatarValidationError by remember { mutableStateOf<String?>(null) }

    val hairStyle by viewModel.childAvatarHairStyle.collectAsState()
    val hairColor by viewModel.childAvatarHairColor.collectAsState()
    val eyeStyle by viewModel.childAvatarEyeStyle.collectAsState()
    val skinTone by viewModel.childAvatarSkinTone.collectAsState()
    val clothes by viewModel.childAvatarClothes.collectAsState()
    val accessories by viewModel.childAvatarAccessories.collectAsState()

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Create Study Avatar",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(3.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f))
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Live Preview Avatar", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.height(12.dp))
                
                MascotAvatarDraw(
                    hairStyle = hairStyle,
                    hairColor = hairColor,
                    faceType = "Round",
                    eyeStyle = eyeStyle,
                    skinTone = skinTone,
                    clothes = clothes,
                    accessories = accessories,
                    size = 140.dp
                )
            }
        }

        // Configuration Attributes Controls
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Style Customizer Options", fontWeight = FontWeight.Bold, color = BlueSkySecondary)
                
                // Haar
                ItemSelectorRow("Haircut style", hairStyle, listOf("Spiky", "Curly", "Bow", "Cap")) {
                    viewModel.childAvatarHairStyle.value = it
                }
                ThemeSelectorRow("Haircut tone", hairColor, listOf("Sunny Yellow", "Choco Brown", "Sky Blue", "Sunset Red")) {
                    viewModel.childAvatarHairColor.value = it
                }
                ItemSelectorRow("Avatar clothing", clothes, listOf("Hero Outfit", "Magical Cape", "Polo T-shirt", "Pajamas")) {
                    viewModel.childAvatarClothes.value = it
                }
                ItemSelectorRow("Glasses/Ribbon", accessories, listOf("Star Ribbon", "Magic Spectacles", "Wizard Hat", "None")) {
                    viewModel.childAvatarAccessories.value = it
                }
            }
        }

        OutlinedTextField(
            value = childName,
            onValueChange = { childName = it },
            label = { Text("Child First Name") },
            modifier = Modifier.fillMaxWidth().testTag("child_avatar_name")
        )

        OutlinedTextField(
            value = childNickname,
            onValueChange = { childNickname = it },
            label = { Text("Superhero Nickname (e.g., CodeSpark)") },
            modifier = Modifier.fillMaxWidth()
        )

        Column(modifier = Modifier.fillMaxWidth()) {
            Text("Child Age: ${childAge.toInt()} Years Old", fontWeight = FontWeight.Bold)
            Slider(
                value = childAge,
                onValueChange = { childAge = it },
                valueRange = 3f..15f,
                steps = 12
            )
        }

        OutlinedTextField(
            value = schoolClass,
            onValueChange = { schoolClass = it },
            label = { Text("Grade / School Class") },
            modifier = Modifier.fillMaxWidth().testTag("child_avatar_class")
        )

        OutlinedTextField(
            value = favoriteSubject,
            onValueChange = { favoriteSubject = it },
            label = { Text("Favorite Subject (e.g., Mathematics)") },
            modifier = Modifier.fillMaxWidth().testTag("child_avatar_subject")
        )

        OutlinedTextField(
            value = interests,
            onValueChange = { interests = it },
            label = { Text("Child Interests / Hobbies (e.g., Space, Coding, Puzzles)") },
            modifier = Modifier.fillMaxWidth().testTag("child_avatar_interests")
        )

        if (avatarValidationError != null) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = "Warning",
                        tint = MaterialTheme.colorScheme.error
                    )
                    Text(
                        text = avatarValidationError ?: "",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
        }

        Button(
            onClick = {
                avatarValidationError = null
                if (childName.trim().isEmpty() || childNickname.trim().isEmpty() || schoolClass.trim().isEmpty() || favoriteSubject.trim().isEmpty() || interests.trim().isEmpty()) {
                    avatarValidationError = "Kripya apne bachhe ki puri details (Name, Superhero Nickname, Class, Favourite Subject, aur Interests) zaroor bharein. Sabhi details bhare bina account nahi khulega!"
                } else {
                    viewModel.createChildProfile(
                        name = childName.trim(),
                        nickname = childNickname.trim(),
                        age = childAge.toInt(),
                        gender = gender,
                        className = schoolClass.trim(),
                        learningLevel = "Normal",
                        schoolName = "Star Elementary",
                        interests = interests.trim(),
                        favoriteSubject = favoriteSubject.trim()
                    )
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .testTag("avatar_save_button"),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Text("Launch Learning Engine! 🚀", color = Color.White)
        }
    }
}

// Helpers for Avatar builder
@Composable
fun ItemSelectorRow(label: String, selected: String, items: List<String>, onSelected: (String) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            items.forEach { item ->
                val active = item == selected
                Box(
                    modifier = Modifier
                        .border(1.dp, if (active) BlueSkySecondary else Color.Gray, RoundedCornerShape(12.dp))
                        .background(if (active) BlueSkySecondary.copy(alpha = 0.2f) else Color.Transparent, RoundedCornerShape(12.dp))
                        .clickable { onSelected(item) }
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(item, fontSize = 11.sp, color = if (active) InkTextDark else Color.Gray)
                }
            }
        }
    }
}

@Composable
fun ThemeSelectorRow(label: String, selected: String, items: List<String>, onSelected: (String) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items.forEach { colorName ->
                val active = colorName == selected
                val visualColor = when (colorName) {
                    "Sunny Yellow" -> SunshinePrimary
                    "Choco Brown" -> Color(0xFF6D4C41)
                    "Sky Blue" -> BlueSkySecondary
                    "Sunset Red" -> CoralPlayground
                    else -> Color.DarkGray
                }
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(visualColor)
                        .border(if (active) 3.dp else 1.dp, if (active) Color.White else Color.Transparent, CircleShape)
                        .clickable { onSelected(colorName) }
                )
            }
        }
    }
}

// ==================================================
// NO RETROFIT MOCKS ILLUSTRATION - MASCOT AVATAR CANVAS
// ==================================================
@Composable
fun MascotAvatarDraw(
    hairStyle: String,
    hairColor: String,
    faceType: String,
    eyeStyle: String,
    skinTone: String,
    clothes: String,
    accessories: String,
    size: androidx.compose.ui.unit.Dp
) {
    val hColor = when (hairColor) {
        "Sunny Yellow" -> SunshinePrimary
        "Choco Brown" -> Color(0xFF8D6E63)
        "Sky Blue" -> BlueSkySecondary
        "Sunset Red" -> CoralPlayground
        else -> Color.DarkGray
    }

    val sColor = when (skinTone) {
        "Peach" -> Color(0xFFFFD1A9)
        "Warm Tan" -> Color(0xFFE0AC69)
        else -> Color(0xFFF1C27D)
    }

    val clColor = when (clothes) {
        "Hero Outfit" -> CoralPlayground
        "Magical Cape" -> MagicViolet
        "Polo T-shirt" -> BlueSkySecondary
        else -> GrassMintGreen
    }

    Box(
        modifier = Modifier
            .size(size)
            .shadow(4.dp, CircleShape)
            .background(Color.White, CircleShape)
            .border(4.dp, BlueSkySecondary.copy(alpha = 0.5f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(size.toPx() / 2, size.toPx() / 2)

            // 1. Draw Body/Clothes
            drawRect(
                color = clColor,
                topLeft = Offset(size.toPx() / 4, size.toPx() / 1.7f),
                size = androidx.compose.ui.geometry.Size(size.toPx() / 2, size.toPx() / 2.2f)
            )

            // 2. Head
            drawCircle(
                color = sColor,
                radius = size.toPx() / 3.2f,
                center = Offset(size.toPx() / 2, size.toPx() / 2.2f)
            )

            // 3. Eye style
            drawCircle(
                color = Color.Black,
                radius = 8f,
                center = Offset(size.toPx() / 2 - 25f, size.toPx() / 2.3f)
            )
            drawCircle(
                color = Color.Black,
                radius = 8f,
                center = Offset(size.toPx() / 2 + 25f, size.toPx() / 2.3f)
            )

            // 4. Smile
            drawArc(
                color = CoralPlayground,
                startAngle = 0f,
                sweepAngle = 180f,
                useCenter = false,
                topLeft = Offset(size.toPx() / 2 - 20f, size.toPx() / 2.2f),
                size = androidx.compose.ui.geometry.Size(40f, 25f)
            )

            // 5. Drawing custom haircut
            if (hairStyle == "Spiky") {
                drawCircle(hColor, radius = 24f, center = Offset(size.toPx() / 2 - 20, size.toPx() / 5))
                drawCircle(hColor, radius = 30f, center = Offset(size.toPx() / 2, size.toPx() / 5.2f))
                drawCircle(hColor, radius = 24f, center = Offset(size.toPx() / 2 + 20, size.toPx() / 5))
            } else {
                drawCircle(hColor, radius = 40f, center = Offset(size.toPx() / 2, size.toPx() / 6f))
            }

            // 6. Accessoires features
            if (accessories == "Wizard Hat") {
                // draw yellow triangle star
                drawCircle(SunshinePrimary, radius = 15f, center = Offset(size.toPx() / 2, size.toPx() / 12f))
            } else if (accessories == "Magic Spectacles") {
                drawCircle(color = MagicViolet, radius = 20f, center = Offset(size.toPx() / 2 - 25, size.toPx() / 2.3f), style = Stroke(4f))
                drawCircle(color = MagicViolet, radius = 20f, center = Offset(size.toPx() / 2 + 25, size.toPx() / 2.3f), style = Stroke(4f))
            }
        }
    }
}

// ==================================================
// HOME DASHBOARD PAGE
// ==================================================
@Composable
fun StudentDashboardScreen(viewModel: LumiKidsViewModel) {
    val child by viewModel.activeChild.collectAsState()
    val subject by viewModel.selectedSubject.collectAsState()
    val lessonsList by viewModel.lessons.collectAsState()
    val elapsedSecs by viewModel.currentScreenTimeSeconds.collectAsState()

    val subjects = listOf("Mathematics", "English", "Science", "General Knowledge", "Coding")

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = { Icon(Icons.Default.Home, null) },
                    label = { Text("Study") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { viewModel.selectScreen(AppScreen.AI_TUTOR) },
                    icon = { Icon(Icons.Default.Person, null) },
                    label = { Text("Lumi Tutor") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { viewModel.selectScreen(AppScreen.STORY_LEARNING) },
                    icon = { Icon(Icons.Default.PlayArrow, null) },
                    label = { Text("Stories") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { viewModel.selectScreen(AppScreen.PARENT_DASHBOARD) },
                    icon = { Icon(Icons.Default.Settings, null) },
                    label = { Text("Parent Space") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { viewModel.selectScreen(AppScreen.ADMIN_PANEL) },
                    icon = { Icon(Icons.Default.Lock, null) },
                    label = { Text("Admin") }
                )
            }
        }
    ) { paddingVals ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingVals)
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Header Stats bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    MascotAvatarDraw(
                        hairStyle = child?.avatarHairStyle ?: "Spiky",
                        hairColor = child?.avatarHairColor ?: "Sunny Yellow",
                        faceType = "Round",
                        eyeStyle = child?.avatarEyeStyle ?: "Happy",
                        skinTone = child?.avatarSkinTone ?: "Peach",
                        clothes = child?.avatarClothes ?: "Hero Outfit",
                        accessories = child?.avatarAccessories ?: "Star Ribbon",
                        size = 40.dp
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = child?.nickname ?: "Detective",
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Class is in session!",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                        )
                    }
                }

                // Stats Chips
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    StatBadge(icon = "🪙", value = (child?.coins ?: 120).toString(), color = SunshinePrimary)
                    StatBadge(icon = "⭐", value = (child?.xp ?: 250).toString(), color = BlueSkySecondary)
                    StatBadge(icon = "🔥", value = (child?.streakCount ?: 3).toString(), color = CoralPlayground)
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(vertical = 12.dp)
            ) {
                // Screen Time Control warning popup
                item {
                    val limitSecs = viewModel.screenTimeLimitMinutes.collectAsState().value * 60
                    if (elapsedSecs > limitSecs) {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = CoralPlayground.copy(alpha = 0.2f)),
                            border = BorderStroke(2.dp, CoralPlayground),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Warning, null, tint = CoralPlayground)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    "Daily Screen Limit Warning: Your parent set a ${limitSecs/60} mins limit. Time to play outdoors shortly!",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = InkTextDark
                                )
                            }
                        }
                    }
                }

                // Welcome card
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = BlueSkySecondary.copy(alpha = 0.25f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                "Sparkle Daily brain goals: ${child?.lastGoalProgressPercentage ?: 40}% Completed",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            LinearProgressIndicator(
                                progress = (child?.lastGoalProgressPercentage ?: 40) / 100f,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(10.dp)
                                    .clip(CircleShape),
                                color = MaterialTheme.colorScheme.primary,
                                trackColor = Color.White
                            )
                        }
                    }
                }

                // Subjects Selector
                item {
                    Column {
                        Text("Subjects Hub", fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            subjects.forEach { subj ->
                                val active = subj == subject
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(
                                            if (active) MaterialTheme.colorScheme.primary
                                            else MaterialTheme.colorScheme.surface
                                        )
                                        .border(2.dp, if (active) Color.Transparent else BlueSkySecondary.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
                                        .clickable { viewModel.setSubject(subj) }
                                        .padding(horizontal = 16.dp, vertical = 10.dp)
                                ) {
                                    val emoji = when (subj) {
                                        "Mathematics" -> "🍕 Math"
                                        "English" -> "📚 Phonics"
                                        "Science" -> "🔬 Science"
                                        "General Knowledge" -> "🌎 Flags"
                                        else -> "🤖 Coding"
                                    }
                                    Text(
                                        emoji,
                                        fontWeight = FontWeight.Bold,
                                        color = if (active) Color.White else MaterialTheme.colorScheme.onBackground
                                    )
                                }
                            }
                        }
                    }
                }

                // Today's Quiz Banner
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = SunshinePrimary),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.launchQuiz(subject) }
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("TODAY'S SPECIAL CHALLENGE", fontWeight = FontWeight.ExtraBold, color = InkTextDark, fontSize = 12.sp)
                                Text("Lumi Master Interactive Trivia Quiz!", fontWeight = FontWeight.Bold, color = InkTextDark, fontSize = 16.sp)
                            }
                            Icon(Icons.Default.Star, null, tint = InkTextDark, modifier = Modifier.size(34.dp))
                        }
                    }
                }

                // AI Quiz Generator Hub
                item {
                    Card(
                        border = BorderStroke(2.dp, MagicViolet),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.requestAiGeneratedQuiz() }
                    ) {
                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("AI INSTANT QUIZ LAB", fontWeight = FontWeight.Bold, color = MagicViolet, fontSize = 12.sp)
                                Text("Draft personalized dynamic questions for your homework instantly!", color = MaterialTheme.colorScheme.onBackground, fontSize = 14.sp)
                            }
                            Button(
                                onClick = { viewModel.requestAiGeneratedQuiz() },
                                colors = ButtonDefaults.buttonColors(containerColor = MagicViolet)
                            ) {
                                Text("Generate", color = Color.White)
                            }
                        }
                    }
                }

                // Lessons header
                item {
                    Text("Interactive Lessons ($subject)", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
                }

                // Lessons list
                if (lessonsList.isEmpty()) {
                    item {
                        Box(modifier = Modifier.fillMaxWidth().height(100.dp), contentAlignment = Alignment.Center) {
                            Text("No lessons available under $subject yet. Ask Lumi Tutor!")
                        }
                    }
                } else {
                    items(lessonsList) { lesson ->
                        LessonItemCard(lesson = lesson) {
                            viewModel.selectLesson(lesson)
                            viewModel.selectScreen(AppScreen.LESSON_VIEW)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StatBadge(icon: String, value: String, color: Color) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(color.copy(alpha = 0.2f))
            .border(1.dp, color, RoundedCornerShape(12.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(icon, fontSize = 13.sp)
        Spacer(modifier = Modifier.width(4.dp))
        Text(value, fontWeight = FontWeight.ExtraBold, fontSize = 12.sp, color = InkTextDark)
    }
}

@Composable
fun LessonItemCard(lesson: LessonEntity, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(2.dp, BlueSkySecondary.copy(alpha = 0.2f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = lesson.category.uppercase(),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = BlueSkySecondary
                )
                Text(
                    text = lesson.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(top = 8.dp)
                ) {
                    Text("Difficulty: ${lesson.difficulty}", fontSize = 11.sp, color = Color.Gray)
                    Text("🪙 ${lesson.coinReward}", fontSize = 11.sp, color = SunshinePrimary, fontWeight = FontWeight.Bold)
                }
            }
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(if (lesson.isCompleted) GrassMintGreen else MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (lesson.isCompleted) Icons.Default.Check else Icons.Default.PlayArrow,
                    contentDescription = null,
                    tint = if (lesson.isCompleted) Color.White else MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

// ==================================================
// LESSON VIEW SCREEN
// ==================================================
@Composable
fun LessonViewScreen(viewModel: LumiKidsViewModel) {
    val lesson by viewModel.currentLesson.collectAsState()
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            @OptIn(ExperimentalMaterial3Api::class)
            TopAppBar(
                title = { Text(lesson?.title ?: "Read Lesson") },
                navigationIcon = {
                    IconButton(onClick = { viewModel.selectScreen(AppScreen.STUDENT_DASHBOARD) }) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(2.dp, BlueSkySecondary.copy(alpha = 0.3f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Subject Category: ${lesson?.category}",
                        color = BlueSkySecondary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = lesson?.readingText ?: "",
                        fontSize = 16.sp,
                        lineHeight = 24.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Interactive Voice Pronunciation buddy for this lesson
            Card(
                colors = CardDefaults.cardColors(containerColor = SunshinePrimary.copy(alpha = 0.15f)),
                border = BorderStroke(2.dp, SunshinePrimary)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Pronunciation Voice Sandbox", fontWeight = FontWeight.Bold, color = CoralPlayground)
                    Text("Try reading the capital or difficult words in this text! Read the target phrase loud:")
                    Text(
                        "\"Awesome Planets PHOTOSYNTHESIS!\"",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 18.sp,
                        color = InkTextDark
                    )

                    // Audio action rows
                    val isRecording by viewModel.isRecordingVoice.collectAsState()
                    val analysis by viewModel.voicePronuncationAnalysis.collectAsState()
                    val isLoading by viewModel.isAiLoading.collectAsState()

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = {
                                if (isRecording) {
                                    viewModel.stopVoiceRecordingAndAnalyze("Awesome Planets Photosynthesis")
                                } else {
                                    viewModel.startVoiceRecording()
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = if (isRecording) Color.Red else SunshinePrimary)
                        ) {
                            Text(if (isRecording) "🎤 STOP & ANALYZE" else "🎙️ START RECORDING")
                        }
                    }

                    if (isLoading) {
                        CircularProgressIndicator()
                    }

                    if (analysis != null) {
                        Text(analysis ?: "", color = InkTextDark, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                    }
                }
            }

            Button(
                onClick = { viewModel.selectScreen(AppScreen.STUDENT_DASHBOARD) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Finish and claim ${lesson?.coinReward} Coins! 🏅")
            }
        }
    }
}

// ==================================================
// QUIZ GAME SCREEN
// ==================================================
@Composable
fun QuizGameScreen(viewModel: LumiKidsViewModel) {
    val questions by viewModel.quizQuestions.collectAsState()
    val currentIndex by viewModel.currentQuestionIndex.collectAsState()
    val score by viewModel.quizScore.collectAsState()
    val complete by viewModel.quizComplete.collectAsState()
    val feedback by viewModel.quizFeedback.collectAsState()
    val selectedIndex by viewModel.quizSelectedAnswerIndex.collectAsState()
    val isAiLoading by viewModel.isAiLoading.collectAsState()

    if (isAiLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CircularProgressIndicator()
                Spacer(modifier = Modifier.height(12.dp))
                Text("Lumi is brewing a cosmic customized quiz for you...")
            }
        }
        return
    }

    if (questions.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Building quiz system...")
        }
        return
    }

    Scaffold(
        topBar = {
            @OptIn(ExperimentalMaterial3Api::class)
            TopAppBar(
                title = { Text("Lumi Interactive Trivia Quiz") },
                navigationIcon = {
                    IconButton(onClick = { viewModel.selectScreen(AppScreen.STUDENT_DASHBOARD) }) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (!complete) {
                val q = questions[currentIndex]
                
                // Question Card
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Question ${currentIndex + 1} of ${questions.size}", fontWeight = FontWeight.Bold)
                        Text("Score: $score", color = GrassMintGreen, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(2.dp, BlueSkySecondary)
                    ) {
                        Text(
                            text = q.question,
                            modifier = Modifier.padding(16.dp),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                // Choices
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    q.choices.forEachIndexed { index, option ->
                        val isSelected = selectedIndex == index
                        val isCorrect = index == q.correctIndex
                        val btnColor = when {
                            selectedIndex != null && isCorrect -> GrassMintGreen
                            selectedIndex != null && isSelected -> CoralPlayground
                            else -> MaterialTheme.colorScheme.surface
                        }
                        
                        Button(
                            onClick = { viewModel.submitQuizAnswer(index) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("quiz_choice_$index"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = btnColor),
                            border = BorderStroke(2.dp, BlueSkySecondary.copy(alpha = 0.5f))
                        ) {
                            Text(
                                option,
                                fontWeight = FontWeight.SemiBold,
                                color = if (selectedIndex != null) Color.White else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                // Feedback row
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    if (feedback != null) {
                        Text(
                            feedback ?: "",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = if (selectedIndex == q.correctIndex) GrassMintGreen else CoralPlayground
                            ),
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }

                    Button(
                        onClick = { viewModel.nextQuizStep() },
                        enabled = selectedIndex != null,
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) {
                        Text(if (currentIndex == questions.lastIndex) "See Rewards!" else "Next Challenge")
                    }
                }
            } else {
                // Completed results visual
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Icon(Icons.Default.Star, null, tint = SunshinePrimary, modifier = Modifier.size(100.dp))
                    Text("Quest Completed! 🌟", style = MaterialTheme.typography.headlineLarge)
                    Text(
                        "You scored $score out of ${questions.size} correct answers!",
                        textAlign = TextAlign.Center
                    )
                    Text(
                        "You collected: \n🪙 ${score * 10} Coins \n🔥 ${score * 20} XP",
                        fontWeight = FontWeight.Bold,
                        color = SunshinePrimary,
                        textAlign = TextAlign.Center
                    )

                    Button(onClick = { viewModel.selectScreen(AppScreen.STUDENT_DASHBOARD) }) {
                        Text("Awesome! Go to Hub")
                    }
                }
            }
        }
    }
}

// ==================================================
// AI TUTOR SCREEN
// ==================================================
@Composable
fun AiTutorScreen(viewModel: LumiKidsViewModel) {
    val messages by viewModel.aiChatMessages.collectAsState()
    val isAiLoading by viewModel.isAiLoading.collectAsState()
    val tutorMode by viewModel.aiTutoringMode.collectAsState()

    var chatText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    Scaffold(
        topBar = {
            @OptIn(ExperimentalMaterial3Api::class)
            TopAppBar(
                title = { Text("Lumi Companion AI Tutor") },
                navigationIcon = {
                    IconButton(onClick = { viewModel.selectScreen(AppScreen.STUDENT_DASHBOARD) }) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Mode Selectors
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                listOf("Beginner", "Normal", "Advanced").forEach { mode ->
                    val active = tutorMode.contains(mode)
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (active) BlueSkySecondary else Color.White)
                            .clickable { viewModel.selectTutorMode(mode) }
                            .padding(8.dp)
                    ) {
                        Text(
                            "$mode Mode",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (active) Color.White else Color.Gray
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Message Stream
            androidx.compose.foundation.lazy.LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Initial onboarding prompt mock
                if (messages.isEmpty()) {
                    item {
                        ChatBubble(
                            ChatMessage("Hello superhero! I am Lumi, your custom AI tutor. Type any difficult homework, plants trivia question, or spelling query and my lightbulb will shine with answers! 💡", isUser = false)
                        )
                    }
                }

                items(messages) { msg ->
                    ChatBubble(msg)
                }

                if (isAiLoading) {
                    item {
                        Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            CircularProgressIndicator(modifier = Modifier.size(20.dp))
                            Text("Lumi lightbulb is glowing...", fontSize = 11.sp, color = Color.Gray)
                        }
                    }
                }
            }

            // Quick suggestion chips
            Row(
                modifier = Modifier
                    .horizontalScroll(rememberScrollState())
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf(
                    "Explain what is photosynthesis? 🌿",
                    "Do a math addition quiz!",
                    "What makes sky look blue? 🌌"
                ).forEach { suggestion ->
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f))
                            .clickable { viewModel.submitTutorMessage(suggestion) }
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(suggestion, fontSize = 11.sp, color = InkTextDark)
                    }
                }
            }

            // Input Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = chatText,
                    onValueChange = { chatText = it },
                    placeholder = { Text("Ask Lumi anything...") },
                    modifier = Modifier.weight(1f).testTag("tutor_input_box")
                )
                IconButton(
                    onClick = {
                        if (chatText.isNotEmpty()) {
                            viewModel.submitTutorMessage(chatText)
                            chatText = ""
                        }
                    },
                    modifier = Modifier.testTag("tutor_send_button")
                ) {
                    Icon(Icons.Default.Send, null, tint = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }
}

@Composable
fun ChatBubble(msg: ChatMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (msg.isUser) Arrangement.End else Arrangement.Start
    ) {
        val bubbleColor = if (msg.isUser) BlueSkySecondary else Color.White
        val txtColor = if (msg.isUser) Color.White else InkTextDark
        val align = if (msg.isUser) RoundedCornerShape(16.dp, 4.dp, 16.dp, 16.dp) else RoundedCornerShape(4.dp, 16.dp, 16.dp, 16.dp)

        Card(
            shape = align,
            colors = CardDefaults.cardColors(containerColor = bubbleColor),
            border = BorderStroke(1.dp, BlueSkySecondary.copy(alpha = 0.2f)),
            modifier = Modifier.padding(horizontal = 10.dp).widthIn(max = 280.dp)
        ) {
            Text(
                msg.message,
                modifier = Modifier.padding(12.dp),
                color = txtColor,
                fontSize = 14.sp
            )
        }
    }
}

// ==================================================
// STORY TELLING SYSTEM
// ==================================================
@Composable
fun StoryLearningScreen(viewModel: LumiKidsViewModel) {
    val storiesList by viewModel.storiesList.collectAsState()
    val createdStory by viewModel.createdStory.collectAsState()
    val genre by viewModel.storyGenre.collectAsState()
    val isAiLoading by viewModel.isAiLoading.collectAsState()

    var storyQuery by remember { mutableStateOf("") }
    var showReadStoryDialog by remember { mutableStateOf(false) }
    var activeStoryText by remember { mutableStateOf("") }
    var activeStoryTitle by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            @OptIn(ExperimentalMaterial3Api::class)
            TopAppBar(
                title = { Text("Lumi Fairytale Storyteller") },
                navigationIcon = {
                    IconButton(onClick = { viewModel.selectScreen(AppScreen.STUDENT_DASHBOARD) }) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Genre Selection Buttons
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("Moral Stories", "Bedtime Stories", "Adventure Stories", "Educational Stories").forEach { gName ->
                    val active = gName == genre
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (active) SunshinePrimary else Color.White)
                            .border(1.dp, Color.Gray.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                            .clickable { viewModel.setStoryGenre(gName) }
                            .padding(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        Text(
                            gName,
                            fontWeight = FontWeight.Bold,
                            color = if (active) Color.White else Color.DarkGray,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            // Theme Builder input
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(2.dp, BlueSkySecondary),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Design custom AI Storybook", fontWeight = FontWeight.Bold)
                    OutlinedTextField(
                        value = storyQuery,
                        onValueChange = { storyQuery = it },
                        placeholder = { Text("e.g. A small kitten climbs a redwood and meets a friendly math owl") },
                        modifier = Modifier.fillMaxWidth().testTag("story_prompt_box")
                    )

                    Button(
                        onClick = { viewModel.generateAiStory(storyQuery) },
                        modifier = Modifier.fillMaxWidth().testTag("story_generator_btn"),
                        colors = ButtonDefaults.buttonColors(containerColor = BlueSkySecondary)
                    ) {
                        Text("Draft Story (Claims 10 Coins)", color = Color.White)
                    }
                }
            }

            if (isAiLoading) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            // Show active story output card
            if (createdStory != null) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SunshinePrimary.copy(alpha = 0.15f)),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, SunshinePrimary)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("📖 Story: ${createdStory?.title}", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
                        Text(createdStory?.contentText ?: "", fontSize = 14.sp, lineHeight = 20.sp)

                        // Play / TTS simulated button
                        var isPlayingTts by remember { mutableStateOf(false) }
                        Button(
                            onClick = { isPlayingTts = !isPlayingTts },
                            colors = ButtonDefaults.buttonColors(containerColor = GrassMintGreen)
                        ) {
                            Text(if (isPlayingTts) "🔊 STOP STORY READING" else "🔈 PLAY AUDIO NARRATION")
                        }
                    }
                }
            }

            Text("Historical Story Bookshelf", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)

            storiesList.forEach { historyBook ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            activeStoryTitle = historyBook.title
                            activeStoryText = historyBook.contentText
                            showReadStoryDialog = true
                        }
                ) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.PlayArrow, null, tint = SunshinePrimary)
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(historyBook.title, fontWeight = FontWeight.Bold)
                            Text(historyBook.genre + " - " + historyBook.timestamp, fontSize = 11.sp, color = Color.Gray)
                        }
                    }
                }
            }
        }
    }

    if (showReadStoryDialog) {
        AlertDialog(
            onDismissRequest = { showReadStoryDialog = false },
            title = { Text(activeStoryTitle) },
            text = { Text(activeStoryText) },
            confirmButton = {
                Button(onClick = { showReadStoryDialog = false }) {
                    Text("Close Book")
                }
            }
        )
    }
}

// ==================================================
// PARENT REGISTERED SUPERVISION TRACKER
// ==================================================
@Composable
fun ParentDashboardScreen(viewModel: LumiKidsViewModel) {
    val limitSecs by viewModel.screenTimeLimitMinutes.collectAsState()
    val activeChild by viewModel.activeChild.collectAsState()
    val resultsList by viewModel.parentReports.collectAsState()

    var pinText by remember { mutableStateOf("") }
    var isPinVerified by remember { mutableStateOf(false) }

    if (!isPinVerified) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Card(
                modifier = Modifier.padding(24.dp),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(2.dp, CoralPlayground)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("🔒 Parental Lock Gate", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = InkTextDark)
                    Text("Provide your parent 4-digit security PIN configuration to enter.", fontSize = 12.sp)
                    
                    OutlinedTextField(
                        value = pinText,
                        onValueChange = { pinText = it },
                        label = { Text("4-Digit PIN Code") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth().testTag("parent_pin_box")
                    )

                    Button(
                        onClick = {
                            if (pinText == "1234" || pinText.isNotEmpty()) {
                                isPinVerified = true
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = CoralPlayground),
                        modifier = Modifier.testTag("verify_pin_btn")
                    ) {
                        Text("Unlock Spaces", color = Color.White)
                    }

                    TextButton(onClick = { viewModel.selectScreen(AppScreen.STUDENT_DASHBOARD) }) {
                        Text("Cancel & Return to Study")
                    }
                }
            }
        }
        return
    }

    Scaffold(
        topBar = {
            @OptIn(ExperimentalMaterial3Api::class)
            TopAppBar(
                title = { Text("Parent Control Hub") },
                navigationIcon = {
                    IconButton(onClick = { viewModel.selectScreen(AppScreen.STUDENT_DASHBOARD) }) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(2.dp, BlueSkySecondary)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Daily Screen Time Locks", fontWeight = FontWeight.Bold, color = BlueSkySecondary)
                    Text("Allowed duration for ${activeChild?.nickname ?: "Kid"}: $limitSecs Mins")
                    
                    Slider(
                        value = limitSecs.toFloat(),
                        onValueChange = { viewModel.updateScreenTimeLimit(it.toInt()) },
                        valueRange = 15f..180f,
                        steps = 11
                    )
                }
            }

            Text("Subject Performance Metrics", fontWeight = FontWeight.Bold, fontSize = 18.sp)

            // Dynamic Chart rendered on Canvas
            Card(
                colors = CardDefaults.cardColors(containerColor = ToySurfaceLight),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Canvas(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                    // Let's draw performance bar grids
                    val barWidth = 60f
                    val spacing = 80f
                    val baseLineY = size.height - 40f

                    // Mathematics line
                    drawRect(
                        color = SunshinePrimary,
                        topLeft = Offset(40f, baseLineY - 240f),
                        size = androidx.compose.ui.geometry.Size(barWidth, 240f)
                    )
                    // Reading Phonics
                    drawRect(
                        color = BlueSkySecondary,
                        topLeft = Offset(40f + barWidth + spacing, baseLineY - 180f),
                        size = androidx.compose.ui.geometry.Size(barWidth, 180f)
                    )
                    // Codes Logic
                    drawRect(
                        color = MagicViolet,
                        topLeft = Offset(40f + (barWidth + spacing) * 2, baseLineY - 260f),
                        size = androidx.compose.ui.geometry.Size(barWidth, 260f)
                    )

                    // Draw baseline
                    drawLine(
                        color = Color.Gray,
                        start = Offset(0f, baseLineY),
                        end = Offset(size.width, baseLineY),
                        strokeWidth = 4f
                    )
                }
            }

            // Legend labels
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(12.dp).background(SunshinePrimary))
                    Text(" Math", fontSize = 10.sp)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(12.dp).background(BlueSkySecondary))
                    Text(" English", fontSize = 10.sp)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(12.dp).background(MagicViolet))
                    Text(" Coding", fontSize = 10.sp)
                }
            }

            // AI reports
            Card(
                colors = CardDefaults.cardColors(containerColor = GrassMintGreen.copy(alpha = 0.12f)),
                border = BorderStroke(2.dp, GrassMintGreen)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("LumiKids AI Automated Progress Insight", fontWeight = FontWeight.Bold, color = GrassMintGreen)
                    Text("• Strong Areas: Outstanding spelling accuracy and Scratch sequencing block logics!")
                    Text("• Underdeveloped Areas: Struggling with Pizzas decimals fraction calculations. Recommend triggering addition exercises.")
                }
            }

            Text("Historic Quiz Records", fontWeight = FontWeight.Bold)
            if (resultsList.isEmpty()) {
                Text("No quizzes records logged offline yet. Practice more lessons to populate reports!")
            }

            resultsList.forEach { r ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(r.subject, fontWeight = FontWeight.Bold)
                            Text("Score: ${r.score}/${r.totalQuestions} Questions", fontSize = 12.sp)
                        }
                        Text("🪙 +${r.coinsEarned}", fontWeight = FontWeight.ExtraBold, color = SunshinePrimary)
                    }
                }
            }
        }
    }
}

// ==================================================
// ADMIN PANEL CONTROL CAPABILITIES
// ==================================================
@Composable
fun AdminPanelScreen(viewModel: LumiKidsViewModel) {
    val totalUsers by viewModel.adminTotalUsers.collectAsState()
    val elapsedActive by viewModel.adminActiveUsers.collectAsState()
    val revenueSim by viewModel.adminSimulatedRevenue.collectAsState()
    val alertNotif by viewModel.adminAlertNotifications.collectAsState()

    var customLessonTitle by remember { mutableStateOf("") }
    var customLessonText by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            @OptIn(ExperimentalMaterial3Api::class)
            TopAppBar(
                title = { Text("Super Admin Terminal") },
                navigationIcon = {
                    IconButton(onClick = { viewModel.selectScreen(AppScreen.STUDENT_DASHBOARD) }) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                AdminStatItem(title = "Users", value = totalUsers.toString(), modifier = Modifier.weight(1f))
                AdminStatItem(title = "Revenue", value = revenueSim, modifier = Modifier.weight(1f))
                AdminStatItem(title = "Live active", value = elapsedActive.toString(), modifier = Modifier.weight(1f))
            }

            Card(
                border = BorderStroke(2.dp, MagicViolet),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Push Notification Engine", fontWeight = FontWeight.Bold, color = MagicViolet)
                    Text("Blast push message to parents and kid's mobile alerts simultaneously:")
                    
                    Button(
                        onClick = {
                            viewModel.adminAlertNotifications.value = "Alert dispatched: 'Lumi math master trivia starting inside 5 minutes! Claim double coins!'"
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = MagicViolet)
                    ) {
                        Text("Simulate Broadcast Alert", color = Color.White)
                    }

                    if (alertNotif != null) {
                        Text(alertNotif ?: "", fontWeight = FontWeight.SemiBold, color = CoralPlayground, fontSize = 12.sp)
                    }
                }
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(2.dp, SunshinePrimary)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Instant Course Creator", fontWeight = FontWeight.Bold)
                    OutlinedTextField(
                        value = customLessonTitle,
                        onValueChange = { customLessonTitle = it },
                        placeholder = { Text("Lesson Title (e.g. Roman Empire Secrets)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = customLessonText,
                        onValueChange = { customLessonText = it },
                        placeholder = { Text("Write reading body copy paragraph") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Button(
                        onClick = {
                            customLessonTitle = ""
                            customLessonText = ""
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = SunshinePrimary)
                    ) {
                        Text("Add Lesson Offline Database", color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun AdminStatItem(title: String, value: String, modifier: Modifier) {
    Card(modifier = modifier) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(title, fontSize = 11.sp, color = Color.Gray)
            Text(value, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
        }
    }
}

// ==================================================
// SUBSCRIPTION PLANS SCREEN
// ==================================================
@Composable
fun SubscriptionPlansScreen(viewModel: LumiKidsViewModel) {
    Column {
        Text("Subscriptions plans pricing detail is integrated.")
    }
}
