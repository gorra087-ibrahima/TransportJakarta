import { Component } from '@angular/core';
import { FormControl, ReactiveFormsModule, Validators, FormGroup} from '@angular/forms';

import { PaiementService } from '../../Services/paiement-service';

@Component({
  selector: 'app-payement',
  imports: [
  ReactiveFormsModule,
  

  ],
  templateUrl: './payement.html',
  styleUrl: './payement.css',
})
export class Payement {
  listePaiement: any[] = [];

  payementsForme = new FormGroup({
 // identificationNationale: new FormControl('',[Validators.required, Validators.maxLength(13), Validators.minLength(13)] ),
   prenomTransporteur: new FormControl('',[ Validators.required]),
   nomTransporteur: new FormControl('',[ Validators.required]),
   montantPaiement: new FormControl('',[ Validators.required, ]),
   telephoneTransporteur: new FormControl('',[ Validators.required, Validators.pattern("^[0-9]{9}$")]),
   prenomAgent: new FormControl('',[ Validators.required ]),
   nomAgent: new FormControl('',[ Validators.required ]),
   datePaiement: new FormControl('2026-08-01',[ Validators.required ])
  });

    constructor(private PaiementService: PaiementService){}
  onValider(){

    if (this.payementsForme.invalid) {
   this.payementsForme.markAllAsTouched();
   return;
}
  //const payementsForme.get('prenomTransport')= 'pconducteur';
    const paiement=this.payementsForme.value;

    this.PaiementService.ajouterPaiement(paiement).subscribe({
      next: (reponse) => alert('paiement bien éffectué!')
    });
  }
  onLister(){
    
    this.PaiementService.listeDeTousLesPaiements().subscribe({
      next: (reponse) => {
        this.listePaiement = reponse as any[];
        console.log(this.listePaiement);
      }
    });
  }

  onSupprimer(){
    this.PaiementService.supprimerUnPaiment(this.listePaiement[0].idPaiement).subscribe({
      next: (reponse) => {
        alert('Paiement supprimé avec succès!');
        this.onLister(); // Recharger la liste des paiements
      }
    });
  }
  onModifier(idPaiement?: number){
    const modifi = this.payementsForme.value;

    const id = idPaiement ?? this.listePaiement[0]?.idPaiement;
    if (!id) {
      alert('Aucun paiement sélectionné pour la modification.');
      return;
    }
    this.PaiementService.modifierPaiment(id, modifi).subscribe({
      next: () =>{
        alert('Le paiement est modifié');
        this.onLister();
      },
      error: (err) => {
        console.error(err);
        alert('Erreur lors de la modification du paiement.');
      }
    });
  }
}
