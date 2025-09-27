import { IUser } from "./interfaces";

export interface Session {
    user: IUser;
    token: string;
    csrf: string;
}
