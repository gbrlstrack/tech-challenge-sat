import { Directive, HostListener, ElementRef, OnInit } from '@angular/core';
import { NgControl } from '@angular/forms';

@Directive({
  selector: '[appCurrencyMask]'
})
export class CurrencyMaskDirective implements OnInit {

  private readonly currencyFormatter: Intl.NumberFormat;

  constructor(
    private el: ElementRef<HTMLInputElement>,
    private ngControl: NgControl
  ) {
    this.currencyFormatter = new Intl.NumberFormat('pt-BR', {
      style: 'currency',
      currency: 'BRL',
      minimumFractionDigits: 2
    });
  }

  ngOnInit() {
    const initialValue = this.ngControl.control?.value;
    if (initialValue) {
      this.formatValue(initialValue);
    }
  }

  @HostListener('input', ['$event.target.value'])
  onInput(value: string) {
    const numericValue = parseFloat(value.replace(/[^0-9]/g, '')) / 100;
    this.ngControl.control?.setValue(numericValue, { emitEvent: false });
    this.formatValue(numericValue);
  }

  private formatValue(value: number | string | null | undefined) {
    const numericValue = typeof value === 'string' ? parseFloat(value) : value;
    if (numericValue != null && !isNaN(numericValue)) {
      this.el.nativeElement.value = this.currencyFormatter.format(numericValue);
    }
  }
}
