package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import com.newleaf.app.android.victor.R;
import defpackage.l4;
import defpackage.x81;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class k extends x81 {
    public final /* synthetic */ int e;
    public final /* synthetic */ TimeModel f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, TimeModel timeModel, int i2) {
        super(context, R.string.material_hour_selection);
        this.e = i2;
        switch (i2) {
            case 1:
                this.f = timeModel;
                super(context, R.string.material_minute_selection);
                break;
            default:
                this.f = timeModel;
                break;
        }
    }

    @Override // defpackage.x81, defpackage.r3
    public final void e(View view, l4 l4Var) {
        int i2 = this.e;
        TimeModel timeModel = this.f;
        switch (i2) {
            case 0:
                super.e(view, l4Var);
                l4Var.u(view.getResources().getString(timeModel.getHourContentDescriptionResId(), String.valueOf(timeModel.getHourForDisplay())));
                break;
            default:
                super.e(view, l4Var);
                l4Var.u(view.getResources().getString(R.string.material_minute_suffix, String.valueOf(timeModel.c)));
                break;
        }
    }
}
