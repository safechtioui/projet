import { Routes } from '@angular/router';
import { DashboardComponent } from './features/dashboard/dashboard.component';
import { CandidaturesListComponent } from './features/candidatures/candidatures-list.component';
import { StagesListComponent } from './features/stages/stages-list.component';
import { AttestationsListComponent } from './features/attestations/attestations-list.component';
import { ForbiddenComponent } from './features/forbidden/forbidden.component';
import { roleGuard } from './core/auth/role.guard';

export const routes: Routes = [
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
  {
    path: 'dashboard',
    component: DashboardComponent,
    canActivate: [roleGuard(['ADMIN', 'RH', 'SUPERVISEUR', 'ETUDIANT'])],
  },
  {
    path: 'candidatures',
    component: CandidaturesListComponent,
    canActivate: [roleGuard(['ADMIN', 'RH', 'SUPERVISEUR'])],
  },
  {
    path: 'stages',
    component: StagesListComponent,
    canActivate: [roleGuard(['ADMIN', 'RH', 'SUPERVISEUR'])],
  },
  {
    path: 'attestations',
    component: AttestationsListComponent,
    canActivate: [roleGuard(['ADMIN', 'RH'])],
  },
  { path: 'forbidden', component: ForbiddenComponent },
  { path: '**', redirectTo: 'dashboard' },
];
