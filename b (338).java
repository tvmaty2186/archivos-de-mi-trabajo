package com.vungle.ads.internal.load;

import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleCSBData;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.model.q0;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b implements Serializable {
    public final j3 a;
    public final q0 b;
    public final VungleAdSize c;
    public final VungleCSBData d;

    public b(j3 j3Var, q0 q0Var, VungleAdSize vungleAdSize, VungleCSBData vungleCSBData) {
        j3Var.getClass();
        this.a = j3Var;
        this.b = q0Var;
        this.c = vungleAdSize;
        this.d = vungleCSBData;
    }

    public final q0 a() {
        return this.b;
    }

    public final VungleCSBData b() {
        return this.d;
    }

    public final j3 c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class.equals(obj.getClass())) {
            b bVar = (b) obj;
            if (!Intrinsics.b(this.a.b(), bVar.a.b()) || !Intrinsics.b(this.c, bVar.c)) {
                return false;
            }
            q0 q0Var = this.b;
            q0 q0Var2 = bVar.b;
            if (q0Var != null) {
                if (!q0Var.equals(q0Var2)) {
                    return false;
                }
            } else if (q0Var2 != null) {
                return false;
            }
            VungleCSBData vungleCSBData = this.d;
            VungleCSBData vungleCSBData2 = bVar.d;
            if (vungleCSBData != null) {
                return vungleCSBData.equals(vungleCSBData2);
            }
            if (vungleCSBData2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.a.hashCode() * 31;
        VungleAdSize vungleAdSize = this.c;
        int iHashCode2 = (iHashCode + (vungleAdSize != null ? vungleAdSize.hashCode() : 0)) * 31;
        q0 q0Var = this.b;
        int iHashCode3 = (iHashCode2 + (q0Var != null ? q0Var.hashCode() : 0)) * 31;
        VungleCSBData vungleCSBData = this.d;
        return iHashCode3 + (vungleCSBData != null ? vungleCSBData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("AdRequest{placementId='");
        sbA.append(this.a.a);
        sbA.append("', adMarkup=");
        sbA.append(this.b);
        sbA.append(", requestAdSize=");
        sbA.append(this.c);
        sbA.append(", csbData=");
        sbA.append(this.d);
        sbA.append('}');
        return sbA.toString();
    }
}
