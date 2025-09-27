import { Component, OnInit, Input } from '@angular/core';
import { IPort } from 'src/app/interfaces/interfaces';


@Component({
  selector: 'app-scale-resume',
  templateUrl: './scale-resume.component.html',
  styleUrls: ['./scale-resume.component.scss']
})
export class ScaleResumeComponent implements OnInit {
  
  @Input()
  port: IPort

  constructor() { }

  ngOnInit(): void {

  }

  get scale(): string {
    return this.port ? this.port.description : '';
  }

  get show(): boolean {
    return this.port !== undefined;
  }

}
