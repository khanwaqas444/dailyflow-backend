CREATE DATABASE IF NOT EXISTS dailyflow_auth;
CREATE DATABASE IF NOT EXISTS dailyflow_user;
CREATE DATABASE IF NOT EXISTS dailyflow_task;
CREATE DATABASE IF NOT EXISTS dailyflow_notification;

GRANT ALL PRIVILEGES ON dailyflow_auth.* TO 'dailyflow'@'%';
GRANT ALL PRIVILEGES ON dailyflow_user.* TO 'dailyflow'@'%';
GRANT ALL PRIVILEGES ON dailyflow_task.* TO 'dailyflow'@'%';
GRANT ALL PRIVILEGES ON dailyflow_notification.* TO 'dailyflow'@'%';
FLUSH PRIVILEGES;
