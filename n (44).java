package com.google.android.material.timepicker;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class n extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ TimePickerView a;

    public n(TimePickerView timePickerView) {
        this.a = timePickerView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        MaterialTimePicker materialTimePicker = this.a.z;
        if (materialTimePicker == null) {
            return false;
        }
        materialTimePicker.t = 1;
        materialTimePicker.j(materialTimePicker.r);
        materialTimePicker.f1077h.b();
        return true;
    }
}
