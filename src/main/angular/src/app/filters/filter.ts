import { ICamera, ICashMovement, ICashMovementView, ICurrentStock, IPort, IStockMovementDetail, IUser } from '../interfaces/interfaces';

export interface IFilter<T> {
    entity: T;
    startDate: Date;
    endDate: Date;
    page: number;
    rows: number;
    hidden: boolean;
    user?: IUser;
    pageable: boolean;
    open?: boolean;
}

export interface ICurrentStockFilter extends IFilter<ICurrentStock> {
    noStock: boolean;
}

export interface IStockMovementDetailFilter extends IFilter<IStockMovementDetail> {
}

export interface ICashMovementFilter extends IFilter<ICashMovementView> {
}

export interface IPortFilter extends IFilter<IPort> {
}

export interface ICameraFilter extends IFilter<ICamera> {
}


