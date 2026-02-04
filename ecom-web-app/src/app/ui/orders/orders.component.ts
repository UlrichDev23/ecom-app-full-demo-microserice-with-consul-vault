import { HttpClient } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';

@Component({
  selector: 'app-orders',
  templateUrl: './orders.component.html',
  styleUrl: './orders.component.css'
})
export class OrdersComponent implements OnInit{
  private customerId!:number;
  public orders:any;

  constructor(private http:HttpClient, private activedRoute:ActivatedRoute, 
    private route:Router){}

  ngOnInit(): void {
    this.customerId=this.activedRoute.snapshot.params['id'];
      this.http.get("http://localhost:9999/order-service/orders/search/byCustomerId?projection=fullOrder&customerId="+this.customerId).subscribe({
        next:(data)=>{
          this.orders=data;
        },
        error:(err)=>{
          console.log(err);
        }

      })
  }

  getOrderDetails(o:any){
    this.route.navigateByUrl("/order-details/"+o.id);
  }

}
