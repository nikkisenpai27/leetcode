class Cashier {
    private readonly n: number;
    private readonly discount: number;
    private readonly priceMap: Map<number, number>;
    private customerCount: number;

    constructor(n: number, discount: number, products: number[], prices: number[]) {
        this.n = n;
        this.discount = discount;
        this.priceMap = new Map<number, number>();
        this.customerCount = 0;

        for (let i = 0; i < products.length; i++) {
            this.priceMap.set(products[i], prices[i]);
        }
    }

    getBill(product: number[], amount: number[]): number {
        this.customerCount++;

        let subtotal = 0;
        for (let i = 0; i < product.length; i++) {
            const unitPrice = this.priceMap.get(product[i]) ?? 0;
            subtotal += unitPrice * amount[i];
        }

        if (this.customerCount % this.n === 0) {
            return subtotal * ((100 - this.discount) / 100);
        }

        return subtotal;
    }
}