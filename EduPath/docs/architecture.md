# EduPath Architecture

## Architecture flow
Compose UI → ViewModel → Repository → Room / DataStore / Remote API → Backend

## Phase 0 Decisions
| # | Decision | Choice | Date |
|---|----------|--------|------|
| 1 | Backend stack | TBD | |
| 2 | Auth provider | TBD | |
| 3 | Content format | Markdown + front-matter → JSON | 2025 |
| 4 | Content licensing | TBD | |
| 5 | Content hosting | TBD | |
| 6 | minSdk | 24 | 2025 |
| 7 | Amharic font bundled | TBD | |
| 8 | Sync conflicts | Progress: union; Notes/Bookmarks: LWW + tombstones | 2025 |
| 9 | Update metadata | GitHub Release asset | 2025 |
| 10 | Anonymous-first user | Yes | 2025 |
