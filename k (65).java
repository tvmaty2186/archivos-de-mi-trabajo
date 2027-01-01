package com.google.android.material.datepicker;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import defpackage.rp8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class k extends rp8 {
    public final /* synthetic */ q a;
    public final /* synthetic */ MaterialButton b;
    public final /* synthetic */ MaterialCalendar c;

    public k(MaterialCalendar materialCalendar, q qVar, MaterialButton materialButton) {
        this.c = materialCalendar;
        this.a = qVar;
        this.b = materialButton;
    }

    @Override // defpackage.rp8
    public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        if (i2 == 0) {
            recyclerView.announceForAccessibility(this.b.getText());
        }
    }

    @Override // defpackage.rp8
    public final void onScrolled(RecyclerView recyclerView, int i2, int i3) {
        CalendarConstraints calendarConstraints = this.a.f1031i;
        MaterialCalendar materialCalendar = this.c;
        RecyclerView recyclerView2 = materialCalendar.j;
        int iFindFirstVisibleItemPosition = i2 < 0 ? ((LinearLayoutManager) recyclerView2.getLayoutManager()).findFirstVisibleItemPosition() : ((LinearLayoutManager) recyclerView2.getLayoutManager()).findLastVisibleItemPosition();
        materialCalendar.f = calendarConstraints.m().l(iFindFirstVisibleItemPosition);
        this.b.setText(calendarConstraints.m().l(iFindFirstVisibleItemPosition).j());
    }
}
