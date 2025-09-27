import { Component, OnInit, Input } from '@angular/core';
import { FormGroup } from '@angular/forms';
import { ITicket } from 'src/app/interfaces/ticket';

@Component({
  selector: 'app-ticket-resume',
  templateUrl: './ticket-resume.component.html',
  styleUrls: ['./ticket-resume.component.scss']
})
export class TicketResumeComponent implements OnInit {

  @Input('ticket')
  ticket: ITicket;

  constructor() { }

  ngOnInit(): void {
  }
}
