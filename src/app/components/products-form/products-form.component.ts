import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Product, ProductService } from '../../services/product.service';
import { ActivatedRoute, Router } from '@angular/router';

@Component({
  selector: 'app-products-form',
  templateUrl: './products-form.component.html',
  styleUrls: ['./products-form.component.css']
})
export class ProductsFormComponent implements OnInit {
  productForm: FormGroup;
  isEditMode = false;
  private productId?: number;

  constructor(
    private fb: FormBuilder,
    private productService: ProductService,
    private route: ActivatedRoute,
    public router: Router
  ) {
    this.productForm = this.fb.group({
      name: ['', [Validators.required, Validators.minLength(3)]],
      description: ['', Validators.required],
      price: ['', [Validators.required, Validators.min(0.01)]]
    });
  }

  ngOnInit(): void {
    const idParam = this.route.snapshot.paramMap.get('id');
    if (idParam) {
      this.isEditMode = true;
      this.productId = +idParam;
      this.productService.getProductById(this.productId).subscribe(product => {
        this.productForm.patchValue(product);
      });
    }
  }

  onSubmit(): void {
    if (this.productForm.valid) {
      if (this.isEditMode && this.productId) {
        this.productService.updateProduct(this.productId, this.productForm.value).subscribe({
          next: () => {
            alert('Produto atualizado com sucesso!');
            this.router.navigate(['/products']);
          },
          error: (error: any) => this.handleError(error)
        });
      } else {
        this.productService.createProduct(this.productForm.value).subscribe({
          next: () => {
            alert('Produto criado com sucesso!');
            this.router.navigate(['/products']);
          },
          error: (error: any) => this.handleError(error)
        });
      }
    } else {
      console.log('Formulário inválido. Por favor, verifique os campos.');
      this.productForm.markAllAsTouched();
    }
  }

  private handleError(error: any): void {
    console.error('Ocorreu um erro:', error);
    alert('Ocorreu um erro. Verifique o console para mais detalhes.');
  }

  get name() { return this.productForm.get('name'); }
  get description() { return this.productForm.get('description'); }
  get price() { return this.productForm.get('price'); }
}
