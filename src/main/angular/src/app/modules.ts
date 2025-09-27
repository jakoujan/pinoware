export interface Module {
  title: string;
  icon: string;
  id: string;
  opened: boolean;
  submodules: Array<Submodule>;
}

export interface Submodule {
  name: string,
  id: string,
  uri: string,
  icon: string,
  default: boolean,
  active: boolean
}

export interface Permission {
  id: string;
  name: string;
  submodules: Array<Action>;
}

export interface Action {
  id: string;
  name: string;
  access: boolean;
  write: boolean;
}

export const MODULES: Array<Module> = [
  {
    title: 'Operación',
    icon: 'device_hub',
    id: 'operation',
    submodules: [
      {
        name: 'Ticket de pesaje sencillo',
        id: 'tickets',
        uri: '/modules/tickets',
        icon: '',
        default: false,
        active: false
      },
      {
        name: 'Inventario',
        id: 'stock',
        uri: '/modules/stock',
        icon: '',
        default: false,
        active: false
      },
      {
        name: 'Administración de caja',
        id: 'payment-cash-administration',
        uri: '/modules/payment-cash-administration',
        icon: '',
        default: false,
        active: false
      }
      /*{
        name: 'Ticket de pesaje multiple',
        id: 'tickets-multiple',
        uri: '/modules/tickets/multiples',
        icon: '',
        default: false,
        active: false
      }*/
    ],
    opened: false
  }/*,
  {
    title: 'Reportes',
    icon: 'article',
    id: 'reports',
    submodules: [
      {
        name: 'Tickets',
        id: 'ticketReport',
        uri: '/reports/tickets',
        icon: '',
        default: false,
        active: false
      }
    ],
    opened: false
  }*/,
  {
    title: 'Administración',
    icon: 'settings',
    id: 'administration',
    submodules: [
      {
        name: 'Usuarios',
        id: 'users',
        uri: '/modules/users',
        icon: 'supervisor_account',
        default: false,
        active: false
      },
      {
        name: 'Compañias',
        id: 'companies',
        uri: '/modules/companies',
        icon: 'supervisor_account',
        default: false,
        active: false
      },
      {
        name: 'Puertos de conexión',
        id: 'ports',
        uri: '/modules/ports',
        icon: 'supervisor_account',
        default: false,
        active: false
      },
      {
        name: 'Vehiculos',
        id: 'vehicles',
        uri: '/modules/vehicles',
        icon: '',
        default: false,
        active: false
      },
      {
        name: 'Productos',
        id: 'products',
        uri: '/modules/products',
        icon: '',
        default: false,
        active: false
      },
      {
        name: 'Tipos de vehiculo',
        id: 'vehicleType',
        uri: '/modules/vehicles/types',
        icon: '',
        default: false,
        active: false
      },
      {
        name: 'Transportistas',
        id: 'haulers',
        uri: '/modules/haulers',
        icon: '',
        default: false,
        active: false
      },
      {
        name: 'Cámaras',
        id: 'cameras',
        uri: '/modules/cameras',
        icon: '',
        default: false,
        active: false
      },
      {
        name: 'Metodos de pago',
        id: 'payment-methods',
        uri: '/modules/payment/methods',
        icon: '',
        default: false,
        active: false
      },
      {
        name: 'Formatos',
        id: 'forms',
        uri: '/modules/forms',
        icon: '',
        default: false,
        active: false
      },
      {
        name: 'Configuración',
        id: 'configuration',
        uri: '/modules/configuration',
        icon: '',
        default: false,
        active: false
      }
    ],
    opened: false
  }

];
