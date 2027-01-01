package defpackage;

import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dv extends cv {
    public final /* synthetic */ AppCompatTextView f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv(AppCompatTextView appCompatTextView) {
        super(appCompatTextView);
        this.f = appCompatTextView;
    }

    @Override // defpackage.h9c, defpackage.bv
    public final void r(int i2, float f) {
        super/*android.widget.TextView*/.setLineHeight(i2, f);
    }
}
