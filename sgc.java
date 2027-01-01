package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class sgc extends ve {
    public final b c;

    public sgc(b bVar) {
        super(bVar.l);
        Preconditions.checkNotNull(bVar);
        this.c = bVar;
    }

    public final ghc J() {
        ghc ghcVar = this.c.g;
        b.w(ghcVar);
        return ghcVar;
    }

    public final kac K() {
        kac kacVar = this.c.c;
        b.w(kacVar);
        return kacVar;
    }

    public final cec L() {
        cec cecVar = this.c.a;
        b.w(cecVar);
        return cecVar;
    }
}
