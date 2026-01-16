export interface Stage {
  id: number;
  candidatureId?: number;
  dateDebut?: string;
  dateFin?: string;
  statut: string;
  sujet?: string;
  superviseurNom?: string;
  superviseurEmail?: string;
  commentaires?: string;
}

export interface StageUpdateRequest {
  dateDebut: string;
  dateFin: string;
  sujet?: string;
  superviseurNom?: string;
  superviseurEmail?: string;
  commentaires?: string;
  statut: string;
}





