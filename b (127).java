package androidx.compose.ui.graphics.vector;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import android.util.DisplayMetrics;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.e;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.ck6;
import defpackage.cza;
import defpackage.d01;
import defpackage.dc4;
import defpackage.e01;
import defpackage.f01;
import defpackage.h03;
import defpackage.hp;
import defpackage.j2b;
import defpackage.kd1;
import defpackage.mm9;
import defpackage.od1;
import defpackage.q53;
import defpackage.qk;
import defpackage.rk;
import defpackage.w34;
import defpackage.wl;
import defpackage.x20;
import defpackage.xe2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends cza {
    public final dc4 b;
    public boolean c;
    public final q53 d;
    public Function0 e;
    public final ParcelableSnapshotMutableState f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f138i;
    public final Function1 j;

    public b() {
        dc4 dc4Var = new dc4();
        dc4Var.k = 0.0f;
        dc4Var.q = true;
        dc4Var.c();
        dc4Var.l = 0.0f;
        dc4Var.q = true;
        dc4Var.c();
        dc4Var.d(new Function0<Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComponent$root$1$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m76invoke() {
                b bVar = this.this$0;
                bVar.c = true;
                bVar.e.invoke();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m76invoke();
                return Unit.a;
            }
        });
        this.b = dc4Var;
        this.c = true;
        this.d = new q53(2);
        this.e = new Function0<Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComponent$invalidateCallback$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m75invoke();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m75invoke() {
            }
        };
        this.f = e.f(null, ck6.e);
        this.f138i = mm9.c;
        this.j = new Function1<h03, Unit>() { // from class: androidx.compose.ui.graphics.vector.VectorComponent$drawVectorBlock$1
            {
                super(1);
            }

            public final void invoke(@NotNull h03 h03Var) {
                h03Var.getClass();
                this.this$0.b.a(h03Var);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((h03) obj);
                return Unit.a;
            }
        };
    }

    @Override // defpackage.cza
    public final void a(h03 h03Var) {
        h03Var.getClass();
        e(h03Var, 1.0f, null);
    }

    public final void e(h03 h03Var, float f, od1 od1Var) {
        char c;
        long j;
        Bitmap bitmapC;
        h03Var.getClass();
        od1 od1Var2 = od1Var != null ? od1Var : (od1) this.f.getValue();
        boolean z = this.c;
        q53 q53Var = this.d;
        if (z || !mm9.a(this.f138i, h03Var.c())) {
            float fD = mm9.d(h03Var.c()) / this.g;
            dc4 dc4Var = this.b;
            dc4Var.m = fD;
            dc4Var.q = true;
            dc4Var.c();
            dc4Var.n = mm9.b(h03Var.c()) / this.f137h;
            dc4Var.q = true;
            dc4Var.c();
            long jA = w34.a((int) Math.ceil(mm9.d(h03Var.c())), (int) Math.ceil(mm9.b(h03Var.c())));
            LayoutDirection layoutDirection = h03Var.getLayoutDirection();
            q53Var.getClass();
            layoutDirection.getClass();
            Function1 function1 = this.j;
            function1.getClass();
            wl wlVar = (wl) q53Var.c;
            qk qkVar = (qk) q53Var.d;
            if (wlVar == null || qkVar == null) {
                c = ' ';
                j = 4294967295L;
            } else {
                int i2 = (int) (jA >> 32);
                Bitmap bitmap = wlVar.a;
                c = ' ';
                j = 4294967295L;
                if (i2 > bitmap.getWidth() || ((int) (jA & 4294967295L)) > bitmap.getHeight()) {
                }
                q53Var.b = jA;
                f01 f01Var = (f01) q53Var.e;
                long jA0 = w34.a0(jA);
                e01 e01Var = f01Var.a;
                xe2 xe2Var = e01Var.a;
                LayoutDirection layoutDirection2 = e01Var.b;
                d01 d01Var = e01Var.c;
                long j2 = e01Var.d;
                e01Var.a = h03Var;
                e01Var.b = layoutDirection;
                e01Var.c = qkVar;
                e01Var.d = jA0;
                qkVar.o();
                h03.k(f01Var, kd1.b, 0L, 0.0f, null, 62);
                function1.invoke(f01Var);
                qkVar.m();
                e01 e01Var2 = f01Var.a;
                e01Var2.getClass();
                xe2Var.getClass();
                e01Var2.a = xe2Var;
                layoutDirection2.getClass();
                e01Var2.b = layoutDirection2;
                d01Var.getClass();
                e01Var2.c = d01Var;
                e01Var2.d = j2;
                wlVar.a.prepareToDraw();
                this.c = false;
                this.f138i = h03Var.c();
            }
            int i3 = (int) (jA >> c);
            int i4 = (int) (jA & j);
            androidx.compose.ui.graphics.colorspace.b bVar = androidx.compose.ui.graphics.colorspace.a.c;
            bVar.getClass();
            Bitmap.Config configP = x20.P(0);
            if (Build.VERSION.SDK_INT >= 26) {
                bitmapC = hp.c(i3, i4, 0, true, bVar);
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, i3, i4, configP);
                bitmapCreateBitmap.getClass();
                bitmapCreateBitmap.setHasAlpha(true);
                bitmapC = bitmapCreateBitmap;
            }
            wlVar = new wl(bitmapC);
            Canvas canvas = rk.a;
            qkVar = new qk();
            qkVar.a = new Canvas(x20.c(wlVar));
            q53Var.c = wlVar;
            q53Var.d = qkVar;
            q53Var.b = jA;
            f01 f01Var2 = (f01) q53Var.e;
            long jA1 = w34.a0(jA);
            e01 e01Var3 = f01Var2.a;
            xe2 xe2Var2 = e01Var3.a;
            LayoutDirection layoutDirection3 = e01Var3.b;
            d01 d01Var2 = e01Var3.c;
            long j3 = e01Var3.d;
            e01Var3.a = h03Var;
            e01Var3.b = layoutDirection;
            e01Var3.c = qkVar;
            e01Var3.d = jA1;
            qkVar.o();
            h03.k(f01Var2, kd1.b, 0L, 0.0f, null, 62);
            function1.invoke(f01Var2);
            qkVar.m();
            e01 e01Var4 = f01Var2.a;
            e01Var4.getClass();
            xe2Var2.getClass();
            e01Var4.a = xe2Var2;
            layoutDirection3.getClass();
            e01Var4.b = layoutDirection3;
            d01Var2.getClass();
            e01Var4.c = d01Var2;
            e01Var4.d = j3;
            wlVar.a.prepareToDraw();
            this.c = false;
            this.f138i = h03Var.c();
        }
        q53Var.getClass();
        wl wlVar2 = (wl) q53Var.c;
        if (wlVar2 != null) {
            h03.i(h03Var, wlVar2, 0L, q53Var.b, 0L, f, od1Var2, 0, 858);
        } else {
            j2b.h("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
    }

    public final String toString() {
        return "Params: \tname: " + this.b.f2611i + "\n\tviewportWidth: " + this.g + "\n\tviewportHeight: " + this.f137h + "\n";
    }
}
