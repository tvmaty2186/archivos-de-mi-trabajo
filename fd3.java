package defpackage;

import io.bidmachine.rendering.model.EventTaskType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class fd3 {
    public final EventTaskType a;
    public final String b;
    public final String c;
    public final ao d;

    public fd3(EventTaskType eventTaskType, String str, String str2, ao aoVar, int i2) {
        aoVar = (i2 & 8) != 0 ? null : aoVar;
        eventTaskType.getClass();
        str.getClass();
        this.a = eventTaskType;
        this.b = str;
        this.c = str2;
        this.d = aoVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fd3)) {
            return false;
        }
        fd3 fd3Var = (fd3) obj;
        return this.a == fd3Var.a && Intrinsics.b(this.b, fd3Var.b) && Intrinsics.b(this.c, fd3Var.c) && Intrinsics.b(this.d, fd3Var.d);
    }

    public final int hashCode() {
        int iD = y02.d(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        ao aoVar = this.d;
        return (iHashCode + (aoVar != null ? aoVar.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "EventTaskParams(eventTaskType=" + this.a + ", target=" + this.b + ", value=" + ((Object) this.c) + ", animationParams=" + this.d + ", animationEffectRaw=null)";
    }
}
