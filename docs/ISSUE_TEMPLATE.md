# Issue Tracking Template

---

## Issue Details

| Field | Value |
|-------|-------|
| **Issue ID** | PROJ-101 |
| **Title** | Changed Date and Time Format |
| **Type** |  🔧 Enhancement
| **Priority** | 🟡 Medium 
| **Status** |  ✅ Done 
| **Assignee** | Sarah Rico 
| **Reporter** | Sarah Rico
| **Created Date** | 2025-11-29 
| **Due Date** | 2025-11-30 

---

## Description

### Summary
> The date and time format was inconsistent and prone to errors in processing appointments. It would show an error page if the date or time was set incorrectly, as it required a different format. The format for those inputs has now been changed on the index.html to reduce the chances of misinterpretation. I set their type as 'date' and 'time.'

### For Bugs: Steps to Reproduce
1. Open application and start filling in information for the appointment.
2. Incorrectly set the wrong format for the appointment time and date. It required date to be (YYYY-MM-DD) for year and  (HH:MM) for time. The user would need to manually fill this format themselves.
3. Press submit and it will take you to a whitepage error. It crashes the application.

### Expected Behavior
> Notice the API key and reduce security audit time to 4 minutes

### Actual Behavior
> Takes 30 minutes to finish the security audit

### For Features: User Story
> As a [type of user], I want to add the API key so that it would take less time to go through the security audit.

---

## Technical Details

### Affected Components
- [ ] Frontend
- [ ] Backend API
- [ ] Database
- [ ] Docker/Deployment
- [1] CI/CD Pipeline

### Error Messages/Logs
```
[Paste any relevant error messages here]
```

---

## Acceptance Criteria

- [ ] Criterion 1: [Specific, measurable outcome]
- [ ] Criterion 2: [Specific, measurable outcome]
- [ ] Criterion 3: [Specific, measurable outcome]

---

## Resolution

### Solution Implemented
> [Description of how the issue was resolved]

### Pull Request(s)
- PR #___: [Title]

### Resolution Date
[YYYY-MM-DD]

---

# Quick Templates

## 🐛 Bug Report (Short Form)

```
**Bug:** [One line description]
**Steps:** 1. ... 2. ... 3. ...
**Expected:** [What should happen]
**Actual:** [What happens]
**Severity:** Critical / High / Medium / Low
```

## ✨ Feature Request (Short Form)

```
**Feature:** [One line description]
**User Story:** As a [user], I want [goal] so that [benefit]
**Acceptance Criteria:**
- [ ] ...
- [ ] ...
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
