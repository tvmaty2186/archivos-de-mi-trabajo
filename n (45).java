package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.material.timepicker.TimeModel;
import com.newleaf.app.android.victor.R;
import defpackage.bya;
import defpackage.cy0;
import defpackage.dy0;
import defpackage.xj7;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class n extends BaseAdapter {
    public static final int g = bya.g(null).getMaximum(4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1030h = (bya.g(null).getMaximum(7) + bya.g(null).getMaximum(5)) - 1;
    public final Month a;
    public final DateSelector b;
    public Collection c;
    public dy0 d;
    public final CalendarConstraints e;
    public final DayViewDecorator f;

    public n(Month month, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        this.a = month;
        this.b = dateSelector;
        this.e = calendarConstraints;
        this.f = dayViewDecorator;
        this.c = dateSelector.getSelectedDays();
    }

    public final int a() {
        return this.a.f(this.e.j());
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i2) {
        if (i2 < a() || i2 > c()) {
            return null;
        }
        return Long.valueOf(this.a.g((i2 - a()) + 1));
    }

    public final int c() {
        return (a() + this.a.d) - 1;
    }

    public final void d(TextView textView, long j, int i2) {
        boolean z;
        boolean z2;
        cy0 cy0Var;
        boolean z3;
        cy0 cy0Var2;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        boolean z4 = bya.f().getTimeInMillis() == j;
        DateSelector dateSelector = this.b;
        Iterator<xj7> it = dateSelector.getSelectedRanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            Object obj = it.next().a;
            if (obj != null && ((Long) obj).longValue() == j) {
                z = true;
                break;
            }
        }
        Iterator<xj7> it2 = dateSelector.getSelectedRanges().iterator();
        while (true) {
            if (!it2.hasNext()) {
                z2 = false;
                break;
            }
            Object obj2 = it2.next().b;
            if (obj2 != null && ((Long) obj2).longValue() == j) {
                z2 = true;
                break;
            }
        }
        Calendar calendarF = bya.f();
        Calendar calendarG = bya.g(null);
        calendarG.setTimeInMillis(j);
        String str = calendarF.get(1) == calendarG.get(1) ? bya.b("MMMMEEEEd", Locale.getDefault()).format(new Date(j)) : bya.b("yMMMMEEEEd", Locale.getDefault()).format(new Date(j));
        if (z4) {
            str = String.format(context.getString(R.string.mtrl_picker_today_description), str);
        }
        if (z) {
            str = String.format(context.getString(R.string.mtrl_picker_start_date_description), str);
        } else if (z2) {
            str = String.format(context.getString(R.string.mtrl_picker_end_date_description), str);
        }
        String str2 = str;
        textView.setContentDescription(str2);
        boolean zIsValid = this.e.getDateValidator().isValid(j);
        if (zIsValid) {
            textView.setEnabled(true);
            Iterator<Long> it3 = dateSelector.getSelectedDays().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z3 = false;
                    break;
                } else {
                    if (bya.a(j) == bya.a(it3.next().longValue())) {
                        z3 = true;
                        break;
                    }
                }
            }
            textView.setSelected(z3);
            if (z3) {
                cy0Var2 = (cy0) this.d.b;
            } else {
                boolean z5 = bya.f().getTimeInMillis() == j;
                dy0 dy0Var = this.d;
                cy0Var2 = z5 ? (cy0) dy0Var.c : (cy0) dy0Var.a;
            }
            cy0Var = cy0Var2;
        } else {
            textView.setEnabled(false);
            cy0Var = (cy0) this.d.g;
            z3 = false;
        }
        DayViewDecorator dayViewDecorator = this.f;
        if (dayViewDecorator == null || i2 == -1) {
            cy0Var.d(textView, null, null);
            return;
        }
        Month month = this.a;
        int i3 = month.b;
        int i4 = month.a;
        cy0Var.d(textView, dayViewDecorator.getBackgroundColor(context, i3, i4, i2, zIsValid, z3), this.f.getTextColor(context, i3, i4, i2, zIsValid, z3));
        textView.setCompoundDrawables(this.f.getCompoundDrawableLeft(context, i3, i4, i2, zIsValid, z3), this.f.getCompoundDrawableTop(context, i3, i4, i2, zIsValid, z3), this.f.getCompoundDrawableRight(context, i3, i4, i2, zIsValid, z3), this.f.getCompoundDrawableBottom(context, i3, i4, i2, zIsValid, z3));
        textView.setContentDescription(this.f.getContentDescription(context, i3, i4, i2, zIsValid, z3, str2));
    }

    public final void e(MaterialCalendarGridView materialCalendarGridView, long j) {
        Month monthD = Month.d(j);
        Month month = this.a;
        if (monthD.equals(month)) {
            int iH = month.h(j);
            d((TextView) materialCalendarGridView.getChildAt((materialCalendarGridView.a().a() + (iH - 1)) - materialCalendarGridView.getFirstVisiblePosition()), j, iH);
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return f1030h;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2 / this.a.c;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        int i3;
        Context context = viewGroup.getContext();
        if (this.d == null) {
            this.d = new dy0(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iA = i2 - a();
        if (iA >= 0) {
            Month month = this.a;
            if (iA >= month.d) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i3 = -1;
            } else {
                i3 = iA + 1;
                textView.setTag(month);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, TimeModel.NUMBER_FORMAT, Integer.valueOf(i3)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i3 = -1;
        }
        Long item = getItem(i2);
        if (item == null) {
            return textView;
        }
        d(textView, item.longValue(), i3);
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
