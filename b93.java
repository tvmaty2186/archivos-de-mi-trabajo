package defpackage;

import android.text.Editable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class b93 extends mba {
    public final /* synthetic */ d93 a;

    public b93(d93 d93Var) {
        this.a = d93Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.a.a().a();
    }

    @Override // defpackage.mba, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        this.a.a().b();
    }
}
