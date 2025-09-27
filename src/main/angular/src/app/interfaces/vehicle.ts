import { IVehicleType } from "./vehicle-type";

export interface IVehicle {
    id: number;
    description: string;
    plates: string;
    driver: string;
    observations: string;
    active: boolean;
    weight: number;
    vehicleType: IVehicleType;
}
