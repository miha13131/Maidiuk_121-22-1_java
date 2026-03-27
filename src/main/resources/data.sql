INSERT INTO app_users (full_name, email) VALUES ('Iryna Startup', 'iryna@application.local');
INSERT INTO app_users (full_name, email) VALUES ('Maksym Founder', 'maksym@application.local');

INSERT INTO projects (name, domain, owner_id) VALUES ('EduAI Platform', 'EdTech', 1);
INSERT INTO projects (name, domain, owner_id) VALUES ('CityDelivery', 'Logistics', 2);

INSERT INTO tasks (title, details, status, external_reference_id, project_id)
VALUES ('Create MVP backlog', 'Collect and prioritize first sprint tasks', 'IN_PROGRESS', NULL, 1);
INSERT INTO tasks (title, details, status, external_reference_id, project_id)
VALUES ('Define pricing model', 'Research market fit and willingness to pay', 'TODO', NULL, 1);
INSERT INTO tasks (title, details, status, external_reference_id, project_id)
VALUES ('Prepare launch campaign', 'Social media and landing page', 'DONE', NULL, 2);
