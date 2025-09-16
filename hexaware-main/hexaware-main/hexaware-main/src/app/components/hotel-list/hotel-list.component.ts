import { Component, ViewChild } from '@angular/core';
import { MatPaginator, PageEvent } from '@angular/material/paginator';
import { Router } from '@angular/router';
import { HotelService } from 'src/app/services/hotel.service';

@Component({
  selector: 'app-hotel-list',
  templateUrl: './hotel-list.component.html',
  styleUrls: ['./hotel-list.component.css']
})
export class HotelListComponent {

  hotelsList: any[] = [];
  pagedHotelsList: any[] = [];
  itemsPerPage: number = 3;
  totalHotels: number = 0;
  pageSizeOptions: number[] = [1, 3,6];

  @ViewChild(MatPaginator) paginator!: MatPaginator;



  constructor(private hotelService: HotelService, private router: Router) { }

  ngOnInit(): void {
    this.getAllHotels();

    
  }

  getAllHotels(): void {
    this.hotelService.getAllHotels().subscribe(
      (data: any) => {
        this.hotelsList = data;
        console.log(this.hotelsList);
        this.totalHotels = this.hotelsList.length;
        this.updatePage();
      },
      (error) => {
        console.error('Error fetching hotels:', error);
        alert('Error fetching Hotels');
      }
    );
  }

  goToLogin() {

    this.router.navigate(['/login']);
  }

  updatePage(): void {
    const startIndex = this.paginator.pageIndex * this.paginator.pageSize;
    const endIndex = startIndex + this.paginator.pageSize;
    this.pagedHotelsList = this.hotelsList.slice(startIndex, endIndex);
  }

  onPageChange(event: PageEvent): void {
    this.paginator.pageIndex = event.pageIndex;
    this.paginator.pageSize = event.pageSize;
    this.updatePage();
  }

}
