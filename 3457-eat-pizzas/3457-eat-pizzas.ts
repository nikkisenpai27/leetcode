function maxWeight(pizzas: number[]): number {
  const n = pizzas.length;
  const days = n / 4;
  const odd = Math.ceil(days / 2);
  const even = days - odd;

  pizzas.sort((a, b) => a - b);

  let totalWeight = 0;

  // Odd days: gain Z from the largest `odd` pizzas
  for (let i = n - odd; i < n; i++) {
    totalWeight += pizzas[i];
  }

  // Even days: gain Y by taking every second largest remaining pizza
  let idx = n - odd - 2;
  for (let d = 0; d < even; d++) {
    totalWeight += pizzas[idx];
    idx -= 2;
  }

  return totalWeight;
}