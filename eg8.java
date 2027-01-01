package defpackage;

import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.RangeDateSelector;
import com.google.android.material.datepicker.g;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class eg8 extends g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2681i;
    public final /* synthetic */ TextInputLayout j;
    public final /* synthetic */ TextInputLayout k;
    public final /* synthetic */ xe7 l;
    public final /* synthetic */ RangeDateSelector m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eg8(RangeDateSelector rangeDateSelector, String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, xe7 xe7Var, int i2) {
        super(str, simpleDateFormat, textInputLayout, calendarConstraints);
        this.f2681i = i2;
        this.m = rangeDateSelector;
        this.j = textInputLayout2;
        this.k = textInputLayout3;
        this.l = xe7Var;
    }

    @Override // com.google.android.material.datepicker.g
    public final void a() {
        int i2 = this.f2681i;
        xe7 xe7Var = this.l;
        TextInputLayout textInputLayout = this.k;
        TextInputLayout textInputLayout2 = this.j;
        RangeDateSelector rangeDateSelector = this.m;
        switch (i2) {
            case 0:
                rangeDateSelector.proposedTextStart = null;
                rangeDateSelector.updateIfValidTextProposal(textInputLayout2, textInputLayout, xe7Var);
                break;
            default:
                rangeDateSelector.proposedTextEnd = null;
                rangeDateSelector.updateIfValidTextProposal(textInputLayout2, textInputLayout, xe7Var);
                break;
        }
    }

    @Override // com.google.android.material.datepicker.g
    public final void b(Long l) {
        int i2 = this.f2681i;
        xe7 xe7Var = this.l;
        TextInputLayout textInputLayout = this.k;
        TextInputLayout textInputLayout2 = this.j;
        RangeDateSelector rangeDateSelector = this.m;
        switch (i2) {
            case 0:
                rangeDateSelector.proposedTextStart = l;
                rangeDateSelector.updateIfValidTextProposal(textInputLayout2, textInputLayout, xe7Var);
                break;
            default:
                rangeDateSelector.proposedTextEnd = l;
                rangeDateSelector.updateIfValidTextProposal(textInputLayout2, textInputLayout, xe7Var);
                break;
        }
    }
}
