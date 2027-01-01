package com.google.android.material.datepicker;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import defpackage.c96;
import defpackage.d7b;
import defpackage.dy0;
import defpackage.hj7;
import defpackage.j13;
import defpackage.jk8;
import defpackage.m32;
import defpackage.sy0;
import defpackage.w86;
import defpackage.yp7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class MaterialCalendar<S> extends yp7 {
    public int b;
    public DateSelector c;
    public CalendarConstraints d;
    public DayViewDecorator e;
    public Month f;
    public CalendarSelector g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dy0 f1025h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecyclerView f1026i;
    public RecyclerView j;
    public View k;
    public View l;
    public View m;
    public View n;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class CalendarSelector {
        public static final CalendarSelector DAY;
        public static final CalendarSelector YEAR;
        public static final /* synthetic */ CalendarSelector[] a;

        static {
            CalendarSelector calendarSelector = new CalendarSelector("DAY", 0);
            DAY = calendarSelector;
            CalendarSelector calendarSelector2 = new CalendarSelector("YEAR", 1);
            YEAR = calendarSelector2;
            a = new CalendarSelector[]{calendarSelector, calendarSelector2};
        }

        public static CalendarSelector valueOf(String str) {
            return (CalendarSelector) Enum.valueOf(CalendarSelector.class, str);
        }

        public static CalendarSelector[] values() {
            return (CalendarSelector[]) a.clone();
        }
    }

    @Override // defpackage.yp7
    public final void h(c96 c96Var) {
        this.a.add(c96Var);
    }

    public final void j(Month month) {
        q qVar = (q) this.j.getAdapter();
        int iM = qVar.f1031i.m().m(month);
        int iM2 = iM - qVar.f1031i.m().m(this.f);
        boolean z = Math.abs(iM2) > 3;
        boolean z2 = iM2 > 0;
        this.f = month;
        int i2 = 2;
        if (z && z2) {
            this.j.scrollToPosition(iM - 3);
            this.j.post(new sy0(this, iM, i2));
            return;
        }
        RecyclerView recyclerView = this.j;
        if (!z) {
            recyclerView.post(new sy0(this, iM, i2));
        } else {
            recyclerView.scrollToPosition(iM + 3);
            this.j.post(new sy0(this, iM, i2));
        }
    }

    public final void k(CalendarSelector calendarSelector) {
        this.g = calendarSelector;
        if (calendarSelector == CalendarSelector.YEAR) {
            this.f1026i.getLayoutManager().scrollToPosition(this.f.b - ((s) this.f1026i.getAdapter()).f1032i.d.m().b);
            this.m.setVisibility(0);
            this.n.setVisibility(8);
            this.k.setVisibility(8);
            this.l.setVisibility(8);
            return;
        }
        if (calendarSelector == CalendarSelector.DAY) {
            this.m.setVisibility(8);
            this.n.setVisibility(0);
            this.k.setVisibility(0);
            this.l.setVisibility(0);
            j(this.f);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.b = bundle.getInt("THEME_RES_ID_KEY");
        this.c = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.d = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.e = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        int i3;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.b);
        this.f1025h = new dy0(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month monthM = this.d.m();
        int i4 = 0;
        int i5 = 1;
        if (MaterialDatePicker.l(R.attr.windowFullscreen, contextThemeWrapper)) {
            i2 = com.newleaf.app.android.victor.R.layout.mtrl_calendar_vertical;
            i3 = 1;
        } else {
            i2 = com.newleaf.app.android.victor.R.layout.mtrl_calendar_horizontal;
            i3 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i2, viewGroup, false);
        Resources resources = requireContext().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.newleaf.app.android.victor.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.newleaf.app.android.victor.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.newleaf.app.android.victor.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.newleaf.app.android.victor.R.dimen.mtrl_calendar_days_of_week_height);
        int i6 = n.g;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.newleaf.app.android.victor.R.dimen.mtrl_calendar_month_vertical_padding) * (i6 - 1)) + (resources.getDimensionPixelSize(com.newleaf.app.android.victor.R.dimen.mtrl_calendar_day_height) * i6) + resources.getDimensionPixelOffset(com.newleaf.app.android.victor.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(com.newleaf.app.android.victor.R.id.mtrl_calendar_days_of_week);
        d7b.o(gridView, new j13(i5));
        int iJ = this.d.j();
        gridView.setAdapter((ListAdapter) (iJ > 0 ? new m32(iJ) : new m32()));
        gridView.setNumColumns(monthM.c);
        gridView.setEnabled(false);
        this.j = (RecyclerView) viewInflate.findViewById(com.newleaf.app.android.victor.R.id.mtrl_calendar_months);
        this.j.setLayoutManager(new w86(this, getContext(), i3, i3));
        this.j.setTag("MONTHS_VIEW_GROUP_TAG");
        q qVar = new q(contextThemeWrapper, this.c, this.d, this.e, new i(this));
        this.j.setAdapter(qVar);
        int integer = contextThemeWrapper.getResources().getInteger(com.newleaf.app.android.victor.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(com.newleaf.app.android.victor.R.id.mtrl_calendar_year_selector_frame);
        this.f1026i = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f1026i.setLayoutManager(new GridLayoutManager(contextThemeWrapper, integer, 0));
            this.f1026i.setAdapter(new s(this));
            this.f1026i.addItemDecoration(new j(this));
        }
        if (viewInflate.findViewById(com.newleaf.app.android.victor.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(com.newleaf.app.android.victor.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            d7b.o(materialButton, new jk8(this, 8));
            View viewFindViewById = viewInflate.findViewById(com.newleaf.app.android.victor.R.id.month_navigation_previous);
            this.k = viewFindViewById;
            viewFindViewById.setTag("NAVIGATION_PREV_TAG");
            View viewFindViewById2 = viewInflate.findViewById(com.newleaf.app.android.victor.R.id.month_navigation_next);
            this.l = viewFindViewById2;
            viewFindViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.m = viewInflate.findViewById(com.newleaf.app.android.victor.R.id.mtrl_calendar_year_selector_frame);
            this.n = viewInflate.findViewById(com.newleaf.app.android.victor.R.id.mtrl_calendar_day_selector_frame);
            k(CalendarSelector.DAY);
            materialButton.setText(this.f.j());
            this.j.addOnScrollListener(new k(this, qVar, materialButton));
            materialButton.setOnClickListener(new l(this));
            this.l.setOnClickListener(new h(this, qVar, i5));
            this.k.setOnClickListener(new h(this, qVar, i4));
        }
        if (!MaterialDatePicker.l(R.attr.windowFullscreen, contextThemeWrapper)) {
            new hj7().attachToRecyclerView(this.j);
        }
        this.j.scrollToPosition(qVar.f1031i.m().m(this.f));
        d7b.o(this.j, new j13(2));
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.b);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.d);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.e);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f);
    }
}
