import { AfterViewInit, Component, OnInit } from '@angular/core';
import { RxStompService } from '@stomp/ng2-stompjs';
import { environment } from 'src/environments/environment';
import { Message } from '@stomp/stompjs';
import { Subscription } from 'rxjs';
import { CatalogsService } from 'src/app/services/catalogs.service';
import { IPort } from 'src/app/interfaces/interfaces';

interface IIndicator {
  name: string;
  weight: number;
}

@Component({
  selector: 'indicator-container',
  templateUrl: './indicator-container.component.html',
  styleUrls: ['./indicator-container.component.scss']
})
export class IndicatorContainerComponent implements AfterViewInit {

  subscriptions: Array<Subscription> = [];
  ports: Array<IPort> = [];
  indicators: Array<IIndicator> = [];

  constructor(private rxStompService: RxStompService, private catalogService: CatalogsService) { }

  ngAfterViewInit() {
    this.catalogService.ports().subscribe(ports => {
      this.ports = ports;
      this.ports.forEach(port => {
        let indicator: IIndicator = {
          name: port.description,
          weight: 0
        }
        this.startCommunication(port, indicator);
      });
    });
  }

  ngOnDestroy() {
    this.subscriptions.forEach(subs => {
      subs.unsubscribe();
    });
    this.subscriptions = [];
  }


  private startCommunication(port: IPort, indicator: IIndicator) {
    const topic = this.buildTopic(environment.websocket.topicPrefix, port.hash);
    this.indicators.push(indicator);
    let subscription: Subscription = this.rxStompService.watch(topic).subscribe((message: Message) => {
      const response = JSON.parse(message.body);
      if (!response.code) {
        indicator.weight = response.value;
      }
    });
    const configurator = {
      port: port,
      topic: topic
    };
    const v = JSON.stringify(configurator);
    this.rxStompService.publish({ destination: environment.websocket.destination, body: v });
    this.subscriptions.push(subscription);
  }

  private buildTopic(prefix: string, hash: string) {
    return prefix + '/' + hash;
  }

}
