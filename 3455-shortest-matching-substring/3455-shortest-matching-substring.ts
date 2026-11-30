function shortestMatchingSubstring(s: string, p: string): number {
  const firstStar = p.indexOf("*");
  const secondStar = p.indexOf("*", firstStar + 1);

  const a = p.slice(0, firstStar);
  const b = p.slice(firstStar + 1, secondStar);
  const c = p.slice(secondStar + 1);

  const startsA = findAllStarts(s, a);
  const startsB = findAllStarts(s, b);
  const startsC = findAllStarts(s, c);

  let ans = s.length + 1;
  let j = 0;
  let k = 0;

  for (const i of startsA) {
    while (j < startsB.length && startsB[j] < i + a.length) {
      j++;
    }
    if (j === startsB.length) break;

    while (k < startsC.length && startsC[k] < startsB[j] + b.length) {
      k++;
    }
    if (k === startsC.length) break;

    const length = startsC[k] + c.length - i;
    if (length < ans) {
      ans = length;
    }
  }

  return ans > s.length ? -1 : ans;
}

function findAllStarts(text: string, pattern: string): number[] {
  const n = text.length;
  if (pattern.length === 0) {
    // An empty literal matches at any position from 0 to n (including empty substring at end)
    return Array.from({ length: n + 1 }, (_, idx) => idx);
  }

  const m = pattern.length;
  const lps = new Array<number>(m).fill(0);

  for (let i = 1, len = 0; i < m; ) {
    if (pattern[i] === pattern[len]) {
      len++;
      lps[i] = len;
      i++;
    } else if (len > 0) {
      len = lps[len - 1];
    } else {
      i++;
    }
  }

  const starts: number[] = [];
  for (let i = 0, j = 0; i < n; ) {
    if (text[i] === pattern[j]) {
      i++;
      j++;
      if (j === m) {
        starts.push(i - m);
        j = lps[j - 1];
      }
    } else if (j > 0) {
      j = lps[j - 1];
    } else {
      i++;
    }
  }

  return starts;
}