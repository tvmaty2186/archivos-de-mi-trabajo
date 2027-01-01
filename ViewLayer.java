package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.bxb;
import defpackage.c05;
import defpackage.c94;
import defpackage.cab;
import defpackage.ci7;
import defpackage.d01;
import defpackage.dab;
import defpackage.do5;
import defpackage.eab;
import defpackage.ee6;
import defpackage.es6;
import defpackage.fab;
import defpackage.gz6;
import defpackage.in7;
import defpackage.li7;
import defpackage.mm9;
import defpackage.ol4;
import defpackage.qk;
import defpackage.rr6;
import defpackage.sa2;
import defpackage.sia;
import defpackage.vc7;
import defpackage.vl7;
import defpackage.xe2;
import defpackage.zg9;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002()R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR*\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR$\u0010#\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u001e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0016\u0010'\u001a\u0004\u0018\u00010$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Landroidx/compose/ui/platform/ViewLayer;", "Landroid/view/View;", "Lli7;", "", "Landroidx/compose/ui/platform/AndroidComposeView;", "a", "Landroidx/compose/ui/platform/AndroidComposeView;", "getOwnerView", "()Landroidx/compose/ui/platform/AndroidComposeView;", "ownerView", "Landroidx/compose/ui/platform/DrawChildContainer;", "b", "Landroidx/compose/ui/platform/DrawChildContainer;", "getContainer", "()Landroidx/compose/ui/platform/DrawChildContainer;", "container", "", "value", "h", "Z", "isInvalidated", "()Z", "setInvalidated", "(Z)V", "", "getLayerId", "()J", "layerId", "getOwnerViewId", "ownerViewId", "", "getCameraDistancePx", "()F", "setCameraDistancePx", "(F)V", "cameraDistancePx", "Lvl7;", "getManualClipPath", "()Lvl7;", "manualClipPath", "sa2", "dab", "ui_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ViewLayer extends View implements li7 {
    public static final Function2 m = new Function2<View, Matrix, Unit>() { // from class: androidx.compose.ui.platform.ViewLayer$Companion$getMatrix$1
        public final void invoke(@NotNull View view, @NotNull Matrix matrix) {
            view.getClass();
            matrix.getClass();
            matrix.set(view.getMatrix());
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((View) obj, (Matrix) obj2);
            return Unit.a;
        }
    };
    public static final cab n = new cab();
    public static Method o;
    public static Field p;
    public static boolean q;
    public static boolean r;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AndroidComposeView ownerView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DrawChildContainer container;
    public androidx.compose.ui.node.f c;
    public Function0 d;
    public final ci7 e;
    public boolean f;
    public Rect g;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public boolean isInvalidated;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f156i;
    public final gz6 j;
    public final do5 k;
    public long l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewLayer(AndroidComposeView androidComposeView, DrawChildContainer drawChildContainer, androidx.compose.ui.node.f fVar, Function0 function0) {
        super(androidComposeView.getContext());
        drawChildContainer.getClass();
        function0.getClass();
        this.ownerView = androidComposeView;
        this.container = drawChildContainer;
        this.c = fVar;
        this.d = function0;
        this.e = new ci7(androidComposeView.getDensity());
        this.j = new gz6(10);
        this.k = new do5(m);
        this.l = sia.b;
        setWillNotDraw(false);
        setId(View.generateViewId());
        drawChildContainer.addView(this);
    }

    private final vl7 getManualClipPath() {
        if (!getClipToOutline()) {
            return null;
        }
        ci7 ci7Var = this.e;
        if (!ci7Var.f450i) {
            return null;
        }
        ci7Var.e();
        return ci7Var.g;
    }

    private final void setInvalidated(boolean z) {
        if (z != this.isInvalidated) {
            this.isInvalidated = z;
            this.ownerView.l(this, z);
        }
    }

    @Override // defpackage.li7
    public final void a(rr6 rr6Var, boolean z) {
        do5 do5Var = this.k;
        if (!z) {
            c94.s(do5Var.b(this), rr6Var);
            return;
        }
        float[] fArrA = do5Var.a(this);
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
        boolean z = getElevation() > 0.0f;
        this.f156i = z;
        if (z) {
            d01Var.n();
        }
        this.container.a(d01Var, this, getDrawingTime());
        if (this.f156i) {
            d01Var.g();
        }
    }

    @Override // defpackage.li7
    public final void c(androidx.compose.ui.node.f fVar, Function0 function0) {
        function0.getClass();
        this.container.addView(this);
        this.f = false;
        this.f156i = false;
        this.l = sia.b;
        this.c = fVar;
        this.d = function0;
    }

    @Override // defpackage.li7
    public final void d(float f, float f2, float f3, float f4, float f5, long j, zg9 zg9Var, boolean z, long j2, long j3, LayoutDirection layoutDirection, xe2 xe2Var) {
        Function0 function0;
        ol4 ol4Var = sa2.f4106h;
        zg9Var.getClass();
        layoutDirection.getClass();
        xe2Var.getClass();
        this.l = j;
        setScaleX(f);
        setScaleY(f2);
        setAlpha(f3);
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        setElevation(f4);
        setRotation(0.0f);
        setRotationX(0.0f);
        setRotationY(0.0f);
        setPivotX(sia.a(this.l) * getWidth());
        setPivotY(sia.b(this.l) * getHeight());
        setCameraDistancePx(f5);
        this.f = z && zg9Var == ol4Var;
        j();
        boolean z2 = getManualClipPath() != null;
        setClipToOutline(z && zg9Var != ol4Var);
        boolean zD = this.e.d(zg9Var, getAlpha(), getClipToOutline(), getElevation(), layoutDirection, xe2Var);
        setOutlineProvider(this.e.b() != null ? n : null);
        boolean z3 = getManualClipPath() != null;
        if (z2 != z3 || (z3 && zD)) {
            invalidate();
        }
        if (!this.f156i && getElevation() > 0.0f && (function0 = this.d) != null) {
            function0.invoke();
        }
        this.k.d();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            int iI0 = in7.I0(j2);
            eab eabVar = eab.a;
            eabVar.a(this, iI0);
            eabVar.b(this, in7.I0(j3));
        }
        if (i2 >= 31) {
            fab.a.a(this, null);
        }
    }

    @Override // defpackage.li7
    public final void destroy() {
        es6 es6Var;
        Reference referencePoll;
        setInvalidated(false);
        AndroidComposeView androidComposeView = this.ownerView;
        androidComposeView.u = true;
        this.c = null;
        this.d = null;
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
        this.container.removeViewInLayout(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        boolean z = false;
        setInvalidated(false);
        qk qkVar = (qk) this.j.b;
        Canvas canvas2 = qkVar.a;
        qkVar.a = canvas;
        if (getManualClipPath() != null || !canvas.isHardwareAccelerated()) {
            qkVar.o();
            this.e.a(qkVar);
            z = true;
        }
        androidx.compose.ui.node.f fVar = this.c;
        if (fVar != null) {
            fVar.invoke(qkVar);
        }
        if (z) {
            qkVar.m();
        }
        qkVar.r(canvas2);
    }

    @Override // defpackage.li7
    public final long e(long j, boolean z) {
        do5 do5Var = this.k;
        if (!z) {
            return c94.r(j, do5Var.b(this));
        }
        float[] fArrA = do5Var.a(this);
        return fArrA != null ? c94.r(j, fArrA) : vc7.c;
    }

    @Override // defpackage.li7
    public final void f(long j) {
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        if (i2 == getWidth() && i3 == getHeight()) {
            return;
        }
        float f = i2;
        setPivotX(sia.a(this.l) * f);
        float f2 = i3;
        setPivotY(sia.b(this.l) * f2);
        long jB = bxb.b(f, f2);
        ci7 ci7Var = this.e;
        if (!mm9.a(ci7Var.d, jB)) {
            ci7Var.d = jB;
            ci7Var.f449h = true;
        }
        setOutlineProvider(ci7Var.b() != null ? n : null);
        layout(getLeft(), getTop(), getLeft() + i2, getTop() + i3);
        j();
        this.k.d();
    }

    @Override // defpackage.li7
    public final boolean g(long j) {
        float fB = vc7.b(j);
        float fC = vc7.c(j);
        if (this.f) {
            return 0.0f <= fB && fB < ((float) getWidth()) && 0.0f <= fC && fC < ((float) getHeight());
        }
        if (getClipToOutline()) {
            return this.e.c(j);
        }
        return true;
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    @NotNull
    public final DrawChildContainer getContainer() {
        return this.container;
    }

    public long getLayerId() {
        return getId();
    }

    @NotNull
    public final AndroidComposeView getOwnerView() {
        return this.ownerView;
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return dab.a(this.ownerView);
        }
        return -1L;
    }

    @Override // defpackage.li7
    public final void h(long j) {
        int i2 = c05.c;
        int i3 = (int) (j >> 32);
        int left = getLeft();
        do5 do5Var = this.k;
        if (i3 != left) {
            offsetLeftAndRight(i3 - getLeft());
            do5Var.d();
        }
        int i4 = (int) (j & 4294967295L);
        if (i4 != getTop()) {
            offsetTopAndBottom(i4 - getTop());
            do5Var.d();
        }
    }

    @Override // defpackage.li7
    public final void i() {
        if (!this.isInvalidated || r) {
            return;
        }
        setInvalidated(false);
        sa2.W(this);
    }

    @Override // android.view.View, defpackage.li7
    public final void invalidate() {
        if (this.isInvalidated) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.ownerView.invalidate();
    }

    public final void j() {
        Rect rect;
        if (this.f) {
            Rect rect2 = this.g;
            if (rect2 == null) {
                this.g = new Rect(0, 0, getWidth(), getHeight());
            } else {
                rect2.getClass();
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.g;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    public final void setCameraDistancePx(float f) {
        setCameraDistance(f * getResources().getDisplayMetrics().densityDpi);
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
    }
}
