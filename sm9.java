package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sm9 {
    public final al1 a;

    public /* synthetic */ sm9(al1 al1Var) {
        this.a = al1Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sm9) {
            return Intrinsics.b(this.a, ((sm9) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SkippableUpdater(composer=" + this.a + ')';
    }
}
