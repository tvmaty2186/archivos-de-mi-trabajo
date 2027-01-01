package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.newleaf.app.android.victor.R;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wd2 extends td0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f4483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f4484i;
    public boolean j;
    public boolean k;
    public boolean l;

    public wd2(Context context, Function1 function1) {
        super(context, R.style.commonDialog);
        this.f4483h = function1;
        this.f4484i = a.b(new a5(this, 24));
    }

    @Override // defpackage.td0, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (isShowing() && !this.j && !this.l) {
            this.l = true;
            this.f4483h.invoke("close");
        }
        super.dismiss();
    }

    @Override // defpackage.td0
    public final void h() {
        o(343, 343);
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        goa.n(new jx1(this, 3), ((wj2) this.f4484i.getValue()).q);
        o(343, 343);
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        if (!isShowing() || this.k) {
            return;
        }
        this.k = true;
        this.f4483h.invoke("show");
    }
}
