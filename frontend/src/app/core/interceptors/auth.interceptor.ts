import { HttpInterceptorFn } from '@angular/common/http';

export const authInterceptor: HttpInterceptorFn = (request, next) => {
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
