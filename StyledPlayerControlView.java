package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.newleaf.app.android.victor.R;
import defpackage.a0a;
import defpackage.ab6;
import defpackage.cg3;
import defpackage.cx8;
import defpackage.hda;
import defpackage.iya;
import defpackage.jda;
import defpackage.jna;
import defpackage.kda;
import defpackage.m01;
import defpackage.me8;
import defpackage.nx7;
import defpackage.ox3;
import defpackage.qb2;
import defpackage.qd;
import defpackage.rca;
import defpackage.rv;
import defpackage.rz9;
import defpackage.sd;
import defpackage.sf3;
import defpackage.sz9;
import defpackage.tu7;
import defpackage.tz9;
import defpackage.uz9;
import defpackage.vz9;
import defpackage.ww7;
import defpackage.wz9;
import defpackage.xha;
import defpackage.y02;
import defpackage.yha;
import defpackage.yt7;
import defpackage.yu4;
import defpackage.yz9;
import defpackage.zt7;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class StyledPlayerControlView extends FrameLayout {
    public static final float[] x0;
    public final View A;
    public final View B;
    public final TextView C;
    public final TextView D;
    public final rca E;
    public final StringBuilder F;
    public final Formatter G;
    public final hda H;
    public final jda I;
    public final rz9 J;
    public final Drawable K;
    public final Drawable L;
    public final Drawable M;
    public final String N;
    public final String O;
    public final String P;
    public final Drawable Q;
    public final Drawable R;
    public final float S;
    public final float T;
    public final String U;
    public final String V;
    public final Drawable W;
    public final nx7 a;
    public final Drawable a0;
    public final Resources b;
    public final String b0;
    public final uz9 c;
    public final String c0;
    public final CopyOnWriteArrayList d;
    public final Drawable d0;
    public final RecyclerView e;
    public final Drawable e0;
    public final yz9 f;
    public final String f0;
    public final ww7 g;
    public final String g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final tz9 f976h;
    public tu7 h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final tz9 f977i;
    public vz9 i0;
    public final ab6 j;
    public boolean j0;
    public final PopupWindow k;
    public boolean k0;
    public final int l;
    public boolean l0;
    public final View m;
    public boolean m0;
    public final View n;
    public boolean n0;
    public final View o;
    public int o0;
    public final View p;
    public int p0;
    public final View q;
    public int q0;
    public final TextView r;
    public long[] r0;
    public final TextView s;
    public boolean[] s0;
    public final ImageView t;
    public final long[] t0;
    public final ImageView u;
    public final boolean[] u0;
    public final View v;
    public long v0;
    public final ImageView w;
    public boolean w0;
    public final ImageView x;
    public final ImageView y;
    public final View z;

    static {
        cg3.a("goog.exo.ui");
        x0 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    public StyledPlayerControlView(Context context, AttributeSet attributeSet, int i2, AttributeSet attributeSet2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        uz9 uz9Var;
        boolean z9;
        boolean z10;
        uz9 uz9Var2;
        super(context, attributeSet, i2);
        this.o0 = 5000;
        int i3 = 0;
        this.q0 = 0;
        this.p0 = 200;
        int resourceId = R.layout.exo_styled_player_control_view;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, me8.e, i2, 0);
            try {
                resourceId = typedArrayObtainStyledAttributes.getResourceId(6, R.layout.exo_styled_player_control_view);
                this.o0 = typedArrayObtainStyledAttributes.getInt(21, this.o0);
                this.q0 = typedArrayObtainStyledAttributes.getInt(9, this.q0);
                boolean z11 = typedArrayObtainStyledAttributes.getBoolean(18, true);
                boolean z12 = typedArrayObtainStyledAttributes.getBoolean(15, true);
                boolean z13 = typedArrayObtainStyledAttributes.getBoolean(17, true);
                boolean z14 = typedArrayObtainStyledAttributes.getBoolean(16, true);
                boolean z15 = typedArrayObtainStyledAttributes.getBoolean(19, false);
                boolean z16 = typedArrayObtainStyledAttributes.getBoolean(20, false);
                boolean z17 = typedArrayObtainStyledAttributes.getBoolean(22, false);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(23, this.p0));
                boolean z18 = typedArrayObtainStyledAttributes.getBoolean(2, true);
                typedArrayObtainStyledAttributes.recycle();
                z5 = z11;
                z2 = z17;
                z8 = z14;
                z6 = z12;
                z4 = z18;
                z3 = z15;
                z = z16;
                z7 = z13;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            z = false;
            z2 = false;
            z3 = false;
            z4 = true;
            z5 = true;
            z6 = true;
            z7 = true;
            z8 = true;
        }
        LayoutInflater.from(context).inflate(resourceId, this);
        setDescendantFocusability(262144);
        uz9 uz9Var3 = new uz9(this);
        this.c = uz9Var3;
        this.d = new CopyOnWriteArrayList();
        this.H = new hda();
        this.I = new jda();
        StringBuilder sb = new StringBuilder();
        this.F = sb;
        this.G = new Formatter(sb, Locale.getDefault());
        this.r0 = new long[0];
        this.s0 = new boolean[0];
        this.t0 = new long[0];
        this.u0 = new boolean[0];
        this.J = new rz9(this, i3);
        this.C = (TextView) findViewById(R.id.exo_duration);
        this.D = (TextView) findViewById(R.id.exo_position);
        ImageView imageView = (ImageView) findViewById(R.id.exo_subtitle);
        this.w = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(uz9Var3);
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_fullscreen);
        this.x = imageView2;
        sz9 sz9Var = new sz9(this, i3);
        if (imageView2 != null) {
            imageView2.setVisibility(8);
            imageView2.setOnClickListener(sz9Var);
        }
        ImageView imageView3 = (ImageView) findViewById(R.id.exo_minimal_fullscreen);
        this.y = imageView3;
        sz9 sz9Var2 = new sz9(this, i3);
        if (imageView3 != null) {
            imageView3.setVisibility(8);
            imageView3.setOnClickListener(sz9Var2);
        }
        View viewFindViewById = findViewById(R.id.exo_settings);
        this.z = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(uz9Var3);
        }
        View viewFindViewById2 = findViewById(R.id.exo_playback_speed);
        this.A = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(uz9Var3);
        }
        View viewFindViewById3 = findViewById(R.id.exo_audio_track);
        this.B = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(uz9Var3);
        }
        rca rcaVar = (rca) findViewById(R.id.exo_progress);
        View viewFindViewById4 = findViewById(R.id.exo_progress_placeholder);
        if (rcaVar != null) {
            this.E = rcaVar;
            uz9Var = uz9Var3;
            z9 = z2;
            z10 = z4;
        } else if (viewFindViewById4 != null) {
            z10 = z4;
            uz9Var = uz9Var3;
            z9 = z2;
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2, R.style.ExoStyledControls_TimeBar);
            defaultTimeBar.setId(R.id.exo_progress);
            defaultTimeBar.setLayoutParams(viewFindViewById4.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
            viewGroup.removeView(viewFindViewById4);
            viewGroup.addView(defaultTimeBar, iIndexOfChild);
            this.E = defaultTimeBar;
        } else {
            uz9Var = uz9Var3;
            z9 = z2;
            z10 = z4;
            this.E = null;
        }
        rca rcaVar2 = this.E;
        if (rcaVar2 != null) {
            uz9Var2 = uz9Var;
            ((DefaultTimeBar) rcaVar2).x.add(uz9Var2);
        } else {
            uz9Var2 = uz9Var;
        }
        View viewFindViewById5 = findViewById(R.id.exo_play_pause);
        this.o = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(uz9Var2);
        }
        View viewFindViewById6 = findViewById(R.id.exo_prev);
        this.m = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(uz9Var2);
        }
        View viewFindViewById7 = findViewById(R.id.exo_next);
        this.n = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(uz9Var2);
        }
        Typeface typefaceB = cx8.b(R.font.roboto_medium_numbers, context);
        View viewFindViewById8 = findViewById(R.id.exo_rew);
        TextView textView = viewFindViewById8 == null ? (TextView) findViewById(R.id.exo_rew_with_amount) : null;
        this.s = textView;
        if (textView != null) {
            textView.setTypeface(typefaceB);
        }
        viewFindViewById8 = viewFindViewById8 == null ? textView : viewFindViewById8;
        this.q = viewFindViewById8;
        if (viewFindViewById8 != null) {
            viewFindViewById8.setOnClickListener(uz9Var2);
        }
        View viewFindViewById9 = findViewById(R.id.exo_ffwd);
        TextView textView2 = viewFindViewById9 == null ? (TextView) findViewById(R.id.exo_ffwd_with_amount) : null;
        this.r = textView2;
        if (textView2 != null) {
            textView2.setTypeface(typefaceB);
        }
        viewFindViewById9 = viewFindViewById9 == null ? textView2 : viewFindViewById9;
        this.p = viewFindViewById9;
        if (viewFindViewById9 != null) {
            viewFindViewById9.setOnClickListener(uz9Var2);
        }
        ImageView imageView4 = (ImageView) findViewById(R.id.exo_repeat_toggle);
        this.t = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(uz9Var2);
        }
        ImageView imageView5 = (ImageView) findViewById(R.id.exo_shuffle);
        this.u = imageView5;
        if (imageView5 != null) {
            imageView5.setOnClickListener(uz9Var2);
        }
        Resources resources = context.getResources();
        this.b = resources;
        this.S = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.T = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        View viewFindViewById10 = findViewById(R.id.exo_vr);
        this.v = viewFindViewById10;
        if (viewFindViewById10 != null) {
            j(viewFindViewById10, false);
        }
        nx7 nx7Var = new nx7(this);
        this.a = nx7Var;
        nx7Var.w = z10;
        yz9 yz9Var = new yz9(this, new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{resources.getDrawable(R.drawable.exo_styled_controls_speed), resources.getDrawable(R.drawable.exo_styled_controls_audiotrack)});
        this.f = yz9Var;
        this.l = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
        boolean z19 = z3;
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.exo_styled_settings_list, (ViewGroup) null);
        this.e = recyclerView;
        recyclerView.setAdapter(yz9Var);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
        this.k = popupWindow;
        if (iya.a < 23) {
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        }
        popupWindow.setOnDismissListener(uz9Var2);
        this.w0 = true;
        this.j = new ab6(getResources());
        this.W = resources.getDrawable(R.drawable.exo_styled_controls_subtitle_on);
        this.a0 = resources.getDrawable(R.drawable.exo_styled_controls_subtitle_off);
        this.b0 = resources.getString(R.string.exo_controls_cc_enabled_description);
        this.c0 = resources.getString(R.string.exo_controls_cc_disabled_description);
        int i4 = 1;
        this.f976h = new tz9(this, i4);
        this.f977i = new tz9(this, 0);
        this.g = new ww7(this, resources.getStringArray(R.array.exo_controls_playback_speeds), x0, i4);
        this.d0 = resources.getDrawable(R.drawable.exo_styled_controls_fullscreen_exit);
        this.e0 = resources.getDrawable(R.drawable.exo_styled_controls_fullscreen_enter);
        this.K = resources.getDrawable(R.drawable.exo_styled_controls_repeat_off);
        this.L = resources.getDrawable(R.drawable.exo_styled_controls_repeat_one);
        this.M = resources.getDrawable(R.drawable.exo_styled_controls_repeat_all);
        this.Q = resources.getDrawable(R.drawable.exo_styled_controls_shuffle_on);
        this.R = resources.getDrawable(R.drawable.exo_styled_controls_shuffle_off);
        this.f0 = resources.getString(R.string.exo_controls_fullscreen_exit_description);
        this.g0 = resources.getString(R.string.exo_controls_fullscreen_enter_description);
        this.N = resources.getString(R.string.exo_controls_repeat_off_description);
        this.O = resources.getString(R.string.exo_controls_repeat_one_description);
        this.P = resources.getString(R.string.exo_controls_repeat_all_description);
        this.U = resources.getString(R.string.exo_controls_shuffle_on_description);
        this.V = resources.getString(R.string.exo_controls_shuffle_off_description);
        nx7Var.j((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
        nx7Var.j(viewFindViewById9, z6);
        nx7Var.j(viewFindViewById8, z5);
        nx7Var.j(viewFindViewById6, z7);
        nx7Var.j(viewFindViewById7, z8);
        nx7Var.j(imageView5, z19);
        nx7Var.j(imageView, z);
        nx7Var.j(viewFindViewById10, z9);
        nx7Var.j(imageView4, this.q0 != 0);
        addOnLayoutChangeListener(new m01(this, 6));
    }

    public static void a(StyledPlayerControlView styledPlayerControlView) {
        String str = styledPlayerControlView.g0;
        Drawable drawable = styledPlayerControlView.e0;
        String str2 = styledPlayerControlView.f0;
        Drawable drawable2 = styledPlayerControlView.d0;
        if (styledPlayerControlView.i0 == null) {
            return;
        }
        boolean z = styledPlayerControlView.j0;
        styledPlayerControlView.j0 = !z;
        ImageView imageView = styledPlayerControlView.x;
        if (imageView != null) {
            if (z) {
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
            } else {
                imageView.setImageDrawable(drawable2);
                imageView.setContentDescription(str2);
            }
        }
        ImageView imageView2 = styledPlayerControlView.y;
        boolean z2 = styledPlayerControlView.j0;
        if (imageView2 == null) {
            return;
        }
        if (z2) {
            imageView2.setImageDrawable(drawable2);
            imageView2.setContentDescription(str2);
        } else {
            imageView2.setImageDrawable(drawable);
            imageView2.setContentDescription(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f) {
        tu7 tu7Var = this.h0;
        if (tu7Var == null) {
            return;
        }
        sf3 sf3Var = (sf3) tu7Var;
        sf3Var.Y();
        zt7 zt7Var = new zt7(f, sf3Var.j0.n.b);
        sf3Var.Y();
        if (sf3Var.j0.n.equals(zt7Var)) {
            return;
        }
        yt7 yt7VarE = sf3Var.j0.e(zt7Var);
        sf3Var.H++;
        sf3Var.k.f968h.a(4, zt7Var).b();
        sf3Var.W(yt7VarE, 0, 1, false, false, 5, C.TIME_UNSET, -1, false);
    }

    public final boolean c(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        tu7 tu7Var = this.h0;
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
                }
            } else if (keyCode == 89) {
                sf3 sf3Var2 = (sf3) tu7Var;
                sf3Var2.Y();
                long jK2 = sf3Var2.k() + (-sf3Var2.u);
                long jP2 = sf3Var2.p();
                if (jP2 != C.TIME_UNSET) {
                    jK2 = Math.min(jK2, jP2);
                }
                y02.q(sf3Var2, Math.max(jK2, 0L), false);
            } else if (keyEvent.getRepeatCount() == 0) {
                if (keyCode == 79 || keyCode == 85) {
                    sf3 sf3Var3 = (sf3) tu7Var;
                    int iR = sf3Var3.r();
                    if (iR == 1 || iR == 4 || !sf3Var3.q()) {
                        int iR2 = sf3Var3.r();
                        if (iR2 == 1) {
                            sf3Var3.B();
                        } else if (iR2 == 4) {
                            y02.q(sf3Var3, C.TIME_UNSET, false);
                        }
                        sf3Var3.M(true);
                    } else {
                        sf3Var3.M(false);
                    }
                } else if (keyCode == 87) {
                    ((sf3) tu7Var).G();
                } else if (keyCode == 88) {
                    ((sf3) tu7Var).H();
                } else if (keyCode == 126) {
                    sf3 sf3Var4 = (sf3) tu7Var;
                    int iR3 = sf3Var4.r();
                    if (iR3 == 1) {
                        sf3Var4.B();
                    } else if (iR3 == 4) {
                        y02.q(sf3Var4, C.TIME_UNSET, false);
                    }
                    sf3Var4.M(true);
                } else if (keyCode == 127) {
                    ((sf3) tu7Var).M(false);
                }
            }
        }
        return true;
    }

    public final void d(q qVar, View view) {
        this.e.setAdapter(qVar);
        p();
        this.w0 = false;
        PopupWindow popupWindow = this.k;
        popupWindow.dismiss();
        this.w0 = true;
        int width = getWidth() - popupWindow.getWidth();
        int i2 = this.l;
        popupWindow.showAsDropDown(view, width - i2, (-popupWindow.getHeight()) - i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return c(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ImmutableList e(yha yhaVar, int i2) {
        rv.k(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        ImmutableList immutableList = yhaVar.a;
        int i3 = 0;
        for (int i4 = 0; i4 < immutableList.size(); i4++) {
            xha xhaVar = (xha) immutableList.get(i4);
            if (xhaVar.b.c == i2) {
                for (int i5 = 0; i5 < xhaVar.a; i5++) {
                    if (xhaVar.d[i5] == 4) {
                        ox3 ox3Var = xhaVar.b.d[i5];
                        if ((ox3Var.d & 2) == 0) {
                            a0a a0aVar = new a0a(yhaVar, i4, i5, this.j.G(ox3Var));
                            int i6 = i3 + 1;
                            int iC = yu4.c(objArrCopyOf.length, i6);
                            if (iC > objArrCopyOf.length) {
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
                            }
                            objArrCopyOf[i3] = a0aVar;
                            i3 = i6;
                        }
                    }
                }
            }
        }
        return ImmutableList.asImmutableList(objArrCopyOf, i3);
    }

    public final void f() {
        nx7 nx7Var = this.a;
        int i2 = nx7Var.t;
        if (i2 == 3 || i2 == 2) {
            return;
        }
        nx7Var.h();
        if (!nx7Var.w) {
            nx7Var.k(2);
        } else if (nx7Var.t == 1) {
            nx7Var.m.start();
        } else {
            nx7Var.n.start();
        }
    }

    public final boolean g() {
        nx7 nx7Var = this.a;
        return nx7Var.t == 0 && ((StyledPlayerControlView) nx7Var.x).h();
    }

    @Nullable
    public tu7 getPlayer() {
        return this.h0;
    }

    public int getRepeatToggleModes() {
        return this.q0;
    }

    public boolean getShowShuffleButton() {
        return this.a.b(this.u);
    }

    public boolean getShowSubtitleButton() {
        return this.a.b(this.w);
    }

    public int getShowTimeoutMs() {
        return this.o0;
    }

    public boolean getShowVrButton() {
        return this.a.b(this.v);
    }

    public final boolean h() {
        return getVisibility() == 0;
    }

    public final void i() {
        l();
        k();
        o();
        q();
        s();
        m();
        r();
    }

    public final void j(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        view.setAlpha(z ? this.S : this.T);
    }

    public final void k() {
        boolean zU;
        boolean zU2;
        boolean zU3;
        boolean zU4;
        boolean zU5;
        long j;
        long j2;
        if (h() && this.k0) {
            tu7 tu7Var = this.h0;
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
            Resources resources = this.b;
            View view = this.q;
            if (zU4) {
                tu7 tu7Var2 = this.h0;
                if (tu7Var2 != null) {
                    sf3 sf3Var2 = (sf3) tu7Var2;
                    sf3Var2.Y();
                    j2 = sf3Var2.u;
                } else {
                    j2 = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
                }
                int i2 = (int) (j2 / 1000);
                TextView textView = this.s;
                if (textView != null) {
                    textView.setText(String.valueOf(i2));
                }
                if (view != null) {
                    view.setContentDescription(resources.getQuantityString(R.plurals.exo_controls_rewind_by_amount_description, i2, Integer.valueOf(i2)));
                }
            }
            View view2 = this.p;
            if (zU5) {
                tu7 tu7Var3 = this.h0;
                if (tu7Var3 != null) {
                    sf3 sf3Var3 = (sf3) tu7Var3;
                    sf3Var3.Y();
                    j = sf3Var3.v;
                } else {
                    j = 15000;
                }
                int i3 = (int) (j / 1000);
                TextView textView2 = this.r;
                if (textView2 != null) {
                    textView2.setText(String.valueOf(i3));
                }
                if (view2 != null) {
                    view2.setContentDescription(resources.getQuantityString(R.plurals.exo_controls_fastforward_by_amount_description, i3, Integer.valueOf(i3)));
                }
            }
            j(this.m, zU3);
            j(view, zU4);
            j(view2, zU5);
            j(this.n, zU2);
            rca rcaVar = this.E;
            if (rcaVar != null) {
                rcaVar.setEnabled(zU);
            }
        }
    }

    public final void l() {
        View view;
        if (h() && this.k0 && (view = this.o) != null) {
            tu7 tu7Var = this.h0;
            Resources resources = this.b;
            if (tu7Var == null || ((sf3) tu7Var).r() == 4 || ((sf3) this.h0).r() == 1 || !((sf3) this.h0).q()) {
                ((ImageView) view).setImageDrawable(resources.getDrawable(R.drawable.exo_styled_controls_play));
                view.setContentDescription(resources.getString(R.string.exo_controls_play_description));
            } else {
                ((ImageView) view).setImageDrawable(resources.getDrawable(R.drawable.exo_styled_controls_pause));
                view.setContentDescription(resources.getString(R.string.exo_controls_pause_description));
            }
        }
    }

    public final void m() {
        tu7 tu7Var = this.h0;
        if (tu7Var == null) {
            return;
        }
        sf3 sf3Var = (sf3) tu7Var;
        sf3Var.Y();
        float f = sf3Var.j0.n.a;
        float f2 = Float.MAX_VALUE;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ww7 ww7Var = this.g;
            float[] fArr = ww7Var.k;
            if (i2 >= fArr.length) {
                ww7Var.l = i3;
                this.f.j[0] = ww7Var.j[i3];
                return;
            } else {
                float fAbs = Math.abs(f - fArr[i2]);
                if (fAbs < f2) {
                    i3 = i2;
                    f2 = fAbs;
                }
                i2++;
            }
        }
    }

    public final void n() {
        long jF;
        long jE;
        if (h() && this.k0) {
            tu7 tu7Var = this.h0;
            if (tu7Var != null) {
                sf3 sf3Var = (sf3) tu7Var;
                jF = sf3Var.f() + this.v0;
                jE = sf3Var.e() + this.v0;
            } else {
                jF = 0;
                jE = 0;
            }
            TextView textView = this.D;
            if (textView != null && !this.n0) {
                textView.setText(iya.r(this.F, this.G, jF));
            }
            rca rcaVar = this.E;
            if (rcaVar != null) {
                rcaVar.setPosition(jF);
                rcaVar.setBufferedPosition(jE);
            }
            rz9 rz9Var = this.J;
            removeCallbacks(rz9Var);
            int iR = tu7Var == null ? 1 : ((sf3) tu7Var).r();
            if (tu7Var != null) {
                sf3 sf3Var2 = (sf3) tu7Var;
                if (sf3Var2.r() == 3 && sf3Var2.q()) {
                    sf3Var2.Y();
                    if (sf3Var2.j0.m == 0) {
                        long jMin = Math.min(rcaVar != null ? rcaVar.getPreferredUpdateDelay() : 1000L, 1000 - (jF % 1000));
                        sf3Var2.Y();
                        float f = sf3Var2.j0.n.a;
                        postDelayed(rz9Var, iya.i(f > 0.0f ? (long) (jMin / f) : 1000L, this.p0, 1000L));
                        return;
                    }
                }
            }
            if (iR == 4 || iR == 1) {
                return;
            }
            postDelayed(rz9Var, 1000L);
        }
    }

    public final void o() {
        ImageView imageView;
        if (h() && this.k0 && (imageView = this.t) != null) {
            if (this.q0 == 0) {
                j(imageView, false);
                return;
            }
            tu7 tu7Var = this.h0;
            String str = this.N;
            Drawable drawable = this.K;
            if (tu7Var == null) {
                j(imageView, false);
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
                return;
            }
            j(imageView, true);
            sf3 sf3Var = (sf3) tu7Var;
            sf3Var.Y();
            int i2 = sf3Var.F;
            if (i2 == 0) {
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
            } else if (i2 == 1) {
                imageView.setImageDrawable(this.L);
                imageView.setContentDescription(this.O);
            } else {
                if (i2 != 2) {
                    return;
                }
                imageView.setImageDrawable(this.M);
                imageView.setContentDescription(this.P);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nx7 nx7Var = this.a;
        ((StyledPlayerControlView) nx7Var.x).addOnLayoutChangeListener((m01) nx7Var.D);
        this.k0 = true;
        if (g()) {
            nx7Var.i();
        }
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nx7 nx7Var = this.a;
        ((StyledPlayerControlView) nx7Var.x).removeOnLayoutChangeListener((m01) nx7Var.D);
        this.k0 = false;
        removeCallbacks(this.J);
        nx7Var.h();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        View view = this.a.b;
        if (view != null) {
            view.layout(0, 0, i4 - i2, i5 - i3);
        }
    }

    public final void p() {
        RecyclerView recyclerView = this.e;
        recyclerView.measure(0, 0);
        int width = getWidth();
        int i2 = this.l;
        int iMin = Math.min(recyclerView.getMeasuredWidth(), width - (i2 * 2));
        PopupWindow popupWindow = this.k;
        popupWindow.setWidth(iMin);
        popupWindow.setHeight(Math.min(getHeight() - (i2 * 2), recyclerView.getMeasuredHeight()));
    }

    public final void q() {
        ImageView imageView;
        if (h() && this.k0 && (imageView = this.u) != null) {
            tu7 tu7Var = this.h0;
            if (!this.a.b(imageView)) {
                j(imageView, false);
                return;
            }
            String str = this.V;
            Drawable drawable = this.R;
            if (tu7Var == null) {
                j(imageView, false);
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
                return;
            }
            j(imageView, true);
            sf3 sf3Var = (sf3) tu7Var;
            sf3Var.Y();
            if (sf3Var.G) {
                drawable = this.Q;
            }
            imageView.setImageDrawable(drawable);
            sf3Var.Y();
            if (sf3Var.G) {
                str = this.U;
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
    public final void r() {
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
        tu7 tu7Var = this.h0;
        if (tu7Var == null) {
            return;
        }
        boolean z5 = this.l0;
        long j2 = C.TIME_UNSET;
        long j3 = 0;
        jda jdaVar = this.I;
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
        this.m0 = z;
        this.v0 = 0L;
        sf3 sf3Var = (sf3) tu7Var;
        kda kdaVarM2 = sf3Var.m();
        if (kdaVarM2.p()) {
            z2 = true;
            i2 = 0;
        } else {
            int i8 = sf3Var.i();
            boolean z8 = this.m0;
            int i9 = z8 ? 0 : i8;
            int iO2 = z8 ? kdaVarM2.o() - 1 : i8;
            long j4 = 0;
            i2 = 0;
            while (i9 <= iO2) {
                long j5 = j2;
                if (i9 == i8) {
                    this.v0 = iya.G(j4);
                }
                kdaVarM2.n(i9, jdaVar);
                if (jdaVar.m == j5) {
                    jna.h(this.m0 ^ z7);
                    break;
                }
                int i10 = jdaVar.n;
                while (i10 <= jdaVar.o) {
                    hda hdaVar = this.H;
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
                                    jArr = this.r0;
                                    if (i2 == jArr.length) {
                                        if (jArr.length == 0) {
                                            length = 1;
                                        } else {
                                            length = jArr.length * 2;
                                        }
                                        this.r0 = Arrays.copyOf(jArr, length);
                                        this.s0 = Arrays.copyOf(this.s0, length);
                                    }
                                    this.r0[i2] = iya.G(j4 + j);
                                    boolean[] zArr = this.s0;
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
                                jArr = this.r0;
                                if (i2 == jArr.length) {
                                    if (jArr.length == 0) {
                                        length = 1;
                                    } else {
                                        length = jArr.length * 2;
                                    }
                                    this.r0 = Arrays.copyOf(jArr, length);
                                    this.s0 = Arrays.copyOf(this.s0, length);
                                }
                                this.r0[i2] = iya.G(j4 + j);
                                boolean[] zArr2 = this.s0;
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
        TextView textView = this.C;
        if (textView != null) {
            textView.setText(iya.r(this.F, this.G, jG));
        }
        rca rcaVar = this.E;
        if (rcaVar != null) {
            rcaVar.setDuration(jG);
            long[] jArr2 = this.t0;
            int length2 = jArr2.length;
            int i13 = i2 + length2;
            long[] jArr3 = this.r0;
            if (i13 > jArr3.length) {
                this.r0 = Arrays.copyOf(jArr3, i13);
                this.s0 = Arrays.copyOf(this.s0, i13);
            }
            System.arraycopy(jArr2, 0, this.r0, i2, length2);
            System.arraycopy(this.u0, 0, this.s0, i2, length2);
            long[] jArr4 = this.r0;
            boolean[] zArr3 = this.s0;
            DefaultTimeBar defaultTimeBar = (DefaultTimeBar) rcaVar;
            jna.d((i13 == 0 || !(jArr4 == null || zArr3 == null)) ? z2 : false);
            defaultTimeBar.M = i13;
            defaultTimeBar.N = jArr4;
            defaultTimeBar.O = zArr3;
            defaultTimeBar.e();
        }
        n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s() {
        tz9 tz9Var = this.f976h;
        tz9Var.getClass();
        List list = Collections.EMPTY_LIST;
        tz9Var.j = list;
        tz9 tz9Var2 = this.f977i;
        tz9Var2.getClass();
        tz9Var2.j = list;
        tu7 tu7Var = this.h0;
        ImageView imageView = this.w;
        if (tu7Var != null && ((sf3) tu7Var).u(30) && ((sf3) this.h0).u(29)) {
            yha yhaVarN = ((sf3) this.h0).n();
            ImmutableList immutableListE = e(yhaVarN, 1);
            tz9Var2.j = immutableListE;
            StyledPlayerControlView styledPlayerControlView = tz9Var2.m;
            tu7 tu7Var2 = styledPlayerControlView.h0;
            yz9 yz9Var = styledPlayerControlView.f;
            tu7Var2.getClass();
            qb2 qb2VarT = ((sf3) tu7Var2).t();
            if (immutableListE.isEmpty()) {
                yz9Var.j[1] = styledPlayerControlView.getResources().getString(R.string.exo_track_selection_none);
            } else if (tz9Var2.f(qb2VarT)) {
                for (int i2 = 0; i2 < immutableListE.size(); i2++) {
                    a0a a0aVar = (a0a) immutableListE.get(i2);
                    if (a0aVar.a.e[a0aVar.b]) {
                        yz9Var.j[1] = a0aVar.c;
                        break;
                    }
                }
            } else {
                yz9Var.j[1] = styledPlayerControlView.getResources().getString(R.string.exo_track_selection_auto);
            }
            if (this.a.b(imageView)) {
                tz9Var.g(e(yhaVarN, 3));
            } else {
                tz9Var.g(ImmutableList.of());
            }
        }
        j(imageView, tz9Var.getItemCount() > 0);
    }

    public void setAnimationEnabled(boolean z) {
        this.a.w = z;
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(@Nullable vz9 vz9Var) {
        this.i0 = vz9Var;
        boolean z = vz9Var != null;
        ImageView imageView = this.x;
        if (imageView != null) {
            if (z) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        boolean z2 = vz9Var != null;
        ImageView imageView2 = this.y;
        if (imageView2 == null) {
            return;
        }
        if (z2) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(8);
        }
    }

    public void setPlayer(@Nullable tu7 tu7Var) {
        jna.h(Looper.myLooper() == Looper.getMainLooper());
        jna.d(tu7Var == null || ((sf3) tu7Var).s == Looper.getMainLooper());
        tu7 tu7Var2 = this.h0;
        if (tu7Var2 == tu7Var) {
            return;
        }
        uz9 uz9Var = this.c;
        if (tu7Var2 != null) {
            ((sf3) tu7Var2).D(uz9Var);
        }
        this.h0 = tu7Var;
        if (tu7Var != null) {
            ((sf3) tu7Var).a(uz9Var);
        }
        i();
    }

    public void setRepeatToggleModes(int i2) {
        this.q0 = i2;
        tu7 tu7Var = this.h0;
        if (tu7Var != null) {
            sf3 sf3Var = (sf3) tu7Var;
            sf3Var.Y();
            int i3 = sf3Var.F;
            if (i2 == 0 && i3 != 0) {
                ((sf3) this.h0).N(0);
            } else if (i2 == 1 && i3 == 2) {
                ((sf3) this.h0).N(1);
            } else if (i2 == 2 && i3 == 1) {
                ((sf3) this.h0).N(2);
            }
        }
        this.a.j(this.t, i2 != 0);
        o();
    }

    public void setShowFastForwardButton(boolean z) {
        this.a.j(this.p, z);
        k();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.l0 = z;
        r();
    }

    public void setShowNextButton(boolean z) {
        this.a.j(this.n, z);
        k();
    }

    public void setShowPreviousButton(boolean z) {
        this.a.j(this.m, z);
        k();
    }

    public void setShowRewindButton(boolean z) {
        this.a.j(this.q, z);
        k();
    }

    public void setShowShuffleButton(boolean z) {
        this.a.j(this.u, z);
        q();
    }

    public void setShowSubtitleButton(boolean z) {
        this.a.j(this.w, z);
    }

    public void setShowTimeoutMs(int i2) {
        this.o0 = i2;
        if (g()) {
            this.a.i();
        }
    }

    public void setShowVrButton(boolean z) {
        this.a.j(this.v, z);
    }

    public void setTimeBarMinUpdateInterval(int i2) {
        this.p0 = iya.h(i2, 16, 1000);
    }

    public void setVrButtonListener(@Nullable View.OnClickListener onClickListener) {
        View view = this.v;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            j(view, onClickListener != null);
        }
    }

    public void setProgressUpdateListener(@Nullable wz9 wz9Var) {
    }

    public StyledPlayerControlView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, attributeSet);
    }

    public StyledPlayerControlView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
