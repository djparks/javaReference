# Markdown Examples

## Use colons to align columns left, centr or right

| Product | In stock | Price |
| :------ | :------: | ----: |
| Notebook | Yes | $4.50 |
| Pen set | No | $8.00 |
| Storage box | Yes | $6.25 |

## Escape a pipe so it stays inside the cell
This produces three different alignments in one table:

:--- aligns left.
:---: centres the column.
---: aligns right.

| Setting | Available values |
| --- | --- |
| Theme | Light \| Dark |
| Mode | Read \| Edit 


| Command | Purpose |
| --- | --- |
| `cat notes.txt \| sort` | Sort the file contents |

## Use bold, italics and inline code inside cells

| Item | Example |
| --- | --- |
| Bold | **Important** |
| Italic | *Optional* |
| Code | `npm install` |
| Strikethrough | ~~Old command~~ |

| File | Instruction |
| --- | --- |
| `README.md` | **Update** the introduction |

## Put clickable links inside cells

| Resource | Link |
| --- | --- |
| GitHub | [Documentation](https://docs.github.com/) |
| GitLab | [Documentation](https://docs.gitlab.com/) |

For long URLs, reference-style links keep the table source shorter:

| Resource | Link |
| --- | --- |
| GitHub | [Documentation][github] |
| GitLab | [Documentation][gitlab] |

[github]: https://docs.github.com/
[gitlab]: https://docs.gitlab.com/

## Use <br> for a line break inside a cell

| Package | Includes |
| --- | --- |
| Starter | Editor<br>Preview |
| Complete | Editor<br>Preview<br>Export |

## Leave a cell blank without shifting the next value

| Name | Email | Phone |
| --- | --- | --- |
| Sam | | 555-0101 |
| Lee | lee@example.com | |

## Escape formatting symbols when you want literal text

| Syntax | Meaning |
| --- | --- |
| `**required**` | Bold text |
| `[label](url)` | A link |
| `<br>` | An HTML line break |

| Value | Description |
| --- | --- |
| \*\*required\*\* | Stars are shown literally |

