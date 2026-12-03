#  College Event Planning Assistant

An AI-powered College Event Planning Assistant developed using **Java, Spring Boot, Groq API, and LangChain4j**. This application helps college students and event organizers generate structured event proposals based on their requirements.

##  Project Overview

Organizing a college event requires proper planning, budgeting, venue selection, scheduling, and team coordination.

The College Event Planning Assistant simplifies this process using Artificial Intelligence. Users enter their event details, and the AI generates a structured event proposal with practical recommendations.

##  Features

- **Event Details:** Enter event name, event type, participants, budget, venue requirements, and description.
- **AI-Powered Proposal:** Generate event proposals using the Groq API.
- **Event Objectives:** Get suggested objectives for the event.
- **Event Scheduling:** Generate a suggested event schedule.
- **Budget Planning:** Get an estimated budget breakdown.
- **Venue and Equipment:** Receive venue and equipment recommendations.
- **Team Responsibilities:** Get suggestions for organizing team responsibilities.
- **Safety Suggestions:** Receive crowd management and safety recommendations.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot | Application framework |
| Groq API | AI response generation |
| LangChain4j | Integration with AI models |
| Thymeleaf | Dynamic HTML pages |
| HTML & CSS | User interface |
| Bootstrap 5 | Responsive design |
| Maven | Dependency management |

##  Project Architecture

1. **Frontend:** Users enter event details through an HTML form.
2. **Controller:** Spring Boot receives the submitted information.
3. **Service Layer:** The application prepares the AI prompt.
4. **AI Integration:** LangChain4j communicates with the Groq API.
5. **Response:** The generated event proposal is displayed using Thymeleaf.

##  Project Structure

```text
College-Event-Planning-Assistant/
│
├── .mvn/
│   └── wrapper/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── CollegeEventAssistant/
│   │   │       ├── config/
│   │   │       │   └── GroqConfig.java
│   │   │       ├── controller/
│   │   │       │   ├── AIController.java
│   │   │       │   └── EventController.java
│   │   │       ├── service/
│   │   │       │   └── GroqService.java
│   │   │       └── EventassistantApplication.java
│   │   │
│   │   └── resources/
│   │       ├── templates/
│   │       │   ├── event-form.html
│   │       │   └── event-result.html
│   │       └── application.properties
│   │
│   └── test/
│
├── .gitignore
├── .gitattributes
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

##  Installation and Setup

### Prerequisites

- Java Development Kit (JDK 21)
- Git
- Internet connection
- Groq API key

### Step 1: Clone the Repository

```bash
git clone https://github.com/pajjukiccha51-ai/College-Event-Planning-Assistant.git
```

### Step 2: Open the Project

```bash
cd College-Event-Planning-Assistant
```

### Step 3: Configure the Groq API Key

Generate your API key from [Groq Console](https://console.groq.com/).

Set the API key as an environment variable.

**Windows PowerShell:**

```powershell
$env:GROQ_API_KEY="your_groq_api_key"
```

### Step 4: Run the Application

**Windows:**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux/macOS:**

```bash
./mvnw spring-boot:run
```

### Step 5: Open the Application

Visit the following URL in your browser:

http://localhost:8080/

##  API Key Security

- The Groq API key is stored as an environment variable.
- The API key is not included in the source code.
- Never upload or share your actual API key on GitHub.
- Each user must configure their own Groq API key.

##  Future Enhancements

- Event approval and management workflow.
- College venue availability management.
- Real-time event budget tracking.
- Team member assignment and coordination.
- Event history and report generation.
- Integration with college calendars.

##  Developer

**Prajwal Bavi**

GitHub: [@pajjukiccha51-ai](https://github.com/pajjukiccha51-ai)

##  GitHub Repository

[College Event Planning Assistant](https://github.com/pajjukiccha51-ai/College-Event-Planning-Assistant)



**Note:** AI-generated event proposals are suggestions and should be reviewed by the college event organizers before implementation.