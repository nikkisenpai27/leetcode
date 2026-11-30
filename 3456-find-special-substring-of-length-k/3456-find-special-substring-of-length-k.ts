function hasSpecialSubstring(s: string, k: number): boolean {
  let runLength = 1;

  for (let i = 1; i < s.length; i++) {
    if (s[i] === s[i - 1]) {
      runLength++;
    } else {
      if (runLength === k) {
        return true;
      }
      runLength = 1;
    }
  }

  return runLength === k;
}

//ありがとうございます　