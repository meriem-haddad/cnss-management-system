export interface Employeur {
  id?: number;              // id est optionnel, généré par le backend
  raisonSociale: string;
  matriculeFiscale: string;
  adresse: string;
  telephone: string;
}
