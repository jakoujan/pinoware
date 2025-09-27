import { Component, Inject, OnInit, AfterViewInit } from '@angular/core';
import { UntypedFormBuilder, Validators, UntypedFormGroup } from '@angular/forms';
import { MatDialogRef,MAT_DIALOG_DATA } from '@angular/material/dialog';
import { DialogData } from 'src/app/interfaces/dialog-data';
import { ProductService } from 'src/app/services/product.service';
import { CatalogsService } from 'src/app/services/catalogs.service';
import { onlyNumber } from 'src/app/helpers/validation-helpers';
import { IProduct } from 'src/app/interfaces/interfaces';


@Component({
  selector: 'app-product-form',
  templateUrl: './product-form.component.html',
  styleUrls: ['./product-form.component.scss']
})
export class ProductFormComponent implements OnInit, AfterViewInit {
  product: IProduct;

  form: UntypedFormGroup;
  constructor(private fb: UntypedFormBuilder, public dialogRef: MatDialogRef<ProductFormComponent>,
    @Inject(MAT_DIALOG_DATA) public data: DialogData, private productService: ProductService, private catalogService: CatalogsService) { }

  ngOnInit(): void {
    this.product = this.data.entity;

    this.form = this.fb.group({
      shortDescription: [this.product.shortDescription, Validators.required],
      largeDescription: [this.product.largeDescription, Validators.required],
      purchasePrice: [this.product.purchasePrice, Validators.compose([Validators.required, onlyNumber, Validators.min(0)])],
      salePrice: [this.product.salePrice, Validators.compose([Validators.required, onlyNumber, Validators.min(0)])],
      observations: [this.product.observations],
    });
  }

  ngAfterViewInit() {

  }

  save() {
    this.product.shortDescription = this.form.get('shortDescription').value;
    this.product.largeDescription = this.form.get('largeDescription').value;
    this.product.observations = this.form.get('observations').value;
    this.product.salePrice = this.form.get('salePrice').value;
    this.product.purchasePrice = this.form.get('purchasePrice').value;
    this.dialogRef.close(this.product);
  }

  close() {
    this.dialogRef.close();
  }

}
