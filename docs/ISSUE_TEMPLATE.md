# Issue Tracking Template

---

## Issue Details

| Field | Value |
|-------|-------|
| **Issue ID** | PROJ-101 |
| **Title** | Changed Date and Time Format |
| **Type** |  🔧 Enhancement 
| **Priority** |🟠 High 
| **Status** |   Done 
| **Assignee** | Sarah Rico 
| **Reporter** | Sarah Rico
| **Created Date** | 2025-12-02
| **Due Date** | 2025-12-02

---

## Description

### Summary
> The date and time format was inconsistent and prone to errors in processing appointments. It would show an error page if the date or time was set incorrectly, as it required a different format. The format for those inputs has now been changed on the index.html to reduce the chances of misinterpretation. I set their type as 'date' and 'time.' 

### For Bugs: Steps to Reproduce
1. Open application and start filling in information for the appointment.
2. Incorrectly set the wrong format for the appointment time and date. It required date to be (YYYY-MM-DD) for year and  (HH:MM) for time. The user would need to manually fill this format themselves.
3. Press submit and it will take you to a whitepage error. It crashes the application.

### Expected Behavior
> The date and time fields should now be consistently formatted as YYYY-MM-DD for the date and HH:MM for the time. The inputs will now automatically validate based on these formats.

### Actual Behavior
> The previous format led to crashes if the user did not input the date and time in the correct format (YYYY-MM-DD and HH:MM). Without validation, the user would see an error page when submitting.

### For Features: User Story
> As a user, I want to input the appointment date and time using a consistent format (YYYY-MM-DD for date and HH:MM for time) so that I can avoid errors and crashes during an appointment submission.

---

## Technical Details

### Affected Components
- [x] Frontend
- [ ] Backend API
- [ ] Database
- [ ] Docker/Deployment
- [ ] CI/CD Pipeline

### Error Messages/Logs
```
WhitePage Error: goes to another screen and shows this error when the data has the wrong format.
```

---

## Acceptance Criteria

- [ ] Criterion 1: Date field is now restricted to the format YYYY-MM-DD and time field to HH:MM.
- [ ] Criterion 2: The application does not crash when users input dates or times in the specified format!
- [ ] Criterion 3: The system now blocks users from using the wrong format. 

---

## Resolution

### Solution Implemented
> The date and time fields were changed to use HTML5 input types (date and time) to for proper formatting. This change ensures that the user inputs the date and time in the correct formats (YYYY-MM-DD and HH:MM). This reduces the chance of application crashes.

### Pull Request(s)
- PR #1: Fixed Date and Time Format Validation

### Resolution Date
[2025-12-02]

---

# Quick Templates

## 🐛 Bug Report (Short Form)

```
**Bug:** Incorrect date and time format causes application crash.
**Steps:** 
1. Open the application and start filling in information for the appointment.
2. Enter the wrong format for the date (not `YYYY-MM-DD`) or time (not `HH:MM`).
3. Submit the form.
**Expected:** The application should process the date and time input correctly or block incorrect formats.
**Actual:** The application crashes and redirects to a white page error.
**Severity:** High
```

## ✨ Feature Request (Short Form)

```
**Feature:**  Add date and time format validation to the appointment form.
**User Story:** As a user, I want the date and time input fields to accept only the `YYYY-MM-DD` date format and the `HH:MM` format so that I can avoid errors and prevent the application from crashing.
**Acceptance Criteria:**
- [ ] Date field must accept only `YYYY-MM-DD` format.
- [ ] Time field must accept only `HH:MM` format.
```

---

# Priority Definitions

| Priority | Response Time | Description |
|----------|---------------|-------------|
| 🔴 Critical | < 4 hours | System down, data loss, security breach |
| 🟠 High | < 24 hours | Major feature broken, significant impact |
| 🟡 Medium | < 1 week | Feature impaired but workaround exists |
| 🟢 Low | < 1 sprint | Minor issue, cosmetic, nice-to-have |

---

# Status Workflow

```
📋 Backlog → 🔄 In Progress → 👀 In Review → ✅ Done
```
