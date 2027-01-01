package defpackage;

import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.SingleDateSelector;
import com.google.android.material.datepicker.g;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zl9 extends g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ xe7 f4746i;
    public final /* synthetic */ TextInputLayout j;
    public final /* synthetic */ SingleDateSelector k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl9(SingleDateSelector singleDateSelector, String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, xe7 xe7Var, TextInputLayout textInputLayout2) {
        super(str, simpleDateFormat, textInputLayout, calendarConstraints);
        this.k = singleDateSelector;
        this.f4746i = xe7Var;
        this.j = textInputLayout2;
    }

    @Override // com.google.android.material.datepicker.g
    public final void a() {
        this.k.error = this.j.getError();
        this.f4746i.a();
    }

    @Override // com.google.android.material.datepicker.g
    public final void b(Long l) {
        SingleDateSelector singleDateSelector = this.k;
        if (l == null) {
            singleDateSelector.clearSelection();
        } else {
            singleDateSelector.select(l.longValue());
        }
        singleDateSelector.error = null;
        this.f4746i.b(singleDateSelector.getSelection());
    }
}
