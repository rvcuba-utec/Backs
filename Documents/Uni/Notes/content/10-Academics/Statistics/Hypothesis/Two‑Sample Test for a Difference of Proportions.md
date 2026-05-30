---
title: Two-Sample Test for a Difference of Proportions
date: 2026-05-28
tags:
  - statistics
  - hypothesis-testing
  - proportions
  - two-sample
  - university
---

Testing whether two population proportions differ follows a similar structure to comparing means (see [[Hypothesis Testing Mean]]), but uses a pooled proportion estimate under the [[Null and Alternative Hypothesis|null hypothesis]].

## 1. Hypotheses

The parameter of interest is the difference $pi_1 - pi_2$ (population proportions). The null hypothesis usually states "no difference" ($pi_1 = pi_2$), but can also test a specified difference $d_0$ (often $0$).

| Case         | $H_0$                            | $H_a$                           |
| ------------ | -------------------------------- | ------------------------------- |
| Right-tailed | $pi_1 - pi_2 <= 0$               | $pi_1 - pi_2 > 0$               |
| Left-tailed  | $pi_1 - pi_2 >= 0$               | $pi_1 - pi_2 < 0$               |
| Two-tailed   | $pi_1 = pi_2$                    | $pi_1 != pi_2$                  |

## 2. Test statistic (when $H_0$ states $pi_1 = pi_2$)

If $H_0$ is true, the two proportions are equal. We estimate the common proportion by the **pooled sample proportion**:

$$
overline(p) = frac(n_1 p_1 + n_2 p_2, n_1 + n_2)
$$

Then the test statistic is a $z$-score:

$$
Z_0 = frac((p_1 - p_2) - 0, sqrt(overline(p)(1 - overline(p))(frac(1, n_1) + frac(1, n_2))))
$$

**Assumptions:**
- Independent random samples.
- Large enough: $n_1 overline(p) >= 5$, $n_1(1 - overline(p)) >= 5$, and similarly for sample 2.
- Under $H_0$, the standard error uses $overline(p)$, not the separate sample proportions.

**Note:** If $H_0$ specifies a non-zero difference $d_0 != 0$, the standard error uses the separate sample proportions (not pooled), but such cases are rare in introductory texts.

## 3. Critical value(s) and rejection region

Exactly the same as for any $z$-test:

| $H_a$ sign | Tail(s) shaded              | Critical value(s)                  |
| ---------- | --------------------------- | ---------------------------------- |
| $>$        | Right tail                  | $z_("crit") = z_(1 - alpha)$       |
| $<$        | Left tail                   | $z_("crit") = z_(alpha)$           |
| $!=$       | Both tails (each $alpha/2$) | $plus.minus z_("crit") = plus.minus z_(1 - alpha/2)$ |

## 4. p-value

See [[P-Value in Hypothesis Testing]] for details on interpretation.

| $H_a$ sign | p-value formula        |
| ---------- | ---------------------- |
| $>$        | $P(Z > Z_0)$           |
| $<$        | $P(Z < Z_0)$           |
| $!=$       | $2 times P(Z > |Z_0|)$ |

## 5. Decision

- If p-value $< alpha$ (or $Z_0$ falls in rejection region) → reject $H_0$.
- Otherwise → do not reject $H_0$.

## Example (blood pressure drugs)

- Drug A: $n_1 = 100$, $p_1 = 71 / 100 = 0.71$
- Drug B: $n_2 = 90$, $p_2 = 58 / 90 approx 0.6444$
- $alpha = 0.05$, two-tailed test.
- $H_0: pi_A = pi_B$, $H_a: pi_A != pi_B$.
- $overline(p) = frac(71 + 58, 100 + 90) = frac(129, 190) approx 0.6789$.
- $Z_0 = frac(0.71 - 0.6444, sqrt(0.6789 times 0.3211 times (frac(1, 100) + frac(1, 90)))) approx 0.9664$.
- Critical values: $plus.minus$ $z_(0.975) = plus.minus 1.96$.
  $Z_0 = 0.9664$ does not fall in rejection region → do not reject $H_0$.
- p-value: $2 times$ $P(Z > 0.9664) approx 0.334 > 0.05$ → same decision.
- **Conclusion:** No evidence of a difference in efficacy between the two drugs.

## Connection to other topics

- This is a direct extension of the [[One‑Sample Test for a Population Proportion|one-proportion $z$-test]], now comparing two groups.
- The logic of [[Null and Alternative Hypothesis|hypotheses]], [[Errors in Statistic Hypothesis|errors]], and [[P-Value in Hypothesis Testing|p-values]] remains identical.
- The use of a pooled proportion under $H_0$ is unique to this test — it makes the standard error estimate more precise under the null assumption of equal proportions.
