package defpackage;

import androidx.activity.result.a;
import androidx.fragment.app.Fragment;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class uy3 extends wy3 {
    public final /* synthetic */ d54 a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ z9 c;
    public final /* synthetic */ y9 d;
    public final /* synthetic */ Fragment e;

    public uy3(Fragment fragment, d54 d54Var, AtomicReference atomicReference, z9 z9Var, y9 y9Var) {
        this.e = fragment;
        this.a = d54Var;
        this.b = atomicReference;
        this.c = z9Var;
        this.d = y9Var;
    }

    @Override // defpackage.wy3
    public final void a() {
        Fragment fragment = this.e;
        this.b.set(((a) this.a.apply(null)).d(fragment.generateActivityResultKey(), fragment, this.c, this.d));
    }
}
