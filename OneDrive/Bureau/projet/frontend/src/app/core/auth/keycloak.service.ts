import { Injectable } from '@angular/core';
import Keycloak, { KeycloakInstance } from 'keycloak-js';
import { from, map, of, switchMap } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class KeycloakService {
  private kc!: KeycloakInstance;

  init() {
    this.kc = new Keycloak({
      url: 'http://localhost:8082',
      realm: 'internshipflow',
      clientId: 'frontend',
    });
    return from(this.kc.init({ onLoad: 'login-required', pkceMethod: 'S256' }));
  }

  token$() {
    return of(this.kc).pipe(
      switchMap((kc) => from(kc.updateToken(30)).pipe(map(() => kc.token!)))
    );
  }

  logout() {
    return this.kc.logout();
  }

  hasRole(role: string) {
    return this.kc.realmAccess?.roles.includes(role) ?? false;
  }
}





