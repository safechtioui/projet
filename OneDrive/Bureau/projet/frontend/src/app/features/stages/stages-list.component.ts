import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { TableModule } from 'primeng/table';
import { TagModule } from 'primeng/tag';
import { ToolbarModule } from 'primeng/toolbar';
import { StageService } from '../../core/api/stage.service';
import { Stage } from '../../core/models/stage';

@Component({
  selector: 'app-stages-list',
  standalone: true,
  imports: [CommonModule, TableModule, TagModule, ToolbarModule],
  template: `
    <p-toolbar styleClass="mb-3">
      <div class="p-toolbar-group-left">
        <h2 class="m-0">Stages</h2>
      </div>
    </p-toolbar>

    <p-table [value]="stages" [loading]="loading" responsiveLayout="scroll">
      <ng-template pTemplate="header">
        <tr>
          <th>ID</th>
          <th>Sujet</th>
          <th>Statut</th>
          <th>Superviseur</th>
          <th>Période</th>
        </tr>
      </ng-template>
      <ng-template pTemplate="body" let-row>
        <tr>
          <td>{{ row.id }}</td>
          <td>{{ row.sujet || '-' }}</td>
          <td><p-tag [value]="row.statut"></p-tag></td>
          <td>{{ row.superviseurNom || '-' }}</td>
          <td>{{ row.dateDebut }} → {{ row.dateFin }}</td>
        </tr>
      </ng-template>
    </p-table>
  `,
})
export class StagesListComponent implements OnInit {
  stages: Stage[] = [];
  loading = false;

  constructor(private stageService: StageService) {}

  ngOnInit(): void {
    this.fetch();
  }

  fetch() {
    this.loading = true;
    this.stageService.list().subscribe({
      next: (data) => {
        this.stages = data;
        this.loading = false;
      },
      error: () => (this.loading = false),
    });
  }
}





