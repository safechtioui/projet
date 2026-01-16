export interface Candidature {
  id: number;
  etudiantId?: number;
  sujetPFE: string;
  description?: string;
  statut: string;
  score?: number;
  dateDepot?: string;
  dateValidation?: string;
  dateEntretien?: string;
  commentaireRH?: string;
  processInstanceId?: string;
}

export interface CreateCandidature {
  etudiantId: number;
  sujetPFE: string;
  description?: string;
}





