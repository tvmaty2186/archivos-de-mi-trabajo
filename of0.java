package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class of0 {
    public int a;
    public byte[] b;
    public int c;
    public int d;
    public boolean e;
    public int f;
    public int g;

    public final String toString() {
        String simpleName = of0.class.getSimpleName();
        String string = Arrays.toString(this.b);
        int i2 = this.f;
        boolean z = this.e;
        int i3 = this.a;
        int i4 = this.g;
        int i5 = this.c;
        int i6 = this.d;
        StringBuilder sb = new StringBuilder();
        sb.append(simpleName);
        sb.append("[buffer=");
        sb.append(string);
        sb.append(", currentLinePos=");
        sb.append(i2);
        sb.append(", eof=");
        sb.append(z);
        sb.append(", ibitWorkArea=");
        sb.append(i3);
        v10.p(i4, i5, ", lbitWorkArea=0, modulus=", ", pos=", sb);
        return v10.i(sb, ", readPos=", i6, "]");
    }
}
