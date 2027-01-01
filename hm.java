package defpackage;

import android.text.TextPaint;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hm extends TextPaint {
    public i9a a;
    public ug9 b;

    public final void a(long j) {
        int iI0;
        int i2 = kd1.j;
        if (j == kd1.f3479i || getColor() == (iI0 = in7.I0(j))) {
            return;
        }
        setColor(iI0);
    }

    public final void b(ug9 ug9Var) {
        if (ug9Var == null) {
            ug9 ug9Var2 = ug9.d;
            ug9Var = ug9.d;
        }
        if (Intrinsics.b(this.b, ug9Var)) {
            return;
        }
        this.b = ug9Var;
        ug9 ug9Var3 = ug9.d;
        if (Intrinsics.b(ug9Var, ug9.d)) {
            clearShadowLayer();
        } else {
            ug9 ug9Var4 = this.b;
            setShadowLayer(ug9Var4.c, vc7.b(ug9Var4.b), vc7.c(this.b.b), in7.I0(this.b.a));
        }
    }

    public final void c(i9a i9aVar) {
        if (i9aVar == null) {
            i9aVar = i9a.b;
        }
        if (Intrinsics.b(this.a, i9aVar)) {
            return;
        }
        this.a = i9aVar;
        int i2 = i9aVar.a;
        setUnderlineText((i2 | 1) == i2);
        i9a i9aVar2 = this.a;
        i9aVar2.getClass();
        int i3 = i9aVar2.a;
        setStrikeThruText((i3 | 2) == i3);
    }
}
