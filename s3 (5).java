package com.vungle.ads.internal.model;

import defpackage.d94;
import defpackage.ij6;
import defpackage.j18;
import defpackage.kl1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s3 {

    @NotNull
    public static final r3 Companion = new r3();
    public final String a;
    public String b;

    public /* synthetic */ s3(int i2, String str, String str2) {
        if (1 != (i2 & 1)) {
            d94.R(i2, 1, q3.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i2 & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
    }

    public static final void a(s3 s3Var, kl1 kl1Var, j18 j18Var) {
        s3Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        kl1Var.o(j18Var, 0, s3Var.a);
        if (!kl1Var.z(j18Var) && Intrinsics.b(s3Var.b, "")) {
            return;
        }
        kl1Var.o(j18Var, 1, s3Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj != null && s3.class.equals(obj.getClass())) {
            s3 s3Var = (s3) obj;
            if (Intrinsics.b(this.a, s3Var.a) && Intrinsics.b(this.b, s3Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("UnclosedAd(eventId=");
        sbA.append(this.a);
        sbA.append(", sessionId=");
        return ij6.i(')', this.b, sbA);
    }

    public s3(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }

    public /* synthetic */ s3(String str) {
        this(str, "");
    }

    public final void a(String str) {
        str.getClass();
        this.b = str;
    }
}
