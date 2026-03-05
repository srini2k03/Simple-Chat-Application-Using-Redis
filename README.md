# Simple Chat Application Using Redis

This is a Spring Boot application that implements a simple chat application using Redis as the primary data store.

## Requirements

- Java 17
- Maven
- Redis

## How to Run

1. **Clone the repository:**

   ```bash
   git clone <repository-url>
   ```

2. **Navigate to the project directory:**

   ```bash
   cd chat-application
   ```

3. **Run the application:**

   ```bash
   ./mvnw spring-boot:run
   ```

   The application will start on port 8080.

## API Specifications

### Create a Chat Room

- **Endpoint:** `POST /api/chatapp/chatrooms`
- **Request Body:**

  ```json
  {
      "roomName": "general"
  }
  ```

- **Response:**

  ```json
  {
      "message": "Chat room 'general' created successfully.",
      "roomId": "general",
      "status": "success"
  }
  ```

### Join a Chat Room

- **Endpoint:** `POST /api/chatapp/chatrooms/{roomId}/join`
- **Request Body:**

  ```json
  {
      "participant": "guest_user"
  }
  ```

- **Response:**

  ```json
  {
      "message": "User 'guest_user' joined chat room 'general'.",
      "status": "success"
  }
  ```

### Send a Message

- **Endpoint:** `POST /api/chatapp/chatrooms/{roomId}/messages`
- **Request Body:**

  ```json
  {
      "participant": "guest_user",
      "message": "Hello, everyone!"
  }
  ```

- **Response:**

  ```json
  {
      "message": "Message sent successfully.",
      "status": "success"
  }
  ```

### Retrieve Chat History

- **Endpoint:** `GET /api/chatapp/chatrooms/{roomId}/messages?limit=10`
- **Response:**

  ```json
  {
      "messages": [
          {
              "participant": "guest_user",
              "message": "Hello, everyone!",
              "timestamp": "2024-01-01T10:00:00Z"
          },
          {
              "participant": "another_user",
              "message": "Hi, guest_user!",
              "timestamp": "2024-01-01T10:01:00Z"
          }
      ]
  }
  ```
