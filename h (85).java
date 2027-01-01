package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class h implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ q b;
    public final /* synthetic */ MaterialCalendar c;

    public /* synthetic */ h(MaterialCalendar materialCalendar, q qVar, int i2) {
        this.a = i2;
        this.c = materialCalendar;
        this.b = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.a;
        q qVar = this.b;
        MaterialCalendar materialCalendar = this.c;
        switch (i2) {
            case 0:
                int iFindLastVisibleItemPosition = ((LinearLayoutManager) materialCalendar.j.getLayoutManager()).findLastVisibleItemPosition() - 1;
                if (iFindLastVisibleItemPosition >= 0) {
                    materialCalendar.j(qVar.f1031i.m().l(iFindLastVisibleItemPosition));
                }
                break;
            default:
                int iFindFirstVisibleItemPosition = ((LinearLayoutManager) materialCalendar.j.getLayoutManager()).findFirstVisibleItemPosition() + 1;
                if (iFindFirstVisibleItemPosition < materialCalendar.j.getAdapter().getItemCount()) {
                    materialCalendar.j(qVar.f1031i.m().l(iFindFirstVisibleItemPosition));
                }
                break;
        }
    }
}
