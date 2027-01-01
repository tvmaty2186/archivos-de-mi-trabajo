package com.mbridge.msdk.thrid.okio;

import androidx.annotation.Nullable;
import com.facebook.g0;
import defpackage.gx8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
final class o {
    final byte[] a;
    int b;
    int c;
    boolean d;
    boolean e;
    o f;
    o g;

    public o() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    public final void a(o oVar, int i2) {
        if (!oVar.e) {
            gx8.c();
            return;
        }
        int i3 = oVar.c;
        int i4 = i3 + i2;
        if (i4 > 8192) {
            if (oVar.d) {
                gx8.c();
                return;
            }
            int i5 = oVar.b;
            if (i4 - i5 > 8192) {
                gx8.c();
                return;
            }
            byte[] bArr = oVar.a;
            System.arraycopy(bArr, i5, bArr, 0, i3 - i5);
            oVar.c -= oVar.b;
            oVar.b = 0;
        }
        System.arraycopy(this.a, this.b, oVar.a, oVar.c, i2);
        oVar.c += i2;
        this.b += i2;
    }

    @Nullable
    public final o b() {
        o oVar = this.f;
        o oVar2 = oVar != this ? oVar : null;
        o oVar3 = this.g;
        oVar3.f = oVar;
        this.f.g = oVar3;
        this.f = null;
        this.g = null;
        return oVar2;
    }

    public final o c() {
        this.d = true;
        return new o(this.a, this.b, this.c, true, false);
    }

    public o(byte[] bArr, int i2, int i3, boolean z, boolean z2) {
        this.a = bArr;
        this.b = i2;
        this.c = i3;
        this.d = z;
        this.e = z2;
    }

    public final o a(int i2) {
        o oVarA;
        if (i2 > 0 && i2 <= this.c - this.b) {
            if (i2 >= 1024) {
                oVarA = c();
            } else {
                oVarA = p.a();
                System.arraycopy(this.a, this.b, oVarA.a, 0, i2);
            }
            oVarA.c = oVarA.b + i2;
            this.b += i2;
            this.g.a(oVarA);
            return oVarA;
        }
        gx8.c();
        return null;
    }

    public final void a() {
        o oVar = this.g;
        if (oVar != this) {
            if (oVar.e) {
                int i2 = this.c - this.b;
                if (i2 > (8192 - oVar.c) + (oVar.d ? 0 : oVar.b)) {
                    return;
                }
                a(oVar, i2);
                b();
                p.a(this);
                return;
            }
            return;
        }
        g0.e();
    }

    public final o a(o oVar) {
        oVar.g = this;
        oVar.f = this.f;
        this.f.g = oVar;
        this.f = oVar;
        return oVar;
    }
}
