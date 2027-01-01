package androidx.compose.ui.graphics;

import defpackage.hy8;
import defpackage.ia6;
import defpackage.ipa;
import defpackage.jpa;
import defpackage.js1;
import defpackage.kd1;
import defpackage.ma6;
import defpackage.pb4;
import defpackage.qub;
import defpackage.sia;
import defpackage.uq7;
import defpackage.ve;
import defpackage.vq7;
import defpackage.wo5;
import defpackage.y02;
import defpackage.y73;
import defpackage.zg9;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends ve implements wo5 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zg9 f129h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f130i;
    public final long j;
    public final long k;
    public final Function1 l;

    public b(long j, zg9 zg9Var, boolean z, long j2, long j3, Function1 function1) {
        super(function1);
        this.c = 1.0f;
        this.d = 1.0f;
        this.e = 1.0f;
        this.f = 8.0f;
        this.g = j;
        this.f129h = zg9Var;
        this.f130i = z;
        this.j = j2;
        this.k = j3;
        this.l = new Function1<pb4, Unit>() { // from class: androidx.compose.ui.graphics.SimpleGraphicsLayerModifier$layerBlock$1
            {
                super(1);
            }

            public final void invoke(@NotNull pb4 pb4Var) {
                pb4Var.getClass();
                b bVar = this.this$0;
                hy8 hy8Var = (hy8) pb4Var;
                hy8Var.a = bVar.c;
                hy8Var.b = bVar.d;
                hy8Var.c = bVar.e;
                hy8Var.d = 0.0f;
                hy8Var.g = bVar.f;
                hy8Var.f2972h = bVar.g;
                zg9 zg9Var2 = bVar.f129h;
                zg9Var2.getClass();
                hy8Var.f2973i = zg9Var2;
                b bVar2 = this.this$0;
                hy8Var.j = bVar2.f130i;
                hy8Var.e = bVar2.j;
                hy8Var.f = bVar2.k;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((pb4) obj);
                return Unit.a;
            }
        };
    }

    public final boolean equals(Object obj) {
        b bVar = obj instanceof b ? (b) obj : null;
        if (bVar == null || this.c != bVar.c || this.d != bVar.d || this.e != bVar.e || this.f != bVar.f) {
            return false;
        }
        long j = bVar.g;
        int i2 = sia.c;
        return this.g == j && Intrinsics.b(this.f129h, bVar.f129h) && this.f130i == bVar.f130i && kd1.b(this.j, bVar.j) && kd1.b(this.k, bVar.k);
    }

    public final int hashCode() {
        int iA = js1.a(this.f, js1.a(0.0f, js1.a(0.0f, js1.a(0.0f, js1.a(0.0f, js1.a(0.0f, js1.a(0.0f, js1.a(this.e, js1.a(this.d, Float.hashCode(this.c) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i2 = sia.c;
        int iA2 = qub.a((this.f129h.hashCode() + y02.c(iA, 31, this.g)) * 31, 961, this.f130i);
        int i3 = kd1.j;
        ipa ipaVar = jpa.b;
        return Long.hashCode(this.k) + y02.c(iA2, 31, this.j);
    }

    @Override // defpackage.wo5
    public final y73 l(ma6 ma6Var, ia6 ia6Var, long j) {
        ma6Var.getClass();
        ia6Var.getClass();
        final vq7 vq7VarB = ia6Var.b(j);
        return ma6.n(ma6Var, vq7VarB.a, vq7VarB.b, new Function1<uq7, Unit>() { // from class: androidx.compose.ui.graphics.SimpleGraphicsLayerModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull uq7 uq7Var) {
                uq7Var.getClass();
                uq7.g(uq7Var, vq7VarB, this.l);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((uq7) obj);
                return Unit.a;
            }
        });
    }

    @Override // defpackage.ve
    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb.append(this.c);
        sb.append(", scaleY=");
        sb.append(this.d);
        sb.append(", alpha = ");
        sb.append(this.e);
        sb.append(", translationX=0.0, translationY=0.0, shadowElevation=0.0, rotationX=0.0, rotationY=0.0, rotationZ=0.0, cameraDistance=");
        sb.append(this.f);
        sb.append(", transformOrigin=");
        int i2 = sia.c;
        sb.append((Object) ("TransformOrigin(packedValue=" + this.g + ')'));
        sb.append(", shape=");
        sb.append(this.f129h);
        sb.append(", clip=");
        sb.append(this.f130i);
        sb.append(", renderEffect=null, ambientShadowColor=");
        sb.append((Object) kd1.h(this.j));
        sb.append(", spotShadowColor=");
        sb.append((Object) kd1.h(this.k));
        sb.append(')');
        return sb.toString();
    }
}
