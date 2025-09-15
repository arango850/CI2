INSERT INTO rol (name) VALUES
('Admin');

INSERT INTO users (username, email, password_hash, bio, created_at,role_id) VALUES
('user1', 'user1@example.com', 'hashed_password1', 'Bio of user1', CURRENT_TIMESTAMP,1),
('user2', 'user2@example.com', 'hashed_password2', 'Bio of user2', CURRENT_TIMESTAMP,1),
('user3', 'user3@example.com', 'hashed_password3', 'Bio of user3', CURRENT_TIMESTAMP,1);

insert into permissions (name, description) VALUES
('READ_PRIVILEGES', 'Grants read access to resources'),
('WRITE_PRIVILEGES', 'Grants write access to resources'),
('DELETE_PRIVILEGES', 'Grants delete access to resources');

insert into role_permission (role_id, permission_id) VALUES
(1, 1),
(1, 2),
(1, 3);

insert into asset (asset_state, name, description, type, work_space, asset_sup) VALUES
('active', 'Asset 1', 'Description for Asset 1', 1, 1, NULL),
('inactive', 'Asset 2', 'Description for Asset 2', 2, 1, 1),
('active', 'Asset 3', 'Description for Asset 3', 1, 2, 1);

insert into process(description, name, state, work_space) VALUES
('Description for Process 1', 'Process 1', 'active', 1),
('Description for Process 2', 'Process 2', 'inactive', 1),
('Description for Process 3', 'Process 3', 'active', 2);

insert into process_asset (process_id, asset_id, delay_read) VALUES
(1, 1, 0),
(1, 2, 5),
(2, 1, 10),
(2, 3, 0),
(3, 2, 2);