import { HttpInterceptorFn } from '@angular/common/http';

export const authInterceptor: HttpInterceptorFn = (request, next) => {
  const token = localStorage.getItem('token');

  const isAuthRoute = request.url.includes('/auth/login') ||
    request.url.includes('/auth/register');

  if (token && !isAuthRoute) {
    const authorizedRequest = request.clone({
      headers: request.headers.set('Authorization', `Bearer ${token}`)
    });
    return next(authorizedRequest);
  }

  return next(request);
};
