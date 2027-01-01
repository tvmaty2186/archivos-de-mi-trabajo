package defpackage;

import com.google.common.collect.ImmutableList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ev4 extends xu4 {
    @Override // defpackage.yu4
    public final yu4 a(Object obj) {
        d(obj);
        return this;
    }

    @Override // defpackage.yu4
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final ImmutableList b() {
        this.c = true;
        return ImmutableList.asImmutableList(this.a, this.b);
    }
}
