package defpackage;

import kotlin.Lazy;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ca3 extends j18 {
    public final cc9 l;
    public final Lazy m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca3(String str, int i2) {
        super(str, null, i2);
        str.getClass();
        this.l = cc9.r;
        this.m = a.b(new vb(i2, str, this, 4));
    }

    @Override // defpackage.j18, kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor d(int i2) {
        return ((SerialDescriptor[]) this.m.getValue())[i2];
    }

    @Override // defpackage.j18
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SerialDescriptor)) {
            return false;
        }
        SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
        return serialDescriptor.getKind() == cc9.r && Intrinsics.b(this.a, serialDescriptor.h()) && Intrinsics.b(qhc.m(this), qhc.m(serialDescriptor));
    }

    @Override // defpackage.j18, kotlinx.serialization.descriptors.SerialDescriptor
    public final c94 getKind() {
        return this.l;
    }

    @Override // defpackage.j18
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        f1 f1Var = new f1(this);
        int iHashCode2 = 1;
        while (f1Var.hasNext()) {
            int i2 = iHashCode2 * 31;
            String str = (String) f1Var.next();
            iHashCode2 = i2 + (str != null ? str.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // defpackage.j18
    public final String toString() {
        return CollectionsKt.U(new mz(this, 3), ", ", ij6.i('(', this.a, new StringBuilder()), ")", null, 56);
    }
}
