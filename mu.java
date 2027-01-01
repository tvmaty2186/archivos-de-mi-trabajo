package defpackage;

import androidx.appcompat.widget.AppCompatSpinner;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class mu extends by3 {
    public final /* synthetic */ su j;
    public final /* synthetic */ AppCompatSpinner k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu(AppCompatSpinner appCompatSpinner, AppCompatSpinner appCompatSpinner2, su suVar) {
        super(appCompatSpinner2);
        this.k = appCompatSpinner;
        this.j = suVar;
    }

    @Override // defpackage.by3
    public final nk9 b() {
        return this.j;
    }

    @Override // defpackage.by3
    public final boolean c() {
        AppCompatSpinner appCompatSpinner = this.k;
        if (appCompatSpinner.getInternalPopup().a()) {
            return true;
        }
        appCompatSpinner.f.e(appCompatSpinner.getTextDirection(), appCompatSpinner.getTextAlignment());
        return true;
    }
}
