package defpackage;

import com.google.zxing.datamatrix.encoder.SymbolShapeHint;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class w83 {
    public int a;
    public int b;
    public int c;
    public String d;
    public Object e;
    public Object f;
    public Object g;

    public char a() {
        return this.d.charAt(this.a);
    }

    public boolean b() {
        return this.a < this.d.length() - this.c;
    }

    public void c(int i2, boolean z) {
        int i3 = this.c;
        if (z) {
            this.c = i2 | i3;
        } else {
            this.c = (~i2) & i3;
        }
    }

    public void d(int i2) {
        v3a v3aVar = (v3a) this.g;
        if (v3aVar == null || i2 > v3aVar.b) {
            this.g = v3a.e(i2, (SymbolShapeHint) this.e);
        }
    }

    public void e(char c) {
        ((StringBuilder) this.f).append(c);
    }
}
