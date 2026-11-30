interface IntervalItem {
    l: number;
    r: number;
    weight: number;
    idx: number;
}

interface DPState {
    weight: number;
    indices: number[];
}

function compareArraysLex(a: number[], b: number[]): number {
    const len = Math.min(a.length, b.length);
    for (let i = 0; i < len; i++) {
        if (a[i] !== b[i]) {
            return a[i] - b[i];
        }
    }
    return a.length - b.length;
}

function isBetter(candidate: DPState, current: DPState): boolean {
    if (candidate.weight !== current.weight) {
        return candidate.weight > current.weight;
    }
    return compareArraysLex(candidate.indices, current.indices) < 0;
}

function maximumWeight(intervals: number[][]): number[] {
    const n = intervals.length;
    const items: IntervalItem[] = intervals.map(([l, r, weight], idx) => ({
        l,
        r,
        weight,
        idx,
    }));

    // Sort by start time l so binary search can find the first interval with l > current.r
    items.sort((a, b) => a.l - b.l);

    // Find the smallest index k > startPos such that items[k].l > targetRight
    function findNextNonOverlapping(startPos: number, targetRight: number): number {
        let lo = startPos;
        let hi = n;
        while (lo < hi) {
            const mid = lo + Math.floor((hi - lo) / 2);
            if (items[mid].l > targetRight) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    // memo[i][rem] stores best { weight, indices } from index i onward with `rem` picks left
    const memo: (DPState | null)[][] = Array.from({ length: n + 1 }, () =>
        Array<DPState | null>(5).fill(null)
    );

    function dfs(i: number, rem: number): DPState {
        if (i === n || rem === 0) {
            return { weight: 0, indices: [] };
        }

        const cached = memo[i][rem];
        if (cached !== null) {
            return cached;
        }

        // Option 1: Skip current interval
        let best = dfs(i + 1, rem);

        // Option 2: Take current interval (strictly non-overlapping requires next.l > current.r)
        const nextIdx = findNextNonOverlapping(i + 1, items[i].r);
        const takeRest = dfs(nextIdx, rem - 1);
        const mergedIndices = [items[i].idx, ...takeRest.indices].sort((a, b) => a - b);
        const takeCandidate: DPState = {
            weight: items[i].weight + takeRest.weight,
            indices: mergedIndices,
        };

        if (isBetter(takeCandidate, best)) {
            best = takeCandidate;
        }

        memo[i][rem] = best;
        return best;
    }

    return dfs(0, 4).indices;
}