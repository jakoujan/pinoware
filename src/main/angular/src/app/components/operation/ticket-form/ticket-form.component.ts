import { Component, OnInit } from '@angular/core';
import { UntypedFormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { SessionStorage } from 'ngx-webstorage';
import { Subject } from 'rxjs';
import { ICameraImage } from 'src/app/interfaces/camera-image';
import { IPort } from 'src/app/interfaces/interfaces';
import { Session } from 'src/app/interfaces/session';
import { ITicket } from 'src/app/interfaces/ticket';
import { CatalogsService } from 'src/app/services/catalogs.service';
import { NavigationService } from 'src/app/services/navigation.service';
import { constants } from 'src/environments/environment';



@Component({
  selector: 'app-ticket-form',
  templateUrl: './ticket-form.component.html',
  styleUrls: ['./ticket-form.component.scss']
})
export class TicketFormComponent implements OnInit {

  @SessionStorage(constants.TICKET)
  ticket: ITicket;

  @SessionStorage(constants.SESSION)
  session: Session;

  form: FormGroup;
  ticketForm: FormGroup;
  weightForm: FormGroup;
  transactionForm: FormGroup;
  paymentForm: FormGroup;
  paymentsForm: FormGroup;
  printForm: FormGroup;
  ports: Array<IPort> = [];
  scaleType: number = 0;

  images: Array<ICameraImage> = [];

  onSaveClick: Subject<undefined> = new Subject();

  constructor(private router: Router, private navigationService: NavigationService, private formBuilder: UntypedFormBuilder, private catalogService: CatalogsService) { }

  ngOnInit(): void {
    this.catalogService.ports().subscribe(ports => this.ports = ports);

    this.form = this.formBuilder.group({
      publicScale: [this.ticket.publicScale],
      port: [this.ticket.port, Validators.required],
    });

    this.form.get('port').valueChanges.subscribe((value: IPort) => {
      this.scaleType = value.scaleType;
      this.ticket.port = value;
      this.ticket.type = this.scaleType;
    });

    this.form.get('publicScale').valueChanges.subscribe((value: boolean) => {
      this.ticket.publicScale = value;
    });

    if(this.ticket.port) {
      this.scaleType = this.ticket.port.scaleType;
    }

  }

  public showImages(images: Array<ICameraImage>) {
    this.images = images;
  }

  public save() {
    this.onSaveClick.next();
  }

  public close() {
    this.router.navigate(['modules/tickets']).then(() => {
      this.navigationService.navigateById('tickets');
    });
  }

  compare(val1, val2) {
    return val1 && val2 ? val1.id === val2.id : false;
  }
}
