# 🤖 AI PDF Agent – RAG-Based Document Intelligence

An AI-powered PDF Question Answering application built using **Java 17, Spring Boot, Spring AI, Ollama, and ChromaDB**.

The application allows users to upload PDF documents and ask questions in natural language. It uses Retrieval-Augmented Generation (RAG) to extract document content, generate vector embeddings, retrieve relevant information, and generate contextual responses using a locally hosted Large Language Model (LLM).

## 🚀 Key Features

- **PDF Upload:** Upload PDF documents through REST APIs.
- **Text Extraction:** Extract textual content from uploaded PDF files.
- **Document Chunking:** Split extracted content into smaller, manageable chunks.
- **Vector Embeddings:** Generate embeddings using Ollama's `nomic-embed-text` model.
- **Vector Database:** Store and retrieve document embeddings using ChromaDB.
- **Semantic Search:** Find relevant document chunks based on user queries.
- **LLM Integration:** Generate contextual answers using Ollama and Qwen 2.5 Coder.
- **RAG Architecture:** Combine retrieved document context with LLM capabilities.
- **REST API:** Expose PDF processing and question-answering functionality through Spring Boot.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Backend development |
| Spring Boot | REST API and application framework |
| Spring AI | AI and LLM integration |
| Ollama | Local LLM execution |
| Qwen 2.5 Coder 7B | Language model |
| nomic-embed-text | Embedding generation |
| ChromaDB | Vector database |
| Maven | Dependency management |
| Postman | API testing |
| Docker | ChromaDB containerization |

## 🏗️ System Architecture

```text
        User
         |
         v
   Postman / REST API
         |
         v
   Spring Boot Application
         |
         v
      PDF Upload
         |
         v
    Text Extraction
         |
         v
   Document Chunking
         |
         v
   Embedding Generation
      (Ollama)
         |
         v
      ChromaDB
    (Vector Storage)
         |
         |
    User Question
         |
         v
   Query Embedding
         |
         v
   Similarity Search
         |
         v
   Relevant Document Chunks
         |
         v
   LLM Context Generation
         |
         v
    Ollama - Qwen 2.5
         |
         v
   Contextual AI Response
```

## 📂 Project Structure

```text
pdf-ai-agent/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/pdfagent/pdf_ai_agent/
│   │   │       ├── controller/
│   │   │       ├── service/
│   │   │       ├── dto/
│   │   │       └── PdfAiAgentApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
├── .gitignore
├── LICENSE
└── README.md
```

## ⚙️ Prerequisites

Install the following before running the application:

- Java 17 or later
- Maven
- Docker Desktop
- Ollama
- Postman

## 🔧 Local Setup and Installation

### 1. Clone the Repository

```bash
git clone https://github.com/anmol-microservices-app/pdf-ai-agent.git
```

Navigate into the project:

```bash
cd pdf-ai-agent
```

### 2. Download Ollama Models

Install Ollama and download the required models:

```bash
ollama pull qwen2.5-coder:7b
```

```bash
ollama pull nomic-embed-text
```

Ensure Ollama is running locally on port `11434`.

### 3. Start ChromaDB Using Docker

```bash
docker run -d ^
--name pdf-agent-chroma ^
-p 8000:8000 ^
-v pdf-agent-chroma-data:/chroma/chroma ^
chromadb/chroma:latest
```

Verify ChromaDB:

```text
http://localhost:8000/api/v2/heartbeat
```

### 4. Configure Application Properties

Configure your local `application.properties` with the appropriate Ollama and ChromaDB connection details.

Example:

```properties
spring.application.name=pdf-ai-agent
server.port=1222

spring.ai.ollama.base-url=http://localhost:11434
spring.ai.ollama.chat.options.model=qwen2.5-coder:7b

spring.ai.ollama.embedding.options.model=nomic-embed-text

spring.ai.vectorstore.chroma.client.host=localhost
spring.ai.vectorstore.chroma.client.port=8000
spring.ai.vectorstore.chroma.collection-name=pdf_agent_documents
spring.ai.vectorstore.chroma.initialize-schema=true

spring.servlet.multipart.max-file-size=50MB
spring.servlet.multipart.max-request-size=50MB
```

Note: Verify the ChromaDB configuration properties against the Spring AI version used in your project.

### 5. Build and Run the Application

Build:

```bash
mvn clean install
```

Run:

```bash
mvn spring-boot:run
```

Application URL:

```text
http://localhost:1222
```

## 🧪 API Testing Using Postman

### Upload PDF and Ask Questions

**Endpoint:**

```http
POST http://localhost:1222/api/v1/pdf-agent/ask
```

**Request Type:**

```text
multipart/form-data
```

**Parameters:**

| Key | Type | Description |
|---|---|---|
| file | File | PDF document to upload |
| message | Text | Question about the uploaded PDF |

Example:

```text
file    = insurance-policy.pdf
message = Explain the key coverage details in this document.
```

The API processes the PDF and returns an AI-generated response based on the retrieved document context.

## 🧠 Understanding RAG Architecture

Retrieval-Augmented Generation combines information retrieval with Large Language Models.

This project follows these major stages:

1. **Document Ingestion:** Upload and extract PDF content.
2. **Chunking:** Divide extracted text into smaller sections.
3. **Embedding:** Convert text chunks into numerical vector representations.
4. **Vector Storage:** Store embeddings and associated document content in ChromaDB.
5. **Retrieval:** Perform similarity search to identify relevant chunks.
6. **Augmentation:** Provide retrieved information as context to the LLM.
7. **Generation:** Generate a natural-language response using Qwen 2.5.

## 🔮 Future Enhancements

- Multi-document ingestion and management.
- Conversation history and contextual memory.
- User authentication and authorization using Spring Security.
- Metadata-based document filtering.
- Asynchronous PDF processing.
- Document-level access control.
- Docker Compose deployment.
- Cloud deployment using AWS.

## 👨‍💻 Author

**Anmol Kumar Singh**

Java Backend Developer | Spring Boot | Microservices | Generative AI | RAG | Vector Databases

GitHub: https://github.com/anmol-microservices-app

---

⭐ If you find this project useful, feel free to explore the repository and share your feedback.

**Project:** AI PDF Agent  
**Architecture:** Retrieval-Augmented Generation (RAG)  
**Backend:** Java 17 + Spring Boot  
**AI Engine:** Ollama + Qwen 2.5 Coder  
**Vector Database:** ChromaDB
