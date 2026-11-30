function maxSubstringLength(s: string, k: number): boolean {
  if (k === 0) return true;

  const n = s.length;
  const first = new Array<number>(26).fill(n);
  const last = new Array<number>(26).fill(-1);

  for (let i = 0; i < n; i++) {
    const code = s.charCodeAt(i) - 97;
    if (first[code] === n) {
      first[code] = i;
    }
    last[code] = i;
  }

  const intervals: Array<[number, number]> = [];

  for (let c = 0; c < 26; c++) {
    if (first[c] === n) continue;

    let left = first[c];
    let right = last[c];

    // Expand [left, right] until every character inside is fully contained
    let i = left;
    while (i <= right) {
      const code = s.charCodeAt(i) - 97;
      if (first[code] < left) {
        left = first[code];
        i = left; // Restart scan from the expanded left boundary
        continue;
      }
      if (last[code] > right) {
        right = last[code];
      }
      i++;
    }

    // Substring cannot be the entire string s
    if (left === 0 && right === n - 1) continue;

    intervals.push([left, right]);
  }

  // Greedy selection of maximum non-overlapping intervals (sort by end index)
  intervals.sort((a, b) => a[1] - b[1]);

  let count = 0;
  let prevEnd = -1;

  for (const [start, end] of intervals) {
    if (start > prevEnd) {
      count++;
      prevEnd = end;
      if (count >= k) return true;
    }
  }

  return count >= k;
}