package io.bidmachine.internal;

import defpackage.az5;
import defpackage.c94;
import defpackage.db7;
import defpackage.jl5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i {
    public final String a;
    public final Boolean b;
    public final String c;
    public final Boolean d;
    public final String e;
    public final String f;
    public final List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f3200h = kotlin.a.b(new Function0() { // from class: io.bidmachine.internal.t$a
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final db7 invoke() {
            String str = this.a.c;
            if (str != null && str.length() != 0) {
                try {
                    return c94.e(str);
                } catch (Throwable th) {
                    az5.d.n(th);
                }
            }
            return null;
        }
    });

    public i(String str, Boolean bool, String str2, Boolean bool2, String str3, String str4, ArrayList arrayList) {
        this.a = str;
        this.b = bool;
        this.c = str2;
        this.d = bool2;
        this.e = str3;
        this.f = str4;
        this.g = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.b(this.a, iVar.a) && Intrinsics.b(this.b, iVar.b) && Intrinsics.b(this.c, iVar.c) && Intrinsics.b(this.d, iVar.d) && Intrinsics.b(this.e, iVar.e) && Intrinsics.b(this.f, iVar.f) && Intrinsics.b(this.g, iVar.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.d;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List list = this.g;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlatformPrivacySettings(tcfV1=");
        sb.append(this.a);
        sb.append(", tcfV1Subject=");
        sb.append(this.b);
        sb.append(", tcfV2=");
        sb.append(this.c);
        sb.append(", tcfV2Subject=");
        sb.append(this.d);
        sb.append(", ccpa=");
        sb.append(this.e);
        sb.append(", gppString=");
        sb.append(this.f);
        sb.append(", gppIds=");
        return jl5.k(sb, this.g, ')');
    }
}
