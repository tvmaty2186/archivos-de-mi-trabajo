package defpackage;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class zx4 extends j18 {
    public final boolean l;

    public zx4(String str, ay4 ay4Var) {
        super(str, ay4Var, 1);
        this.l = true;
    }

    @Override // defpackage.j18
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zx4) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (Intrinsics.b(this.a, serialDescriptor.h())) {
                zx4 zx4Var = (zx4) obj;
                if (zx4Var.l && Arrays.equals((SerialDescriptor[]) this.j.getValue(), (SerialDescriptor[]) zx4Var.j.getValue())) {
                    int iE = serialDescriptor.e();
                    int i2 = this.c;
                    if (i2 == iE) {
                        for (int i3 = 0; i3 < i2; i3++) {
                            if (Intrinsics.b(d(i3).h(), serialDescriptor.d(i3).h()) && Intrinsics.b(d(i3).getKind(), serialDescriptor.d(i3).getKind())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.j18
    public final int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean isInline() {
        return this.l;
    }
}
