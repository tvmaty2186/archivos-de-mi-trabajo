package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class yv2 {
    public final String a;
    public final long[] b;
    public final File[] c;
    public final File[] d;
    public boolean e;
    public h20 f;
    public final /* synthetic */ cw2 g;

    public yv2(cw2 cw2Var, String str) {
        this.g = cw2Var;
        this.a = str;
        int i2 = cw2Var.g;
        File file = cw2Var.a;
        this.b = new long[i2];
        this.c = new File[i2];
        this.d = new File[i2];
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(i3);
            this.c[i3] = new File(file, sb.toString());
            sb.append(".tmp");
            this.d[i3] = new File(file, sb.toString());
            sb.setLength(length);
        }
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        for (long j : this.b) {
            sb.append(' ');
            sb.append(j);
        }
        return sb.toString();
    }
}
