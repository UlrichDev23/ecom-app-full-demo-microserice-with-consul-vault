import { HttpClient } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';

@Component({
  selector: 'app-customers',
  templateUrl: './customers.component.html',
  styleUrl: './customers.component.css',
})
export class CustomersComponent implements OnInit {
  public customers: any;

  constructor(private http: HttpClient, private route: Router) {}

  ngOnInit() {
    this.http
      .get('http://localhost:9999/customer-service/customers')
      .subscribe({
        next: (data) => {
          this.customers = data;
        },
        error: (err) => {
          console.log(err);
        },
      });
  }

  getOrders(c: any) {
    this.route.navigateByUrl('/orders/' + c.id);
  }
}
