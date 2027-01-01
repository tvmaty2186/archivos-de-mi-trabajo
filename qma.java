package defpackage;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qma extends sma {
    public final sma c;

    public qma(sma smaVar) {
        this.c = smaVar;
    }

    @Override // defpackage.sma
    public final ImmutableList b(ImmutableCollection immutableCollection) {
        ev4 ev4VarBuilder = ImmutableList.builder();
        for (Object obj : immutableCollection) {
            if (!this.c.d(obj).isInterface()) {
                ev4VarBuilder.d(obj);
            }
        }
        return super.b(ev4VarBuilder.b());
    }

    @Override // defpackage.sma
    public final Iterable c(Object obj) {
        return ImmutableSet.of();
    }

    @Override // defpackage.sma
    public final Class d(Object obj) {
        return this.c.d(obj);
    }

    @Override // defpackage.sma
    public final Object e(Object obj) {
        return this.c.e(obj);
    }
}
