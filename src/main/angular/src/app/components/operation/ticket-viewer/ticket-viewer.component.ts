import { Component, OnInit, Inject } from '@angular/core';
import { ITicket } from 'src/app/interfaces/ticket';
import { MatDialogRef,MAT_DIALOG_DATA } from '@angular/material/dialog';
import { DialogData } from 'src/app/interfaces/dialog-data';
import { IWeightTicket } from 'src/app/interfaces/weight-ticket';
import { TicketService } from 'src/app/services/ticket.service';
import { ConfirmationDialogService } from '../../common/ui/confirmation-dialog/confirmation-dialog.service';
import { MatSnackBar } from '@angular/material/snack-bar';

@Component({
  selector: 'app-ticket-viewer',
  templateUrl: './ticket-viewer.component.html',
  styleUrls: ['./ticket-viewer.component.scss']
})
export class TicketViewerComponent implements OnInit {

  ticket: ITicket;
  dataSource: Array<IWeightTicket> = [];
  displayedColumns: string[] = ['position', 'date', 'type', 'product', 'weight', 'net'];
  constructor(public dialogRef: MatDialogRef<TicketViewerComponent>,
    @Inject(MAT_DIALOG_DATA) public data: DialogData, private ticketService: TicketService,
    private confirmationDialog: ConfirmationDialogService, private snackBar: MatSnackBar) { }

  ngOnInit(): void {
    this.ticket = this.data.entity;
    this.orderWeights(this.ticket);
    this.generateDataSource(this.ticket);
  }

  private generateDataSource(ticket: ITicket) {
    const l = ticket.weights.length;
    for (let p = 0; p < l; p++) {
      const w = ticket.weights[p];
      if (p + 1 < l) {
        w.net = w.weight - ticket.weights[p + 1].weight;
      }
      this.dataSource.push(w);
    }
  }

  private orderWeights(ticket: ITicket) {
    ticket.weights.sort((w1, w2) => w1.position - w2.position);
  }

  public print() {
    this.ticketService.reprint(this.ticket.id).subscribe((response) => {
      if (response.code === 0) {
        this.confirmationDialog.showConfirmationDialog(response.message);
      } else {
        this.snackBar.open(response.message, "Descartar");
      }
    });
  }

  public close() {
    this.dialogRef.close();
  }

}