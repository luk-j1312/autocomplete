# Autocomplete

## Overview
This project implements an efficient **autocomplete system** for weighted query terms. Given a prefix, the program returns all matching terms whose query strings begin with that prefix, ranked in descending order by weight.

This mirrors production autocomplete systems used in search engines, recommendation systems, and predictive text interfaces, where low-latency query completion is essential.

## Approach
The implementation optimizes prefix search using a combination of:

- **Lexicographic sorting** of all terms by query string  
- **Binary search** to locate the first and last matching prefix in logarithmic time  
- **Weight-based sorting** to rank matches by relevance  

Because all terms are preprocessed and immutable, query-time performance is significantly improved.

## Implementation Details
The system includes:

- A `Term` data type representing:
  - Query string
  - Associated weight
- Natural ordering by lexicographic query string
- Custom comparators for:
  - Reverse weight order
  - Prefix-based comparison using only the first *r* characters
- Efficient range search over sorted terms to identify all prefix matches

For a prefix of length *r*, matching terms are found using binary search in **O(log n)** time, followed by sorting the result set by weight.

## Concepts Used
- Binary search  
- Custom ordering with `Comparable` and `Comparator`  
- Sorting and ranking algorithms  
- Time complexity optimization  
- API design for immutable data structures  

## Purpose
This assignment demonstrates how careful preprocessing and algorithm design can support fast, scalable query suggestion systems under strict performance constraints.