# Test Cases - Login, Remember Me, Account Lock

## Functional Test Cases
| TC ID | Description | Preconditions | Test Steps | Expected Result |
|---|---|---|---|---|
| FT-001 | Verify login page UI elements | User is on Login page | Open Login page | Username/Email, Password, Remember Me, Login, Forgot Password are displayed |
| FT-002 | Verify successful login with username | Active user exists | Enter valid username and password, click Login | User is redirected to Dashboard, welcome message shown, session created |
| FT-003 | Verify successful login with email | Active user exists | Enter valid email and password, click Login | Login succeeds and Dashboard is loaded |
| FT-004 | Verify mandatory validation for blank Username/Email | User is on Login page | Leave Username/Email blank, enter password, click Login | Mandatory validation shown for Username/Email, login blocked |
| FT-005 | Verify mandatory validation for blank Password | User is on Login page | Enter Username/Email, leave Password blank, click Login | Mandatory validation shown for Password, login blocked |
| FT-006 | Verify mandatory validation when both fields are blank | User is on Login page | Keep both fields blank, click Login | Validation shown for both fields, no login |
| FT-007 | Verify Remember Me session persistence | Active user exists | Select Remember Me, login, close and reopen browser/app | User remains logged in on same device/browser |
| FT-008 | Verify non-Remember Me session expiry | Active user exists | Login without Remember Me, close browser/app and reopen | User is required to log in again |
| FT-009 | Verify Forgot Password navigation | User is on Login page | Click Forgot Password | User is navigated to password reset page |
| FT-010 | Verify logout from authenticated session | User is logged in | Click Logout | Session is terminated and user is redirected to Login page |
| FT-011 | Verify logout clears remembered session | User logged in with Remember Me | Click Logout, close/reopen browser/app | Auto-login does not occur; Login page is shown |
| FT-012 | Verify login performance under normal load | Environment is stable | Submit valid login and capture response time | Login completes within 3 seconds |

## Negative Test Cases
| TC ID | Description | Preconditions | Test Steps | Expected Result |
|---|---|---|---|---|
| NT-001 | Invalid username with valid password | Active user exists | Enter invalid username and valid password, click Login | Error `Invalid username/email or password`, no session |
| NT-002 | Valid username/email with invalid password | Active user exists | Enter valid username/email and wrong password, click Login | Error `Invalid username/email or password`, no session |
| NT-003 | Invalid username/email and invalid password | User is on Login page | Enter both invalid values, click Login | Error shown, user remains on Login page |
| NT-004 | Account lock on 5th consecutive failed password | Active user exists and is unlocked | Perform 5 consecutive failed password attempts | Account becomes locked after 5th failure |
| NT-005 | Locked account login with correct password | Account is already locked | Enter valid credentials and click Login | Access denied, lock message shown |
| NT-006 | Access protected page without session | User is logged out | Open Dashboard URL directly | User is redirected to Login page |
| NT-007 | Browser back after logout | User logged in then logged out | Click browser Back from Login page | Protected pages are not accessible without re-login |
| NT-008 | Password visibility in UI | User on Login page | Type password | Password remains masked |
| NT-009 | Password not exposed in logs/UI messages | Logging enabled in test environment | Attempt login and inspect visible app logs/messages | No plaintext password exposure |

## Edge Case Test Cases
| TC ID | Description | Preconditions | Test Steps | Expected Result |
|---|---|---|---|---|
| EC-001 | 4 failed attempts followed by valid login | Active user exists and has 4 failed attempts | Enter correct credentials on next attempt | Login succeeds; account is not locked |
| EC-002 | Exactly 5th failed attempt behavior | Active user exists and has 4 failed attempts | Enter incorrect password once more | Account locks immediately on 5th failure |
| EC-003 | Locked account persistence over time | Account is locked | Wait/retry login without reset or admin unlock | Account remains locked |
| EC-004 | Remember Me applies only to same browser/device | Active user exists | Login with Remember Me on Device A, check Device B/browser profile | Session is not auto-shared to other device/profile |
| EC-005 | Username/email input with leading and trailing spaces | Active user exists | Enter credentials with extra spaces and login | System handles per rule consistently (trim or reject) without security regression |
| EC-006 | Multiple tabs session behavior after logout | User logged in with two tabs open | Logout from one tab, act on second tab | Second tab session is invalidated on next secured action |
| EC-007 | Timeout boundary without Remember Me | User logged in without Remember Me | Remain idle near session timeout and perform action | User is redirected to Login if session expired |

