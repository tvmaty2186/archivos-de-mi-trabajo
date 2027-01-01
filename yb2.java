package defpackage;

import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class yb2 {
    public final int a;
    public final uga b;
    public final int c;
    public final b d;

    public yb2(int i2, uga ugaVar, int i3) {
        this.a = i2;
        this.b = ugaVar;
        this.c = i3;
        this.d = ugaVar.d[i3];
    }

    public abstract int a();

    public abstract boolean b(yb2 yb2Var);
}
