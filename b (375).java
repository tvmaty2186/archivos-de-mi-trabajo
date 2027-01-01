package com.airbnb.lottie;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import defpackage.aa1;
import defpackage.c26;
import defpackage.cm1;
import defpackage.co5;
import defpackage.dn;
import defpackage.dz5;
import defpackage.e26;
import defpackage.fl6;
import defpackage.fo5;
import defpackage.g26;
import defpackage.i26;
import defpackage.j26;
import defpackage.j72;
import defpackage.k26;
import defpackage.k9a;
import defpackage.lg;
import defpackage.mna;
import defpackage.p52;
import defpackage.q26;
import defpackage.qu3;
import defpackage.si5;
import defpackage.tya;
import defpackage.u26;
import defpackage.um5;
import defpackage.v16;
import defpackage.v26;
import defpackage.vm5;
import defpackage.w76;
import defpackage.xl5;
import defpackage.yl5;
import defpackage.yz0;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends Drawable implements Drawable.Callback, Animatable {
    public static final boolean V;
    public static final List W;
    public static final ThreadPoolExecutor X;
    public final Matrix A;
    public Bitmap B;
    public Canvas C;
    public Rect D;
    public RectF E;
    public vm5 F;
    public Rect G;
    public Rect H;
    public RectF I;
    public RectF J;
    public Matrix K;
    public final float[] L;
    public Matrix M;
    public boolean N;
    public AsyncUpdates O;
    public final lg P;
    public final Semaphore Q;
    public Handler R;
    public i26 S;
    public final i26 T;
    public float U;
    public v16 a;
    public final v26 b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public LottieDrawable$OnVisibleAction f;
    public final ArrayList g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public mna f477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f478i;
    public p52 j;
    public Map k;
    public String l;
    public qu3 m;
    public k9a n;
    public final si5 o;
    public boolean p;
    public boolean q;
    public cm1 r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public RenderMode y;
    public boolean z;

    static {
        V = Build.VERSION.SDK_INT <= 25;
        W = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
        X = new ThreadPoolExecutor(0, 2, 35L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new u26());
    }

    public b() {
        v26 v26Var = new v26();
        v26Var.d = 1.0f;
        v26Var.e = false;
        v26Var.f = 0L;
        v26Var.g = 0.0f;
        v26Var.f4340h = 0.0f;
        v26Var.f4341i = 0;
        v26Var.j = -2.1474836E9f;
        v26Var.k = 2.1474836E9f;
        v26Var.m = false;
        v26Var.n = false;
        this.b = v26Var;
        this.c = true;
        this.d = false;
        this.e = false;
        this.f = LottieDrawable$OnVisibleAction.NONE;
        this.g = new ArrayList();
        this.o = new si5(1);
        this.p = false;
        this.q = true;
        this.s = 255;
        this.x = false;
        this.y = RenderMode.AUTOMATIC;
        this.z = false;
        this.A = new Matrix();
        this.L = new float[9];
        this.N = false;
        lg lgVar = new lg(this, 10);
        this.P = lgVar;
        this.Q = new Semaphore(1);
        this.T = new i26(this, 1);
        this.U = -3.4028235E38f;
        v26Var.addUpdateListener(lgVar);
    }

    public static void f(Rect rect, RectF rectF) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public final void a(final xl5 xl5Var, final Object obj, final j72 j72Var) {
        cm1 cm1Var = this.r;
        if (cm1Var == null) {
            this.g.add(new k26() { // from class: f26
                @Override // defpackage.k26
                public final void run() {
                    this.a.a(xl5Var, obj, j72Var);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (xl5Var == xl5.c) {
            cm1Var.c(j72Var, obj);
        } else {
            yl5 yl5Var = xl5Var.b;
            if (yl5Var != null) {
                yl5Var.c(j72Var, obj);
            } else {
                ArrayList arrayList = new ArrayList();
                this.r.a(xl5Var, 0, arrayList, new xl5(new String[0]));
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((xl5) arrayList.get(i2)).b.c(j72Var, obj);
                }
                zIsEmpty = true ^ arrayList.isEmpty();
            }
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == q26.z) {
                w(this.b.e());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    public final boolean b(Context context) {
        ReducedMotionMode reducedMotionMode;
        if (this.d) {
            return true;
        }
        if (!this.c) {
            return false;
        }
        um5.d.getClass();
        if (context != null) {
            Matrix matrix = tya.a;
            if (Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f) {
                reducedMotionMode = ReducedMotionMode.STANDARD_MOTION;
            } else {
                reducedMotionMode = ReducedMotionMode.REDUCED_MOTION;
            }
        } else {
            reducedMotionMode = ReducedMotionMode.STANDARD_MOTION;
        }
        return reducedMotionMode == ReducedMotionMode.STANDARD_MOTION;
    }

    public final void c() {
        v16 v16Var = this.a;
        if (v16Var == null) {
            return;
        }
        j72 j72Var = fo5.a;
        Rect rect = v16Var.k;
        List list = Collections.EMPTY_LIST;
        cm1 cm1Var = new cm1(this, new co5(list, v16Var, "__container", -1L, Layer$LayerType.PRE_COMP, -1L, null, list, new dn(), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, list, Layer$MatteType.NONE, null, false, null, null, LBlendMode.NORMAL), v16Var.j, v16Var);
        this.r = cm1Var;
        if (this.u) {
            cm1Var.p(true);
        }
        this.r.L = this.q;
    }

    public final void d() {
        v26 v26Var = this.b;
        if (v26Var.m) {
            v26Var.cancel();
            if (!isVisible()) {
                this.f = LottieDrawable$OnVisibleAction.NONE;
            }
        }
        this.a = null;
        this.r = null;
        this.f477h = null;
        this.U = -3.4028235E38f;
        v26Var.l = null;
        v26Var.j = -2.1474836E9f;
        v26Var.k = 2.1474836E9f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        v16 v16Var;
        cm1 cm1Var = this.r;
        if (cm1Var == null) {
            return;
        }
        AsyncUpdates asyncUpdates = this.O;
        if (asyncUpdates == null) {
            asyncUpdates = um5.a;
        }
        boolean z = asyncUpdates == AsyncUpdates.ENABLED;
        i26 i26Var = this.T;
        ThreadPoolExecutor threadPoolExecutor = X;
        Semaphore semaphore = this.Q;
        v26 v26Var = this.b;
        if (z) {
            try {
                semaphore.acquire();
            } catch (InterruptedException unused) {
                AsyncUpdates asyncUpdates2 = um5.a;
                if (!z) {
                    return;
                }
                semaphore.release();
                if (cm1Var.K == v26Var.e()) {
                    return;
                }
            } catch (Throwable th) {
                AsyncUpdates asyncUpdates3 = um5.a;
                if (z) {
                    semaphore.release();
                    if (cm1Var.K != v26Var.e()) {
                        threadPoolExecutor.execute(i26Var);
                    }
                }
                throw th;
            }
        }
        AsyncUpdates asyncUpdates4 = um5.a;
        if (z && (v16Var = this.a) != null) {
            float f = this.U;
            float fE = v26Var.e();
            this.U = fE;
            if (Math.abs(fE - f) * v16Var.b() >= 50.0f) {
                w(v26Var.e());
            }
        }
        boolean z2 = this.e;
        boolean z3 = this.z;
        if (z2) {
            try {
                if (z3) {
                    m(canvas, cm1Var);
                } else {
                    g(canvas);
                }
            } catch (Throwable unused2) {
                dz5.a.getClass();
                AsyncUpdates asyncUpdates5 = um5.a;
            }
        } else if (z3) {
            m(canvas, cm1Var);
        } else {
            g(canvas);
        }
        this.N = false;
        if (z) {
            semaphore.release();
            if (cm1Var.K == v26Var.e()) {
                return;
            }
            threadPoolExecutor.execute(i26Var);
        }
    }

    public final void e() {
        v16 v16Var = this.a;
        if (v16Var == null) {
            return;
        }
        this.z = this.y.useSoftwareRendering(Build.VERSION.SDK_INT, v16Var.o, v16Var.p);
    }

    public final void g(Canvas canvas) {
        cm1 cm1Var = this.r;
        v16 v16Var = this.a;
        if (cm1Var == null || v16Var == null) {
            return;
        }
        Matrix matrix = this.A;
        matrix.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            float fWidth = bounds.width() / v16Var.k.width();
            float fHeight = bounds.height() / v16Var.k.height();
            matrix.preTranslate(bounds.left, bounds.top);
            matrix.preScale(fWidth, fHeight);
        }
        cm1Var.e(canvas, matrix, this.s, null);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.s;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        v16 v16Var = this.a;
        if (v16Var == null) {
            return -1;
        }
        return v16Var.k.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        v16 v16Var = this.a;
        if (v16Var == null) {
            return -1;
        }
        return v16Var.k.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final Context h() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    public final p52 i() {
        if (getCallback() == null) {
            return null;
        }
        if (this.j == null) {
            Drawable.Callback callback = getCallback();
            qu3 qu3Var = this.m;
            p52 p52Var = new p52();
            p52Var.c = new aa1();
            p52Var.a = new HashMap();
            p52Var.b = new HashMap();
            p52Var.f = ".ttf";
            p52Var.e = qu3Var;
            if (callback instanceof View) {
                p52Var.d = ((View) callback).getContext().getAssets();
            } else {
                dz5.b("LottieDrawable must be inside of a view for images to work.");
                p52Var.d = null;
            }
            this.j = p52Var;
            String str = this.l;
            if (str != null) {
                p52Var.f = str;
            }
        }
        return this.j;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable.Callback callback;
        if (this.N) {
            return;
        }
        this.N = true;
        if ((!V || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return j();
    }

    public final boolean j() {
        v26 v26Var = this.b;
        if (v26Var == null) {
            return false;
        }
        return v26Var.m;
    }

    public final void k() {
        this.g.clear();
        v26 v26Var = this.b;
        v26Var.j(true);
        Iterator it = v26Var.c.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(v26Var);
        }
        if (isVisible()) {
            return;
        }
        this.f = LottieDrawable$OnVisibleAction.NONE;
    }

    public final void l() {
        if (this.r == null) {
            this.g.add(new j26(this, 1));
            return;
        }
        e();
        boolean zB = b(h());
        v26 v26Var = this.b;
        if (zB || v26Var.getRepeatCount() == 0) {
            if (isVisible()) {
                v26Var.m = true;
                v26Var.b(v26Var.i());
                v26Var.k((int) (v26Var.i() ? v26Var.f() : v26Var.g()));
                v26Var.f = 0L;
                v26Var.f4341i = 0;
                if (v26Var.m) {
                    v26Var.j(false);
                    Choreographer.getInstance().postFrameCallback(v26Var);
                }
                this.f = LottieDrawable$OnVisibleAction.NONE;
            } else {
                this.f = LottieDrawable$OnVisibleAction.PLAY;
            }
        }
        if (b(h())) {
            return;
        }
        Iterator it = W.iterator();
        w76 w76VarD = null;
        while (it.hasNext()) {
            w76VarD = this.a.d((String) it.next());
            if (w76VarD != null) {
                break;
            }
        }
        if (w76VarD != null) {
            o((int) w76VarD.b);
        } else {
            o((int) (v26Var.d < 0.0f ? v26Var.g() : v26Var.f()));
        }
        v26Var.j(true);
        v26Var.a(v26Var.i());
        if (isVisible()) {
            return;
        }
        this.f = LottieDrawable$OnVisibleAction.NONE;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00d3  */
    public final void m(Canvas canvas, cm1 cm1Var) {
        boolean z;
        if (this.a == null || cm1Var == null) {
            return;
        }
        if (this.C == null) {
            this.C = new Canvas();
            this.J = new RectF();
            this.K = new Matrix();
            this.M = new Matrix();
            this.D = new Rect();
            this.E = new RectF();
            this.F = new vm5();
            this.G = new Rect();
            this.H = new Rect();
            this.I = new RectF();
        }
        canvas.getMatrix(this.K);
        canvas.getClipBounds(this.D);
        Rect rect = this.D;
        this.E.set(rect.left, rect.top, rect.right, rect.bottom);
        this.K.mapRect(this.E);
        f(this.D, this.E);
        boolean z2 = this.q;
        RectF rectF = this.J;
        if (z2) {
            rectF.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            cm1Var.b(rectF, null, false);
        }
        this.K.mapRect(this.J);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        RectF rectF2 = this.J;
        rectF2.set(rectF2.left * fWidth, rectF2.top * fHeight, rectF2.right * fWidth, rectF2.bottom * fHeight);
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            ViewParent parent = ((View) callback).getParent();
            if (parent instanceof ViewGroup) {
                z = !((ViewGroup) parent).getClipChildren();
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (!z) {
            RectF rectF3 = this.J;
            Rect rect2 = this.D;
            rectF3.intersect(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        int iCeil = (int) Math.ceil(this.J.width());
        int iCeil2 = (int) Math.ceil(this.J.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            return;
        }
        Bitmap bitmap = this.B;
        if (bitmap == null || bitmap.getWidth() < iCeil || this.B.getHeight() < iCeil2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
            this.B = bitmapCreateBitmap;
            this.C.setBitmap(bitmapCreateBitmap);
            this.N = true;
        } else if (this.B.getWidth() > iCeil || this.B.getHeight() > iCeil2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.B, 0, 0, iCeil, iCeil2);
            this.B = bitmapCreateBitmap2;
            this.C.setBitmap(bitmapCreateBitmap2);
            this.N = true;
        }
        if (this.N) {
            Matrix matrix = this.K;
            float[] fArr = this.L;
            matrix.getValues(fArr);
            float f = fArr[0];
            float f2 = fArr[4];
            Matrix matrix2 = this.K;
            Matrix matrix3 = this.A;
            matrix3.set(matrix2);
            matrix3.preScale(fWidth, fHeight);
            RectF rectF4 = this.J;
            matrix3.postTranslate(-rectF4.left, -rectF4.top);
            matrix3.postScale(1.0f / f, 1.0f / f2);
            this.B.eraseColor(0);
            this.C.setMatrix(tya.a);
            this.C.scale(f, f2);
            cm1Var.e(this.C, matrix3, this.s, null);
            this.K.invert(this.M);
            this.M.mapRect(this.I, this.J);
            f(this.H, this.I);
        }
        this.G.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.B, this.G, this.H, this.F);
    }

    public final void n() {
        if (this.r == null) {
            this.g.add(new j26(this, 0));
            return;
        }
        e();
        boolean zB = b(h());
        v26 v26Var = this.b;
        if (zB || v26Var.getRepeatCount() == 0) {
            if (isVisible()) {
                v26Var.m = true;
                v26Var.j(false);
                Choreographer.getInstance().postFrameCallback(v26Var);
                v26Var.f = 0L;
                if (v26Var.i() && v26Var.f4340h == v26Var.g()) {
                    v26Var.k(v26Var.f());
                } else if (!v26Var.i() && v26Var.f4340h == v26Var.f()) {
                    v26Var.k(v26Var.g());
                }
                Iterator it = v26Var.c.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(v26Var);
                }
                this.f = LottieDrawable$OnVisibleAction.NONE;
            } else {
                this.f = LottieDrawable$OnVisibleAction.RESUME;
            }
        }
        if (b(h())) {
            return;
        }
        o((int) (v26Var.d < 0.0f ? v26Var.g() : v26Var.f()));
        v26Var.j(true);
        v26Var.a(v26Var.i());
        if (isVisible()) {
            return;
        }
        this.f = LottieDrawable$OnVisibleAction.NONE;
    }

    public final void o(int i2) {
        if (this.a != null) {
            this.b.k(i2);
        } else {
            this.g.add(new e26(this, i2, 2));
        }
    }

    public final void p(int i2) {
        if (this.a == null) {
            this.g.add(new e26(this, i2, 0));
        } else {
            v26 v26Var = this.b;
            v26Var.l(v26Var.j, i2 + 0.99f);
        }
    }

    public final void q(String str) {
        v16 v16Var = this.a;
        if (v16Var == null) {
            this.g.add(new c26(this, str, 1));
            return;
        }
        w76 w76VarD = v16Var.d(str);
        if (w76VarD != null) {
            p((int) (w76VarD.b + w76VarD.c));
        } else {
            zg0.p(yz0.h("Cannot find marker with name ", str, "."));
        }
    }

    public final void r(final int i2, final int i3) {
        if (this.a == null) {
            this.g.add(new k26() { // from class: h26
                @Override // defpackage.k26
                public final void run() {
                    this.a.r(i2, i3);
                }
            });
        } else {
            this.b.l(i2, i3 + 0.99f);
        }
    }

    public final void s(String str) {
        v16 v16Var = this.a;
        if (v16Var == null) {
            this.g.add(new c26(this, str, 0));
            return;
        }
        w76 w76VarD = v16Var.d(str);
        if (w76VarD == null) {
            zg0.p(yz0.h("Cannot find marker with name ", str, "."));
        } else {
            int i2 = (int) w76VarD.b;
            r(i2, ((int) w76VarD.c) + i2);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.s = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        dz5.b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction = this.f;
            if (lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.PLAY) {
                l();
                return visible;
            }
            if (lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.RESUME) {
                n();
                return visible;
            }
        } else {
            if (this.b.m) {
                k();
                this.f = LottieDrawable$OnVisibleAction.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.f = LottieDrawable$OnVisibleAction.NONE;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        l();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.g.clear();
        v26 v26Var = this.b;
        v26Var.j(true);
        v26Var.a(v26Var.i());
        if (isVisible()) {
            return;
        }
        this.f = LottieDrawable$OnVisibleAction.NONE;
    }

    public final void t(final float f, final float f2) {
        v16 v16Var = this.a;
        if (v16Var == null) {
            this.g.add(new k26() { // from class: d26
                @Override // defpackage.k26
                public final void run() {
                    this.a.t(f, f2);
                }
            });
        } else {
            int iF = (int) fl6.f(v16Var.l, v16Var.m, f);
            v16 v16Var2 = this.a;
            r(iF, (int) fl6.f(v16Var2.l, v16Var2.m, f2));
        }
    }

    public final void u(int i2) {
        if (this.a == null) {
            this.g.add(new e26(this, i2, 1));
        } else {
            v26 v26Var = this.b;
            v26Var.l(i2, (int) v26Var.k);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public final void v(String str) {
        v16 v16Var = this.a;
        if (v16Var == null) {
            this.g.add(new c26(this, str, 2));
            return;
        }
        w76 w76VarD = v16Var.d(str);
        if (w76VarD != null) {
            u((int) w76VarD.b);
        } else {
            zg0.p(yz0.h("Cannot find marker with name ", str, "."));
        }
    }

    public final void w(float f) {
        v16 v16Var = this.a;
        if (v16Var == null) {
            this.g.add(new g26(this, f, 2));
        } else {
            AsyncUpdates asyncUpdates = um5.a;
            this.b.k(fl6.f(v16Var.l, v16Var.m, f));
        }
    }
}
