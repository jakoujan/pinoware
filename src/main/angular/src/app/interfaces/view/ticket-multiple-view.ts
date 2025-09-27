export interface ITicketMultipleView {
    ticketId: number;
    type: number;
    status: number;
    companyId: number;
    company: string;
    truckId: string;
    ticketDate: Date;
    weightsCount: number;
    transaction: number
}
