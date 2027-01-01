package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.material.chip.Chip;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.ExtrasKt;
import defpackage.d7b;
import defpackage.va1;
import defpackage.vca;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class g implements va1, vca {
    public static final String[] f = {"12", "1", "2", ExtrasKt.KISS_TYPE_COMIC_STR, "4", "5", "6", "7", "8", "9", "10", "11"};
    public static final String[] g = {"00", "1", "2", ExtrasKt.KISS_TYPE_COMIC_STR, "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f1079h = {"00", "5", "10", "15", "20", "25", "30", "35", "40", "45", "50", "55"};
    public final TimePickerView a;
    public final TimeModel b;
    public float c;
    public float d;
    public boolean e = false;

    public g(TimePickerView timePickerView, TimeModel timeModel) {
        this.a = timePickerView;
        this.b = timeModel;
        if (timeModel.a == 0) {
            timePickerView.w.setVisibility(0);
        }
        timePickerView.u.j.add(this);
        timePickerView.y = this;
        timePickerView.x = this;
        timePickerView.u.r = this;
        for (int i2 = 0; i2 < 12; i2++) {
            Resources resources = this.a.getResources();
            String[] strArr = f;
            strArr[i2] = TimeModel.formatText(resources, strArr[i2], TimeModel.NUMBER_FORMAT);
        }
        for (int i3 = 0; i3 < 12; i3++) {
            Resources resources2 = this.a.getResources();
            String[] strArr2 = f1079h;
            strArr2[i3] = TimeModel.formatText(resources2, strArr2[i3], TimeModel.ZERO_LEADING_NUMBER_FORMAT);
        }
        invalidate();
    }

    public final void a(int i2, boolean z) {
        String[] strArr;
        boolean z2 = i2 == 12;
        TimePickerView timePickerView = this.a;
        ClockHandView clockHandView = timePickerView.u;
        Chip chip = timePickerView.t;
        Chip chip2 = timePickerView.s;
        ClockFaceView clockFaceView = timePickerView.v;
        clockHandView.d = z2;
        TimeModel timeModel = this.b;
        timeModel.d = i2;
        int i3 = timeModel.a;
        if (z2) {
            strArr = f1079h;
        } else {
            strArr = i3 == 1 ? g : f;
        }
        clockFaceView.s(z2 ? R.string.material_minute_suffix : timeModel.getHourContentDescriptionResId(), strArr);
        int i4 = (timeModel.d == 10 && i3 == 1 && timeModel.b >= 12) ? 2 : 1;
        ClockHandView clockHandView2 = clockFaceView.v;
        clockHandView2.u = i4;
        clockHandView2.invalidate();
        timePickerView.u.b(z2 ? this.c : this.d, z);
        boolean z3 = i2 == 12;
        chip2.setChecked(z3);
        int i5 = z3 ? 2 : 0;
        WeakHashMap weakHashMap = d7b.a;
        chip2.setAccessibilityLiveRegion(i5);
        boolean z4 = i2 == 10;
        chip.setChecked(z4);
        chip.setAccessibilityLiveRegion(z4 ? 2 : 0);
        d7b.o(chip, new f(this, timePickerView.getContext(), 0));
        d7b.o(chip2, new f(this, timePickerView.getContext(), 1));
    }

    public final void b() {
        TimeModel timeModel = this.b;
        int i2 = timeModel.e;
        int hourForDisplay = timeModel.getHourForDisplay();
        int i3 = timeModel.c;
        TimePickerView timePickerView = this.a;
        Chip chip = timePickerView.t;
        Chip chip2 = timePickerView.s;
        timePickerView.w.b(i2 == 1 ? R.id.material_clock_period_pm_button : R.id.material_clock_period_am_button, true);
        Locale locale = timePickerView.getResources().getConfiguration().locale;
        String str = String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i3));
        String str2 = String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(hourForDisplay));
        if (!TextUtils.equals(chip2.getText(), str)) {
            chip2.setText(str);
        }
        if (TextUtils.equals(chip.getText(), str2)) {
            return;
        }
        chip.setText(str2);
    }

    @Override // defpackage.va1
    public final void c(float f2, boolean z) {
        if (this.e) {
            return;
        }
        TimeModel timeModel = this.b;
        int i2 = timeModel.b;
        int i3 = timeModel.c;
        int iRound = Math.round(f2);
        int i4 = timeModel.d;
        TimePickerView timePickerView = this.a;
        if (i4 == 12) {
            timeModel.setMinute((iRound + 3) / 6);
            this.c = (float) Math.floor(timeModel.c * 6);
        } else {
            int i5 = (iRound + 15) / 30;
            if (timeModel.a == 1) {
                i5 %= 12;
                if (timePickerView.v.v.u == 2) {
                    i5 += 12;
                }
            }
            timeModel.setHour(i5);
            this.d = (timeModel.getHourForDisplay() * 30) % 360;
        }
        if (z) {
            return;
        }
        b();
        if (timeModel.c == i3 && timeModel.b == i2) {
            return;
        }
        timePickerView.performHapticFeedback(4);
    }

    @Override // defpackage.vca
    public final void hide() {
        this.a.setVisibility(8);
    }

    @Override // defpackage.vca
    public final void invalidate() {
        TimeModel timeModel = this.b;
        this.d = (timeModel.getHourForDisplay() * 30) % 360;
        this.c = timeModel.c * 6;
        a(timeModel.d, false);
        b();
    }

    @Override // defpackage.vca
    public final void show() {
        this.a.setVisibility(0);
    }
}
