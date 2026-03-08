import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { PartnerService } from '../../services/partner.service';
import { PartnerStatus, Qualification } from '../../models/partner.model';

@Component({
  selector: 'app-partner-form',
  templateUrl: './partner-form.component.html',
  styleUrls: ['./partner-form.component.css']
})
export class PartnerFormComponent implements OnInit {
  partnerForm!: FormGroup;
  isEditMode = false;
  partnerId?: number;
  partnerVersion?: number;

  statuses = Object.values(PartnerStatus);
  availableQualifications = Object.values(Qualification);

  constructor(
    private fb: FormBuilder,
    private partnerService: PartnerService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.partnerForm = this.fb.group({
      name: ['', Validators.required],
      taxNumber: ['', [Validators.required, Validators.pattern('^\\d{8}-\\d-\\d{2}$')]],
      headquarters: ['', Validators.required],
      status: [PartnerStatus.ACTIVE, Validators.required],
      qualifications: [[]]
    });

    this.partnerId = this.route.snapshot.params['id'];
    if (this.partnerId) {
      this.isEditMode = true;
      this.loadPartnerData(this.partnerId);
    }
  }

  loadPartnerData(id: number): void {
    this.partnerService.getPartnerById(id).subscribe({
      next: (partner) => {
        this.partnerVersion = partner.version;
        this.partnerForm.patchValue({
          name: partner.name,
          taxNumber: partner.taxNumber,
          headquarters: partner.headquarters,
          status: partner.status,
          qualifications: partner.qualifications
        });
      },
      error: (err) => alert('Nem sikerült betölteni a partner adatait!')
    });
  }

  onCheckboxChange(e: any): void {
    const qualifications: string[] = this.partnerForm.get('qualifications')?.value || [];
    if (e.target.checked) {
      qualifications.push(e.target.value);
    } else {
      const index = qualifications.indexOf(e.target.value);
      if (index > -1) {
        qualifications.splice(index, 1);
      }
    }
    this.partnerForm.get('qualifications')?.setValue(qualifications);
  }

  isChecked(qual: string): boolean {
    const qualifications: string[] = this.partnerForm.get('qualifications')?.value || [];
    return qualifications.includes(qual);
  }

  onSubmit(): void {
    if (this.partnerForm.invalid) {
      this.partnerForm.markAllAsTouched();
      return;
    }

    const partnerData = {
      ...this.partnerForm.value,
      version: this.partnerVersion
    };

    if (this.isEditMode && this.partnerId) {
      this.partnerService.updatePartner(this.partnerId, partnerData).subscribe({
        next: () => this.router.navigate(['/partners']),
        error: (err) => {
          if (err.status === 409) {
            alert(err.error.message);
          } else {
            alert('Hiba történt a módosítás során!');
          }
        }
      });
    } else {
      this.partnerService.createPartner(partnerData).subscribe({
        next: () => this.router.navigate(['/partners']),
        error: (err) => alert(err.error.message),
      });
    }
  }
}
