import { HttpInterceptorFn } from '@angular/common/http';

const API_BASE_URL = 'http://localhost:8080';

export const authTokenInterceptor: HttpInterceptorFn = (request, next) => {
  const token = localStorage.getItem('token');
  if (!token) {
    return next(request);
  }

  const isBackendRequest =
    request.url.startsWith('/api') || request.url.startsWith(API_BASE_URL);

  if (!isBackendRequest || request.headers.has('Authorization')) {
    return next(request);
  }

  return next(
    request.clone({
      setHeaders: {
        Authorization: `Bearer ${token}`
      }
    })
  );
};

