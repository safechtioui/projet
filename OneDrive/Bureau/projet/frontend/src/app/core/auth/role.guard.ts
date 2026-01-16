import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { KeycloakService } from './keycloak.service';

export const roleGuard = (roles: string[]): CanActivateFn => () => {
  const kc = inject(KeycloakService);
  const router = inject(Router);
  const ok = roles.some((r) => kc.hasRole(r));
  return ok ? true : router.parseUrl('/forbidden');
};





