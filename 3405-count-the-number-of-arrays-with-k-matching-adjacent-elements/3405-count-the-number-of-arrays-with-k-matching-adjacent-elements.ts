const MOD = 1_000_000_007n;

// Fast modular exponentiation: (base^exp) % MOD
function modPow(base: bigint, exp: number): bigint {
    let result = 1n;
    let b = base % MOD;
    while (exp > 0) {
        if (exp & 1) {
            result = (result * b) % MOD;
        }
        b = (b * b) % MOD;
        exp >>= 1;
    }
    return result;
}

// Modular inverse using Fermat's Little Theorem
function modInv(a: bigint): bigint {
    return modPow(a, Number(MOD - 2n));
}

// Combination C(n, k) % MOD
function combination(n: number, k: number): bigint {
    if (k < 0 || k > n) return 0n;
    if (k > n - k) k = n - k; // Optimize by using smaller k
    
    let numerator = 1n;
    let denominator = 1n;
    
    for (let i = 0; i < k; i++) {
        numerator = (numerator * BigInt(n - i)) % MOD;
        denominator = (denominator * BigInt(i + 1)) % MOD;
    }
    
    return (numerator * modInv(denominator)) % MOD;
}

function countGoodArrays(n: number, m: number, k: number): number {
    // Formula: m * (m - 1)^(n - 1 - k) * C(n - 1, k)
    const firstChoices = BigInt(m);
    const power = modPow(BigInt(m - 1), n - 1 - k);
    const comb = combination(n - 1, k);
    
    const result = (firstChoices * power) % MOD;
    const finalResult = (result * comb) % MOD;
    
    return Number(finalResult);
}