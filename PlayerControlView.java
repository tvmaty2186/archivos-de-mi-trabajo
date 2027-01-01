package io.bidmachine.media3.ui;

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
import defpackage.au7;
import defpackage.ax7;
import defpackage.bxb;
import defpackage.cx7;
import defpackage.cx8;
import defpackage.e15;
import defpackage.gda;
import defpackage.h9c;
import defpackage.ida;
import defpackage.jya;
import defpackage.lda;
import defpackage.m01;
import defpackage.nx7;
import defpackage.pb2;
import defpackage.pd;
import defpackage.pv5;
import defpackage.qca;
import defpackage.rd;
import defpackage.rf3;
import defpackage.rv;
import defpackage.rw7;
import defpackage.sw7;
import defpackage.uu7;
import defpackage.uw7;
import defpackage.ve8;
import defpackage.wd6;
import defpackage.wha;
import defpackage.ww7;
import defpackage.xt7;
import defpackage.xw7;
import defpackage.yu4;
import defpackage.zha;
import defpackage.zo6;
import io.bidmachine.media3.common.b;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class PlayerControlView extends FrameLayout {
    public static final float[] z0;
    public final View A;
    public final View B;
    public final TextView C;
    public final TextView D;
    public final qca E;
    public final StringBuilder F;
    public final Formatter G;
    public final gda H;
    public final ida I;
    public final zo6 J;
    public final Drawable K;
    public final Drawable L;
    public final Drawable M;
    public final Drawable N;
    public final Drawable O;
    public final String P;
    public final String Q;
    public final String R;
    public final Drawable S;
    public final Drawable T;
    public final float U;
    public final float V;
    public final String W;
    public final nx7 a;
    public final String a0;
    public final Resources b;
    public final Drawable b0;
    public final sw7 c;
    public final Drawable c0;
    public final CopyOnWriteArrayList d;
    public final String d0;
    public final RecyclerView e;
    public final String e0;
    public final ax7 f;
    public final Drawable f0;
    public final ww7 g;
    public final Drawable g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final rw7 f3216h;
    public final String h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final rw7 f3217i;
    public final String i0;
    public final h9c j;
    public uu7 j0;
    public final PopupWindow k;
    public boolean k0;
    public final int l;
    public boolean l0;
    public final ImageView m;
    public boolean m0;
    public final ImageView n;
    public boolean n0;
    public final ImageView o;
    public boolean o0;
    public final View p;
    public boolean p0;
    public final View q;
    public int q0;
    public final TextView r;
    public int r0;
    public final TextView s;
    public int s0;
    public final ImageView t;
    public long[] t0;
    public final ImageView u;
    public boolean[] u0;
    public final ImageView v;
    public final long[] v0;
    public final ImageView w;
    public final boolean[] w0;
    public final ImageView x;
    public long x0;
    public final ImageView y;
    public boolean y0;
    public final View z;

    static {
        wd6.a("media3.ui");
        z0 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i2, AttributeSet attributeSet2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int resourceId;
        int resourceId2;
        int resourceId3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i14;
        int i15;
        boolean z8;
        int i16;
        int i17;
        TextView textView;
        sw7 sw7Var;
        super(context, attributeSet, i2);
        this.n0 = true;
        this.q0 = 5000;
        this.s0 = 0;
        this.r0 = 200;
        int i18 = R.layout.bm_exo_player_control_view;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, ve8.d, i2, 0);
            try {
                int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(6, R.layout.bm_exo_player_control_view);
                int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(12, R.drawable.exo_styled_controls_play);
                int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(11, R.drawable.exo_styled_controls_pause);
                int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(10, R.drawable.exo_styled_controls_next);
                int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(7, R.drawable.exo_styled_controls_simple_fastforward);
                int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(15, R.drawable.exo_styled_controls_previous);
                int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(20, R.drawable.exo_styled_controls_simple_rewind);
                int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(9, R.drawable.exo_styled_controls_fullscreen_exit);
                int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(8, R.drawable.exo_styled_controls_fullscreen_enter);
                int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(17, R.drawable.exo_styled_controls_repeat_off);
                int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(18, R.drawable.exo_styled_controls_repeat_one);
                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(16, R.drawable.exo_styled_controls_repeat_all);
                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(35, R.drawable.exo_styled_controls_shuffle_on);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(34, R.drawable.exo_styled_controls_shuffle_off);
                resourceId2 = typedArrayObtainStyledAttributes.getResourceId(37, R.drawable.exo_styled_controls_subtitle_on);
                resourceId3 = typedArrayObtainStyledAttributes.getResourceId(36, R.drawable.exo_styled_controls_subtitle_off);
                int resourceId17 = typedArrayObtainStyledAttributes.getResourceId(41, R.drawable.exo_styled_controls_vr);
                this.q0 = typedArrayObtainStyledAttributes.getInt(32, this.q0);
                this.s0 = typedArrayObtainStyledAttributes.getInt(19, this.s0);
                z3 = typedArrayObtainStyledAttributes.getBoolean(29, true);
                z4 = typedArrayObtainStyledAttributes.getBoolean(26, true);
                z5 = typedArrayObtainStyledAttributes.getBoolean(28, true);
                z6 = typedArrayObtainStyledAttributes.getBoolean(27, true);
                z8 = typedArrayObtainStyledAttributes.getBoolean(30, false);
                boolean z9 = typedArrayObtainStyledAttributes.getBoolean(31, false);
                boolean z10 = typedArrayObtainStyledAttributes.getBoolean(33, false);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(38, this.r0));
                boolean z11 = typedArrayObtainStyledAttributes.getBoolean(2, true);
                typedArrayObtainStyledAttributes.recycle();
                i4 = resourceId7;
                i10 = resourceId10;
                i11 = resourceId11;
                i12 = resourceId12;
                i13 = resourceId16;
                i18 = resourceId4;
                z7 = z11;
                i15 = resourceId15;
                i5 = resourceId5;
                i14 = resourceId14;
                i9 = resourceId13;
                i6 = resourceId8;
                z = z9;
                z2 = z10;
                i7 = resourceId6;
                i8 = resourceId9;
                i3 = resourceId17;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i3 = R.drawable.exo_styled_controls_vr;
            i4 = R.drawable.exo_styled_controls_next;
            i5 = R.drawable.exo_styled_controls_play;
            i6 = R.drawable.exo_styled_controls_simple_fastforward;
            i7 = R.drawable.exo_styled_controls_pause;
            i8 = R.drawable.exo_styled_controls_previous;
            i9 = R.drawable.exo_styled_controls_repeat_off;
            i10 = R.drawable.exo_styled_controls_simple_rewind;
            i11 = R.drawable.exo_styled_controls_fullscreen_exit;
            i12 = R.drawable.exo_styled_controls_fullscreen_enter;
            i13 = R.drawable.exo_styled_controls_shuffle_on;
            resourceId = R.drawable.exo_styled_controls_shuffle_off;
            resourceId2 = R.drawable.exo_styled_controls_subtitle_on;
            resourceId3 = R.drawable.exo_styled_controls_subtitle_off;
            z = false;
            z2 = false;
            z3 = true;
            z4 = true;
            z5 = true;
            z6 = true;
            z7 = true;
            i14 = R.drawable.exo_styled_controls_repeat_one;
            i15 = R.drawable.exo_styled_controls_repeat_all;
            z8 = false;
        }
        LayoutInflater.from(context).inflate(i18, this);
        setDescendantFocusability(262144);
        sw7 sw7Var2 = new sw7(this);
        this.c = sw7Var2;
        this.d = new CopyOnWriteArrayList();
        this.H = new gda();
        this.I = new ida();
        StringBuilder sb = new StringBuilder();
        this.F = sb;
        int i19 = i4;
        int i20 = i6;
        this.G = new Formatter(sb, Locale.getDefault());
        this.t0 = new long[0];
        this.u0 = new boolean[0];
        this.v0 = new long[0];
        this.w0 = new boolean[0];
        this.J = new zo6(this, 25);
        this.C = (TextView) findViewById(R.id.exo_duration);
        this.D = (TextView) findViewById(R.id.exo_position);
        ImageView imageView = (ImageView) findViewById(R.id.exo_subtitle);
        this.w = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(sw7Var2);
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_fullscreen);
        this.x = imageView2;
        e15 e15Var = new e15(this, 17);
        if (imageView2 != null) {
            imageView2.setVisibility(8);
            imageView2.setOnClickListener(e15Var);
        }
        ImageView imageView3 = (ImageView) findViewById(R.id.exo_minimal_fullscreen);
        this.y = imageView3;
        e15 e15Var2 = new e15(this, 17);
        if (imageView3 != null) {
            imageView3.setVisibility(8);
            imageView3.setOnClickListener(e15Var2);
        }
        View viewFindViewById = findViewById(R.id.exo_settings);
        this.z = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(sw7Var2);
        }
        View viewFindViewById2 = findViewById(R.id.exo_playback_speed);
        this.A = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(sw7Var2);
        }
        View viewFindViewById3 = findViewById(R.id.exo_audio_track);
        this.B = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(sw7Var2);
        }
        qca qcaVar = (qca) findViewById(R.id.exo_progress);
        View viewFindViewById4 = findViewById(R.id.exo_progress_placeholder);
        if (qcaVar != null) {
            this.E = qcaVar;
            i16 = i19;
            i17 = i8;
            textView = null;
            sw7Var = sw7Var2;
        } else if (viewFindViewById4 != null) {
            i16 = i19;
            i17 = i8;
            textView = null;
            sw7Var = sw7Var2;
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2, R.style.ExoStyledControls_TimeBar);
            defaultTimeBar.setId(R.id.exo_progress);
            defaultTimeBar.setLayoutParams(viewFindViewById4.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
            viewGroup.removeView(viewFindViewById4);
            viewGroup.addView(defaultTimeBar, iIndexOfChild);
            this.E = defaultTimeBar;
        } else {
            i16 = i19;
            i17 = i8;
            textView = null;
            sw7Var = sw7Var2;
            this.E = null;
        }
        qca qcaVar2 = this.E;
        if (qcaVar2 != null) {
            ((DefaultTimeBar) qcaVar2).x.add(sw7Var);
        }
        Resources resources = context.getResources();
        this.b = resources;
        ImageView imageView4 = (ImageView) findViewById(R.id.exo_play_pause);
        this.o = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(sw7Var);
        }
        ImageView imageView5 = (ImageView) findViewById(R.id.exo_prev);
        this.m = imageView5;
        if (imageView5 != null) {
            imageView5.setImageDrawable(resources.getDrawable(i17, context.getTheme()));
            imageView5.setOnClickListener(sw7Var);
        }
        ImageView imageView6 = (ImageView) findViewById(R.id.exo_next);
        this.n = imageView6;
        if (imageView6 != null) {
            imageView6.setImageDrawable(resources.getDrawable(i16, context.getTheme()));
            imageView6.setOnClickListener(sw7Var);
        }
        Typeface typefaceB = cx8.b(R.font.roboto_medium_numbers, context);
        ImageView imageView7 = (ImageView) findViewById(R.id.exo_rew);
        TextView textView2 = (TextView) findViewById(R.id.exo_rew_with_amount);
        if (imageView7 != null) {
            imageView7.setImageDrawable(resources.getDrawable(i10, context.getTheme()));
            this.q = imageView7;
            this.s = textView;
        } else if (textView2 != null) {
            textView2.setTypeface(typefaceB);
            this.s = textView2;
            this.q = textView2;
        } else {
            this.s = textView;
            this.q = textView;
        }
        View view = this.q;
        if (view != null) {
            view.setOnClickListener(sw7Var);
        }
        ImageView imageView8 = (ImageView) findViewById(R.id.exo_ffwd);
        TextView textView3 = (TextView) findViewById(R.id.exo_ffwd_with_amount);
        if (imageView8 != null) {
            imageView8.setImageDrawable(resources.getDrawable(i20, context.getTheme()));
            this.p = imageView8;
            this.r = textView;
        } else if (textView3 != null) {
            textView3.setTypeface(typefaceB);
            this.r = textView3;
            this.p = textView3;
        } else {
            this.r = textView;
            this.p = textView;
        }
        View view2 = this.p;
        if (view2 != null) {
            view2.setOnClickListener(sw7Var);
        }
        ImageView imageView9 = (ImageView) findViewById(R.id.exo_repeat_toggle);
        this.t = imageView9;
        if (imageView9 != null) {
            imageView9.setOnClickListener(sw7Var);
        }
        ImageView imageView10 = (ImageView) findViewById(R.id.exo_shuffle);
        this.u = imageView10;
        if (imageView10 != null) {
            imageView10.setOnClickListener(sw7Var);
        }
        this.U = resources.getInteger(R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.V = resources.getInteger(R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        ImageView imageView11 = (ImageView) findViewById(R.id.exo_vr);
        this.v = imageView11;
        if (imageView11 != null) {
            imageView11.setImageDrawable(resources.getDrawable(i3, context.getTheme()));
            j(imageView11, false);
        }
        nx7 nx7Var = new nx7(this);
        this.a = nx7Var;
        nx7Var.w = z7;
        ax7 ax7Var = new ax7(this, new String[]{resources.getString(R.string.exo_controls_playback_speed), resources.getString(R.string.exo_track_selection_title_audio)}, new Drawable[]{resources.getDrawable(R.drawable.exo_styled_controls_speed, context.getTheme()), resources.getDrawable(R.drawable.exo_styled_controls_audiotrack, context.getTheme())});
        this.f = ax7Var;
        this.l = resources.getDimensionPixelSize(R.dimen.exo_settings_offset);
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context).inflate(R.layout.bm_exo_styled_settings_list, (ViewGroup) null);
        this.e = recyclerView;
        recyclerView.setAdapter(ax7Var);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
        this.k = popupWindow;
        if (jya.a < 23) {
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        }
        popupWindow.setOnDismissListener(sw7Var);
        this.y0 = true;
        this.j = new h9c(getResources());
        this.b0 = resources.getDrawable(resourceId2, context.getTheme());
        this.c0 = resources.getDrawable(resourceId3, context.getTheme());
        this.d0 = resources.getString(R.string.exo_controls_cc_enabled_description);
        this.e0 = resources.getString(R.string.exo_controls_cc_disabled_description);
        this.f3216h = new rw7(this, 1);
        int i21 = 0;
        this.f3217i = new rw7(this, i21);
        this.g = new ww7(this, resources.getStringArray(R.array.exo_controls_playback_speeds), z0, i21);
        this.K = resources.getDrawable(i5, context.getTheme());
        this.L = resources.getDrawable(i7, context.getTheme());
        this.f0 = resources.getDrawable(i11, context.getTheme());
        this.g0 = resources.getDrawable(i12, context.getTheme());
        this.M = resources.getDrawable(i9, context.getTheme());
        this.N = resources.getDrawable(i14, context.getTheme());
        this.O = resources.getDrawable(i15, context.getTheme());
        this.S = resources.getDrawable(i13, context.getTheme());
        this.T = resources.getDrawable(resourceId, context.getTheme());
        this.h0 = resources.getString(R.string.exo_controls_fullscreen_exit_description);
        this.i0 = resources.getString(R.string.exo_controls_fullscreen_enter_description);
        this.P = resources.getString(R.string.exo_controls_repeat_off_description);
        this.Q = resources.getString(R.string.exo_controls_repeat_one_description);
        this.R = resources.getString(R.string.exo_controls_repeat_all_description);
        this.W = resources.getString(R.string.exo_controls_shuffle_on_description);
        this.a0 = resources.getString(R.string.exo_controls_shuffle_off_description);
        nx7Var.j((ViewGroup) findViewById(R.id.exo_bottom_bar), true);
        nx7Var.j(this.p, z4);
        nx7Var.j(this.q, z3);
        nx7Var.j(imageView5, z5);
        nx7Var.j(imageView6, z6);
        nx7Var.j(imageView10, z8);
        nx7Var.j(imageView, z);
        nx7Var.j(imageView11, z2);
        nx7Var.j(imageView9, this.s0 != 0);
        addOnLayoutChangeListener(new m01(this, 2));
    }

    public static boolean b(uu7 uu7Var, ida idaVar) {
        lda ldaVarK;
        int iO;
        rf3 rf3Var = (rf3) uu7Var;
        if (!rf3Var.s(17) || (iO = (ldaVarK = rf3Var.k()).o()) <= 1 || iO > 100) {
            return false;
        }
        for (int i2 = 0; i2 < iO; i2++) {
            if (ldaVarK.m(i2, idaVar, 0L).l == C.TIME_UNSET) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f) {
        uu7 uu7Var = this.j0;
        if (uu7Var == null || !((rf3) uu7Var).s(13)) {
            return;
        }
        rf3 rf3Var = (rf3) this.j0;
        rf3Var.S();
        au7 au7Var = new au7(f, rf3Var.h0.o.b);
        rf3Var.S();
        if (rf3Var.h0.o.equals(au7Var)) {
            return;
        }
        xt7 xt7VarG = rf3Var.h0.g(au7Var);
        rf3Var.I++;
        rf3Var.l.f3206h.a(4, au7Var).b();
        rf3Var.Q(xt7VarG, 0, false, 5, C.TIME_UNSET, -1, false);
    }

    public final boolean c(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        uu7 uu7Var = this.j0;
        if (uu7Var == null || !(keyCode == 90 || keyCode == 89 || keyCode == 85 || keyCode == 79 || keyCode == 126 || keyCode == 127 || keyCode == 87 || keyCode == 88)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            rf3 rf3Var = (rf3) uu7Var;
            if (rf3Var.p() == 4 || !rf3Var.s(12)) {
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
            if (rf3Var2.s(11)) {
                rf3Var2.S();
                long jI2 = rf3Var2.i() + (-rf3Var2.v);
                long jN2 = rf3Var2.n();
                if (jN2 != C.TIME_UNSET) {
                    jI2 = Math.min(jI2, jN2);
                }
                rf3Var2.D(rf3Var2.h(), Math.max(jI2, 0L), false);
                return true;
            }
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            if (jya.Y(uu7Var, this.n0)) {
                jya.G(uu7Var);
                return true;
            }
            jya.F(uu7Var);
            return true;
        }
        if (keyCode == 87) {
            rf3 rf3Var3 = (rf3) uu7Var;
            if (!rf3Var3.s(9)) {
                return true;
            }
            rf3Var3.E();
            return true;
        }
        if (keyCode == 88) {
            rf3 rf3Var4 = (rf3) uu7Var;
            if (!rf3Var4.s(7)) {
                return true;
            }
            rf3Var4.F();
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

    public final void d(q qVar, View view) {
        this.e.setAdapter(qVar);
        q();
        this.y0 = false;
        PopupWindow popupWindow = this.k;
        popupWindow.dismiss();
        this.y0 = true;
        int width = getWidth() - popupWindow.getWidth();
        int i2 = this.l;
        popupWindow.showAsDropDown(view, width - i2, (-popupWindow.getHeight()) - i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return c(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ImmutableList e(zha zhaVar, int i2) {
        rv.k(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        ImmutableList immutableList = zhaVar.a;
        int i3 = 0;
        for (int i4 = 0; i4 < immutableList.size(); i4++) {
            wha whaVar = (wha) immutableList.get(i4);
            if (whaVar.b.c == i2) {
                for (int i5 = 0; i5 < whaVar.a; i5++) {
                    if (whaVar.a(i5)) {
                        b bVar = whaVar.b.d[i5];
                        if ((bVar.e & 2) == 0) {
                            cx7 cx7Var = new cx7(zhaVar, i4, i5, this.j.y(bVar));
                            int i6 = i3 + 1;
                            int iC = yu4.c(objArrCopyOf.length, i6);
                            if (iC > objArrCopyOf.length) {
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
                            }
                            objArrCopyOf[i3] = cx7Var;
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
        return nx7Var.t == 0 && ((PlayerControlView) nx7Var.x).h();
    }

    @Nullable
    public uu7 getPlayer() {
        return this.j0;
    }

    public int getRepeatToggleModes() {
        return this.s0;
    }

    public boolean getShowShuffleButton() {
        return this.a.b(this.u);
    }

    public boolean getShowSubtitleButton() {
        return this.a.b(this.w);
    }

    public int getShowTimeoutMs() {
        return this.q0;
    }

    public boolean getShowVrButton() {
        return this.a.b(this.v);
    }

    public final boolean h() {
        return getVisibility() == 0;
    }

    public final void i() {
        m();
        l();
        p();
        r();
        t();
        n();
        s();
    }

    public final void j(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.setEnabled(z);
        view.setAlpha(z ? this.U : this.V);
    }

    public final void k(boolean z) {
        if (this.k0 == z) {
            return;
        }
        this.k0 = z;
        String str = this.i0;
        Drawable drawable = this.g0;
        String str2 = this.h0;
        Drawable drawable2 = this.f0;
        ImageView imageView = this.x;
        if (imageView != null) {
            if (z) {
                imageView.setImageDrawable(drawable2);
                imageView.setContentDescription(str2);
            } else {
                imageView.setImageDrawable(drawable);
                imageView.setContentDescription(str);
            }
        }
        ImageView imageView2 = this.y;
        if (imageView2 == null) {
            return;
        }
        if (z) {
            imageView2.setImageDrawable(drawable2);
            imageView2.setContentDescription(str2);
        } else {
            imageView2.setImageDrawable(drawable);
            imageView2.setContentDescription(str);
        }
    }

    public final void l() {
        boolean zS;
        boolean zS2;
        boolean zS3;
        boolean zS4;
        boolean zS5;
        long j;
        long j2;
        if (h() && this.l0) {
            uu7 uu7Var = this.j0;
            if (uu7Var != null) {
                zS = (this.m0 && b(uu7Var, this.I)) ? ((rf3) uu7Var).s(10) : ((rf3) uu7Var).s(5);
                rf3 rf3Var = (rf3) uu7Var;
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
            Resources resources = this.b;
            View view = this.q;
            if (zS4) {
                uu7 uu7Var2 = this.j0;
                if (uu7Var2 != null) {
                    rf3 rf3Var2 = (rf3) uu7Var2;
                    rf3Var2.S();
                    j2 = rf3Var2.v;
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
            if (zS5) {
                uu7 uu7Var3 = this.j0;
                if (uu7Var3 != null) {
                    rf3 rf3Var3 = (rf3) uu7Var3;
                    rf3Var3.S();
                    j = rf3Var3.w;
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
            j(this.m, zS3);
            j(view, zS4);
            j(view2, zS5);
            j(this.n, zS2);
            qca qcaVar = this.E;
            if (qcaVar != null) {
                qcaVar.setEnabled(zS);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    public final void m() {
        ImageView imageView;
        boolean z;
        if (h() && this.l0 && (imageView = this.o) != null) {
            boolean zY = jya.Y(this.j0, this.n0);
            Drawable drawable = zY ? this.K : this.L;
            int i2 = zY ? R.string.exo_controls_play_description : R.string.exo_controls_pause_description;
            imageView.setImageDrawable(drawable);
            imageView.setContentDescription(this.b.getString(i2));
            uu7 uu7Var = this.j0;
            if (uu7Var != null) {
                rf3 rf3Var = (rf3) uu7Var;
                z = true;
                if (!rf3Var.s(1) || (rf3Var.s(17) && rf3Var.k().p())) {
                    z = false;
                }
            } else {
                z = false;
            }
            j(imageView, z);
        }
    }

    public final void n() {
        ww7 ww7Var;
        uu7 uu7Var = this.j0;
        if (uu7Var == null) {
            return;
        }
        rf3 rf3Var = (rf3) uu7Var;
        rf3Var.S();
        float f = rf3Var.h0.o.a;
        float f2 = Float.MAX_VALUE;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ww7Var = this.g;
            float[] fArr = ww7Var.k;
            if (i2 >= fArr.length) {
                break;
            }
            float fAbs = Math.abs(f - fArr[i2]);
            if (fAbs < f2) {
                i3 = i2;
                f2 = fAbs;
            }
            i2++;
        }
        ww7Var.l = i3;
        String str = ww7Var.j[i3];
        ax7 ax7Var = this.f;
        ax7Var.j[0] = str;
        j(this.z, ax7Var.a(1) || ax7Var.a(0));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    public final void o() {
        long jE;
        long jD;
        if (h() && this.l0) {
            uu7 uu7Var = this.j0;
            if (uu7Var != null) {
                rf3 rf3Var = (rf3) uu7Var;
                if (rf3Var.s(16)) {
                    long j = this.x0;
                    rf3Var.S();
                    jE = rf3Var.e(rf3Var.h0) + j;
                    jD = rf3Var.d() + this.x0;
                } else {
                    jE = 0;
                    jD = 0;
                }
            } else {
                jE = 0;
                jD = 0;
            }
            TextView textView = this.D;
            if (textView != null && !this.p0) {
                textView.setText(jya.C(this.F, this.G, jE));
            }
            qca qcaVar = this.E;
            if (qcaVar != null) {
                qcaVar.setPosition(jE);
                qcaVar.setBufferedPosition(jD);
            }
            zo6 zo6Var = this.J;
            removeCallbacks(zo6Var);
            int iP = uu7Var == null ? 1 : ((rf3) uu7Var).p();
            if (uu7Var != null) {
                rf3 rf3Var2 = (rf3) uu7Var;
                if (rf3Var2.u()) {
                    long jMin = Math.min(qcaVar != null ? qcaVar.getPreferredUpdateDelay() : 1000L, 1000 - (jE % 1000));
                    rf3Var2.S();
                    float f = rf3Var2.h0.o.a;
                    postDelayed(zo6Var, jya.i(f > 0.0f ? (long) (jMin / f) : 1000L, this.r0, 1000L));
                    return;
                }
            }
            if (iP == 4 || iP == 1) {
                return;
            }
            postDelayed(zo6Var, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nx7 nx7Var = this.a;
        ((PlayerControlView) nx7Var.x).addOnLayoutChangeListener((m01) nx7Var.D);
        this.l0 = true;
        if (g()) {
            nx7Var.i();
        }
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nx7 nx7Var = this.a;
        ((PlayerControlView) nx7Var.x).removeOnLayoutChangeListener((m01) nx7Var.D);
        this.l0 = false;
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
        ImageView imageView;
        if (h() && this.l0 && (imageView = this.t) != null) {
            if (this.s0 == 0) {
                j(imageView, false);
                return;
            }
            uu7 uu7Var = this.j0;
            String str = this.P;
            Drawable drawable = this.M;
            if (uu7Var != null) {
                rf3 rf3Var = (rf3) uu7Var;
                if (rf3Var.s(15)) {
                    j(imageView, true);
                    rf3Var.S();
                    int i2 = rf3Var.G;
                    if (i2 == 0) {
                        imageView.setImageDrawable(drawable);
                        imageView.setContentDescription(str);
                        return;
                    } else if (i2 == 1) {
                        imageView.setImageDrawable(this.N);
                        imageView.setContentDescription(this.Q);
                        return;
                    } else {
                        if (i2 != 2) {
                            return;
                        }
                        imageView.setImageDrawable(this.O);
                        imageView.setContentDescription(this.R);
                        return;
                    }
                }
            }
            j(imageView, false);
            imageView.setImageDrawable(drawable);
            imageView.setContentDescription(str);
        }
    }

    public final void q() {
        RecyclerView recyclerView = this.e;
        recyclerView.measure(0, 0);
        int width = getWidth();
        int i2 = this.l;
        int iMin = Math.min(recyclerView.getMeasuredWidth(), width - (i2 * 2));
        PopupWindow popupWindow = this.k;
        popupWindow.setWidth(iMin);
        popupWindow.setHeight(Math.min(getHeight() - (i2 * 2), recyclerView.getMeasuredHeight()));
    }

    public final void r() {
        ImageView imageView;
        if (h() && this.l0 && (imageView = this.u) != null) {
            uu7 uu7Var = this.j0;
            if (!this.a.b(imageView)) {
                j(imageView, false);
                return;
            }
            String str = this.a0;
            Drawable drawable = this.T;
            if (uu7Var != null) {
                rf3 rf3Var = (rf3) uu7Var;
                if (rf3Var.s(14)) {
                    j(imageView, true);
                    rf3Var.S();
                    if (rf3Var.H) {
                        drawable = this.S;
                    }
                    imageView.setImageDrawable(drawable);
                    rf3Var.S();
                    if (rf3Var.H) {
                        str = this.W;
                    }
                    imageView.setContentDescription(str);
                    return;
                }
            }
            j(imageView, false);
            imageView.setImageDrawable(drawable);
            imageView.setContentDescription(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [gda] */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v5 */
    /* JADX WARN: Type inference failed for: r24v6 */
    /* JADX WARN: Type inference failed for: r24v7 */
    /* JADX WARN: Type inference failed for: r24v8 */
    /* JADX WARN: Type inference failed for: r2v11, types: [lda] */
    /* JADX WARN: Type inference failed for: r2v13, types: [lda] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v9, types: [int] */
    /* JADX WARN: Type inference failed for: r5v16, types: [rd] */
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
    public final void s() {
        boolean z;
        long j;
        long jO;
        int i2;
        long jB0;
        ?? r4;
        ?? r2;
        ?? r24;
        boolean z2;
        ?? r3;
        boolean[] zArr;
        boolean z3;
        int length;
        uu7 uu7Var = this.j0;
        if (uu7Var == null) {
            return;
        }
        boolean z4 = this.m0;
        ida idaVar = this.I;
        boolean z5 = false;
        boolean z6 = true;
        this.o0 = z4 && b(uu7Var, idaVar);
        long j2 = 0;
        this.x0 = 0L;
        rf3 rf3Var = (rf3) uu7Var;
        lda ldaVarK = rf3Var.s(17) ? rf3Var.k() : lda.a;
        if (ldaVarK.p()) {
            z = true;
            if (rf3Var.s(16)) {
                lda ldaVarK2 = rf3Var.k();
                if (ldaVarK2.p()) {
                    jB0 = -9223372036854775807L;
                    j = 0;
                } else {
                    j = 0;
                    jB0 = jya.b0(ldaVarK2.m(rf3Var.h(), rf3Var.a, 0L).l);
                }
                if (jB0 != C.TIME_UNSET) {
                    jO = jya.O(jB0);
                }
                i2 = 0;
            } else {
                j = 0;
            }
            jO = j;
            i2 = 0;
        } else {
            int iH = rf3Var.h();
            boolean z7 = this.o0;
            int i3 = z7 ? 0 : iH;
            int iO = z7 ? ldaVarK.o() - 1 : iH;
            i2 = 0;
            long j3 = 0;
            ?? r5 = ldaVarK;
            while (i3 <= iO) {
                long j4 = C.TIME_UNSET;
                if (i3 == iH) {
                    this.x0 = jya.b0(j3);
                }
                r5.n(i3, idaVar);
                if (idaVar.l == C.TIME_UNSET) {
                    bxb.m(this.o0 ^ z6);
                    break;
                }
                int i4 = idaVar.m;
                ?? r6 = r5;
                boolean z8 = z5;
                while (i4 <= idaVar.n) {
                    ?? r10 = this.H;
                    r6.f(i4, r10, z8);
                    long j5 = j4;
                    rd rdVar = r10.g;
                    rdVar.getClass();
                    int i5 = rdVar.a;
                    while (r4 < i5) {
                        r10.d(r4);
                        long j6 = j2;
                        long j7 = r10.e;
                        if (j7 >= j6) {
                            long[] jArr = this.t0;
                            if (i2 == jArr.length) {
                                if (jArr.length == 0) {
                                    r2 = r6;
                                    r4 = z8;
                                    length = 1;
                                } else {
                                    r2 = r6;
                                    r4 = z8;
                                    length = jArr.length * 2;
                                }
                                this.t0 = Arrays.copyOf(jArr, length);
                                this.u0 = Arrays.copyOf(this.u0, length);
                            }
                            r2 = r6;
                            r4 = z8;
                            this.t0[i2] = jya.b0(j7 + j3);
                            boolean[] zArr2 = this.u0;
                            pd pdVarA = r10.g.a(r4);
                            int i6 = pdVarA.a;
                            if (i6 != -1) {
                                int i7 = 0;
                                while (true) {
                                    if (i7 >= i6) {
                                        r3 = r2;
                                        zArr = zArr2;
                                        r24 = r3;
                                        z2 = true;
                                        z3 = false;
                                        break;
                                    }
                                    zArr = zArr2;
                                    int i8 = pdVarA.e[i7];
                                    ?? r25 = r3;
                                    z2 = true;
                                    if (i8 == 0) {
                                        r3 = r2;
                                    } else if (i8 != 1) {
                                        i7++;
                                        zArr2 = zArr;
                                        r3 = r25;
                                    }
                                    z3 = true;
                                    r24 = r25;
                                    break;
                                }
                            }
                            zArr = zArr2;
                            r24 = r2;
                            z2 = true;
                            z3 = true;
                            zArr[i2] = !z3;
                            i2++;
                        } else {
                            r2 = r6;
                            r4 = z8;
                            r24 = r2;
                            z2 = z6;
                        }
                        z6 = z2;
                        j2 = j6;
                        iH = iH;
                        r2 = r24;
                        r4++;
                    }
                    r2 = r6;
                    r4 = z8;
                    i4++;
                    j4 = j5;
                    r6 = r2;
                    z8 = false;
                }
                j3 += idaVar.l;
                i3++;
                z6 = z6;
                r5 = r6;
                z5 = false;
            }
            z = z6;
            jO = j3;
        }
        long jB1 = jya.b0(jO);
        TextView textView = this.C;
        if (textView != null) {
            textView.setText(jya.C(this.F, this.G, jB1));
        }
        qca qcaVar = this.E;
        if (qcaVar != null) {
            qcaVar.setDuration(jB1);
            long[] jArr2 = this.v0;
            int length2 = jArr2.length;
            int i9 = i2 + length2;
            long[] jArr3 = this.t0;
            if (i9 > jArr3.length) {
                this.t0 = Arrays.copyOf(jArr3, i9);
                this.u0 = Arrays.copyOf(this.u0, i9);
            }
            System.arraycopy(jArr2, 0, this.t0, i2, length2);
            System.arraycopy(this.w0, 0, this.u0, i2, length2);
            long[] jArr4 = this.t0;
            boolean[] zArr3 = this.u0;
            DefaultTimeBar defaultTimeBar = (DefaultTimeBar) qcaVar;
            if (i9 != 0 && (jArr4 == null || zArr3 == null)) {
                z = false;
            }
            bxb.h(z);
            defaultTimeBar.M = i9;
            defaultTimeBar.N = jArr4;
            defaultTimeBar.O = zArr3;
            defaultTimeBar.e();
        }
        o();
    }

    public void setAnimationEnabled(boolean z) {
        this.a.w = z;
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(@Nullable uw7 uw7Var) {
        boolean z = uw7Var != null;
        ImageView imageView = this.x;
        if (imageView != null) {
            if (z) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        boolean z2 = uw7Var != null;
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

    public void setPlayer(@Nullable uu7 uu7Var) {
        bxb.m(Looper.myLooper() == Looper.getMainLooper());
        bxb.h(uu7Var == null || ((rf3) uu7Var).t == Looper.getMainLooper());
        uu7 uu7Var2 = this.j0;
        if (uu7Var2 == uu7Var) {
            return;
        }
        sw7 sw7Var = this.c;
        if (uu7Var2 != null) {
            ((rf3) uu7Var2).B(sw7Var);
        }
        this.j0 = uu7Var;
        if (uu7Var != null) {
            pv5 pv5Var = ((rf3) uu7Var).m;
            sw7Var.getClass();
            pv5Var.a(sw7Var);
        }
        i();
    }

    public void setRepeatToggleModes(int i2) {
        this.s0 = i2;
        uu7 uu7Var = this.j0;
        if (uu7Var != null && ((rf3) uu7Var).s(15)) {
            rf3 rf3Var = (rf3) this.j0;
            rf3Var.S();
            int i3 = rf3Var.G;
            if (i2 == 0 && i3 != 0) {
                ((rf3) this.j0).J(0);
            } else if (i2 == 1 && i3 == 2) {
                ((rf3) this.j0).J(1);
            } else if (i2 == 2 && i3 == 1) {
                ((rf3) this.j0).J(2);
            }
        }
        this.a.j(this.t, i2 != 0);
        p();
    }

    public void setShowFastForwardButton(boolean z) {
        this.a.j(this.p, z);
        l();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        this.m0 = z;
        s();
    }

    public void setShowNextButton(boolean z) {
        this.a.j(this.n, z);
        l();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        this.n0 = z;
        m();
    }

    public void setShowPreviousButton(boolean z) {
        this.a.j(this.m, z);
        l();
    }

    public void setShowRewindButton(boolean z) {
        this.a.j(this.q, z);
        l();
    }

    public void setShowShuffleButton(boolean z) {
        this.a.j(this.u, z);
        r();
    }

    public void setShowSubtitleButton(boolean z) {
        this.a.j(this.w, z);
    }

    public void setShowTimeoutMs(int i2) {
        this.q0 = i2;
        if (g()) {
            this.a.i();
        }
    }

    public void setShowVrButton(boolean z) {
        this.a.j(this.v, z);
    }

    public void setTimeBarMinUpdateInterval(int i2) {
        this.r0 = jya.h(i2, 16, 1000);
    }

    public void setVrButtonListener(@Nullable View.OnClickListener onClickListener) {
        ImageView imageView = this.v;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
            j(imageView, onClickListener != null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t() {
        rw7 rw7Var = this.f3216h;
        rw7Var.getClass();
        List list = Collections.EMPTY_LIST;
        rw7Var.j = list;
        rw7 rw7Var2 = this.f3217i;
        rw7Var2.getClass();
        rw7Var2.j = list;
        uu7 uu7Var = this.j0;
        ImageView imageView = this.w;
        if (uu7Var != null && ((rf3) uu7Var).s(30) && ((rf3) this.j0).s(29)) {
            zha zhaVarL = ((rf3) this.j0).l();
            ImmutableList immutableListE = e(zhaVarL, 1);
            rw7Var2.j = immutableListE;
            PlayerControlView playerControlView = rw7Var2.m;
            uu7 uu7Var2 = playerControlView.j0;
            ax7 ax7Var = playerControlView.f;
            uu7Var2.getClass();
            pb2 pb2VarR = ((rf3) uu7Var2).r();
            if (immutableListE.isEmpty()) {
                ax7Var.j[1] = playerControlView.getResources().getString(R.string.exo_track_selection_none);
            } else if (rw7Var2.f(pb2VarR)) {
                for (int i2 = 0; i2 < immutableListE.size(); i2++) {
                    cx7 cx7Var = (cx7) immutableListE.get(i2);
                    if (cx7Var.a.e[cx7Var.b]) {
                        ax7Var.j[1] = cx7Var.c;
                        break;
                    }
                }
            } else {
                ax7Var.j[1] = playerControlView.getResources().getString(R.string.exo_track_selection_auto);
            }
            if (this.a.b(imageView)) {
                rw7Var.g(e(zhaVarL, 3));
            } else {
                rw7Var.g(ImmutableList.of());
            }
        }
        j(imageView, rw7Var.getItemCount() > 0);
        ax7 ax7Var2 = this.f;
        j(this.z, ax7Var2.a(1) || ax7Var2.a(0));
    }

    public void setProgressUpdateListener(@Nullable xw7 xw7Var) {
    }

    public PlayerControlView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, attributeSet);
    }

    public PlayerControlView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
