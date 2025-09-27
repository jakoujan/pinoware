import { IProduct, IUser } from "./interfaces";
import { IWeightType } from "./weight-type";

export interface IWeightTicket {
    id: number;
    product: IProduct;
    user: IUser;
    type: IWeightType;
    date: Date;
    weight: number;
    net?: number;
    position: number;
}
