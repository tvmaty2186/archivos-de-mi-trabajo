package io.bidmachine.media3.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.R;
import defpackage.bxb;
import defpackage.gda;
import defpackage.ida;
import defpackage.j2b;
import defpackage.jya;
import defpackage.lda;
import defpackage.oq5;
import defpackage.pd;
import defpackage.pq5;
import defpackage.pv5;
import defpackage.qca;
import defpackage.qq5;
import defpackage.rd;
import defpackage.rf3;
import defpackage.uu7;
import defpackage.ve8;
import defpackage.wd6;
import io.bidmachine.media3.ui.LegacyPlayerControlView;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class LegacyPlayerControlView extends FrameLayout {
    public static final /* synthetic */ int e0 = 0;
    public final Drawable A;
    public final Drawable B;
    public final float C;
    public final float D;
    public final String E;
    public final String F;
    public uu7 G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public long U;
    public long[] V;
    public boolean[] W;
    public final pq5 a;
    public final long[] a0;
    public final CopyOnWriteArrayList b;
    public final boolean[] b0;
    public final View c;
    public long c0;
    public final View d;
    public long d0;
    public final View e;
    public final View f;
    public final View g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f3214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImageView f3215i;
    public final ImageView j;
    public final View k;
    public final TextView l;
    public final TextView m;
    public final qca n;
    public final StringBuilder o;
    public final Formatter p;
    public final gda q;
    public final ida r;
    public final oq5 s;
    public final oq5 t;
    public final Drawable u;
    public final Drawable v;
    public final Drawable w;
    public final String x;
    public final String y;
    public final String z;

    static {
        wd6.a("media3.ui");
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [oq5] */
    /* JADX WARN: Type inference failed for: r5v2, types: [oq5] */
    public LegacyPlayerControlView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        Context context2;
        super(context, attributeSet, i2);
        final int i3 = 1;
        this.J = true;
        this.M = 5000;
        final int i4 = 0;
        this.O = 0;
        this.N = 200;
        this.U = C.TIME_UNSET;
        this.P = true;
        this.Q = true;
        this.R = true;
        this.S = true;
        this.T = false;
        int resourceId = R.layout.bm_exo_legacy_player_control_view;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, ve8.c, i2, 0);
            try {
                this.M = typedArrayObtainStyledAttributes.getInt(19, this.M);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(5, R.layout.bm_exo_legacy_player_control_view);
                this.O = typedArrayObtainStyledAttributes.getInt(8, this.O);
                this.P = typedArrayObtainStyledAttributes.getBoolean(17, this.P);
                this.Q = typedArrayObtainStyledAttributes.getBoolean(14, this.Q);
                this.R = typedArrayObtainStyledAttributes.getBoolean(16, this.R);
                this.S = typedArrayObtainStyledAttributes.getBoolean(15, this.S);
                this.T = typedArrayObtainStyledAttributes.getBoolean(18, this.T);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(20, this.N));
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.b = new CopyOnWriteArrayList();
        this.q = new gda();
        this.r = new ida();
        StringBuilder sb = new StringBuilder();
        this.o = sb;
        this.p = new Formatter(sb, Locale.getDefault());
        this.V = new long[0];
        this.W = new boolean[0];
        this.a0 = new long[0];
        this.b0 = new boolean[0];
        pq5 pq5Var = new pq5(this);
        this.a = pq5Var;
        this.s = new Runnable(this) { // from class: oq5
            public final /* synthetic */ LegacyPlayerControlView b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = i4;
                LegacyPlayerControlView legacyPlayerControlView = this.b;
                switch (i5) {
                    case 0:
                        int i6 = LegacyPlayerControlView.e0;
                        legacyPlayerControlView.g();
                        break;
                    default:
                        legacyPlayerControlView.a();
                        break;
                }
            }
        };
        this.t = new Runnable(this) { // from class: oq5
            public final /* synthetic */ LegacyPlayerControlView b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = i3;
                LegacyPlayerControlView legacyPlayerControlView = this.b;
                switch (i5) {
                    case 0:
                        int i6 = LegacyPlayerControlView.e0;
                        legacyPlayerControlView.g();
                        break;
                    default:
                        legacyPlayerControlView.a();
                        break;
                }
            }
        };
        LayoutInflater.from(context).inflate(resourceId, this);
        setDescendantFocusability(262144);
        qca qcaVar = (qca) findViewById(R.id.exo_progress);
        View viewFindViewById = findViewById(R.id.exo_progress_placeholder);
        if (qcaVar != null) {
            this.n = qcaVar;
            context2 = context;
        } else if (viewFindViewById != null) {
            context2 = context;
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context2, null, 0, attributeSet, 0);
            defaultTimeBar.setId(R.id.exo_progress);
            defaultTimeBar.setLayoutParams(viewFindViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById);
            viewGroup.removeView(viewFindViewById);
            viewGroup.addView(defaultTimeBar, iIndexOfChild);
            this.n = defaultTimeBar;
        } else {
            context2 = context;
            this.n = null;
        }
        this.l = (TextView) findViewById(R.id.exo_duration);
        this.m = (TextView) findViewById(R.id.exo_position);
        qca qcaVar2 = this.n;
        if (qcaVar2 != null) {
            ((DefaultTimeBar) qcaVar2).x.add(pq5Var);
        }
        View viewFindViewById2 = findViewById(R.id.exo_play);
        this.e = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(pq5Var);
        }
        View viewFindViewById3 = findViewById(R.id.exo_pause);
        this.f = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(pq5Var);
        }
        View viewFindViewById4 = findViewById(R.id.exo_prev);
        this.c = viewFindViewById4;
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(pq5Var);
        }
        View viewFindViewById5 = findViewById(R.id.exo_next);
        this.d = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(pq5Var);
        }
        View viewFindViewById6 = findViewById(R.id.exo_rew);
        this.f3214h = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(pq5Var);
        }
        View viewFindViewById7 = findViewById(R.id.exo_ffwd);
        this.g = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(pq5Var);
        }
        ImageView imageView = (ImageView) findViewById(R.id.exo_repeat_toggle);
        this.f3215i = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(pq5Var);
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_shuffle);
        this.j = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(pq5Var);
        }
        View viewFindViewById8 = findViewById(R.id.exo_vr);
        this.k = viewFindViewById8;
        setShowVrButton(false);
        d(viewFindViewById8, false, false);
        Resources resources = context2.getResources();
        this.C = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.D = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        this.u = resources.getDrawable(R.drawable.exo_legacy_controls_repeat_off, context2.getTheme());
        this.v = resources.getDrawable(R.drawable.exo_legacy_controls_repeat_one, context2.getTheme());
        this.w = resources.getDrawable(R.drawable.exo_legacy_controls_repeat_all, context2.getTheme());
        this.A = resources.getDrawable(R.drawable.exo_legacy_controls_shuffle_on, context2.getTheme());
        this.B = resources.getDrawable(R.drawable.exo_legacy_controls_shuffle_off, context2.getTheme());
        this.x = resources.getString(R.string.exo_controls_repeat_off_description);
        this.y = resources.getString(R.string.exo_controls_repeat_one_description);
        this.z = resources.getString(R.string.exo_controls_repeat_all_description);
        this.E = resources.getString(R.string.exo_controls_shuffle_on_description);
        this.F = resources.getString(R.string.exo_controls_shuffle_off_description);
        this.d0 = C.TIME_UNSET;
    }

    public final void a() {
        if (c()) {
            setVisibility(8);
            Iterator it = this.b.iterator();
            if (!it.hasNext()) {
                removeCallbacks(this.s);
                removeCallbacks(this.t);
                this.U = C.TIME_UNSET;
            } else if (it.next() != null) {
                j2b.c();
            } else {
                getVisibility();
                throw null;
            }
        }
    }

    public final void b() {
        oq5 oq5Var = this.t;
        removeCallbacks(oq5Var);
        if (this.M <= 0) {
            this.U = C.TIME_UNSET;
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.M;
        this.U = jUptimeMillis + j;
        if (this.H) {
            postDelayed(oq5Var, j);
        }
    }

    public final boolean c() {
        return getVisibility() == 0;
    }

    public final void d(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        view.setEnabled(z2);
        view.setAlpha(z2 ? this.C : this.D);
        view.setVisibility(z ? 0 : 8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        uu7 uu7Var = this.G;
        if (uu7Var == null || !(keyCode == 90 || keyCode == 89 || keyCode == 85 || keyCode == 79 || keyCode == 126 || keyCode == 127 || keyCode == 87 || keyCode == 88)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            rf3 rf3Var = (rf3) uu7Var;
            if (rf3Var.p() == 4) {
                return true;
            }
            rf3Var.S();
            long jI = rf3Var.i() + rf3Var.w;
            long jN = rf3Var.n();
            if (jN != C.TIME_UNSET) {
                jI = Math.min(jI, jN);
            }
            rf3Var.D(rf3Var.h(), Math.max(jI, 0L), false);
            return true;
        }
        if (keyCode == 89) {
            rf3 rf3Var2 = (rf3) uu7Var;
            rf3Var2.S();
            long jI2 = rf3Var2.i() + (-rf3Var2.v);
            long jN2 = rf3Var2.n();
            if (jN2 != C.TIME_UNSET) {
                jI2 = Math.min(jI2, jN2);
            }
            rf3Var2.D(rf3Var2.h(), Math.max(jI2, 0L), false);
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            if (jya.Y(uu7Var, this.J)) {
                jya.G(uu7Var);
                return true;
            }
            jya.F(uu7Var);
            return true;
        }
        if (keyCode == 87) {
            ((rf3) uu7Var).E();
            return true;
        }
        if (keyCode == 88) {
            ((rf3) uu7Var).F();
            return true;
        }
        if (keyCode == 126) {
            jya.G(uu7Var);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        jya.F(uu7Var);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.t);
        } else if (motionEvent.getAction() == 1) {
            b();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        boolean zS;
        boolean zS2;
        boolean zS3;
        boolean zS4;
        boolean zS5;
        if (c() && this.H) {
            uu7 uu7Var = this.G;
            if (uu7Var != null) {
                rf3 rf3Var = (rf3) uu7Var;
                zS = rf3Var.s(5);
                zS3 = rf3Var.s(7);
                zS4 = rf3Var.s(11);
                zS5 = rf3Var.s(12);
                zS2 = rf3Var.s(9);
            } else {
                zS = false;
                zS2 = false;
                zS3 = false;
                zS4 = false;
                zS5 = false;
            }
            d(this.c, this.R, zS3);
            d(this.f3214h, this.P, zS4);
            d(this.g, this.Q, zS5);
            d(this.d, this.S, zS2);
            qca qcaVar = this.n;
            if (qcaVar != null) {
                qcaVar.setEnabled(zS);
            }
        }
    }

    public final void f() {
        boolean z;
        boolean z2;
        if (c() && this.H) {
            boolean zY = jya.Y(this.G, this.J);
            View view = this.e;
            if (view != null) {
                z = !zY && view.isFocused();
                z2 = !zY && view.isAccessibilityFocused();
                view.setVisibility(zY ? 0 : 8);
            } else {
                z = false;
                z2 = false;
            }
            View view2 = this.f;
            if (view2 != null) {
                z |= zY && view2.isFocused();
                z2 |= zY && view2.isAccessibilityFocused();
                view2.setVisibility(zY ? 8 : 0);
            }
            if (z) {
                boolean zY2 = jya.Y(this.G, this.J);
                if (zY2 && view != null) {
                    view.requestFocus();
                } else if (!zY2 && view2 != null) {
                    view2.requestFocus();
                }
            }
            if (z2) {
                boolean zY3 = jya.Y(this.G, this.J);
                if (zY3 && view != null) {
                    view.sendAccessibilityEvent(8);
                } else {
                    if (zY3 || view2 == null) {
                        return;
                    }
                    view2.sendAccessibilityEvent(8);
                }
            }
        }
    }

    public final void g() {
        long jE;
        long jD;
        if (c() && this.H) {
            uu7 uu7Var = this.G;
            if (uu7Var != null) {
                long j = this.c0;
                rf3 rf3Var = (rf3) uu7Var;
                rf3Var.S();
                jE = rf3Var.e(rf3Var.h0) + j;
                jD = rf3Var.d() + this.c0;
            } else {
                jE = 0;
                jD = 0;
            }
            boolean z = jE != this.d0;
            this.d0 = jE;
            TextView textView = this.m;
            if (textView != null && !this.L && z) {
                textView.setText(jya.C(this.o, this.p, jE));
            }
            qca qcaVar = this.n;
            if (qcaVar != null) {
                qcaVar.setPosition(jE);
                qcaVar.setBufferedPosition(jD);
            }
            oq5 oq5Var = this.s;
            removeCallbacks(oq5Var);
            int iP = uu7Var == null ? 1 : ((rf3) uu7Var).p();
            if (uu7Var != null) {
                rf3 rf3Var2 = (rf3) uu7Var;
                if (rf3Var2.u()) {
                    long jMin = Math.min(qcaVar != null ? qcaVar.getPreferredUpdateDelay() : 1000L, 1000 - (jE % 1000));
                    rf3Var2.S();
                    float f = rf3Var2.h0.o.a;
                    postDelayed(oq5Var, jya.i(f > 0.0f ? (long) (jMin / f) : 1000L, this.N, 1000L));
                    return;
                }
            }
            if (iP == 4 || iP == 1) {
                return;
            }
            postDelayed(oq5Var, 1000L);
        }
    }

    @Nullable
    public uu7 getPlayer() {
        return this.G;
    }

    public int getRepeatToggleModes() {
        return this.O;
    }

    public boolean getShowShuffleButton() {
        return this.T;
    }

    public int getShowTimeoutMs() {
        return this.M;
    }

    public boolean getShowVrButton() {
        View view = this.k;
        return view != null && view.getVisibility() == 0;
    }

    public final void h() {
        ImageView imageView;
        if (c() && this.H && (imageView = this.f3215i) != null) {
            if (this.O == 0) {
                d(imageView, false, false);
                return;
            }
            uu7 uu7Var = this.G;
            String str = this.x;
            Drawable drawable = this.u;
            if (uu7Var == null) {
                d(imageView, true, false);
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
                return;
            }
            d(imageView, true, true);
            rf3 rf3Var = (rf3) uu7Var;
            rf3Var.S();
            int i2 = rf3Var.G;
            if (i2 == 0) {
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
            } else if (i2 == 1) {
                imageView.setImageDrawable(this.v);
                imageView.setContentDescription(this.y);
            } else if (i2 == 2) {
                imageView.setImageDrawable(this.w);
                imageView.setContentDescription(this.z);
            }
            imageView.setVisibility(0);
        }
    }

    public final void i() {
        ImageView imageView;
        if (c() && this.H && (imageView = this.j) != null) {
            uu7 uu7Var = this.G;
            if (!this.T) {
                d(imageView, false, false);
                return;
            }
            String str = this.F;
            Drawable drawable = this.B;
            if (uu7Var == null) {
                d(imageView, true, false);
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
                return;
            }
            d(imageView, true, true);
            rf3 rf3Var = (rf3) uu7Var;
            rf3Var.S();
            if (rf3Var.H) {
                drawable = this.A;
            }
            imageView.setImageDrawable(drawable);
            rf3Var.S();
            if (rf3Var.H) {
                str = this.E;
            }
            imageView.setContentDescription(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d A[EDGE_INSN: B:17:0x003d->B:18:0x003e BREAK  A[LOOP:0: B:11:0x002b->B:15:0x0038]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r22v8 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v6, types: [lda] */
    /* JADX WARN: Type inference failed for: r2v8, types: [lda] */
    /* JADX WARN: Type inference failed for: r4v3, types: [gda] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [int] */
    /* JADX WARN: Type inference failed for: r8v12, types: [rd] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void j() {
        boolean z;
        boolean z2;
        int i2;
        ?? r2;
        ?? r22;
        boolean z3;
        ?? r3;
        boolean[] zArr;
        boolean z4;
        int length;
        uu7 uu7Var = this.G;
        if (uu7Var == null) {
            return;
        }
        boolean z5 = this.I;
        long j = C.TIME_UNSET;
        long j2 = 0;
        ida idaVar = this.r;
        boolean z6 = false;
        boolean z7 = true;
        if (!z5) {
            z = false;
            break;
        }
        lda ldaVarK = ((rf3) uu7Var).k();
        if (ldaVarK.o() > 100) {
            z = false;
            break;
        }
        int iO = ldaVarK.o();
        int i3 = 0;
        while (true) {
            if (i3 >= iO) {
                z = true;
                break;
            } else {
                if (ldaVarK.m(i3, idaVar, 0L).l == C.TIME_UNSET) {
                    z = false;
                    break;
                }
                i3++;
            }
        }
        this.K = z;
        this.c0 = 0L;
        rf3 rf3Var = (rf3) uu7Var;
        lda ldaVarK2 = rf3Var.k();
        if (ldaVarK2.p()) {
            z2 = true;
            i2 = 0;
        } else {
            int iH = rf3Var.h();
            boolean z8 = this.K;
            int i4 = z8 ? 0 : iH;
            int iO2 = z8 ? ldaVarK2.o() - 1 : iH;
            long j3 = 0;
            i2 = 0;
            ?? r4 = ldaVarK2;
            while (i4 <= iO2) {
                long j4 = j;
                if (i4 == iH) {
                    this.c0 = jya.b0(j3);
                }
                r4.n(i4, idaVar);
                if (idaVar.l == j4) {
                    bxb.m(this.K ^ z7);
                    break;
                }
                int i5 = idaVar.m;
                ?? r5 = r4;
                while (i5 <= idaVar.n) {
                    ?? r6 = this.q;
                    r5.f(i5, r6, z6);
                    long j5 = j2;
                    rd rdVar = r6.g;
                    rdVar.getClass();
                    int i6 = rdVar.a;
                    for (?? r7 = z6; r7 < i6; r7++) {
                        r6.d(r7);
                        long j6 = r6.e;
                        if (j6 >= j5) {
                            long[] jArr = this.V;
                            if (i2 == jArr.length) {
                                if (jArr.length == 0) {
                                    r2 = r5;
                                    length = 1;
                                } else {
                                    r2 = r5;
                                    length = jArr.length * 2;
                                }
                                this.V = Arrays.copyOf(jArr, length);
                                this.W = Arrays.copyOf(this.W, length);
                            }
                            r2 = r5;
                            this.V[i2] = jya.b0(j6 + j3);
                            boolean[] zArr2 = this.W;
                            pd pdVarA = r6.g.a(r7);
                            int i7 = pdVarA.a;
                            if (i7 != -1) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= i7) {
                                        r3 = r2;
                                        zArr = zArr2;
                                        r22 = r3;
                                        z3 = true;
                                        z4 = false;
                                        break;
                                    }
                                    zArr = zArr2;
                                    int i9 = pdVarA.e[i8];
                                    ?? r23 = r3;
                                    z3 = true;
                                    if (i9 == 0) {
                                        r3 = r2;
                                    } else if (i9 != 1) {
                                        i8++;
                                        zArr2 = zArr;
                                        r3 = r23;
                                    }
                                    z4 = true;
                                    r22 = r23;
                                    break;
                                }
                            }
                            zArr = zArr2;
                            r22 = r2;
                            z3 = true;
                            z4 = true;
                            zArr[i2] = !z4;
                            i2++;
                        } else {
                            r2 = r5;
                            r22 = r2;
                            z3 = true;
                        }
                        z7 = z3;
                        iH = iH;
                        r2 = r22;
                    }
                    r2 = r5;
                    i5++;
                    j2 = j5;
                    r5 = r2;
                    z6 = false;
                }
                j3 += idaVar.l;
                i4++;
                r4 = r5;
                j = C.TIME_UNSET;
                z6 = false;
            }
            z2 = z7;
            j2 = j3;
        }
        long jB0 = jya.b0(j2);
        TextView textView = this.l;
        if (textView != null) {
            textView.setText(jya.C(this.o, this.p, jB0));
        }
        qca qcaVar = this.n;
        if (qcaVar != null) {
            qcaVar.setDuration(jB0);
            long[] jArr2 = this.a0;
            int length2 = jArr2.length;
            int i10 = i2 + length2;
            long[] jArr3 = this.V;
            if (i10 > jArr3.length) {
                this.V = Arrays.copyOf(jArr3, i10);
                this.W = Arrays.copyOf(this.W, i10);
            }
            System.arraycopy(jArr2, 0, this.V, i2, length2);
            System.arraycopy(this.b0, 0, this.W, i2, length2);
            long[] jArr4 = this.V;
            boolean[] zArr3 = this.W;
            DefaultTimeBar defaultTimeBar = (DefaultTimeBar) qcaVar;
            bxb.h((i10 == 0 || !(jArr4 == null || zArr3 == null)) ? z2 : false);
            defaultTimeBar.M = i10;
            defaultTimeBar.N = jArr4;
            defaultTimeBar.O = zArr3;
            defaultTimeBar.e();
        }
        g();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.H = true;
        long j = this.U;
        if (j != C.TIME_UNSET) {
            long jUptimeMillis = j - SystemClock.uptimeMillis();
            if (jUptimeMillis <= 0) {
                a();
            } else {
                postDelayed(this.t, jUptimeMillis);
            }
        } else if (c()) {
            b();
        }
        f();
        e();
        h();
        i();
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H = false;
        removeCallbacks(this.s);
        removeCallbacks(this.t);
    }

    public void setPlayer(@Nullable uu7 uu7Var) {
        bxb.m(Looper.myLooper() == Looper.getMainLooper());
        bxb.h(uu7Var == null || ((rf3) uu7Var).t == Looper.getMainLooper());
        uu7 uu7Var2 = this.G;
        if (uu7Var2 == uu7Var) {
            return;
        }
        pq5 pq5Var = this.a;
        if (uu7Var2 != null) {
            ((rf3) uu7Var2).B(pq5Var);
        }
        this.G = uu7Var;
        if (uu7Var != null) {
            pv5 pv5Var = ((rf3) uu7Var).m;
            pq5Var.getClass();
            pv5Var.a(pq5Var);
        }
        f();
        e();
        h();
        i();
        j();
    }

    public void setRepeatToggleModes(int i2) {
        this.O = i2;
        uu7 uu7Var = this.G;
        if (uu7Var != null) {
            rf3 rf3Var = (rf3) uu7Var;
            rf3Var.S();
            int i3 = rf3Var.G;
            if (i2 == 0 && i3 != 0) {
                ((rf3) this.G).J(0);
            } else if (i2 == 1 && i3 == 2) {
                ((rf3) this.G).J(1);
            } else if (i2 == 2 && i3 == 1) {
                ((rf3) this.G).J(2);
            }
        }
        h();
    }

    public void setShowFastForwardButton(boolean z) {
        this.Q = z;
        e();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        this.I = z;
        j();
    }

    public void setShowNextButton(boolean z) {
        this.S = z;
        e();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        this.J = z;
        f();
    }

    public void setShowPreviousButton(boolean z) {
        this.R = z;
        e();
    }

    public void setShowRewindButton(boolean z) {
        this.P = z;
        e();
    }

    public void setShowShuffleButton(boolean z) {
        this.T = z;
        i();
    }

    public void setShowTimeoutMs(int i2) {
        this.M = i2;
        if (c()) {
            b();
        }
    }

    public void setShowVrButton(boolean z) {
        View view = this.k;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public void setTimeBarMinUpdateInterval(int i2) {
        this.N = jya.h(i2, 16, 1000);
    }

    public void setVrButtonListener(@Nullable View.OnClickListener onClickListener) {
        View view = this.k;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            d(view, getShowVrButton(), onClickListener != null);
        }
    }

    public void setProgressUpdateListener(@Nullable qq5 qq5Var) {
    }

    public LegacyPlayerControlView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
