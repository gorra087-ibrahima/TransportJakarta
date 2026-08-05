import { Routes } from '@angular/router';

import { Accueil } from './Composants/accueil/accueil';
import { Connection } from './Composants/connection/connection';
import { Identification } from './Composants/identification/identification';
import { Motos } from './Composants/motos/motos';
import { Payement } from './Composants/payement/payement';
import { Actualites } from './Composants/actualites/actualites';
import { Contact } from './Composants/contact/contact';
import { Erreur } from './Composants/erreur/erreur';

export const routes: Routes = [
    //dans cette partie nous definissons les routes pour que
 //   les composants communiquent ensembles
                //----------*****--------
    
   {path:"accueillir", component:Accueil},
   {path:"connecter", component:Connection},
   {path:"identifier", component:Identification},   
   {path:"ajoutermoto", component:Motos},
   {path:"payer", component:Payement},  
   {path:"informer", component:Actualites},
   {path:"contacter", component:Contact},
  {path:"**", component:Erreur},
   { path: "", redirectTo: "accueillir", pathMatch: "full" }
];
