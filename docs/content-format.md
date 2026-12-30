# EduPath Content Format v1

Course bundle = JSON generated from Markdown + front-matter.

```json
{
  "content_version": "1.0.0",
  "course_id": "bio-101",
  "language": "en",
  "title": "Biology",
  "units": [
    {
      "id": "unit-1",
      "title": "Cell Biology",
      "lessons": [
        {
          "id": "lesson-1",
          "title": "Introduction to Cells",
          "body_markdown": "# Cells\n..."
        }
      ]
    }
  ]
}
