export interface Item {
    id: number | string;
    description: string;
}

export interface IModule {
    id: string;
    submodules: Array<ISubmodule>;
}

export interface ISubmodule {
    id: string;
    access: boolean;
    write: boolean;
}

export interface IUser {
    id: number;
    name: string;
    username: string;
    email: string;
    password?: string;
    active: boolean;
    modules: Array<IModule>;
    api_token?: string;
    grant_type?: string;
}

export interface IProduct {
    id: number;
    shortDescription: string;
    largeDescription: string;
    observations: string;
    active: boolean;
    purchasePrice: number;
    salePrice: number;
}

export interface IStock {
    id: number;
    product: IProduct;
    currentStock: number;
    lastAdded: Date;
}

export interface ICurrentStock {
    id: number;
    productId: number;
    shortDescription: string;
    currentStock: number;
}

export interface IStockMovementDetail {
    id: number;
    name: string;
    userId: number;
    ticketId: number;
    currentStock: number;
    quantity: number;
    movementType: number;
    movementDate: Date;
    stockId: number;
    imageNumber: number;
}

export interface IStockTransfer {
    toProduct: number;
    fromProduct: number;
    quantity: number;
    port: IPort;
}

export interface IPaymentMethod {
    id: number;
    paymentMethod: string;
}

export interface ICashMovementType {
    id: number;
    description: string;
}

export interface ICashMovement {
    id: number;
    amount: number;
    movementDate: Date;
    concept: string;
    active: boolean;
    movementType: ICashMovementType;
    paymentMethod: IPaymentMethod;
    user: IUser;
}

export interface ICashMovementView {
    id: number;
    user: string;
    userId: number;
    movementType: string;
    movementTypeId: number;
    amount: number;
    movementDate: Date;
    paymentMethod: string;
    paymentMethodId: number;
    concept: string;
    active: boolean;
}

export interface ICashRegister {
    id: number;
    movementType: number;
    movementDate: Date;
    amount: number;
    observations: string;
    user: IUser;
}

export interface ICashRegisterDTO {
    user: IUser;
    date: Date;
}

export interface ICamera {
    id: number;
    port: IPort;
    description: string;
    host: string;
    url: string;
    securityType: number;
    username: string;
    password: string;
}

export interface IPort {
    id: number;
    description: string;
    hash: string;
    type: number;
    scaleType: number;
    mtType: boolean;
    name: string;
    ipAddress: string;
    port: number;
    baudrate: number;
    parity: number;
    databits: number;
    stopbits: number;
    active: boolean;
}

