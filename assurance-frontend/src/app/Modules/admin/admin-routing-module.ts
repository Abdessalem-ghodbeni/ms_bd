import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AdminLayout } from './admin-layout/admin-layout';
import { UserListe } from './Pages/user-liste/user-liste';
import { OffreContrat } from './Pages/offre-contrat/offre-contrat';

const routes: Routes = [
  {
    path: '',
    component: AdminLayout,
    children: [
      { path: 'list-user', component: UserListe },
      { path: 'offre-contrat', component: OffreContrat },
    ],
  },
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule],
})
export class AdminRoutingModule {}
