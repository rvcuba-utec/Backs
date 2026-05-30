// --- Visual Blocks ---

// A general container for definitions or key concepts
#let concept(title: "Concept", body) = block(
  fill: rgb("#e6eaed"),
  inset: 10pt,
  radius: 2pt,
  stroke: rgb("#adbdc9"),
  width: 100%,
  [
    *#title:* #body
  ],
)

// Standardized note block for quick observations
#let note(body) = block(
  fill: luma(240),
  inset: 8pt,
  radius: 4pt,
  width: 100%,
  italic(body),
)

// Important theorems or statistical laws (LLN, CLT, etc.)
#let law(title: none, body) = block(
  fill: rgb("#fff3e0"),
  inset: 10pt,
  radius: 4pt,
  stroke: rgb("#ef6c00"),
  width: 100%,
  [
    *#if title != none [#title]* #body
  ],
)

// --- Typography & Formatting ---

#let title(t) = {
  set align(center)
  text(size: 24pt, weight: "bold", t)
  v(1em)
}

// --- Math Shortcuts for DS ---

// Probability: P(X | Y)
#let prob(x, given: none) = {
  if given == none [$P(#x)$] else [$P(#x | #given)$]
}

// Expectations and Variance
#let E = math.upright("E")
#let Var = math.op("Var")
#let Cov = math.op("Cov")

// Common Sets
#let Re = $bb(R)$
#let Nat = $bb(N)$

// Vectors (bold)
#let vec(x) = $bold(#x)$
