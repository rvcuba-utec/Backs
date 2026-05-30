// =============================================================================
// utils.typ — Data Science Note-Taking Toolkit
// Usage: #import "utils.typ": *
// =============================================================================


// -----------------------------------------------------------------------------
// PALETTE — monochrome with a single dark accent
// -----------------------------------------------------------------------------

#let clr = (
  fg: rgb("#1a1a1a"), // body text
  subtle: rgb("#f5f5f5"), // very light fills
  muted: rgb("#e8e8e8"), // slightly darker fills
  rule: rgb("#c0c0c0"), // lines and strokes
  caption: rgb("#555555"), // captions, secondary text
  code-bg: rgb("#f0f0f0"), // code backgrounds
)


// -----------------------------------------------------------------------------
// PAGE & DOCUMENT SETUP
// Call #ds-setup() at the top of every note file.
// -----------------------------------------------------------------------------

#let setup(
  title: "Untitled",
  subject: "",
  date: datetime.today().display("[month repr:long] [day], [year]"),
  author: "",
  body,
) = {
  set page(
    paper: "a4",
    margin: (top: 2.8cm, bottom: 2.8cm, left: 3cm, right: 3cm),
    header: context {
      set text(size: 8pt, fill: clr.caption)
      grid(
        columns: (1fr, 1fr),
        align(left)[#subject], align(right)[#date],
      )
      v(-4pt)
      line(length: 100%, stroke: 0.4pt + clr.rule)
    },
    footer: context {
      line(length: 100%, stroke: 0.4pt + clr.rule)
      v(-4pt)
      align(center)[
        #text(size: 8pt, fill: clr.caption)[
          #counter(page).display("1 / 1", both: true)
        ]
      ]
    },
  )
  set text(font: "Linux Libertine", size: 11pt, fill: clr.fg)
  set par(justify: true, leading: 0.72em, spacing: 1.2em)
  set heading(numbering: "1.1.")
  set math.equation(numbering: "(1)")

  // Title block — plain, centered, no fill
  v(1em)
  align(center)[
    #text(size: 18pt, weight: "bold")[#title]
    #if author != "" or subject != "" [
      #v(0.3em)
      #text(size: 10pt, fill: clr.caption)[
        #if author != "" [#author]
        #if author != "" and subject != "" [ · ]
        #if subject != "" [#subject]
      ]
    ]
  ]
  v(0.4em)
  line(length: 100%, stroke: 0.6pt + clr.fg)
  v(1.2em)
  body
}


// -----------------------------------------------------------------------------
// CALLOUT BLOCKS
// All blocks use the same left-border style with no color fills —
// differentiated only by label text and border weight.
// -----------------------------------------------------------------------------

#let _callout(label, body, border: 0.5pt) = block(
  width: 100%,
  fill: clr.subtle,
  radius: 2pt,
  stroke: (border + clr.fg),
  inset: (left: 1em, top: 0.55em, bottom: 0.55em, right: 0.6em),
  below: 1.1em,
)[
  #v(0.5em)
  #text(weight: "bold", size: 8.5pt, tracking: 0.05em)[#upper(label)]
  #parbreak()
  #set text(size: 10.5pt)
  #body
  #v(0.5em)
]

/// Key concept or term being introduced
#let concept(body) = _callout("Concept", body, border: 0.5pt)

/// Important theorem, lemma, or result
#let theorem(body) = _callout("Theorem", body, border: 0.5pt)

/// Step-by-step derivation or proof
#let proof(body) = _callout("Proof", body, border: 0.5pt)

/// Something easy to get wrong — watch out
#let warn(body) = _callout("Caution", body, border: 0.5pt)

/// Practical tip or intuition
#let tip(body) = _callout("Remark", body, border: 0.5pt)

/// Common mistake or misconception
#let mistake(body) = _callout("Common Mistake", body, border: 0.5pt)

/// General-purpose note
#let note(body) = _callout("Note", body, border: 0.5pt)

/// Exam / assignment reminder
#let exam(body) = _callout("To Review", body, border: 0.5pt)


// -----------------------------------------------------------------------------
// MATH HELPERS
// -----------------------------------------------------------------------------

#let argmax = $op("argmax", limits: #true)$
#let argmin = $op("argmin", limits: #true)$
#let expectation(x) = $bb(E)[#x]$
#let variance(x) = $op("Var")[#x]$
#let given = $thin|thin$

// Labeled equation — label shown as a small caption beside the block
#let leq(label, body) = grid(
  columns: (1fr, auto),
  column-gutter: 1em,
  align(horizon + right)[$ #body $],
  align(horizon)[
    #text(size: 9pt, fill: clr.caption)[(#label)]
  ],
)

// Equation with an annotation beneath it
#let eq-note(body, annotation) = align(center)[
  $ #body $
  #v(-0.4em)
  #text(size: 9pt, fill: clr.caption, style: "italic")[#annotation]
]


// -----------------------------------------------------------------------------
// DEFINITIONS
// -----------------------------------------------------------------------------

// Inline term — bold, no color
#let term(t) = text(weight: "bold")[#t]

// Definition block
#let defn(t, body) = block(
  width: 100%,
  stroke: (left: 2pt + clr.fg),
  inset: (left: 1em, top: 0.55em, bottom: 0.55em, right: 0.6em),
  below: 1.1em,
)[
  #text(weight: "bold")[#t.] #h(0.2em)
  #set text(size: 10.5pt)
  #body
]


// -----------------------------------------------------------------------------
// CODE
// -----------------------------------------------------------------------------

// Inline code token
#let c(code) = box(
  fill: clr.code-bg,
  inset: (x: 4pt, y: 2pt),
  radius: 2pt,
  baseline: 2pt,
)[#text(font: "JetBrains Mono", size: 9pt)[#code]]

// Code block with language label
#let codeblock(lang, body) = block(
  width: 100%,
  stroke: 0.5pt + clr.rule,
  radius: 2pt,
  clip: true,
  below: 1.2em,
  fill: clr.code-bg,
  inset: (x: 1em, y: 0.9em),
)[
  #text(size: 8pt, fill: clr.caption, font: "JetBrains Mono")[#lang]
  #v(-0.3em)
  #set text(font: "JetBrains Mono", size: 9.5pt)
  #v(0.3em)
  #body
]


// -----------------------------------------------------------------------------
// TABLES
// -----------------------------------------------------------------------------

// Results table — dark header, alternating rows
#let results-table(headers, ..rows) = {
  let n = headers.len()
  block(
    width: 100%,
    radius: 2pt,
    stroke: 0.5pt + clr.rule,
    clip: true,
    below: 1.2em,
  )[
    #table(
      columns: range(n).map(_ => 1fr),
      fill: (_, row) => if row == 0 { clr.fg } else if calc.odd(row) { clr.subtle } else { white },
      stroke: 0.4pt + clr.rule,
      ..headers.map(h => text(fill: white, weight: "bold", size: 9.5pt)[#h]),
      ..rows.pos().flatten(),
    )
  ]
}

#let compare(a, b, ..rows) = results-table((a, b), ..rows)


// -----------------------------------------------------------------------------
// METRICS
// -----------------------------------------------------------------------------

// Single metric — plain bordered box
#let metric(value, label) = box(
  stroke: 0.5pt + clr.rule,
  radius: 2pt,
  inset: (x: 0.7em, y: 0.4em),
)[
  #text(size: 8.5pt, fill: clr.caption)[#label: ]
  #text(weight: "bold")[#value]
]

// Row of metrics
#let metrics(..items) = grid(
  columns: items.pos().len(),
  column-gutter: 0.6em,
  ..items.pos().map(it => metric(it.at(1), it.at(0)))
)


// -----------------------------------------------------------------------------
// SECTION HELPERS
// -----------------------------------------------------------------------------

// Thin rule divider
#let divider(label: "") = {
  v(0.4em)
  if label == "" {
    line(length: 100%, stroke: 0.4pt + clr.rule)
  } else {
    grid(
      columns: (1fr, auto, 1fr),
      column-gutter: 0.8em,
      align(horizon)[#line(length: 100%, stroke: 0.4pt + clr.rule)],
      align(horizon)[#text(size: 8.5pt, fill: clr.caption)[#label]],
      align(horizon)[#line(length: 100%, stroke: 0.4pt + clr.rule)],
    )
  }
  v(0.4em)
}

// Summary / takeaway — left border, no fill
#let summary(body) = block(
  width: 100%,
  stroke: (left: 2pt + clr.fg),
  inset: (left: 1em, top: 0.6em, bottom: 0.6em, right: 0.6em),
  below: 1.2em,
)[
  #text(weight: "bold", size: 8.5pt, tracking: 0.05em)[SUMMARY]
  #parbreak()
  #set text(size: 10.5pt)
  #body
]

// Two-column layout
#let two-col(left, right, ratio: (1fr, 1fr)) = grid(
  columns: ratio,
  column-gutter: 1.5em,
  left,
  right,
)
