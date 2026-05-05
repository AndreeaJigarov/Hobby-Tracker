import { HttpInterceptorFn } from '@angular/common/http';

export const authInterceptor: HttpInterceptorFn = (request, next) => {
  // public auth endpoints should not receive Authorization header
  if (request.url.includes('/auth/login') || request.url.includes('/auth/register')) {
    return next(request);
  }

  // check local storage for token
  const token = localStorage.getItem('token');

  //if it exists clone it as requests are immutable and cannot be modified
  if (token) {
    // add authorization header to token
    const authorizedRequest = request.clone({
      headers: request.headers.set('Authorization', `Bearer ${token}`)
    });
    // return modified request
    return next(authorizedRequest);
  }

  // return original request
  return next(request);
};
