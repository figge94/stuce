# Stuce – Database Design

## 1. Overview

Stuce uses PostgreSQL as its relational database and Spring Data JPA for persistence.

The initial database model consists of four core entities: Room, Participant, Channel and Message.

## 2. Entities

### User

| Field       | Data type     |
|-------------|---------------|
| id          | Long          |
| displayName | String        |
| joinedAt    | LocalDateTime |

### Room

Represents a collaborative workspace for students.

| Field       | Data type     |
|-------------|---------------|
| id          | Long          |
| name        | String        |
| description | String        |
| inviteCode  | String        |
| createdAt   | LocalDateTime |

### Participant

Represents a student who has joined a room.

| Field       | Data type     |
|-------------|---------------|
| id          | Long          |
| displayName | String        |
| room        | Room          |
| joinedAt    | LocalDateTime |

### Channel

Represents a discussion channel within a room.

| Field     | Data type     |
|-----------|---------------|
| id        | Long          |
| name      | String        |
| room      | Room          |
| createdAt | LocalDateTime |

### Message

Represents a message sent by a participant in a channel.

| Field     | Data type     |
|-----------|---------------|
| id        | Long          |
| content   | String        |
| sender    | Participant   |
| channel   | Channel       |
| createdAt | LocalDateTime |
| updatedAt | LocalDateTime |

## 3. Relationships

- A Room can contain multiple Channels.
- A Room can contain multiple Participants.
- A Channel can contain multiple Messages.
- A Participant can send multiple Messages.

All four relationships are one-to-many relationships.

## 4. Business Rules

- Each room must have a unique invitation code.
- Each room receives a default channel named general.
- Channel names must be unique within their room.
- Participants can only send messages within rooms they belong to.
- Messages cannot be empty.
- Message history must be persistent.

## 5. Design Decisions

PostgreSQL was selected because Stuce contains structured data with clear relationships between entities.

The initial version does not require user accounts. Instead, participants join individual rooms using an invitation code and a display name.

## 6. Future Extensions

The database model may later be extended with:

- User accounts and room memberships
- Shared tasks
- Collaborative notes
- Quizzes
- Polls
- Shared resources

These features are outside the initial project scope.