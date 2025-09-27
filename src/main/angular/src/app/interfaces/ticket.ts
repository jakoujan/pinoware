import { ICompany } from './company';
import { IVehicle } from './vehicle';
import { IVehicleType } from './vehicle-type';
import { IHauler } from './hauler';
import { IWeightTicket } from "./weight-ticket";
import { IImageTicket } from "./image-ticket";
import { IForm } from './form';
import { ITicketPayment } from './ticket-payment';
import { IPort, IProduct, IUser } from './interfaces';

export interface ITicket {
    id: number;
    company: ICompany;
    product: IProduct;
    port: IPort;
    user: IUser;
    status: number;
    type: number;
    transaction: number;
    date: Date;
    purchaseOrder: string;
    inputDate: Date;
    tareWeight: number;
    outputDate: Date;
    grossWeight: number;
    truckId: string;
    operator: string;
    driverLicenseCode: string;
    source: string;
    destination: string;
    trailerCode: string;
    netWeight: number;
    observation: string;
    vehicle: IVehicle;
    price: number;
    charged: boolean;
    vehicleType: IVehicleType;
    hauler: IHauler;
    applyAdjust: boolean;
    adjust: number;
    adjustType: number;
    print?: boolean;
    copies?: number;
    weights?: Array<IWeightTicket>;
    images?: Array<IImageTicket>;
    close?: boolean;
    publicScale?: boolean;
    form: IForm;
    payments?: Array<ITicketPayment>;
    products: Array<ITicketProduct>;
}

export interface ITicketProduct {
    id: number;
    product: IProduct;
    weight: number;
    weightPosition: number;
    amount: number;
}