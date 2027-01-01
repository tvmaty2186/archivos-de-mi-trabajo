package androidx.recyclerview.widget;

import android.view.View;
import defpackage.sh7;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class i {
    public sh7 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;

    public i() {
        c();
    }

    public final void a() {
        boolean z = this.d;
        sh7 sh7Var = this.a;
        this.c = z ? sh7Var.g() : sh7Var.k();
    }

    public final void b(int i2, View view) {
        int iM = this.a.m();
        if (iM >= 0) {
            boolean z = this.d;
            sh7 sh7Var = this.a;
            if (z) {
                this.c = this.a.m() + sh7Var.b(view);
            } else {
                this.c = sh7Var.e(view);
            }
            this.b = i2;
            return;
        }
        this.b = i2;
        boolean z2 = this.d;
        sh7 sh7Var2 = this.a;
        if (!z2) {
            int iE = sh7Var2.e(view);
            int iK = iE - this.a.k();
            this.c = iE;
            if (iK > 0) {
                int iG = (this.a.g() - Math.min(0, (this.a.g() - iM) - this.a.b(view))) - (this.a.c(view) + iE);
                if (iG < 0) {
                    this.c -= Math.min(iK, -iG);
                    return;
                }
                return;
            }
            return;
        }
        int iG2 = (sh7Var2.g() - iM) - this.a.b(view);
        this.c = this.a.g() - iG2;
        if (iG2 > 0) {
            int iC = this.c - this.a.c(view);
            int iK2 = this.a.k();
            int iMin = iC - (Math.min(this.a.e(view) - iK2, 0) + iK2);
            if (iMin < 0) {
                this.c = Math.min(iG2, -iMin) + this.c;
            }
        }
    }

    public final void c() {
        this.b = -1;
        this.c = Integer.MIN_VALUE;
        this.d = false;
        this.e = false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnchorInfo{mPosition=");
        sb.append(this.b);
        sb.append(", mCoordinate=");
        sb.append(this.c);
        sb.append(", mLayoutFromEnd=");
        sb.append(this.d);
        sb.append(", mValid=");
        return v10.k(sb, this.e, '}');
    }
}
