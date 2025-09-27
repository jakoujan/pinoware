import { ICategory } from "./category";

export interface ICompany {
    id: number;
    category: ICategory;
    name: string;
    telephone: string;
    email: string;
    taxId: string;
    address: string;
    settlement: string;
    city: string;
    postalCode: string;
    state: string;
    country: string;
    contact: string;
    active: boolean;
}
