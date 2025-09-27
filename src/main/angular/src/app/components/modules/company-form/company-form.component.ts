import { Component, Inject, OnInit, AfterViewInit } from '@angular/core';
import { UntypedFormBuilder, Validators, UntypedFormGroup } from '@angular/forms';
import { MatDialogRef,MAT_DIALOG_DATA } from '@angular/material/dialog';
import { DialogData } from 'src/app/interfaces/dialog-data';
import { Module, MODULES, Permission, Action } from "src/app/modules";
import { MatCheckboxChange } from '@angular/material/checkbox';
import { CompanyService } from 'src/app/services/company.service';
import { CatalogsService } from 'src/app/services/catalogs.service';
import { ICategory } from 'src/app/interfaces/category';

@Component({
  selector: 'app-company-form',
  templateUrl: './company-form.component.html',
  styleUrls: ['./company-form.component.scss']
})
export class CompanyFormComponent implements OnInit, AfterViewInit {
  form: UntypedFormGroup;
  categories: Array<ICategory> = [];
  constructor(private fb: UntypedFormBuilder, public dialogRef: MatDialogRef<CompanyFormComponent>,
    @Inject(MAT_DIALOG_DATA) public data: DialogData, private companyService: CompanyService, private catalogService: CatalogsService) { }

  ngOnInit(): void {
    this.catalogService.categories().subscribe(categories => this.categories = categories);
    this.form = this.fb.group({
      name: [this.data.entity.name, Validators.required],
      email: [this.data.entity.email, Validators.compose([Validators.required, Validators.email])],
      category: [this.data.entity.category, Validators.required],
      telephone: [this.data.entity.telephone, Validators.required],
      taxId: [this.data.entity.taxId, Validators.required],
      address: [this.data.entity.address, Validators.required],
      settlement: [this.data.entity.settlement, Validators.required],
      city: [this.data.entity.city, Validators.required],
      postalCode: [this.data.entity.postalCode, Validators.required],
      state: [this.data.entity.state, Validators.required],
      country: [this.data.entity.country, Validators.required],
      contact: [this.data.entity.contact, Validators.required]
    });
  }

  ngAfterViewInit() {

  }

  save() {
    this.data.entity.name = this.form.controls.name.value;
    this.data.entity.email = this.form.controls.email.value;
    this.data.entity.category = this.form.controls.category.value;
    this.data.entity.telephone = this.form.controls.telephone.value;
    this.data.entity.taxId = this.form.controls.taxId.value;
    this.data.entity.address = this.form.controls.address.value;
    this.data.entity.settlement = this.form.controls.settlement.value;
    this.data.entity.city = this.form.controls.city.value;
    this.data.entity.postalCode = this.form.controls.postalCode.value;
    this.data.entity.state = this.form.controls.state.value;
    this.data.entity.country = this.form.controls.country.value;
    this.data.entity.contact = this.form.controls.contact.value;

    this.dialogRef.close(this.data);
  }

  close() {
    this.dialogRef.close();
  }

  compare(val1, val2) {
    return val1.id === val2.id;
  }
}
