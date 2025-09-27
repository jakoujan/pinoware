import { IFilter } from "./filter";
import { ITicketMultipleView } from "../interfaces/view/ticket-multiple-view";
export interface ITicketMultipleViewFilter extends IFilter<ITicketMultipleView> {
    open: boolean;
}
