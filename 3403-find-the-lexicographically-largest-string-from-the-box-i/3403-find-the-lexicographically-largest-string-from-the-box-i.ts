function answerString(word: string, numFriends: number): string {
    // If there is only one friend, the entire word is the only part.
    if (numFriends === 1) {
        return word;
    }

    const n = word.length;
    // The maximum length a single part can have.
    // We need to leave at least (numFriends - 1) characters for the other friends.
    const maxLen = n - numFriends + 1;

    let result = "";

    // Try every possible starting index for the substring.
    for (let i = 0; i < n; i++) {
        // The substring from index i can be at most maxLen long,
        // and it cannot exceed the end of the string.
        const currentLen = Math.min(maxLen, n - i);
        const candidate = word.substring(i, i + currentLen);

        // Update result if the candidate is lexicographically larger.
        if (candidate > result) {
            result = candidate;
        }
    }

    return result;
}