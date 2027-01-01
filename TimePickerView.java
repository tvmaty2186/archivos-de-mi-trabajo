package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.newleaf.app.android.victor.R;
import defpackage.uu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
class TimePickerView extends ConstraintLayout {
    public static final /* synthetic */ int A = 0;
    public final Chip s;
    public final Chip t;
    public final ClockHandView u;
    public final ClockFaceView v;
    public final MaterialButtonToggleGroup w;
    public g x;
    public g y;
    public MaterialTimePicker z;

    public TimePickerView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        m mVar = new m(this);
        LayoutInflater.from(context).inflate(R.layout.material_timepicker, this);
        this.v = (ClockFaceView) findViewById(R.id.material_clock_face);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R.id.material_clock_period_toggle);
        this.w = materialButtonToggleGroup;
        materialButtonToggleGroup.c.add(new i(this, 1));
        Chip chip = (Chip) findViewById(R.id.material_minute_tv);
        this.s = chip;
        Chip chip2 = (Chip) findViewById(R.id.material_hour_tv);
        this.t = chip2;
        this.u = (ClockHandView) findViewById(R.id.material_clock_hand);
        uu5 uu5Var = new uu5(new GestureDetector(getContext(), new n(this)), 2);
        chip.setOnTouchListener(uu5Var);
        chip2.setOnTouchListener(uu5Var);
        chip.setTag(R.id.selection_type, 12);
        chip2.setTag(R.id.selection_type, 10);
        chip.setOnClickListener(mVar);
        chip2.setOnClickListener(mVar);
        chip.setAccessibilityClassName("android.view.View");
        chip2.setAccessibilityClassName("android.view.View");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        if (view == this && i2 == 0) {
            this.t.sendAccessibilityEvent(8);
        }
    }

    public TimePickerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TimePickerView(Context context) {
        this(context, null);
    }
}
