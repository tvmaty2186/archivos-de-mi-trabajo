package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class r implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ s b;

    public r(s sVar, int i2) {
        this.b = sVar;
        this.a = i2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MaterialCalendar materialCalendar = this.b.f1032i;
        materialCalendar.j(materialCalendar.d.g(Month.a(this.a, materialCalendar.f.a)));
        materialCalendar.k(MaterialCalendar.CalendarSelector.DAY);
    }
}
