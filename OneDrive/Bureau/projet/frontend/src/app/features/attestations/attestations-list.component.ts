import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { TableModule } from 'primeng/table';
import { TagModule } from 'primeng/tag';
import { ToolbarModule } from 'primeng/toolbar';
import { AttestationService } from '../../core/api/attestation.service';
import { Attestation } from '../../core/models/attestation';

@Component({
  selector: 'app-attestations-list',
  standalone: true,
  imports: [CommonModule, TableModule, TagModule, ToolbarModule],
  template: `
    <p-toolbar styleClass="mb-3">
      <div class="p-toolbar-group-left">
        <h2 class="m-0">Attestations</h2>
      </div>
    </p-toolbar>

    <p-table [value]="attestations" [loading]="loading" responsiveLayout="scroll">
      <ng-template pTemplate="header">
        <tr>
          <th>ID</th>
          <th>Type</th>
          <th>Date génération</th>
          <th>PDF</th>
        </tr>
      </ng-template>
      <ng-template pTemplate="body" let-row>
        <tr>
          <td>{{ row.id }}</td>
          <td><p-tag [value]="row.type"></p-tag></td>
          <td>{{ row.dateGeneration || '-' }}</td>
          <td>
            <a *ngIf="row.pdfPath" [href]="row.pdfPath" target="_blank">Ouvrir</a>
            <span *ngIf="!row.pdfPath">-</span>
          </td>
        </tr>
      </ng-template>
    </p-table>
  `,
})
export class AttestationsListComponent implements OnInit {
  attestations: Attestation[] = [];
  loading = false;

  constructor(private attestationService: AttestationService) {}

  ngOnInit(): void {
    this.fetch();
  }

  fetch() {
    this.loading = true;
    this.attestationService.list().subscribe({
      next: (data) => {
        this.attestations = data;
        this.loading = false;
      },
      error: () => (this.loading = false),
    });
  }
}





