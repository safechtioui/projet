import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CardModule } from 'primeng/card';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, CardModule],
  template: `
    <div class="grid">
      <div class="col-12 md:col-6">
        <p-card header="Bienvenue sur InternshipFlow">
          <p>Surveillez les candidatures, stages et attestations depuis le menu.</p>
        </p-card>
      </div>
    </div>
  `,
})
export class DashboardComponent {}





