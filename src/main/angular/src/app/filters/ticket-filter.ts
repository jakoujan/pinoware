import { IFilter } from './filter';
import { ITicketView } from "../interfaces/view/ticket-view";

export interface ITicketFilter extends IFilter<ITicketView> {
    open: boolean;
}
