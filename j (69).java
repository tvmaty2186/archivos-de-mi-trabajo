package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import com.google.android.material.chip.Chip;
import defpackage.mba;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class j extends mba {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                TimeModel timeModel = ((l) obj).b;
                try {
                    if (TextUtils.isEmpty(editable)) {
                        timeModel.setMinute(0);
                    } else {
                        timeModel.setMinute(Integer.parseInt(editable.toString()));
                    }
                } catch (NumberFormatException unused) {
                    return;
                }
                break;
            case 1:
                TimeModel timeModel2 = ((l) obj).b;
                try {
                    if (TextUtils.isEmpty(editable)) {
                        timeModel2.setHour(0);
                    } else {
                        timeModel2.setHour(Integer.parseInt(editable.toString()));
                    }
                } catch (NumberFormatException unused2) {
                    return;
                }
                break;
            default:
                boolean zIsEmpty = TextUtils.isEmpty(editable);
                ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) obj;
                Chip chip = chipTextInputComboView.a;
                if (!zIsEmpty) {
                    int i3 = ChipTextInputComboView.f;
                    String text = TimeModel.formatText(chipTextInputComboView.getResources(), editable);
                    if (TextUtils.isEmpty(text)) {
                        text = TimeModel.formatText(chipTextInputComboView.getResources(), "00");
                    }
                    chip.setText(text);
                } else {
                    chip.setText(TimeModel.formatText(chipTextInputComboView.getResources(), "00"));
                }
                break;
        }
    }
}
