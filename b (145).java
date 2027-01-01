package androidx.compose.material;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import defpackage.al1;
import defpackage.aw9;
import defpackage.de1;
import defpackage.in7;
import defpackage.kd1;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final aw9 a = new aw9(new Function0<de1>() { // from class: androidx.compose.material.ColorsKt$LocalColors$1
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final de1 invoke() {
            return b.c(0L, 0L, 0L, 4095);
        }
    });

    public static final long a(de1 de1Var, long j) {
        de1Var.getClass();
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = de1Var.f2620i;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = de1Var.f2619h;
        if (kd1.b(j, de1Var.b())) {
            return ((kd1) parcelableSnapshotMutableState2.getValue()).a;
        }
        if (kd1.b(j, ((kd1) de1Var.b.getValue()).a)) {
            return ((kd1) parcelableSnapshotMutableState2.getValue()).a;
        }
        if (kd1.b(j, ((kd1) de1Var.c.getValue()).a)) {
            return ((kd1) parcelableSnapshotMutableState.getValue()).a;
        }
        if (kd1.b(j, ((kd1) de1Var.d.getValue()).a)) {
            return ((kd1) parcelableSnapshotMutableState.getValue()).a;
        }
        if (kd1.b(j, ((kd1) de1Var.e.getValue()).a)) {
            return ((kd1) de1Var.j.getValue()).a;
        }
        if (kd1.b(j, de1Var.c())) {
            return de1Var.a();
        }
        return kd1.b(j, ((kd1) de1Var.g.getValue()).a) ? ((kd1) de1Var.l.getValue()).a : kd1.f3479i;
    }

    public static final long b(long j, al1 al1Var) {
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        long jA = a((de1) dVar.j(a), j);
        return jA != kd1.f3479i ? jA : ((kd1) dVar.j(d.a)).a;
    }

    public static de1 c(long j, long j2, long j3, int i2) {
        long jC = (i2 & 1) != 0 ? in7.c(4284612846L) : j;
        long jC2 = (i2 & 2) != 0 ? in7.c(4281794739L) : j2;
        long jC3 = (i2 & 4) != 0 ? in7.c(4278442694L) : j3;
        long jC4 = in7.c(4278290310L);
        long j4 = kd1.d;
        long jC5 = in7.c(4289724448L);
        long j5 = kd1.b;
        return new de1(jC, jC2, jC3, jC4, j4, j4, jC5, j4, j5, j5, j5, j4, true);
    }
}
