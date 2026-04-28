import { Component, OnInit } from '@angular/core';
import { Router, RouterModule } from '@angular/router';

@Component({
  selector: 'app-admin-layout',
  imports: [RouterModule],
  templateUrl: './admin-layout.html',
  styleUrl: './admin-layout.scss',
})
export class AdminLayout implements OnInit {
  public isLoading: boolean = true;
  constructor(private router: Router) {}
  userconnect = JSON.parse(localStorage.getItem('userconnect')!);
  logout() {
    localStorage.clear();
    this.router.navigate(['/']);
  }
  ngOnInit() {
    setTimeout(() => {
      this.isLoading = false;
    }, 500);
  }
}
