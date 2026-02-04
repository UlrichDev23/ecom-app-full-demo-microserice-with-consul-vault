import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';

@Component({
  selector: 'app-order-details',
  templateUrl: './order-details.component.html',
  styleUrl: './order-details.component.css'
})
export class OrderDetailsComponent implements OnInit{

  public orderId!:number;
  public orderDetails:any;

  constructor(private http:HttpClient, private activedRoute:ActivatedRoute){}
  
  ngOnInit(){
    this.orderId=this.activedRoute.snapshot.params['orderId'];
    this.http.get("http://localhost:9999/order-service/api/orders/"+this.orderId).subscribe({
      next:(data)=>{
        this.orderDetails=data
      },
      error:(err)=>{
        console.log(err);
      }
    })
  }

}
