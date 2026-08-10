//import { Service } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class PaiementService {

    private apiUrl = 'http://localhost:8080/paiements';

  constructor(private http: HttpClient) { }

  listeDeTousLesPaiements() {
    return this.http.get(this.apiUrl);
  }

   ajouterPaiement(paiement: any) {
    return this.http.post(this.apiUrl, paiement);
  }

  supprimerUnPaiment(idPaiement: number){
    return this.http.delete(`${this.apiUrl}/${idPaiement}`)
  }


  modifierPaiement(idPaiement: number, modifi:any ){
    return this.http.put(`${this.apiUrl}/${idPaiement}`, modifi);
  }
 

}
