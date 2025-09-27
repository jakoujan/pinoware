export interface ITicketView {
    ticketId: number;
    type: number;
    status: number;
    companyId: number;
    company: string;
    productId: number;
    product: string;
    truckId: string;
    netWeight: number;
    tareWeight: number;
    grossWeight: number;
    adjust: number;
    transaction: number;
    price: number;
    publicScale: boolean;
}