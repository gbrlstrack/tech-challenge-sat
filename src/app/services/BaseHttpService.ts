import { HttpClient, HttpHeaders, HttpErrorResponse } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export abstract class BaseHttpService {
  protected API_BASE_URL: string = 'http://localhost:3000/v1/';

  constructor(protected http: HttpClient) {}

  protected handleError(error: HttpErrorResponse): Observable<never> {
    let errorMessage = 'Um erro desconhecido ocorreu.';

    if (error.error instanceof ErrorEvent) {
      console.error('Erro de Cliente:', error.error.message);
      errorMessage = `Erro de Cliente/Rede: ${error.error.message}`;
    } else {
      console.error(
        `Código do Erro Backend: ${error.status}, ` +
        `Corpo do Erro: ${JSON.stringify(error.error)}`
      );

      switch (error.status) {
        case 401:
          errorMessage = 'Não autorizado. Por favor, faça login novamente.';
          break;
        case 404:
          errorMessage = 'Recurso não encontrado.';
          break;
        case 500:
          errorMessage = 'Erro interno do servidor. Tente novamente mais tarde.';
          break;
        default:
          errorMessage = `Erro do Servidor: ${error.status} - ${error.statusText || 'Erro desconhecido'}`;
          break;
      }
    }

    console.warn(`[BaseAPI Tratamento] ${errorMessage}`);

    return throwError(() => new Error(errorMessage));
  }

  protected get<T>(path: string, options?: { headers?: HttpHeaders }): Observable<T> {
    const url = `${this.API_BASE_URL}${path}`;
    return this.http.get<T>(url, options).pipe(
      catchError(this.handleError)
    );
  }

  protected post<T>(path: string, body: any, options?: { headers?: HttpHeaders }): Observable<T> {
    const url = `${this.API_BASE_URL}${path}`;
    return this.http.post<T>(url, body, options).pipe(
      catchError(this.handleError)
    );
  }

}
