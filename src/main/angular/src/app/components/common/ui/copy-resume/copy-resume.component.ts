import { Component, OnInit, Input } from '@angular/core';
import { FormGroup } from '@angular/forms';
import { ITicket } from 'src/app/interfaces/ticket';

@Component({
  selector: 'app-copy-resume',
  templateUrl: './copy-resume.component.html',
  styleUrls: ['./copy-resume.component.scss']
})
export class CopyResumeComponent implements OnInit {

  @Input('ticket')
  ticket: ITicket;

  constructor() { }

  ngOnInit(): void {
  }

}
