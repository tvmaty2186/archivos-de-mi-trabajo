package com.google.android.exoplayer2.ui;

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
import com.google.android.exoplayer2.ui.PlayerControlView;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.R;
import defpackage.cg3;
import defpackage.fx7;
import defpackage.fz7;
import defpackage.hda;
import defpackage.iya;
import defpackage.jda;
import defpackage.jna;
import defpackage.kda;
import defpackage.me8;
import defpackage.pw7;
import defpackage.qd;
import defpackage.qw7;
import defpackage.rca;
import defpackage.sd;
import defpackage.sf3;
import defpackage.tu7;
import defpackage.tw7;
import defpackage.y02;
import defpackage.yw7;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class PlayerControlView extends FrameLayout {
    public static final /* synthetic */ int d0 = 0;
    public final Drawable A;
    public final Drawable B;
    public final float C;
    public final float D;
    public final String E;
    public final String F;
    public tu7 G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public int M;
    public int N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public long T;
    public long[] U;
    public boolean[] V;
    public final long[] W;
    public final tw7 a;
    public final boolean[] a0;
    public final CopyOnWriteArrayList b;
    public long b0;
    public final View c;
    public long c0;
    public final View d;
    public final View e;
    public final View f;
    public final View g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f972h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImageView f973i;
    public final ImageView j;
    public final View k;
    public final TextView l;
    public final TextView m;
    public final rca n;
    public final StringBuilder o;
    public final Formatter p;
    public final hda q;
    public final jda r;
    public final pw7 s;
    public final pw7 t;
    public final Drawable u;
    public final Drawable v;
    public final Drawable w;
    public final String x;
    public final String y;
    public final String z;

    static {
        cg3.a("goog.exo.ui");
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [pw7] */
    /* JADX WARN: Type inference failed for: r4v2, types: [pw7] */
    public PlayerControlView(Context context, AttributeSet attributeSet, int i2, AttributeSet attributeSet2) {
        Context context2;
        super(context, attributeSet, i2);
        this.L = 5000;
        final int i3 = 0;
        this.N = 0;
        this.M = 200;
        this.T = C.TIME_UNSET;
        final int i4 = 1;
        this.O = true;
        this.P = true;
        this.Q = true;
        this.R = true;
        this.S = false;
        int resourceId = R.layout.exo_player_control_view;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, me8.c, i2, 0);
            try {
                this.L = typedArrayObtainStyledAttributes.getInt(32, this.L);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(6, R.layout.exo_player_control_view);
                this.N = typedArrayObtainStyledAttributes.getInt(19, this.N);
                this.O = typedArrayObtainStyledAttributes.getBoolean(29, this.O);
                this.P = typedArrayObtainStyledAttributes.getBoolean(26, this.P);
                this.Q = typedArrayObtainStyledAttributes.getBoolean(28, this.Q);
                this.R = typedArrayObtainStyledAttributes.getBoolean(27, this.R);
                this.S = typedArrayObtainStyledAttributes.getBoolean(30, this.S);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(38, this.M));
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.b = new CopyOnWriteArrayList();
        this.q = new hda();
        this.r = new jda();
        StringBuilder sb = new StringBuilder();
        this.o = sb;
        this.p = new Formatter(sb, Locale.getDefault());
        this.U = new long[0];
        this.V = new boolean[0];
        this.W = new long[0];
        this.a0 = new boolean[0];
        tw7 tw7Var = new tw7(this);
        this.a = tw7Var;
        this.s = new Runnable(this) { // from class: pw7
            public final /* synthetic */ PlayerControlView b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = i3;
                PlayerControlView playerControlView = this.b;
                switch (i5) {
                    case 0:
                        int i6 = PlayerControlView.d0;
                        playerControlView.j();
                        break;
                    default:
                        playerControlView.c();
                        break;
                }
            }
        };
        this.t = new Runnable(this) { // from class: pw7
            public final /* synthetic */ PlayerControlView b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = i4;
                PlayerControlView playerControlView = this.b;
                switch (i5) {
                    case 0:
                        int i6 = PlayerControlView.d0;
                        playerControlView.j();
                        break;
                    default:
                        playerControlView.c();
                        break;
                }
            }
        };
        LayoutInflater.from(context).inflate(resourceId, this);
        setDescendantFocusability(262144);
        rca rcaVar = (rca) findViewById(R.id.exo_progress);
        View viewFindViewById = findViewById(R.id.exo_progress_placeholder);
        if (rcaVar != null) {
            this.n = rcaVar;
            context2 = context;
        } else if (viewFindViewById != null) {
            context2 = context;
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context2, null, 0, attributeSet2, 0);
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
        rca rcaVar2 = this.n;
        if (rcaVar2 != null) {
            ((DefaultTimeBar) rcaVar2).x.add(tw7Var);
        }
        View viewFindViewById2 = findViewById(R.id.exo_play);
        this.e = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(tw7Var);
        }
        View viewFindViewById3 = findViewById(R.id.exo_pause);
        this.f = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(tw7Var);
        }
        View viewFindViewById4 = findViewById(R.id.exo_prev);
        this.c = viewFindViewById4;
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(tw7Var);
        }
        View viewFindViewById5 = findViewById(R.id.exo_next);
        this.d = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(tw7Var);
        }
        View viewFindViewById6 = findViewById(R.id.exo_rew);
        this.f972h = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(tw7Var);
        }
        View viewFindViewById7 = findViewById(R.id.exo_ffwd);
        this.g = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(tw7Var);
        }
        ImageView imageView = (ImageView) findViewById(R.id.exo_repeat_toggle);
        this.f973i = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(tw7Var);
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_shuffle);
        this.j = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(tw7Var);
        }
        View viewFindViewById8 = findViewById(R.id.exo_vr);
        this.k = viewFindViewById8;
        setShowVrButton(false);
        g(viewFindViewById8, false, false);
        Resources resources = context2.getResources();
        this.C = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.D = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        this.u = resources.getDrawable(R.drawable.exo_controls_repeat_off);
        this.v = resources.getDrawable(R.drawable.exo_controls_repeat_one);
        this.w = resources.getDrawable(R.drawable.exo_controls_repeat_all);
        this.A = resources.getDrawable(R.drawable.exo_controls_shuffle_on);
        this.B = resources.getDrawable(R.drawable.exo_controls_shuffle_off);
        this.x = resources.getString(R.string.exo_controls_repeat_off_description);
        this.y = resources.getString(R.string.exo_controls_repeat_one_description);
        this.z = resources.getString(R.string.exo_controls_repeat_all_description);
        this.E = resources.getString(R.string.exo_controls_shuffle_on_description);
        this.F = resources.getString(R.string.exo_controls_shuffle_off_description);
        this.c0 = C.TIME_UNSET;
    }

    public static void b(tu7 tu7Var) {
        sf3 sf3Var = (sf3) tu7Var;
        int iR = sf3Var.r();
        if (iR == 1) {
            sf3Var.B();
        } else if (iR == 4) {
            y02.q(sf3Var, C.TIME_UNSET, false);
        }
        sf3Var.M(true);
    }

    public final boolean a(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        tu7 tu7Var = this.G;
        if (tu7Var == null || !(keyCode == 90 || keyCode == 89 || keyCode == 85 || keyCode == 79 || keyCode == 126 || keyCode == 127 || keyCode == 87 || keyCode == 88)) {
            return false;
        }
        if (keyEvent.getAction() == 0) {
            if (keyCode == 90) {
                sf3 sf3Var = (sf3) tu7Var;
                if (sf3Var.r() != 4) {
                    sf3Var.Y();
                    long jK = sf3Var.k() + sf3Var.v;
                    long jP = sf3Var.p();
                    if (jP != C.TIME_UNSET) {
                        jK = Math.min(jK, jP);
                    }
                    y02.q(sf3Var, Math.max(jK, 0L), false);
                    return true;
                }
            } else {
                if (keyCode == 89) {
                    sf3 sf3Var2 = (sf3) tu7Var;
                    sf3Var2.Y();
                    long jK2 = sf3Var2.k() + (-sf3Var2.u);
                    long jP2 = sf3Var2.p();
                    if (jP2 != C.TIME_UNSET) {
                        jK2 = Math.min(jK2, jP2);
                    }
                    y02.q(sf3Var2, Math.max(jK2, 0L), false);
                    return true;
                }
                if (keyEvent.getRepeatCount() == 0) {
                    if (keyCode == 79 || keyCode == 85) {
                        sf3 sf3Var3 = (sf3) tu7Var;
                        int iR = sf3Var3.r();
                        if (iR != 1 && iR != 4 && sf3Var3.q()) {
                            sf3Var3.M(false);
                            return true;
                        }
                        b(sf3Var3);
                    } else {
                        if (keyCode == 87) {
                            ((sf3) tu7Var).G();
                            return true;
                        }
                        if (keyCode == 88) {
                            ((sf3) tu7Var).H();
                            return true;
                        }
                        if (keyCode == 126) {
                            b(tu7Var);
                            return true;
                        }
                        if (keyCode == 127) {
                            ((sf3) tu7Var).M(false);
                            return true;
                        }
                    }
                }
            }
        }
        return true;
    }

    public final void c() {
        if (e()) {
            setVisibility(8);
            for (fx7 fx7Var : this.b) {
                getVisibility();
                ((fz7) fx7Var).c.j();
            }
            removeCallbacks(this.s);
            removeCallbacks(this.t);
            this.T = C.TIME_UNSET;
        }
    }

    public final void d() {
        pw7 pw7Var = this.t;
        removeCallbacks(pw7Var);
        if (this.L <= 0) {
            this.T = C.TIME_UNSET;
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = this.L;
        this.T = jUptimeMillis + j;
        if (this.H) {
            postDelayed(pw7Var, j);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return a(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.t);
        } else if (motionEvent.getAction() == 1) {
            d();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final boolean e() {
        return getVisibility() == 0;
    }

    public final boolean f() {
        tu7 tu7Var = this.G;
        return (tu7Var == null || ((sf3) tu7Var).r() == 4 || ((sf3) this.G).r() == 1 || !((sf3) this.G).q()) ? false : true;
    }

    public final void g(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        view.setEnabled(z2);
        view.setAlpha(z2 ? this.C : this.D);
        view.setVisibility(z ? 0 : 8);
    }

    @Nullable
    public tu7 getPlayer() {
        return this.G;
    }

    public int getRepeatToggleModes() {
        return this.N;
    }

    public boolean getShowShuffleButton() {
        return this.S;
    }

    public int getShowTimeoutMs() {
        return this.L;
    }

    public boolean getShowVrButton() {
        View view = this.k;
        return view != null && view.getVisibility() == 0;
    }

    public final void h() {
        boolean zU;
        boolean zU2;
        boolean zU3;
        boolean zU4;
        boolean zU5;
        if (e() && this.H) {
            tu7 tu7Var = this.G;
            if (tu7Var != null) {
                sf3 sf3Var = (sf3) tu7Var;
                zU = sf3Var.u(5);
                zU3 = sf3Var.u(7);
                zU4 = sf3Var.u(11);
                zU5 = sf3Var.u(12);
                zU2 = sf3Var.u(9);
            } else {
                zU = false;
                zU2 = false;
                zU3 = false;
                zU4 = false;
                zU5 = false;
            }
            g(this.c, this.Q, zU3);
            g(this.f972h, this.O, zU4);
            g(this.g, this.P, zU5);
            g(this.d, this.R, zU2);
            rca rcaVar = this.n;
            if (rcaVar != null) {
                rcaVar.setEnabled(zU);
            }
        }
    }

    public final void i() {
        boolean z;
        boolean z2;
        if (e() && this.H) {
            boolean zF = f();
            View view = this.e;
            boolean z3 = true;
            if (view != null) {
                z = zF && view.isFocused();
                if (iya.a < 21) {
                    z2 = z;
                } else {
                    z2 = zF && qw7.a(view);
                }
                view.setVisibility(zF ? 8 : 0);
            } else {
                z = false;
                z2 = false;
            }
            View view2 = this.f;
            if (view2 != null) {
                z |= !zF && view2.isFocused();
                if (iya.a < 21) {
                    z3 = z;
                } else if (zF || !qw7.a(view2)) {
                    z3 = false;
                }
                z2 |= z3;
                view2.setVisibility(zF ? 0 : 8);
            }
            if (z) {
                boolean zF2 = f();
                if (!zF2 && view != null) {
                    view.requestFocus();
                } else if (zF2 && view2 != null) {
                    view2.requestFocus();
                }
            }
            if (z2) {
                boolean zF3 = f();
                if (!zF3 && view != null) {
                    view.sendAccessibilityEvent(8);
                } else {
                    if (!zF3 || view2 == null) {
                        return;
                    }
                    view2.sendAccessibilityEvent(8);
                }
            }
        }
    }

    public final void j() {
        long jF;
        long jE;
        if (e() && this.H) {
            tu7 tu7Var = this.G;
            if (tu7Var != null) {
                sf3 sf3Var = (sf3) tu7Var;
                jF = sf3Var.f() + this.b0;
                jE = sf3Var.e() + this.b0;
            } else {
                jF = 0;
                jE = 0;
            }
            boolean z = jF != this.c0;
            this.c0 = jF;
            TextView textView = this.m;
            if (textView != null && !this.K && z) {
                textView.setText(iya.r(this.o, this.p, jF));
            }
            rca rcaVar = this.n;
            if (rcaVar != null) {
                rcaVar.setPosition(jF);
                rcaVar.setBufferedPosition(jE);
            }
            pw7 pw7Var = this.s;
            removeCallbacks(pw7Var);
            int iR = tu7Var == null ? 1 : ((sf3) tu7Var).r();
            if (tu7Var != null) {
                sf3 sf3Var2 = (sf3) tu7Var;
                if (sf3Var2.r() == 3 && sf3Var2.q()) {
                    sf3Var2.Y();
                    if (sf3Var2.j0.m == 0) {
                        long jMin = Math.min(rcaVar != null ? rcaVar.getPreferredUpdateDelay() : 1000L, 1000 - (jF % 1000));
                        sf3Var2.Y();
                        float f = sf3Var2.j0.n.a;
                        postDelayed(pw7Var, iya.i(f > 0.0f ? (long) (jMin / f) : 1000L, this.M, 1000L));
                        return;
                    }
                }
            }
            if (iR == 4 || iR == 1) {
                return;
            }
            postDelayed(pw7Var, 1000L);
        }
    }

    public final void k() {
        ImageView imageView;
        if (e() && this.H && (imageView = this.f973i) != null) {
            if (this.N == 0) {
                g(imageView, false, false);
                return;
            }
            tu7 tu7Var = this.G;
            String str = this.x;
            Drawable drawable = this.u;
            if (tu7Var == null) {
                g(imageView, true, false);
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
                return;
            }
            g(imageView, true, true);
            sf3 sf3Var = (sf3) tu7Var;
            sf3Var.Y();
            int i2 = sf3Var.F;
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

    public final void l() {
        ImageView imageView;
        if (e() && this.H && (imageView = this.j) != null) {
            tu7 tu7Var = this.G;
            if (!this.S) {
                g(imageView, false, false);
                return;
            }
            String str = this.F;
            Drawable drawable = this.B;
            if (tu7Var == null) {
                g(imageView, true, false);
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
                return;
            }
            g(imageView, true, true);
            sf3 sf3Var = (sf3) tu7Var;
            sf3Var.Y();
            if (sf3Var.G) {
                drawable = this.A;
            }
            imageView.setImageDrawable(drawable);
            sf3Var.Y();
            if (sf3Var.G) {
                str = this.E;
            }
            imageView.setContentDescription(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x003d A[EDGE_INSN: B:17:0x003d->B:18:0x003e BREAK  A[LOOP:0: B:11:0x002b->B:15:0x0038]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f4  */
    public final void m() {
        boolean z;
        boolean z2;
        int i2;
        long j;
        long[] jArr;
        qd qdVarA;
        int i3;
        int i4;
        kda kdaVar;
        boolean z3;
        boolean z4;
        int i5;
        int i6;
        int length;
        tu7 tu7Var = this.G;
        if (tu7Var == null) {
            return;
        }
        boolean z5 = this.I;
        long j2 = C.TIME_UNSET;
        long j3 = 0;
        jda jdaVar = this.r;
        boolean z6 = false;
        boolean z7 = true;
        if (!z5) {
            z = false;
            break;
        }
        kda kdaVarM = ((sf3) tu7Var).m();
        if (kdaVarM.o() <= 100) {
            int iO = kdaVarM.o();
            int i7 = 0;
            while (true) {
                if (i7 >= iO) {
                    z = true;
                    break;
                } else {
                    if (kdaVarM.m(i7, jdaVar, 0L).m == C.TIME_UNSET) {
                        z = false;
                        break;
                    }
                    i7++;
                }
            }
        } else {
            z = false;
            break;
        }
        this.J = z;
        this.b0 = 0L;
        sf3 sf3Var = (sf3) tu7Var;
        kda kdaVarM2 = sf3Var.m();
        if (kdaVarM2.p()) {
            z2 = true;
            i2 = 0;
        } else {
            int i8 = sf3Var.i();
            boolean z8 = this.J;
            int i9 = z8 ? 0 : i8;
            int iO2 = z8 ? kdaVarM2.o() - 1 : i8;
            long j4 = 0;
            i2 = 0;
            while (i9 <= iO2) {
                long j5 = j2;
                if (i9 == i8) {
                    this.b0 = iya.G(j4);
                }
                kdaVarM2.n(i9, jdaVar);
                if (jdaVar.m == j5) {
                    jna.h(this.J ^ z7);
                    break;
                }
                int i10 = jdaVar.n;
                while (i10 <= jdaVar.o) {
                    hda hdaVar = this.q;
                    kdaVarM2.f(i10, hdaVar, z6);
                    long j6 = j3;
                    sd sdVar = hdaVar.g;
                    int i11 = sdVar.d;
                    int i12 = sdVar.a;
                    while (i11 < i12) {
                        long jD = hdaVar.d(i11);
                        if (jD == Long.MIN_VALUE) {
                            long j7 = hdaVar.d;
                            if (j7 == j5) {
                                kdaVar = kdaVarM2;
                                z3 = true;
                            } else {
                                jD = j7;
                                j = jD + hdaVar.e;
                                if (j >= j6) {
                                    jArr = this.U;
                                    if (i2 == jArr.length) {
                                        if (jArr.length == 0) {
                                            length = 1;
                                        } else {
                                            length = jArr.length * 2;
                                        }
                                        this.U = Arrays.copyOf(jArr, length);
                                        this.V = Arrays.copyOf(this.V, length);
                                    }
                                    this.U[i2] = iya.G(j4 + j);
                                    boolean[] zArr = this.V;
                                    qdVarA = hdaVar.g.a(i11);
                                    i3 = qdVarA.b;
                                    if (i3 != -1) {
                                        i4 = 0;
                                        while (true) {
                                            if (i4 < i3) {
                                                kdaVar = kdaVarM2;
                                                z3 = true;
                                                z4 = false;
                                                break;
                                            }
                                            i5 = i4;
                                            i6 = qdVarA.e[i5];
                                            kdaVar = kdaVarM2;
                                            z3 = true;
                                            if (i6 != 0 || i6 == 1) {
                                                z4 = true;
                                                break;
                                            } else {
                                                i4 = i5 + 1;
                                                kdaVarM2 = kdaVar;
                                            }
                                        }
                                    } else {
                                        kdaVar = kdaVarM2;
                                        z3 = true;
                                        z4 = true;
                                    }
                                    zArr[i2] = !z4;
                                    i2++;
                                } else {
                                    kdaVar = kdaVarM2;
                                    z3 = true;
                                }
                            }
                        } else {
                            j = jD + hdaVar.e;
                            if (j >= j6) {
                                jArr = this.U;
                                if (i2 == jArr.length) {
                                    if (jArr.length == 0) {
                                        length = 1;
                                    } else {
                                        length = jArr.length * 2;
                                    }
                                    this.U = Arrays.copyOf(jArr, length);
                                    this.V = Arrays.copyOf(this.V, length);
                                }
                                this.U[i2] = iya.G(j4 + j);
                                boolean[] zArr2 = this.V;
                                qdVarA = hdaVar.g.a(i11);
                                i3 = qdVarA.b;
                                if (i3 != -1) {
                                    kdaVar = kdaVarM2;
                                    z3 = true;
                                    z4 = true;
                                } else {
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < i3) {
                                            kdaVar = kdaVarM2;
                                            z3 = true;
                                            z4 = false;
                                            break;
                                        } else {
                                            i5 = i4;
                                            i6 = qdVarA.e[i5];
                                            kdaVar = kdaVarM2;
                                            z3 = true;
                                            if (i6 != 0) {
                                            }
                                            z4 = true;
                                            break;
                                        }
                                        i4 = i5 + 1;
                                        kdaVarM2 = kdaVar;
                                    }
                                }
                                zArr2[i2] = !z4;
                                i2++;
                            } else {
                                kdaVar = kdaVarM2;
                                z3 = true;
                            }
                        }
                        i11++;
                        z7 = z3;
                        i8 = i8;
                        kdaVarM2 = kdaVar;
                        j5 = C.TIME_UNSET;
                    }
                    i10++;
                    j3 = j6;
                    kdaVarM2 = kdaVarM2;
                    z6 = false;
                    j5 = C.TIME_UNSET;
                }
                j4 += jdaVar.m;
                i9++;
                kdaVarM2 = kdaVarM2;
                j2 = C.TIME_UNSET;
                z6 = false;
            }
            z2 = z7;
            j3 = j4;
        }
        long jG = iya.G(j3);
        TextView textView = this.l;
        if (textView != null) {
            textView.setText(iya.r(this.o, this.p, jG));
        }
        rca rcaVar = this.n;
        if (rcaVar != null) {
            rcaVar.setDuration(jG);
            long[] jArr2 = this.W;
            int length2 = jArr2.length;
            int i13 = i2 + length2;
            long[] jArr3 = this.U;
            if (i13 > jArr3.length) {
                this.U = Arrays.copyOf(jArr3, i13);
                this.V = Arrays.copyOf(this.V, i13);
            }
            System.arraycopy(jArr2, 0, this.U, i2, length2);
            System.arraycopy(this.a0, 0, this.V, i2, length2);
            long[] jArr4 = this.U;
            boolean[] zArr3 = this.V;
            DefaultTimeBar defaultTimeBar = (DefaultTimeBar) rcaVar;
            jna.d((i13 == 0 || !(jArr4 == null || zArr3 == null)) ? z2 : false);
            defaultTimeBar.M = i13;
            defaultTimeBar.N = jArr4;
            defaultTimeBar.O = zArr3;
            defaultTimeBar.e();
        }
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.H = true;
        long j = this.T;
        if (j != C.TIME_UNSET) {
            long jUptimeMillis = j - SystemClock.uptimeMillis();
            if (jUptimeMillis <= 0) {
                c();
            } else {
                postDelayed(this.t, jUptimeMillis);
            }
        } else if (e()) {
            d();
        }
        i();
        h();
        k();
        l();
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H = false;
        removeCallbacks(this.s);
        removeCallbacks(this.t);
    }

    public void setPlayer(@Nullable tu7 tu7Var) {
        jna.h(Looper.myLooper() == Looper.getMainLooper());
        jna.d(tu7Var == null || ((sf3) tu7Var).s == Looper.getMainLooper());
        tu7 tu7Var2 = this.G;
        if (tu7Var2 == tu7Var) {
            return;
        }
        tw7 tw7Var = this.a;
        if (tu7Var2 != null) {
            ((sf3) tu7Var2).D(tw7Var);
        }
        this.G = tu7Var;
        if (tu7Var != null) {
            ((sf3) tu7Var).a(tw7Var);
        }
        i();
        h();
        k();
        l();
        m();
    }

    public void setRepeatToggleModes(int i2) {
        this.N = i2;
        tu7 tu7Var = this.G;
        if (tu7Var != null) {
            sf3 sf3Var = (sf3) tu7Var;
            sf3Var.Y();
            int i3 = sf3Var.F;
            if (i2 == 0 && i3 != 0) {
                ((sf3) this.G).N(0);
            } else if (i2 == 1 && i3 == 2) {
                ((sf3) this.G).N(1);
            } else if (i2 == 2 && i3 == 1) {
                ((sf3) this.G).N(2);
            }
        }
        k();
    }

    public void setShowFastForwardButton(boolean z) {
        this.P = z;
        h();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.I = z;
        m();
    }

    public void setShowNextButton(boolean z) {
        this.R = z;
        h();
    }

    public void setShowPreviousButton(boolean z) {
        this.Q = z;
        h();
    }

    public void setShowRewindButton(boolean z) {
        this.O = z;
        h();
    }

    public void setShowShuffleButton(boolean z) {
        this.S = z;
        l();
    }

    public void setShowTimeoutMs(int i2) {
        this.L = i2;
        if (e()) {
            d();
        }
    }

    public void setShowVrButton(boolean z) {
        View view = this.k;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public void setTimeBarMinUpdateInterval(int i2) {
        this.M = iya.h(i2, 16, 1000);
    }

    public void setVrButtonListener(@Nullable View.OnClickListener onClickListener) {
        View view = this.k;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            g(view, getShowVrButton(), onClickListener != null);
        }
    }

    public void setProgressUpdateListener(@Nullable yw7 yw7Var) {
    }

    public PlayerControlView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, attributeSet);
    }

    public PlayerControlView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
