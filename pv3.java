package defpackage;

import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class pv3 implements Comparable {
    public static final pv3 b;
    public static final pv3 c;
    public static final pv3 d;
    public static final pv3 e;
    public static final pv3 f;
    public static final List g;
    public final int a;

    static {
        pv3 pv3Var = new pv3(100);
        pv3 pv3Var2 = new pv3(200);
        pv3 pv3Var3 = new pv3(300);
        pv3 pv3Var4 = new pv3(400);
        pv3 pv3Var5 = new pv3(500);
        pv3 pv3Var6 = new pv3(600);
        b = pv3Var6;
        pv3 pv3Var7 = new pv3(Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE);
        pv3 pv3Var8 = new pv3(800);
        pv3 pv3Var9 = new pv3(DescriptorProtos$Edition.EDITION_LEGACY_VALUE);
        c = pv3Var3;
        d = pv3Var4;
        e = pv3Var5;
        f = pv3Var7;
        g = cd1.i(pv3Var, pv3Var2, pv3Var3, pv3Var4, pv3Var5, pv3Var6, pv3Var7, pv3Var8, pv3Var9);
    }

    public pv3(int i2) {
        this.a = i2;
        if (1 > i2 || i2 >= 1001) {
            gha.i(dv9.h("Font weight can be in range [1, 1000]. Current value: ", i2));
            throw null;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        pv3 pv3Var = (pv3) obj;
        pv3Var.getClass();
        return Intrinsics.c(this.a, pv3Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pv3) {
            return this.a == ((pv3) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return v10.g(new StringBuilder("FontWeight(weight="), this.a, ')');
    }
}
