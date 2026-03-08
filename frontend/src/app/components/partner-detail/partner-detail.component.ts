import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { PartnerService } from '../../services/partner.service';
import { ActivityService } from '../../services/activity.service';
import { Partner } from '../../models/partner.model';
import { Activity } from '../../models/activity.model';

@Component({
  selector: 'app-partner-detail',
  templateUrl: './partner-detail.component.html',
  styleUrls: ['./partner-detail.component.css']
})
export class PartnerDetailComponent implements OnInit {
  partnerId!: number;
  partner?: Partner;
  activities: Activity[] = [];
  editingActivityId?: number;

  activityForm!: FormGroup;

  constructor(
    private route: ActivatedRoute,
    private partnerService: PartnerService,
    private activityService: ActivityService,
    private fb: FormBuilder
  ) { }

  ngOnInit(): void {
    this.partnerId = Number(this.route.snapshot.params['id']);

    this.loadPartner();
    this.loadActivities();
    this.initForm();
  }

  loadPartner(): void {
    this.partnerService.getPartnerById(this.partnerId).subscribe({
      next: (data) => this.partner = data,
      error: () => alert('Hiba a partner betöltésekor!')
    });
  }

  loadActivities(): void {
    this.activityService.getActivitiesByPartner(this.partnerId).subscribe({
      next: (data) => this.activities = data,
      error: () => alert('Hiba a tevékenységek betöltésekor!')
    });
  }

  initForm(): void {
    this.activityForm = this.fb.group({
      subject: ['', Validators.required],
      type: ['', Validators.required],
      description: [''],
      durationInMinutes: [null, [Validators.required, Validators.min(1)]],
      assigneeName: ['', Validators.required]
    });
  }

  onSubmitActivity(): void {
    if (this.activityForm.invalid) {
      this.activityForm.markAllAsTouched();
      return;
    }

    const activityData: Activity = {
      ...this.activityForm.value,
      partnerId: this.partnerId
    };

    if (this.editingActivityId) {
      this.activityService.updateActivity(this.editingActivityId, activityData).subscribe({
        next: () => {
          this.loadActivities();
          this.cancelEdit();
        },
        error: (err) => alert(err.error?.message || 'Hiba a módosításkor!')
      });
    } else {
      this.activityService.createActivity(activityData).subscribe({
        next: () => {
          this.loadActivities();
          this.cancelEdit();
        },
        error: (err) => alert(err.error?.message || 'Hiba a rögzítéskor!')
      });
    }
  }

  editActivity(activity: Activity): void {
    this.editingActivityId = activity.id;
    this.activityForm.patchValue({
      subject: activity.subject,
      type: activity.type,
      assigneeName: activity.assigneeName,
      durationInMinutes: activity.durationInMinutes,
      description: activity.description
    });
    window.scrollTo(0, document.body.scrollHeight);
  }

  cancelEdit(): void {
    this.editingActivityId = undefined;
    this.activityForm.reset();
  }

  deleteActivity(id: number | undefined): void {
    if (id && confirm('Biztosan törölni szeretnéd ezt a tevékenységet?')) {
      this.activityService.deleteActivity(id).subscribe({
        next: () => this.loadActivities(),
        error: () => alert('Hiba történt a törlés során!')
      });
    }
  }
}
