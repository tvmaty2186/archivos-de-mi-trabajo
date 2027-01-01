package defpackage;

import android.view.ViewTreeObserver;
import coil.size.a;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class udb implements ViewTreeObserver.OnPreDrawListener {
    public boolean a;
    public final /* synthetic */ a b;
    public final /* synthetic */ ViewTreeObserver c;
    public final /* synthetic */ zz0 d;

    public udb(a aVar, ViewTreeObserver viewTreeObserver, zz0 zz0Var) {
        this.b = aVar;
        this.c = viewTreeObserver;
        this.d = zz0Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        a aVar = this.b;
        jm9 jm9VarX = w34.x(aVar);
        if (jm9VarX != null) {
            ViewTreeObserver viewTreeObserver = this.c;
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            } else {
                aVar.a.getViewTreeObserver().removeOnPreDrawListener(this);
            }
            if (!this.a) {
                this.a = true;
                this.d.resumeWith(Result.m806constructorimpl(jm9VarX));
            }
        }
        return true;
    }
}
