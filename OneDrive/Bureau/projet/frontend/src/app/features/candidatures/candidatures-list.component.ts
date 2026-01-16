import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { TableModule } from 'primeng/table';
import { ButtonModule } from 'primeng/button';
import { TagModule } from 'primeng/tag';
import { ToolbarModule } from 'primeng/toolbar';
import { CandidatureService } from '../../core/api/candidature.service';
import { Candidature } from '../../core/models/candidature';

@Component({
  selector: 'app-candidatures-list',
  standalone: true,
  imports: [CommonModule, TableModule, ButtonModule, TagModule, ToolbarModule],
  template: `
    <p-toolbar styleClass="mb-3">
      <div class="p-toolbar-group-left">
        <h2 class="m-0">Candidatures</h2>
      </div>
    </p-toolbar>

    <p-table [value]="candidatures" [loading]="loading" responsiveLayout="scroll">
      <ng-template pTemplate="header">
        <tr>
          <th>ID</th>
          <th>Sujet</th>
          <th>Statut</th>
          <th>Score</th>
          <th>Actions</th>
        </tr>
      </ng-template>
      <ng-template pTemplate="body" let-row>
        <tr>
          <td>{{ row.id }}</td>
          <td>{{ row.sujetPFE }}</td>
          <td><p-tag [value]="row.statut"></p-tag></td>
          <td>{{ row.score ?? '-' }}</td>
          <td class="flex gap-2">
            <button pButton label="Accepter" size="small" (click)="changeStatut(row, 'ACCEPTEE')"></button>
            <button pButton label="Rejeter" size="small" severity="danger" (click)="changeStatut(row, 'REJETEE')"></button>
          </td>
        </tr>
      </ng-template>
    </p-table>
  `,
})
export class CandidaturesListComponent implements OnInit {
  candidatures: Candidature[] = [];
  loading = false;

  constructor(private candidatureService: CandidatureService) {}

  ngOnInit(): void {
    this.fetch();
  }

  fetch() {
    this.loading = true;
    this.candidatureService.list().subscribe({
      next: (data) => {
        this.candidatures = data;
        this.loading = false;
      },
      error: () => (this.loading = false),
    });
  }

  changeStatut(row: Candidature, statut: string) {
    this.loading = true;
    this.candidatureService.updateStatut(row.id, statut).subscribe({
      next: () => this.fetch(),
      error: () => (this.loading = false),
    });
  }
}





