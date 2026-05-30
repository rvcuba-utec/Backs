---
title: Errors in Statistical Hypothesis Testing
date: 2026-05-28
tags:
  - statistics
  - hypothesis-testing
  - errors
  - university
---

Every time we make a [[Statistical Hypothesis|statistical decision]], there are four possible outcomes, depending on our decision and the [[Null and Alternative Hypothesis]]. These errors are controlled by the [[Confidence Interval|confidence level]] and significance level used in inference.

| Decision / Reality      | $H_0$ is True                     | $H_0$ is False                     |
| ----------------------- | --------------------------------- | ---------------------------------- |
| Reject $H_0$            | **Type I Error** (false positive) | Correct decision (power)           |
| Do not reject $H_0$     | Correct decision (confidence)     | **Type II Error** (false negative) |

## Type I Error

Rejecting $H_0$ when it is actually true. Error $alpha$

$alpha = P("Reject " H_0 divides H_0 " is true")$ → significance level.

## Type II Error

Not rejecting $H_0$ when it is actually false. Error $beta$

$beta = P("Do not reject " H_0 divides H_0 " is false")$.

## Important Concepts

- **Power of the test:** $1 - beta$, the probability of correctly rejecting a false $H_0$ (critical in [[Hypothesis Testing Mean|testing procedures]]).
- **Confidence level:** $1 - alpha$, the probability of correctly not rejecting a true $H_0$ (related to [[Confidence Interval|confidence intervals]]).

## Important relationships

- $alpha$ and $beta$ do not sum to 1. They are inversely related (generally, reducing one increases the other).
- The only way to reduce both simultaneously is to increase the sample size $n$.
- The choice of $alpha$ depends on the context: which error is more costly?

## Example (parachutist)

- $H_0$: The equipment is correctly installed (I jump).
- $H_a$: The equipment is faulty (I do not jump).
- **Type I error:** I think the equipment is faulty, but it is actually fine → I lose the chance to jump (less severe).
- **Type II error:** I think the equipment is fine, but it is faulty → I jump and die (more severe).

Here the Type II error is more serious, so we might tolerate a higher $alpha$ to keep $beta$ low.
