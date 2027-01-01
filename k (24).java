package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Build;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.b17;
import defpackage.bxb;
import defpackage.c05;
import defpackage.c94;
import defpackage.ci7;
import defpackage.d01;
import defpackage.do5;
import defpackage.ee6;
import defpackage.es6;
import defpackage.gz6;
import defpackage.hs8;
import defpackage.in7;
import defpackage.is8;
import defpackage.li7;
import defpackage.mm9;
import defpackage.ol4;
import defpackage.qk;
import defpackage.rk;
import defpackage.rr6;
import defpackage.sa2;
import defpackage.sia;
import defpackage.tv;
import defpackage.vc7;
import defpackage.vl7;
import defpackage.xe2;
import defpackage.zg9;
import defpackage.zh2;
import defpackage.zvb;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements li7 {
    public static final Function2 m = new Function2<zh2, Matrix, Unit>() { // from class: androidx.compose.ui.platform.RenderNodeLayer$Companion$getMatrix$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((zh2) obj, (Matrix) obj2);
            return Unit.a;
        }

        public final void invoke(@NotNull zh2 zh2Var, @NotNull Matrix matrix) {
            zh2Var.getClass();
            matrix.getClass();
            zh2Var.m(matrix);
        }
    };
    public final AndroidComposeView a;
    public androidx.compose.ui.node.f b;
    public Function0 c;
    public boolean d;
    public final ci7 e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b17 f163h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final do5 f164i;
    public final gz6 j;
    public long k;
    public final zh2 l;

    public k(AndroidComposeView androidComposeView, androidx.compose.ui.node.f fVar, Function0 function0) {
        function0.getClass();
        this.a = androidComposeView;
        this.b = fVar;
        this.c = function0;
        this.e = new ci7(androidComposeView.getDensity());
        this.f164i = new do5(m);
        this.j = new gz6(10);
        this.k = sia.b;
        zh2 is8Var = Build.VERSION.SDK_INT >= 29 ? new is8(androidComposeView) : new hs8(androidComposeView);
        is8Var.f();
        this.l = is8Var;
    }

    @Override // defpackage.li7
    public final void a(rr6 rr6Var, boolean z) {
        zh2 zh2Var = this.l;
        do5 do5Var = this.f164i;
        if (!z) {
            c94.s(do5Var.b(zh2Var), rr6Var);
            return;
        }
        float[] fArrA = do5Var.a(zh2Var);
        if (fArrA != null) {
            c94.s(fArrA, rr6Var);
            return;
        }
        rr6Var.b = 0.0f;
        rr6Var.c = 0.0f;
        rr6Var.d = 0.0f;
        rr6Var.e = 0.0f;
    }

    @Override // defpackage.li7
    public final void b(d01 d01Var) {
        d01Var.getClass();
        Canvas canvas = rk.a;
        Canvas canvas2 = ((qk) d01Var).a;
        boolean zIsHardwareAccelerated = canvas2.isHardwareAccelerated();
        zh2 zh2Var = this.l;
        if (zIsHardwareAccelerated) {
            i();
            boolean z = zh2Var.I() > 0.0f;
            this.g = z;
            if (z) {
                d01Var.n();
            }
            zh2Var.a(canvas2);
            if (this.g) {
                d01Var.g();
                return;
            }
            return;
        }
        float fW = zh2Var.w();
        float fA = zh2Var.A();
        float fU = zh2Var.u();
        float fO = zh2Var.o();
        if (zh2Var.C() < 1.0f) {
            b17 b17VarA = this.f163h;
            if (b17VarA == null) {
                b17VarA = tv.a();
                this.f163h = b17VarA;
            }
            b17VarA.f(zh2Var.C());
            canvas2.saveLayer(fW, fA, fU, fO, (Paint) b17VarA.c);
        } else {
            d01Var.o();
        }
        d01Var.c(fW, fA);
        d01Var.p(this.f164i.b(zh2Var));
        if (zh2Var.k() || zh2Var.z()) {
            this.e.a(d01Var);
        }
        androidx.compose.ui.node.f fVar = this.b;
        if (fVar != null) {
            fVar.invoke(d01Var);
        }
        d01Var.m();
        j(false);
    }

    @Override // defpackage.li7
    public final void c(androidx.compose.ui.node.f fVar, Function0 function0) {
        function0.getClass();
        j(false);
        this.f = false;
        this.g = false;
        this.k = sia.b;
        this.b = fVar;
        this.c = function0;
    }

    @Override // defpackage.li7
    public final void d(float f, float f2, float f3, float f4, float f5, long j, zg9 zg9Var, boolean z, long j2, long j3, LayoutDirection layoutDirection, xe2 xe2Var) {
        Function0 function0;
        ol4 ol4Var = sa2.f4106h;
        zg9Var.getClass();
        layoutDirection.getClass();
        xe2Var.getClass();
        this.k = j;
        zh2 zh2Var = this.l;
        boolean zK = zh2Var.k();
        ci7 ci7Var = this.e;
        boolean z2 = false;
        boolean z3 = zK && ci7Var.f450i;
        zh2Var.B(f);
        zh2Var.D(f2);
        zh2Var.t(f3);
        zh2Var.G();
        zh2Var.E();
        zh2Var.c(f4);
        zh2Var.F(in7.I0(j2));
        zh2Var.H(in7.I0(j3));
        zh2Var.j();
        zh2Var.h();
        zh2Var.i();
        zh2Var.l(f5);
        zh2Var.q(sia.a(j) * zh2Var.getWidth());
        zh2Var.r(sia.b(j) * zh2Var.getHeight());
        zh2Var.v(z && zg9Var != ol4Var);
        zh2Var.b(z && zg9Var == ol4Var);
        zh2Var.p();
        boolean zD = this.e.d(zg9Var, zh2Var.C(), zh2Var.k(), zh2Var.I(), layoutDirection, xe2Var);
        zh2Var.s(ci7Var.b());
        if (zh2Var.k() && ci7Var.f450i) {
            z2 = true;
        }
        AndroidComposeView androidComposeView = this.a;
        if (z3 != z2 || (z2 && zD)) {
            if (!this.d && !this.f) {
                androidComposeView.invalidate();
                j(true);
            }
        } else if (Build.VERSION.SDK_INT >= 26) {
            zvb.a.a(androidComposeView);
        } else {
            androidComposeView.invalidate();
        }
        if (!this.g && zh2Var.I() > 0.0f && (function0 = this.c) != null) {
            function0.invoke();
        }
        this.f164i.d();
    }

    @Override // defpackage.li7
    public final void destroy() {
        es6 es6Var;
        Reference referencePoll;
        zh2 zh2Var = this.l;
        if (zh2Var.e()) {
            zh2Var.y();
        }
        this.b = null;
        this.c = null;
        this.f = true;
        j(false);
        AndroidComposeView androidComposeView = this.a;
        androidComposeView.u = true;
        if (androidComposeView.A != null) {
            Function2 function2 = ViewLayer.m;
        }
        ee6 ee6Var = androidComposeView.g0;
        do {
            ReferenceQueue referenceQueue = (ReferenceQueue) ee6Var.c;
            es6Var = (es6) ee6Var.b;
            referencePoll = referenceQueue.poll();
            if (referencePoll != null) {
                es6Var.k(referencePoll);
            }
        } while (referencePoll != null);
        es6Var.b(new WeakReference(this, (ReferenceQueue) ee6Var.c));
    }

    @Override // defpackage.li7
    public final long e(long j, boolean z) {
        zh2 zh2Var = this.l;
        do5 do5Var = this.f164i;
        if (!z) {
            return c94.r(j, do5Var.b(zh2Var));
        }
        float[] fArrA = do5Var.a(zh2Var);
        return fArrA != null ? c94.r(j, fArrA) : vc7.c;
    }

    @Override // defpackage.li7
    public final void f(long j) {
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        float fA = sia.a(this.k);
        float f = i2;
        zh2 zh2Var = this.l;
        zh2Var.q(fA * f);
        float f2 = i3;
        zh2Var.r(sia.b(this.k) * f2);
        if (zh2Var.x(zh2Var.w(), zh2Var.A(), zh2Var.w() + i2, zh2Var.A() + i3)) {
            long jB = bxb.b(f, f2);
            ci7 ci7Var = this.e;
            if (!mm9.a(ci7Var.d, jB)) {
                ci7Var.d = jB;
                ci7Var.f449h = true;
            }
            zh2Var.s(ci7Var.b());
            if (!this.d && !this.f) {
                this.a.invalidate();
                j(true);
            }
            this.f164i.d();
        }
    }

    @Override // defpackage.li7
    public final boolean g(long j) {
        float fB = vc7.b(j);
        float fC = vc7.c(j);
        zh2 zh2Var = this.l;
        if (zh2Var.z()) {
            return 0.0f <= fB && fB < ((float) zh2Var.getWidth()) && 0.0f <= fC && fC < ((float) zh2Var.getHeight());
        }
        if (zh2Var.k()) {
            return this.e.c(j);
        }
        return true;
    }

    @Override // defpackage.li7
    public final void h(long j) {
        zh2 zh2Var = this.l;
        int iW = zh2Var.w();
        int iA = zh2Var.A();
        int i2 = c05.c;
        int i3 = (int) (j >> 32);
        int i4 = (int) (j & 4294967295L);
        if (iW == i3 && iA == i4) {
            return;
        }
        zh2Var.n(i3 - iW);
        zh2Var.d(i4 - iA);
        int i5 = Build.VERSION.SDK_INT;
        AndroidComposeView androidComposeView = this.a;
        if (i5 >= 26) {
            zvb.a.a(androidComposeView);
        } else {
            androidComposeView.invalidate();
        }
        this.f164i.d();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    @Override // defpackage.li7
    public final void i() {
        vl7 vl7Var;
        boolean z = this.d;
        zh2 zh2Var = this.l;
        if (z || !zh2Var.e()) {
            j(false);
            if (zh2Var.k()) {
                ci7 ci7Var = this.e;
                if (ci7Var.f450i) {
                    ci7Var.e();
                    vl7Var = ci7Var.g;
                } else {
                    vl7Var = null;
                }
            } else {
                vl7Var = null;
            }
            androidx.compose.ui.node.f fVar = this.b;
            if (fVar != null) {
                zh2Var.g(this.j, vl7Var, fVar);
            }
        }
    }

    @Override // defpackage.li7
    public final void invalidate() {
        if (this.d || this.f) {
            return;
        }
        this.a.invalidate();
        j(true);
    }

    public final void j(boolean z) {
        if (z != this.d) {
            this.d = z;
            this.a.l(this, z);
        }
    }
}
