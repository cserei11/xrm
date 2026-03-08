import { Component, OnInit } from '@angular/core';
import { PartnerService } from '../../services/partner.service';
import { Partner, Qualification } from '../../models/partner.model';

@Component({
  selector: 'app-partner-list',
  templateUrl: './partner-list.component.html',
  styleUrls: ['./partner-list.component.css']
})
export class PartnerListComponent implements OnInit {
  partners: Partner[] = [];
  filteredPartners: Partner[] = [];

  qualifications = Object.values(Qualification);
  selectedQualification: string = '';

  constructor(private partnerService: PartnerService) { }

  ngOnInit(): void {
    this.loadPartners();
  }

  loadPartners(): void {
    this.partnerService.getPartners().subscribe({
      next: (data) => {
        this.partners = data;
        this.filteredPartners = data;
      },
      error: (err) => console.error('Hiba történt a betöltéskor', err)
    });
  }

  filterPartners(): void {
    if (!this.selectedQualification) {
      this.filteredPartners = this.partners;
    } else {
      this.filteredPartners = this.partners.filter(p =>
        p.qualifications.includes(this.selectedQualification as Qualification)
      );
    }
  }

  deletePartner(id: number | undefined): void {
    if (id && confirm('Biztosan törölni szeretnéd ezt a partnert?')) {
      this.partnerService.deletePartner(id).subscribe({
        next: () => this.loadPartners(),
        error: (err) => alert('Hiba történt a törlés során!')
      });
    }
  }
}
