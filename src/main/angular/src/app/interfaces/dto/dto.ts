import { IUser } from "../interfaces";

export interface ISession {
    user: IUser;
    token: string;
}