package defpackage;

import android.os.Looper;
import com.google.android.gms.internal.measurement.zzdj;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ngc extends ucc {
    public zzdj d;
    public boolean e;
    public final ppb f;
    public final tp3 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y8c f3720h;

    public ngc(oec oecVar) {
        super(oecVar);
        this.e = true;
        this.f = new ppb(this);
        this.g = new tp3(this);
        y8c y8cVar = new y8c();
        y8cVar.c = this;
        this.f3720h = y8cVar;
    }

    @Override // defpackage.ucc
    public final boolean M() {
        return false;
    }

    public final void P() {
        I();
        if (this.d == null) {
            this.d = new zzdj(Looper.getMainLooper());
        }
    }
}
