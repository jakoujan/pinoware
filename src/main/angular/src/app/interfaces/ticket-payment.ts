import { IPaymentMethod } from "./interfaces";

export interface ITicketPayment {
    id: number;
    paymentMethod: IPaymentMethod;
    amount: number;
    observations: string;
    remaining?: number;
}
