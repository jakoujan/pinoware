import { Component, OnInit, Input } from '@angular/core';
import { FormGroup } from '@angular/forms';
import { ITicket } from 'src/app/interfaces/ticket';

@Component({
  selector: 'app-weight-resume',
  templateUrl: './weight-resume.component.html',
  styleUrls: ['./weight-resume.component.scss']
})
export class WeightResumeComponent implements OnInit {
  
  @Input()
  ticket: ITicket;

  constructor() { }

  ngOnInit(): void {
  }
}
