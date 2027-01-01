package defpackage;

import com.airbnb.lottie.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class uh9 implements up1 {
    public final String a;
    public final int b;
    public final wm c;
    public final boolean d;

    public uh9(String str, int i2, wm wmVar, boolean z) {
        this.a = str;
        this.b = i2;
        this.c = wmVar;
        this.d = z;
    }

    @Override // defpackage.up1
    public final fp1 a(b bVar, v16 v16Var, ue0 ue0Var) {
        return new dh9(bVar, ue0Var, this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapePath{name=");
        sb.append(this.a);
        sb.append(", index=");
        return v10.g(sb, this.b, '}');
    }
}
