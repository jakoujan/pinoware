import { ISerialPortConfig } from '../components/serial/serial-port-config';

export interface ITicketData {
  printer: string;
  template: string;
  logoPath: string;
  bussinesName: string;
  address: string;
  type: number;
}

export interface ISmtp {
  send: boolean;
  host: string;
  user: string;
  password: string;
  port: number;
  authentication: boolean;
  startTLSEnable: boolean;
}

export interface ICameraConfiguration {
  width: number;
  height: number;
}


export interface IConfiguration {
  ticket: ITicketData;
  smtp: ISmtp;
  serialPrintConfig: ISerialPortConfig;
  cameraConfig: ICameraConfiguration;
  odooConfig: IOdooConfiguration;
}

export interface IOdooConfiguration {
  active: boolean,
  endpoint: string;
  hash: string
}

