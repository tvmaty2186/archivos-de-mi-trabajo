package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.xe7;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class o implements AdapterView.OnItemClickListener {
    public final /* synthetic */ MaterialCalendarGridView a;
    public final /* synthetic */ q b;

    public o(q qVar, MaterialCalendarGridView materialCalendarGridView) {
        this.b = qVar;
        this.a = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        MaterialCalendarGridView materialCalendarGridView = this.a;
        n nVarA = materialCalendarGridView.a();
        if (i2 < nVarA.a() || i2 > nVarA.c()) {
            return;
        }
        i iVar = this.b.l;
        long jLongValue = materialCalendarGridView.a().getItem(i2).longValue();
        MaterialCalendar materialCalendar = iVar.a;
        if (materialCalendar.d.getDateValidator().isValid(jLongValue)) {
            materialCalendar.c.select(jLongValue);
            Iterator it = materialCalendar.a.iterator();
            while (it.hasNext()) {
                ((xe7) it.next()).b(materialCalendar.c.getSelection());
            }
            materialCalendar.j.getAdapter().notifyDataSetChanged();
            RecyclerView recyclerView = materialCalendar.f1026i;
            if (recyclerView != null) {
                recyclerView.getAdapter().notifyDataSetChanged();
            }
        }
    }
}
