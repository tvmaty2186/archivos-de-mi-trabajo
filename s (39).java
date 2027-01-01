package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.google.android.material.timepicker.TimeModel;
import com.newleaf.app.android.victor.R;
import defpackage.bya;
import defpackage.cy0;
import defpackage.dy0;
import defpackage.qwb;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class s extends androidx.recyclerview.widget.q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MaterialCalendar f1032i;

    public s(MaterialCalendar materialCalendar) {
        this.f1032i = materialCalendar;
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        return this.f1032i.d.n();
    }

    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2) {
        qwb qwbVar = (qwb) c0Var;
        MaterialCalendar materialCalendar = this.f1032i;
        int i3 = materialCalendar.d.m().b + i2;
        qwbVar.c.setText(String.format(Locale.getDefault(), TimeModel.NUMBER_FORMAT, Integer.valueOf(i3)));
        TextView textView = qwbVar.c;
        Context context = textView.getContext();
        textView.setContentDescription(bya.f().get(1) == i3 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i3)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i3)));
        dy0 dy0Var = materialCalendar.f1025h;
        Calendar calendarF = bya.f();
        cy0 cy0Var = (cy0) (calendarF.get(1) == i3 ? dy0Var.f : dy0Var.d);
        Iterator<Long> it = materialCalendar.c.getSelectedDays().iterator();
        while (it.hasNext()) {
            calendarF.setTimeInMillis(it.next().longValue());
            if (calendarF.get(1) == i3) {
                cy0Var = (cy0) dy0Var.e;
            }
        }
        cy0Var.d(textView, null, null);
        textView.setOnClickListener(new r(this, i3));
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        return new qwb((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
