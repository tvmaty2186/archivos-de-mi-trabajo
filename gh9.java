package defpackage;

import android.graphics.Path;
import com.airbnb.lottie.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gh9 implements up1 {
    public final boolean a;
    public final Path.FillType b;
    public final String c;
    public final wm d;
    public final wm e;
    public final boolean f;

    public gh9(String str, boolean z, Path.FillType fillType, wm wmVar, wm wmVar2, boolean z2) {
        this.c = str;
        this.a = z;
        this.b = fillType;
        this.d = wmVar;
        this.e = wmVar2;
        this.f = z2;
    }

    @Override // defpackage.up1
    public final fp1 a(b bVar, v16 v16Var, ue0 ue0Var) {
        return new xm3(bVar, ue0Var, this);
    }

    public final String toString() {
        return v10.k(new StringBuilder("ShapeFill{color=, fillEnabled="), this.a, '}');
    }
}
