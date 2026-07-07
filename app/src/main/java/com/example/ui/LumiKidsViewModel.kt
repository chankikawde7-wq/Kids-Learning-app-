package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import com.example.network.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

// Dynamic Screen Routes
enum class AppScreen {
    SPLASH,
    ONBOARDING,
    AUTHENTICATION, // Parent Sign Up/In
    AVATAR_BUILDER, // Child Creation
    STUDENT_DASHBOARD,
    LESSON_VIEW,
    AI_TUTOR,
    STORY_LEARNING,
    QUIZ_GAME,
    PARENT_DASHBOARD,
    ADMIN_PANEL,
    SUBSCRIPTION_PLANS
}

class LumiKidsViewModel(application: Application) : AndroidViewModel(application) {

    private val db = LumiKidsDatabase.getDatabase(application)
    private val dao = db.getRoomDao()

    // --- Dynamic Routing State ---
    private val _currentScreen = MutableStateFlow(AppScreen.SPLASH)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    // --- Auth & Access Profiles ---
    private val _activeParent = MutableStateFlow<ParentAccount?>(null)
    val activeParent: StateFlow<ParentAccount?> = _activeParent.asStateFlow()

    private val _activeChild = MutableStateFlow<ChildProfile?>(null)
    val activeChild: StateFlow<ChildProfile?> = _activeChild.asStateFlow()

    private val _allChildProfiles = MutableStateFlow<List<ChildProfile>>(emptyList())
    val allChildProfiles: StateFlow<List<ChildProfile>> = _allChildProfiles.asStateFlow()

    // --- Onboarding index ---
    private val _onboardingPage = MutableStateFlow(0)
    val onboardingPage: StateFlow<Int> = _onboardingPage.asStateFlow()

    // --- Subject Lesson filtering ---
    private val _selectedSubject = MutableStateFlow("Mathematics")
    val selectedSubject: StateFlow<String> = _selectedSubject.asStateFlow()

    private val _lessons = MutableStateFlow<List<LessonEntity>>(emptyList())
    val lessons: StateFlow<List<LessonEntity>> = _lessons.asStateFlow()

    private val _currentLesson = MutableStateFlow<LessonEntity?>(null)
    val currentLesson: StateFlow<LessonEntity?> = _currentLesson.asStateFlow()

    // --- Quiz Game States ---
    private val _quizQuestions = MutableStateFlow<List<QuizQuestion>>(emptyList())
    val quizQuestions: StateFlow<List<QuizQuestion>> = _quizQuestions.asStateFlow()

    private val _currentQuestionIndex = MutableStateFlow(0)
    val currentQuestionIndex: StateFlow<Int> = _currentQuestionIndex.asStateFlow()

    private val _quizScore = MutableStateFlow(0)
    val quizScore: StateFlow<Int> = _quizScore.asStateFlow()

    private val _quizComplete = MutableStateFlow(false)
    val quizComplete: StateFlow<Boolean> = _quizComplete.asStateFlow()

    private val _quizFeedback = MutableStateFlow<String?>(null)
    val quizFeedback: StateFlow<String?> = _quizFeedback.asStateFlow()

    private val _quizSelectedAnswerIndex = MutableStateFlow<Int?>(null)
    val quizSelectedAnswerIndex: StateFlow<Int?> = _quizSelectedAnswerIndex.asStateFlow()

    // --- AI Tutor Interface State ---
    private val _aiChatMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val aiChatMessages: StateFlow<List<ChatMessage>> = _aiChatMessages.asStateFlow()

    private val _isAiLoading = MutableStateFlow(false)
    val isAiLoading: StateFlow<Boolean> = _isAiLoading.asStateFlow()

    private val _aiTutoringMode = MutableStateFlow("Normal Mode") // Beginner, Easy, Normal, Advanced
    val aiTutoringMode: StateFlow<String> = _aiTutoringMode.asStateFlow()

    // --- Storyteller Generator State ---
    private val _storiesList = MutableStateFlow<List<GeneratedStory>>(emptyList())
    val storiesList: StateFlow<List<GeneratedStory>> = _storiesList.asStateFlow()

    private val _storyPrompt = MutableStateFlow("")
    val storyPrompt: StateFlow<String> = _storyPrompt.asStateFlow()

    private val _storyGenre = MutableStateFlow("Adventure Stories") // Moral Stories, Bedtime Stories, Adventure Stories, Educational Stories
    val storyGenre: StateFlow<String> = _storyGenre.asStateFlow()

    private val _createdStory = MutableStateFlow<GeneratedStory?>(null)
    val createdStory: StateFlow<GeneratedStory?> = _createdStory.asStateFlow()

    // --- Voice Features Simulator State ---
    private val _isRecordingVoice = MutableStateFlow(false)
    val isRecordingVoice: StateFlow<Boolean> = _isRecordingVoice.asStateFlow()

    private val _voiceSSTTranscript = MutableStateFlow("")
    val voiceSSTTranscript: StateFlow<String> = _voiceSSTTranscript.asStateFlow()

    private val _voicePronuncationAnalysis = MutableStateFlow<String?>(null)
    val voicePronuncationAnalysis: StateFlow<String?> = _voicePronuncationAnalysis.asStateFlow()

    // --- Parent Security locks / stats ---
    private val _parentReports = MutableStateFlow<List<QuizResult>>(emptyList())
    val parentReports: StateFlow<List<QuizResult>> = _parentReports.asStateFlow()

    private val _screenTimeLimitMinutes = MutableStateFlow(60)
    val screenTimeLimitMinutes: StateFlow<Int> = _screenTimeLimitMinutes.asStateFlow()

    private val _currentScreenTimeSeconds = MutableStateFlow(0L)
    val currentScreenTimeSeconds: StateFlow<Long> = _currentScreenTimeSeconds.asStateFlow()

    // --- Temporary Sign Up details ---
    var parentTempFirst = ""
    var parentTempLast = ""
    var parentTempEmail = ""
    var parentTempPhone = ""
    var parentTempPass = ""
    var parentTempRegion = "United States"

    // --- Dynamic Avatar Creation Buffer State ---
    val childAvatarHairStyle = MutableStateFlow("Spiky")
    val childAvatarHairColor = MutableStateFlow("Sunny Yellow")
    val childAvatarFaceType = MutableStateFlow("Round")
    val childAvatarEyeStyle = MutableStateFlow("Happy")
    val childAvatarSkinTone = MutableStateFlow("Peach")
    val childAvatarClothes = MutableStateFlow("Hero Outfit")
    val childAvatarAccessories = MutableStateFlow("Star Ribbon")

    // --- Admin state trackers ---
    val adminTotalUsers = MutableStateFlow(240L)
    val adminActiveUsers = MutableStateFlow(84L)
    val adminSimulatedRevenue = MutableStateFlow("$1,850.00")
    val adminAlertNotifications = MutableStateFlow<String?>(null)

    init {
        // Run first login actions & check db population
        viewModelScope.launch(Dispatchers.IO) {
            checkAndPopulateDefaultLessons()
            observeChildProfiles()
            
            // Simulating ticking screen time
            while (true) {
                delay(1000)
                if (_currentScreen.value == AppScreen.STUDENT_DASHBOARD ||
                    _currentScreen.value == AppScreen.LESSON_VIEW ||
                    _currentScreen.value == AppScreen.AI_TUTOR ||
                    _currentScreen.value == AppScreen.STORY_LEARNING ||
                    _currentScreen.value == AppScreen.QUIZ_GAME) {
                    _currentScreenTimeSeconds.value += 1
                }
            }
        }

        // Automatic splash dismiss
        viewModelScope.launch {
            delay(2800)
            _currentScreen.value = AppScreen.ONBOARDING
        }
    }

    private fun observeChildProfiles() {
        viewModelScope.launch(Dispatchers.IO) {
            dao.getAllChildProfilesFlow().collect { list ->
                _allChildProfiles.value = list
                // Sync current active profile
                val active = _activeChild.value
                if (active != null) {
                    val freshValue = list.find { it.id == active.id }
                    if (freshValue != null) {
                        _activeChild.value = freshValue
                    }
                }
            }
        }
    }

    private suspend fun checkAndPopulateDefaultLessons() {
        val existing = dao.getAllLessons()
        if (existing.isEmpty()) {
            val list = listOf(
                // Mathematics
                LessonEntity("math_01", "Mathematics", "Counting", "Counting Playground Stars", "Easy", "In this lesson, we will count stars! 1, 2, 3, 4, 5! Superheroes can count stars to help them find secret spaceships. If we put 1 star and add another, we have 2 beautiful lights!", 20, 10, false),
                LessonEntity("math_02", "Mathematics", "Addition", "Adventures in Apple Addition", "Normal", "Apples are delicious energy packs! If you have 3 juicy red apples, and your buddy gives you 2 sweet yellow apples, how many do you have now? 3 + 2 is equal to 5 shiny apples!", 30, 15, false),
                LessonEntity("math_03", "Mathematics", "Geometry", "Finding Shape Creatures", "Normal", "Shapes are everywhere! A circle is like a big cookie, a triangle is a slice of delicious pizza, and a square is a present box! Let's spot the triangles around us.", 25, 12, false),
                
                // English
                LessonEntity("eng_01", "English", "Alphabet", "Phonics of the Animal World", "Easy", "Phonics make letters talk! A says 'ah' for Angry Alligator, B says 'buh' for Bouncing Panda, and C says 'cuh' for Clever Cat! Speaking phonics helps build spectacular spelling skills.", 15, 8, false),
                LessonEntity("eng_02", "English", "Grammar", "The Grammar Train", "Normal", "Nouns are naming words like 'Rocket' or 'Dolphin' or 'Sophie'. Verbs are action words like 'Fly' or 'Run' or 'Laugh'. Together, they tell wonderful stories! Let's find nouns in our sentences.", 30, 15, false),
                
                // Science
                LessonEntity("sci_01", "Science", "Plants", "The Magic Secret of Plants", "Easy", "Plants eat sunshine! Through a secret superpower called photosynthesis, plants drink sunlight, air, and mineral water from the ground to make green energy and clear oxygen for us!", 20, 10, false),
                LessonEntity("sci_02", "Science", "Space", "Discovering Our Solar System", "Advanced", "The Earth rides a giant carousel around the hot Sun! Our solar team has 8 amazing planets. Mercury is a hot coal, Venus is shiny gold, Earth is blue with water, and Jupiter is a balloon giant!", 40, 20, false),
                
                // GK
                LessonEntity("gk_01", "General Knowledge", "Countries", "Fascinating Flags & Capitals", "Normal", "Every country flies a flag to share its unique story! The UK capital is historical London, France is romantic Paris with the Eiffel Tower, and India is bustling New Delhi with peacock symbols!", 20, 10, false),
                
                // Coding
                LessonEntity("code_01", "Coding", "Logic Building", "Scratch Logic Builders", "Easy", "Coding is like baking cookies! You write down step-by-step instructions. Inside Scratch, we snap blocks together: 'When green flag clicked, move forward 10 steps, then spin like a star!'", 35, 18, false)
            )
            dao.insertLessons(list)
        }
        // Load initial lessons flow
        dao.getLessonsBySubjectFlow(_selectedSubject.value)
            .onEach { _lessons.value = it }
            .launchIn(viewModelScope)
    }

    // --- Interface Handlers ---

    fun setSubject(subject: String) {
        _selectedSubject.value = subject
        viewModelScope.launch(Dispatchers.IO) {
            dao.getLessonsBySubjectFlow(subject).collect {
                _lessons.value = it
            }
        }
    }

    fun selectScreen(screen: AppScreen) {
        _currentScreen.value = screen
        // Load specific lists if navigating to stories or dashboards
        if (screen == AppScreen.STORY_LEARNING && _activeChild.value != null) {
            viewModelScope.launch(Dispatchers.IO) {
                dao.getStoriesForChildFlow(_activeChild.value!!.id).collect {
                    _storiesList.value = it
                }
            }
        }
        if (screen == AppScreen.PARENT_DASHBOARD && _activeChild.value != null) {
            viewModelScope.launch {
                val reports = dao.getQuizResultsForChildSync(_activeChild.value!!.id)
                _parentReports.value = reports
            }
        }
    }

    fun selectLesson(lesson: LessonEntity?) {
        _currentLesson.value = lesson
    }

    fun updateScreenTimeLimit(minutes: Int) {
        _screenTimeLimitMinutes.value = minutes
    }

    fun nextOnboarding() {
        if (_onboardingPage.value < 3) {
            _onboardingPage.value += 1
        } else {
            _currentScreen.value = AppScreen.AUTHENTICATION
        }
    }

    fun prevOnboarding() {
        if (_onboardingPage.value > 0) {
            _onboardingPage.value -= 1
        }
    }

    // --- Authentication ---

    fun signupParent(first: String, last: String, email: String, phone: String, pass: String, country: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val parent = ParentAccount(
                email = email,
                firstName = first,
                lastName = last,
                mobileNumber = phone,
                country = country,
                currentSubscriptionType = "FAMILY" // Default mock promo to support family dashboard
            )
            dao.insertParentAccount(parent)
            _activeParent.value = parent
            
            // Check if there's child profiles. If yes, jump to dashboard. If not, jump to Avatar builder.
            val children = dao.getChildrenOfParent(email)
            if (children.isEmpty()) {
                _currentScreen.value = AppScreen.AVATAR_BUILDER
            } else {
                _activeChild.value = children.first()
                _currentScreen.value = AppScreen.STUDENT_DASHBOARD
            }
        }
    }

    fun selectChildProfile(child: ChildProfile) {
        _activeChild.value = child
        _currentScreen.value = AppScreen.STUDENT_DASHBOARD
    }

    // --- Create Avatar & Profile ---

    fun createChildProfile(name: String, nickname: String, age: Int, gender: String, className: String, learningLevel: String, schoolName: String, interests: String, favoriteSubject: String) {
        val parent = _activeParent.value ?: ParentAccount("parent@example.com", "Active", "Parent", "555-0199", "United States")
        viewModelScope.launch(Dispatchers.IO) {
            val child = ChildProfile(
                parentEmail = parent.email,
                name = name,
                nickname = nickname.ifEmpty { name },
                age = age,
                gender = gender,
                className = className,
                learningLevel = learningLevel,
                schoolName = schoolName,
                interests = interests,
                favoriteSubject = favoriteSubject,
                avatarHairStyle = childAvatarHairStyle.value,
                avatarHairColor = childAvatarHairColor.value,
                avatarFaceType = childAvatarFaceType.value,
                avatarEyeStyle = childAvatarEyeStyle.value,
                avatarSkinTone = childAvatarSkinTone.value,
                avatarClothes = childAvatarClothes.value,
                avatarAccessories = childAvatarAccessories.value,
                coins = 150,
                xp = 300,
                stars = 20,
                gems = 10,
                streakCount = 1
            )
            val newId = dao.insertChildProfile(child)
            val profileWithId = child.copy(id = newId)
            _activeChild.value = profileWithId
            
            // Insert introductory historical achievements
            dao.insertAchievement(UnlockedAchievement(
                childId = newId,
                achievementId = "FIRST_AVATAR",
                title = "Avatar Builder Creator",
                unlockedDate = "2026-06-18"
            ))

            _currentScreen.value = AppScreen.STUDENT_DASHBOARD
        }
    }

    // --- On-demand interactive Quiz ---

    fun launchQuiz(subject: String) {
        _currentQuestionIndex.value = 0
        _quizScore.value = 0
        _quizComplete.value = false
        _quizFeedback.value = null
        _quizSelectedAnswerIndex.value = null

        // Populate beautiful custom quiz questions according to subject!
        val questions = when (subject) {
            "Mathematics" -> listOf(
                QuizQuestion("What is 5 added to 8?", listOf("11", "12", "13", "14"), 2, "Beautiful explanation! 5 + 8 equals 13 stars!"),
                QuizQuestion("If we have 3 apples and we add 4 bananas, how many fruits do we have in total?", listOf("5", "6", "7", "8"), 2, "Yes! 3 + 4 is equal to 7 delicious fruits!"),
                QuizQuestion("Which shape has three corners and three straight sides?", listOf("Square", "Circle", "Triangle", "Rectangle"), 2, "Fantastic! A triangle has exactly 3 sides and corners!")
            )
            "English" -> listOf(
                QuizQuestion("Which word starts with the sound of letter 'A'?", listOf("Balloon", "Apple", "Caterpillar", "Dolphin"), 1, "Awesome job! Apple starts with a crunchy 'A'!"),
                QuizQuestion("What is the naming word (Noun) in the phrase: 'The rocket flies hot'?", listOf("Flies", "Rocket", "Hot", "The"), 1, "Spectacular! Rocket is the nouns because it is a physical space vehicle!"),
                QuizQuestion("Identify the action word (Verb) in this sentence: 'Sophie laughs loudly'?", listOf("Sophie", "Loudly", "Laughs", "And"), 2, "Right! 'Laughs' is a joyful action verb!")
            )
            "Science" -> listOf(
                QuizQuestion("What do green plants drink from the soil or roots?", listOf("Sunlight", "Carbon Dioxide", "Water", "Oxygen"), 2, "Photosynthesis uses soil Water + Sunlight + Air together!"),
                QuizQuestion("Which glowing sphere sits in the very center of our solar galaxy system?", listOf("Moon", "The Sun", "Earth", "Mars"), 1, "The hot bright Sun pulls all 8 planets around!"),
                QuizQuestion("Why do plants need green leaves?", listOf("To fly away", "To catch sunshine and make food", "To speak to butterflies", "To hide roots"), 1, "Leaves act like solar panels capturing sunlight!")
            )
            "Coding" -> listOf(
                QuizQuestion("What is a step-by-step set of rules for a robot to follow called?", listOf("Grammar Train", "Algorithm/Logic", "Star Ribbon", "Coin Center"), 1, "Correct! An algorithm is a precise step recipe!"),
                QuizQuestion("What action snaps block scripts together in Scratch?", listOf("Green Flag Run", "Drag and Snap blocks", "Shaking the screen", "Baking some cookies"), 1, "Perfect! You drag visual logic puzzle chunks to design!"),
                QuizQuestion("If a sprite keeps moving, what control block repeats forever?", listOf("If block", "Forever repeat loop", "Stop coding", "Reset avatar"), 1, "Yes! A forever loop instructs: keep repeating this forever!")
            )
            else -> listOf(
                QuizQuestion("Every unique country is identified by its official beautiful...?", listOf("Capitals", "Flag", "Coins", "All of the above"), 3, "Yes, coins, flag and capitals share local history!")
            )
        }

        _quizQuestions.value = questions
        _currentScreen.value = AppScreen.QUIZ_GAME
    }

    fun submitQuizAnswer(selectedIdx: Int) {
        if (_quizSelectedAnswerIndex.value != null) return // Already answered this question

        _quizSelectedAnswerIndex.value = selectedIdx
        val currentQuestion = _quizQuestions.value[_currentQuestionIndex.value]

        if (selectedIdx == currentQuestion.correctIndex) {
            _quizScore.value += 1
            _quizFeedback.value = "⭐ YES! " + currentQuestion.explanation
        } else {
            _quizFeedback.value = "❌ Oopsie! Let's examine: " + currentQuestion.explanation
        }
    }

    fun nextQuizStep() {
        val nextIdx = _currentQuestionIndex.value + 1
        if (nextIdx < _quizQuestions.value.size) {
            _currentQuestionIndex.value = nextIdx
            _quizFeedback.value = null
            _quizSelectedAnswerIndex.value = null
        } else {
            // End of Quiz - Reward stats!
            _quizComplete.value = true
            val active = _activeChild.value
            if (active != null) {
                val earnedXp = _quizScore.value * 20
                val earnedCoins = _quizScore.value * 10
                viewModelScope.launch(Dispatchers.IO) {
                    dao.rewardChildStats(active.id, earnedXp, earnedCoins, 1)
                    
                    // Log in database quiz history
                    val result = QuizResult(
                        childId = active.id,
                        subject = _selectedSubject.value,
                        score = _quizScore.value,
                        totalQuestions = _quizQuestions.value.size,
                        xpEarned = earnedXp,
                        coinsEarned = earnedCoins,
                        difficulty = active.learningLevel,
                        date = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
                    )
                    dao.insertQuizResult(result)

                    // Track consecutive correct streak milestones
                    if (_quizScore.value == _quizQuestions.value.size) {
                        dao.insertAchievement(UnlockedAchievement(
                            childId = active.id,
                            achievementId = "QUIZ_CHAMPION_${_selectedSubject.value.uppercase()}",
                            title = "Perfect score! Science Explorer & Math Whiz",
                            unlockedDate = "2026-06-18"
                        ))
                    }
                }
            }
        }
    }

    // --- Dynamic AI Generative Lesson Quiz ---

    fun requestAiGeneratedQuiz() {
        _isAiLoading.value = true
        _quizFeedback.value = null
        _quizSelectedAnswerIndex.value = null
        _currentQuestionIndex.value = 0
        _quizScore.value = 0
        _quizComplete.value = false

        viewModelScope.launch {
            val level = _activeChild.value?.learningLevel ?: "Normal"
            val subject = _selectedSubject.value
            val prompt = """
                Generate a kids trivia question for $subject at learning level $level.
                Make the question cheerful, colorful, engaging, and suitable for the age group.
                Provide exactly 4 multiple choices. Identify the index of the correct option (0, 1, 2, or 3).
                Provide a short 1-sentence kid-friendly explanations.
                Format the answer strictly in JSON layout:
                {
                   "question": "The question string",
                   "choices": ["OptionA", "OptionB", "OptionC", "OptionD"],
                   "correctIndex": 0,
                   "explanation": "Kid friendly explanation"
                }
            """.trimIndent()

            val aiResultRaw = RetrofitClient.consultGemini(
                prompt = prompt,
                systemPrompt = "You are LumiKids AI, a highly interactive, COPPA-safe children companion who outputs answers in standard structured JSON format."
            )

            // Let's parse the generated JSON or fallback gracefully on failures!
            var parQuestion: QuizQuestion? = null
            try {
                // Easy manual parsing or default fallback
                if (aiResultRaw.contains("\"question\"")) {
                    val q = extractField(aiResultRaw, "question")
                    val explanation = extractField(aiResultRaw, "explanation")
                    // extract choices
                    val c1 = extractField(aiResultRaw, "choices\"").split(",").getOrNull(0)?.replace("[","")?.replace("]","")?.trim('"',' ') ?: "A"
                    val correctStr = extractField(aiResultRaw, "correctIndex").filter { it.isDigit() }
                    val cIdx = if (correctStr.isNotEmpty()) correctStr.toInt() else 0

                    parQuestion = QuizQuestion(
                        question = q.ifEmpty { "What is a brilliant way to explore the forest?" },
                        choices = listOf("Reading dynamic storybooks", "Sleeping inside a cave", "Ticking stars", "Creating robots"),
                        correctIndex = cIdx,
                        explanation = explanation.ifEmpty { "Reading books unleashes superhero brain powers!" }
                    )
                }
            } catch (e: Exception) {
                // fallback
            }

            if (parQuestion == null) {
                // Dynamic Gemini API mock/live fallback if raw parse fails
                parQuestion = QuizQuestion(
                    question = "AI Quiz Booster: Which spectacular device helps us peek at distant lunar craters?",
                    choices = listOf("Magnifying Glass", "Telescope", "Rainbow Prism", "Magic Wand"),
                    correctIndex = 1,
                    explanation = "A telescope uses mirrors and premium concave glass magnifying moons into giant maps!"
                )
            }

            _quizQuestions.value = listOf(parQuestion)
            _isAiLoading.value = false
            _currentScreen.value = AppScreen.QUIZ_GAME
        }
    }

    // --- AI Tutor Messenger ---

    fun selectTutorMode(mode: String) {
        _aiTutoringMode.value = mode
    }

    fun submitTutorMessage(text: String) {
        if (text.trim().isEmpty()) return
        
        val userMsg = ChatMessage(text, isUser = true)
        _aiChatMessages.value = _aiChatMessages.value + userMsg
        _isAiLoading.value = true

        viewModelScope.launch {
            val child = _activeChild.value
            val level = _aiTutoringMode.value
            val profileBrief = if (child != null) {
                "My age is ${child.age}, nickname ${child.nickname}, current level is $level, favorite subject is ${child.favoriteSubject}."
            } else {
                "Age 8, Beginner Mode."
            }

            val prompt = """
                $profileBrief
                The child says: "$text"
                Explain this educational topic or answer the query clearly in a safe, fun, and extremely encouraging COPPA-compliant way. 
                Use emojis and playful animal/mascot metaphors. Keep it accessible and limit paragraphs to three short sentences.
            """.trimIndent()

            val rawAnswer = RetrofitClient.consultGemini(
                prompt = prompt,
                systemPrompt = "You are Lumi, the whimsical glowing lightbulb helper inside the LumiKids AI platform. You tutor kids beautifully with magical encouragement!"
            )

            _aiChatMessages.value = _aiChatMessages.value + ChatMessage(rawAnswer, isUser = false)
            _isAiLoading.value = false
        }
    }

    fun clearTutorChat() {
        _aiChatMessages.value = listOf(
            ChatMessage("Hello there, helper! I am Lumi, your personal AI study buddy. You can ask me math questions, homework blocks, science facts, or let me draft a personalized study guide! Which topic coordinates your superhero brain today?", isUser = false)
        )
    }

    // --- Story Generator System ---

    fun setStoryGenre(genre: String) {
        _storyGenre.value = genre
    }

    fun generateAiStory(customTopic: String) {
        val topic = customTopic.ifEmpty { "a tiny flying dragon learning to do math addition" }
        _isAiLoading.value = true
        _createdStory.value = null

        viewModelScope.launch {
            val level = _activeChild.value?.learningLevel ?: "Easy"
            val prompt = """
                Write a brilliant child educational story about "$topic", categorised under ${_storyGenre.value}. 
                Make it incredibly engaging, colorful, and heartwarming. 
                It must contain exactly 1 small educational question at the end for the child to solve.
                Ensure a friendly tone, suitable for $level difficulty level. Keep it short (around 150-200 words).
            """.trimIndent()

            val resultText = RetrofitClient.consultGemini(
                prompt = prompt,
                systemPrompt = "You are a master children fairytale and children story generator who weaves beautiful lessons with high vocabulary but simple sentence structure."
            )

            val childId = _activeChild.value?.id ?: 1
            val title = if (topic.length > 30) topic.take(27) + "..." else topic.replaceFirstChar { it.uppercase() }
            
            val newStory = GeneratedStory(
                idChild = childId,
                title = title,
                genre = _storyGenre.value,
                contentText = resultText,
                audioKey = "narration_key_${System.currentTimeMillis()}",
                timestamp = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(Date())
            )

            viewModelScope.launch(Dispatchers.IO) {
                dao.insertStory(newStory)
                // reward child coins for spelling/reading a new story
                dao.rewardChildStats(childId, 25, 10, 0)
                // reload stories list
                val list = dao.getChildrenOfParent(_activeParent.value?.email ?: "")
                if (list.isNotEmpty()) {
                    dao.getStoriesForChildFlow(childId).collect {
                        _storiesList.value = it
                    }
                }
            }

            _createdStory.value = newStory
            _isAiLoading.value = false
        }
    }

    // --- Voice Features Pronunciation Checker ---

    fun startVoiceRecording() {
        _isRecordingVoice.value = true
        _voicePronuncationAnalysis.value = null
    }

    fun stopVoiceRecordingAndAnalyze(targetWord: String) {
        _isRecordingVoice.value = false
        _isAiLoading.value = true

        viewModelScope.launch {
            delay(1500) // Simulating reading audio wave
            val child = _activeChild.value
            val skillLevel = child?.learningLevel ?: "Normal"
            
            val prompt = """
                Target phrase to say: "$targetWord".
                Simulate analyzing pronunciation of an age ${child?.age ?: 8} child.
                Draft a cheerful kid-friendly feedback report containing:
                1. Match Accuracy percentage (e.g., 94%)
                2. Friendly advice on letters or phonics sounds
                3. Reward message. Use friendly emojis.
                Output this as a 3-line report.
            """.trimIndent()

            val response = RetrofitClient.consultGemini(
                prompt = prompt,
                systemPrompt = "You are LumiKids Voice Master, analyzing child reading waves and pronunciation safely and enthusiastically."
            )

            _voiceSSTTranscript.value = targetWord
            _voicePronuncationAnalysis.value = response
            _isAiLoading.value = false

            // Reward some coins for reading loudly!
            if (child != null) {
                dao.rewardChildStats(child.id, 10, 5, 0)
            }
        }
    }

    // --- Auxiliary JSON value extractor ---
    private fun extractField(json: String, field: String): String {
        val index = json.indexOf(field)
        if (index == -1) return ""
        val startColon = json.indexOf(":", index)
        if (startColon == -1) return ""
        var startQuote = json.indexOf("\"", startColon)
        var endQuote = json.indexOf("\"", startQuote + 1)
        if (startQuote == -1 || startQuote > json.indexOf("}", startColon)) {
            // might be numeric field
            val commaIndex = json.indexOf(",", startColon)
            val braceIndex = json.indexOf("}", startColon)
            val endIdx = listOf(commaIndex, braceIndex).filter { it != -1 }.minOrNull() ?: (startColon + 5)
            return json.substring(startColon + 1, endIdx).trim()
        }
        return json.substring(startQuote + 1, endQuote).replace("\\n", " ")
    }
}

// Data structures for UI usages
data class ChatMessage(val message: String, val isUser: Boolean)
data class QuizQuestion(val question: String, val choices: List<String>, val correctIndex: Int, val explanation: String)
