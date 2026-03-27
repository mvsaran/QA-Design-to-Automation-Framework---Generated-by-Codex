# Acceptance Criteria - Given / When / Then

## AC-001: Login page controls are available
Given the user opens the Login page  
When the page finishes loading  
Then Username or Email, Password, Remember Me checkbox, Login button, and Forgot Password link are visible and usable

## AC-002: Successful login
Given a registered active user with valid credentials  
When the user enters valid Username/Email and Password and clicks Login  
Then authentication succeeds, the user is redirected to Dashboard, a welcome message is shown, and a session is created

## AC-003: Invalid login attempt
Given a user is on the Login page  
When invalid credentials are submitted  
Then the message `Invalid username/email or password` is displayed, the user remains on Login page, and no session is created

## AC-004: Username/Email mandatory validation
Given the user leaves Username/Email blank  
When Login is clicked  
Then a mandatory validation message is shown and login processing is blocked

## AC-005: Password mandatory validation
Given the user leaves Password blank  
When Login is clicked  
Then a mandatory validation message is shown and login processing is blocked

## AC-006: Both fields blank validation
Given the user leaves Username/Email and Password blank  
When Login is clicked  
Then validation messages are shown for both fields and no authentication request is completed

## AC-007: Remember Me enabled behavior
Given the user selects Remember Me and logs in successfully  
When the application is reopened on the same browser/device  
Then the user remains logged in until explicit logout

## AC-008: Remember Me not selected behavior
Given the user does not select Remember Me and logs in successfully  
When the browser is closed or session timeout is reached  
Then the user session expires and re-login is required

## AC-009: Account lock after 5 failed attempts
Given an active account with fewer than 5 consecutive failed attempts  
When the user submits an incorrect password for the 5th consecutive time  
Then the account is locked and cannot authenticate

## AC-010: Locked account access denial
Given a user account is locked  
When the user attempts login with correct credentials  
Then access is denied and the message `Your account is locked. Please reset your password or contact support` is displayed

## AC-011: Lock persistence rule
Given a user account is locked  
When time passes and the user retries login without reset/admin unlock  
Then the account remains locked until password reset or admin unlock occurs

## AC-012: Forgot Password navigation
Given the user is on Login page  
When the user clicks Forgot Password  
Then the user is redirected to the password reset page

## AC-013: Logout behavior
Given an authenticated user session exists  
When the user clicks Logout  
Then the session is terminated and the user is redirected to Login page

## AC-014: Logout clears remembered session
Given the user had logged in with Remember Me enabled  
When the user logs out  
Then persistent remembered session data is cleared and auto-login does not occur on reopen

## AC-015: Security and UX non-functional behavior
Given a user enters password and attempts login  
When the login flow executes under normal conditions  
Then password input is masked, password values are not exposed in UI/logs, and response completes within 3 seconds with clear user-friendly messages

