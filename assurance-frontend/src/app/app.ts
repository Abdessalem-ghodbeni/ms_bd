import { Component, OnDestroy, OnInit, Renderer2, signal } from '@angular/core';
import { NavigationEnd, Router, RouterOutlet } from '@angular/router';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet],
  templateUrl: './app.html',
  styleUrl: './app.scss',
})
export class App implements OnInit, OnDestroy {
  protected readonly title = signal('assurance-frontend');
  private stylesheets: HTMLLinkElement[] = [];
  constructor(
    private router: Router,
    private renderer: Renderer2,
  ) {
    this.checkTokenExpiration();
  }

  ngOnInit() {
    const paths = [
      '/signin',
      '/modifier-password',
      '/confirmer-reset-password',
      '/forget-password',
      '/agent',
      '',
    ];
    const pathAccount = ['/client', '/admin', '/access-Denied'];
    this.router.events.subscribe((event) => {
      if (event instanceof NavigationEnd) {
        if (pathAccount.some((path) => event.url.includes(path))) {
          this.loadScript('/assets/js/vendors/darkMode.js');
          this.loadScript('/assets/libs/%40popperjs/core/dist/umd/popper.min.js');
          this.loadScript('/assets/libs/%40yaireo/tagify/dist/tagify.js');
          this.loadScript('/assets/libs/bootstrap/dist/js/bootstrap.min.js');
          this.loadScript('/assets/libs/simplebar/dist/simplebar.min.js');
          this.loadScript('/assets/js/theme.min.js');
          this.loadScript('/assets/libs/apexcharts/dist/apexcharts.min.js');
          this.loadScript('/assets/js/vendors/chart.js');

          this.loadScript('/assets/libs/dragula/dist/dragula.min.js');
          this.loadScript('/assets/js/vendors/customDragula.js');

          this.loadScript('/assets/libs/flatpickr/dist/flatpickr.min.js');
          this.loadScript('/assets/js/vendors/flatpickr.js');

          this.loadScript('/assets/libs/choices.js/public/assets/scripts/choices.min.js');
          this.loadScript('/assets/js/vendors/choice.js');

          //  tylesheets style
          this.loadStylesheet('/assets/libs/flatpickr/dist/flatpickr.min.js');
          this.loadStylesheet('/assets/js/vendors/darkMode.js');
          this.loadStylesheet('/assets/fonts/feather/feather.css');
          this.loadStylesheet('/assets/libs/bs-stepper/dist/css/bs-stepper.min.css');
          this.loadStylesheet('/assets/libs/%40yaireo/tagify/dist/tagify.css');
          this.loadStylesheet('/assets/libs/bootstrap-icons/font/bootstrap-icons.min.css');
          this.loadStylesheet('/assets/libs/simplebar/dist/simplebar.min.css');
          this.loadStylesheet('/assets/css/theme.min.css');
          this.loadStylesheet('/assets/css/bootstrap.min.css');
          this.loadStylesheet('/assets/css/bootstrap.min.css');

          this.loadStylesheet('/assets/libs/dragula/dist/dragula.min.css');
        }

        if (paths.some((path) => event.url.includes(path))) {
          this.loadScript(
            '/assets/home-dependance/vendor/bootstrap/dist/js/bootstrap.bundle.min.js',
          );
          this.loadScript('/assets/home-dependance/vendor/ityped/index.js');
          this.loadScript('/assets/home-dependance/vendor/swiper/swiper-bundle.min.js');

          this.loadScript('/assets/home-dependance/js/functions.js');

          this.loadStylesheet('/assets/home-dependance/vendor/font-awesome/css/all.min.css');
          this.loadStylesheet('/assets/home-dependance/vendor/bootstrap-icons/bootstrap-icons.css');
          this.loadStylesheet('/assets/home-dependance/vendor/swiper/swiper-bundle.min.css');
          this.loadStylesheet('/assets/home-dependance/css/style.css');
        }
      }
    });
  }
  loadStylesheet(url: string) {
    const link = this.renderer.createElement('link');
    link.rel = 'stylesheet';
    link.href = url;
    link.type = 'text/css';
    this.renderer.appendChild(document.head, link);
    this.stylesheets.push(link);
  }

  ngOnDestroy() {
    this.stylesheets.forEach((link) => {
      this.renderer.removeChild(document.head, link);
    });
  }
  loadScript(scriptUrl: string) {
    const script = this.renderer.createElement('script');
    script.src = scriptUrl;
    script.type = 'text/javascript';
    script.async = true;
    this.renderer.appendChild(document.body, script);
  }
  showSessionExpiredAlert() {
    Swal.fire({
      title: 'Votre session a expiré',
      text: 'Vous devez vous reconnecter.',
      icon: 'info',
      showCloseButton: true,
      showCancelButton: false,
      focusConfirm: false,
      timer: 3000,
      timerProgressBar: true,
    }).then(() => {
      this.router.navigate(['/signin']);
    });
  }
  checkTokenExpiration() {
    const accessToken = localStorage.getItem('accessToken');
    if (accessToken) {
      const payload = JSON.parse(atob(accessToken.split('.')[1]));
      const expiration = payload.exp;
      const now = Math.floor(Date.now() / 1000);

      if (expiration < now) {
        localStorage.clear();
        this.showSessionExpiredAlert();
      }
    }
  }
}
