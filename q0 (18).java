package com.vungle.ads.internal.model;

import android.util.Base64;
import defpackage.f94;
import defpackage.fj5;
import defpackage.h05;
import defpackage.j18;
import defpackage.jl5;
import defpackage.kl1;
import defpackage.l8c;
import defpackage.ly;
import defpackage.mq5;
import defpackage.uy9;
import defpackage.wq8;
import defpackage.yj5;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.zip.GZIPInputStream;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class q0 {

    @NotNull
    public static final p0 Companion = new p0();
    public final Integer a;
    public final String b;
    public final List c;
    public final fj5 d;
    public final i0 e;

    public q0(int i2, Integer num, String str, List list, i0 i0Var) {
        String strB;
        i0 i0Var2 = null;
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = list;
        }
        yj5 yj5VarA = mq5.a(o0.a);
        this.d = yj5VarA;
        if ((i2 & 8) != 0) {
            this.e = i0Var;
            return;
        }
        if (this.b != null && (strB = b()) != null) {
            i0Var2 = (i0) yj5VarA.a(strB, f94.H(yj5VarA.b, wq8.c(i0.class)));
        }
        this.e = i0Var2;
    }

    public static final void a(q0 q0Var, kl1 kl1Var, j18 j18Var) {
        i0 i0Var;
        String strB;
        q0Var.getClass();
        kl1Var.getClass();
        j18Var.getClass();
        if (kl1Var.z(j18Var) || q0Var.a != null) {
            kl1Var.h(j18Var, 0, h05.a, q0Var.a);
        }
        if (kl1Var.z(j18Var) || q0Var.b != null) {
            kl1Var.h(j18Var, 1, uy9.a, q0Var.b);
        }
        if (kl1Var.z(j18Var) || q0Var.c != null) {
            kl1Var.h(j18Var, 2, new ly(uy9.a, 0), q0Var.c);
        }
        if (!kl1Var.z(j18Var)) {
            i0 i0Var2 = q0Var.e;
            if (q0Var.b == null || (strB = q0Var.b()) == null) {
                i0Var = null;
            } else {
                fj5 fj5Var = q0Var.d;
                i0Var = (i0) fj5Var.a(strB, f94.H(fj5Var.b, wq8.c(i0.class)));
            }
            if (Intrinsics.b(i0Var2, i0Var)) {
                return;
            }
        }
        kl1Var.h(j18Var, 3, c.a, q0Var.e);
    }

    public final String b() throws IOException {
        byte[] bArrDecode = Base64.decode(this.b, 0);
        if (bArrDecode == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrDecode);
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream, 1024);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i2 = gZIPInputStream.read(bArr);
                    if (i2 == -1) {
                        Unit unit = Unit.a;
                        gZIPInputStream.close();
                        byteArrayInputStream.close();
                        String string = byteArrayOutputStream.toString();
                        string.getClass();
                        return string;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                    try {
                        throw th;
                    } catch (Throwable th) {
                        l8c.b(byteArrayInputStream, th);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    l8c.b(gZIPInputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public final Integer c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return Intrinsics.b(this.a, q0Var.a) && Intrinsics.b(this.b, q0Var.b) && Intrinsics.b(this.c, q0Var.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List list = this.c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("BidPayload(version=");
        sbA.append(this.a);
        sbA.append(", adunit=");
        sbA.append(this.b);
        sbA.append(", impression=");
        return jl5.k(sbA, this.c, ')');
    }

    public final i0 a() {
        return this.e;
    }
}
