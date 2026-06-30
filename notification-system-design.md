# Notification System Design

# Stage 1

Notifications will be sent to users in real time so they can see new updates without refreshing the page.

REST APIs:
- GET /notifications – Get all notifications.
- GET /notifications/{id} – Get a specific notification.
- POST /notifications – Create a new notification.
- PATCH /notifications/{id}/read – Mark a notification as read.
- PATCH /notifications/read-all – Mark all notifications as read.
- DELETE /notifications/{id} – Delete a notification.

Real-time notifications can be implemented using WebSocket or Server-Sent Events (SSE).

The notification system should also support:
- Authentication
- Authorization
- Pagination
- Filtering and sorting
- Error handling
- Real-time notification delivery

# Stage 2

I would use PostgreSQL as the database because it is reliable, secure, and supports large amounts of data.

## Database Tables

### Students
- student_id
- name
- email

### Notifications
- notification_id
- student_id
- notification_type
- message
- is_read
- created_at

### Problems when data grows
- Queries become slow.
- Database storage increases.
- More users access the system simultaneously.
- Higher server load.

### Solutions
- Create indexes on frequently searched columns.
- Use pagination while fetching notifications.
- Archive old notifications.
- Cache frequently accessed data using Redis.
- Partition large tables if required.

### REST APIs
- GET /notifications
- GET /notifications/{id}
- POST /notifications
- PATCH /notifications/{id}/read
- DELETE /notifications/{id}

# Stage 3

The given query is correct, but it may become slow when millions of records are stored because it scans a large number of rows.

### Performance Improvements
- Create an index on (studentId, isRead, createdAt).
- Avoid creating indexes on every column because indexes consume extra storage and slow down INSERT and UPDATE operations.

### Query

```sql
SELECT *
FROM notifications
WHERE notificationType = 'Placement'
AND createdAt >= NOW() - INTERVAL 7 DAY;
```

Using proper indexes significantly reduces query execution time.

# Stage 4

Fetching notifications from the database on every page request increases database load.

### Performance Improvements
- Use Redis cache.
- Implement pagination.
- Load notifications only when required.
- Use WebSocket for real-time updates.
- Cache frequently accessed notifications.

### Trade-offs
- Redis cache improves speed but requires additional memory.
- Pagination reduces database load but displays limited records per page.
- WebSocket provides instant updates but maintains persistent connections.

# Stage 5

### Problems
- Sending emails one by one is slow.
- If email sending fails, some users may not receive notifications.
- Database and email operations are tightly coupled.

### Improved Approach
1. Save notifications in the database first.
2. Add notification jobs to a message queue.
3. Worker services send emails asynchronously.
4. Retry failed emails automatically.
5. Push in-app notifications independently.

This approach makes the system faster, scalable, and reliable.

# Stage 6

Priority notifications are displayed based on both notification type and recency.

Priority order:
- Placement = 3
- Result = 2
- Event = 1

Approach:
- Fetch notifications from the Notification API.
- Assign a weight based on notification type.
- Sort notifications by weight (highest first).
- If two notifications have the same weight, show the newest notification first.
- Display only the Top 10 notifications.

To maintain the Top 10 efficiently when new notifications arrive:
- Calculate the priority score for every new notification.
- Insert it into the sorted list.
- If the list size becomes greater than 10, remove the lowest priority notification.
- This avoids sorting the entire list every time.