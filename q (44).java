package com.google.android.material.datepicker;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import defpackage.zg0;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class q extends androidx.recyclerview.widget.q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CalendarConstraints f1031i;
    public final DateSelector j;
    public final DayViewDecorator k;
    public final i l;
    public final int m;

    public q(ContextThemeWrapper contextThemeWrapper, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator, i iVar) {
        Month monthM = calendarConstraints.m();
        Month monthH = calendarConstraints.h();
        Month monthL = calendarConstraints.l();
        if (monthM.compareTo(monthL) > 0) {
            zg0.p("firstPage cannot be after currentPage");
            throw null;
        }
        if (monthL.compareTo(monthH) > 0) {
            zg0.p("currentPage cannot be after lastPage");
            throw null;
        }
        this.m = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * n.g) + (MaterialDatePicker.l(android.R.attr.windowFullscreen, contextThemeWrapper) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.f1031i = calendarConstraints;
        this.j = dateSelector;
        this.k = dayViewDecorator;
        this.l = iVar;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        return this.f1031i.k();
    }

    @Override // androidx.recyclerview.widget.q
    public final long getItemId(int i2) {
        return this.f1031i.m().l(i2).k();
    }

    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2) {
        p pVar = (p) c0Var;
        CalendarConstraints calendarConstraints = this.f1031i;
        Month monthL = calendarConstraints.m().l(i2);
        pVar.c.setText(monthL.j());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) pVar.d.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() == null || !monthL.equals(materialCalendarGridView.a().a)) {
            n nVar = new n(monthL, this.j, calendarConstraints, this.k);
            materialCalendarGridView.setNumColumns(monthL.c);
            materialCalendarGridView.setAdapter((ListAdapter) nVar);
        } else {
            materialCalendarGridView.invalidate();
            n nVarA = materialCalendarGridView.a();
            DateSelector dateSelector = nVarA.b;
            Iterator it = nVarA.c.iterator();
            while (it.hasNext()) {
                nVarA.e(materialCalendarGridView, ((Long) it.next()).longValue());
            }
            if (dateSelector != null) {
                Iterator<Long> it2 = dateSelector.getSelectedDays().iterator();
                while (it2.hasNext()) {
                    nVarA.e(materialCalendarGridView, it2.next().longValue());
                }
                nVarA.c = dateSelector.getSelectedDays();
            }
        }
        materialCalendarGridView.setOnItemClickListener(new o(this, materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!MaterialDatePicker.l(android.R.attr.windowFullscreen, viewGroup.getContext())) {
            return new p(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, this.m));
        return new p(linearLayout, true);
    }
}
