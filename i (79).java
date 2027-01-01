package com.google.android.material.timepicker;

import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public final void a(int i2, boolean z) {
        int i3 = this.a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                l lVar = (l) obj;
                if (z) {
                    lVar.b.setPeriod(i2 == R.id.material_clock_period_pm_button ? 1 : 0);
                    break;
                }
                break;
            default:
                TimePickerView timePickerView = (TimePickerView) obj;
                if (!z) {
                    int i4 = TimePickerView.A;
                } else {
                    g gVar = timePickerView.x;
                    if (gVar != null) {
                        gVar.b.setPeriod(i2 == R.id.material_clock_period_pm_button ? 1 : 0);
                    }
                }
                break;
        }
    }
}
