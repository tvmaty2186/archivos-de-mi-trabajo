package com.newleaf.app.android.victor.player.opening;

import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.OpeningAnimConfig;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.player.opening.c;
import com.newleaf.app.android.victor.player.opening.h;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import defpackage.jg8;
import defpackage.js1;
import defpackage.lp0;
import defpackage.lt8;
import defpackage.px8;
import defpackage.qf7;
import defpackage.r32;
import defpackage.rf7;
import defpackage.rv;
import defpackage.s20;
import defpackage.sf7;
import defpackage.tv7;
import defpackage.v10;
import defpackage.v16;
import defpackage.v26;
import defpackage.vf7;
import defpackage.wf7;
import defpackage.y02;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h {
    public long A;
    public final rf7 C;
    public final tv7 a;
    public final tv7 b;
    public final tv7 c;
    public final tv7 d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public OpeningAnimConfig f2227h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public v16 f2228i;
    public boolean j;
    public View k;
    public View l;
    public LottieAnimationView m;
    public Function0 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int t;
    public int u;
    public int v;
    public sf7 w;
    public final rf7 x;
    public int z;
    public final Handler e = new Handler(Looper.getMainLooper());
    public final qf7 f = new qf7();
    public OpeningAnimInterceptor$State g = OpeningAnimInterceptor$State.IDLE;
    public String r = "";
    public String s = "";
    public float y = -1.0f;
    public final g B = new g(this);

    /* JADX WARN: Type inference failed for: r1v5, types: [rf7] */
    /* JADX WARN: Type inference failed for: r1v8, types: [rf7] */
    public h(tv7 tv7Var, tv7 tv7Var2, tv7 tv7Var3, tv7 tv7Var4) {
        this.a = tv7Var;
        this.b = tv7Var2;
        this.c = tv7Var3;
        this.d = tv7Var4;
        final int i2 = 0;
        this.x = new Runnable() { // from class: rf7
            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i2;
                h hVar = this;
                switch (i3) {
                    case 0:
                        sf7 sf7Var = hVar.w;
                        if (sf7Var != null) {
                            hVar.w = null;
                            rv.C("OpeningAnim", "pending start timeout, skip animation and release");
                            ((Set) hVar.b.invoke()).add(sf7Var.a);
                            sf7Var.e.invoke();
                            break;
                        }
                        break;
                    default:
                        rv.C("OpeningAnim", "timeout fallback, terminate");
                        hVar.m();
                        break;
                }
            }
        };
        final int i3 = 1;
        this.C = new Runnable() { // from class: rf7
            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i3;
                h hVar = this;
                switch (i4) {
                    case 0:
                        sf7 sf7Var = hVar.w;
                        if (sf7Var != null) {
                            hVar.w = null;
                            rv.C("OpeningAnim", "pending start timeout, skip animation and release");
                            ((Set) hVar.b.invoke()).add(sf7Var.a);
                            sf7Var.e.invoke();
                            break;
                        }
                        break;
                    default:
                        rv.C("OpeningAnim", "timeout fallback, terminate");
                        hVar.m();
                        break;
                }
            }
        };
    }

    public static boolean f(OpeningAnimConfig openingAnimConfig, String str) {
        if (openingAnimConfig.getDailyMaxCount() <= 0) {
            return false;
        }
        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
        if (((Number) com.newleaf.app.android.victor.util.g.q().getFirst()).intValue() >= openingAnimConfig.getDailyMaxCount()) {
            return false;
        }
        return str == null || str.length() == 0 || !((List) com.newleaf.app.android.victor.util.g.q().getSecond()).contains(str);
    }

    public final void a() {
        if (this.g == OpeningAnimInterceptor$State.PREPARING && this.f2227h != null && this.f2228i != null && this.j) {
            this.g = OpeningAnimInterceptor$State.READY;
            sf7 sf7Var = this.w;
            if (sf7Var != null) {
                Function0 function0 = sf7Var.e;
                this.w = null;
                this.e.removeCallbacks(this.x);
                if (k(sf7Var.a, sf7Var.b, sf7Var.c, sf7Var.d, function0)) {
                    return;
                }
                function0.invoke();
            }
        }
    }

    public final void b(boolean z) {
        Object objH;
        Object objH2;
        Object objH3;
        g gVar = this.B;
        Handler handler = this.e;
        handler.removeCallbacks(gVar);
        handler.removeCallbacks(this.C);
        LottieAnimationView lottieAnimationView = this.m;
        if (lottieAnimationView != null) {
            try {
                px8 px8Var = Result.Companion;
                lottieAnimationView.animate().cancel();
                lottieAnimationView.setAlpha(1.0f);
                com.airbnb.lottie.b bVar = lottieAnimationView.e;
                v26 v26Var = bVar.b;
                v26Var.removeAllUpdateListeners();
                v26Var.addUpdateListener(bVar.P);
                lottieAnimationView.j();
                lottieAnimationView.clearAnimation();
                objH = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Result.m805boximpl(objH);
        }
        View view = this.l;
        if (view != null) {
            try {
                px8 px8Var3 = Result.Companion;
                view.animate().cancel();
                view.setAlpha(1.0f);
                objH2 = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th2) {
                px8 px8Var4 = Result.Companion;
                objH2 = y02.h(th2);
            }
            Result.m805boximpl(objH2);
        }
        View view2 = this.k;
        if (view2 != null) {
            try {
                px8 px8Var5 = Result.Companion;
                view2.animate().cancel();
                if (z) {
                    view2.setVisibility(8);
                    view2.setAlpha(1.0f);
                }
                objH3 = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th3) {
                px8 px8Var6 = Result.Companion;
                objH3 = y02.h(th3);
            }
            Result.m805boximpl(objH3);
        }
    }

    public final void c() {
        Unit unit;
        this.v++;
        this.e.removeCallbacksAndMessages(null);
        this.o = true;
        this.n = null;
        this.w = null;
        try {
            px8 px8Var = Result.Companion;
            LottieAnimationView lottieAnimationView = this.m;
            if (lottieAnimationView != null) {
                com.airbnb.lottie.b bVar = lottieAnimationView.e;
                v26 v26Var = bVar.b;
                v26Var.removeAllUpdateListeners();
                v26Var.addUpdateListener(bVar.P);
            }
            LottieAnimationView lottieAnimationView2 = this.m;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.j();
            }
            LottieAnimationView lottieAnimationView3 = this.m;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.d();
                unit = Unit.a;
            } else {
                unit = null;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
        b(false);
        this.f.b();
        this.f2228i = null;
        this.m = null;
        this.l = null;
        this.k = null;
        this.r = "";
        this.s = "";
        this.g = OpeningAnimInterceptor$State.CANCELED;
    }

    public final void d() {
        com.newleaf.app.android.victor.interackPlayer.bgm.a aVar;
        OpeningAnimInterceptor$State openingAnimInterceptor$State = this.g;
        if ((openingAnimInterceptor$State == OpeningAnimInterceptor$State.PLAYING || openingAnimInterceptor$State == OpeningAnimInterceptor$State.RELEASED) && !this.q) {
            this.q = true;
            g gVar = this.B;
            Handler handler = this.e;
            handler.removeCallbacks(gVar);
            handler.removeCallbacks(this.C);
            LottieAnimationView lottieAnimationView = this.m;
            if (lottieAnimationView != null) {
                v16 v16Var = this.f2228i;
                long progress = ((long) ((1.0f - lottieAnimationView.getProgress()) * (v16Var != null ? (long) v16Var.b() : 0L))) + 2000;
                this.A = progress >= 2000 ? progress : 2000L;
                try {
                    px8 px8Var = Result.Companion;
                    lottieAnimationView.h();
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th);
                }
            }
            qf7 qf7Var = this.f;
            if (qf7Var.a()) {
                try {
                    px8 px8Var3 = Result.Companion;
                    com.newleaf.app.android.victor.interackPlayer.bgm.a aVar2 = qf7Var.b;
                    if (aVar2 != null && aVar2.isPlaying() && (aVar = qf7Var.b) != null) {
                        aVar.pause();
                    }
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th2) {
                    px8 px8Var4 = Result.Companion;
                    js1.u(th2);
                }
            }
        }
    }

    public final void e() {
        LottieAnimationView lottieAnimationView;
        Object objH;
        int iIntValue;
        com.newleaf.app.android.victor.interackPlayer.bgm.a aVar;
        Unit unit;
        if (this.q) {
            this.q = false;
            OpeningAnimInterceptor$State openingAnimInterceptor$State = this.g;
            if ((openingAnimInterceptor$State == OpeningAnimInterceptor$State.PLAYING || openingAnimInterceptor$State == OpeningAnimInterceptor$State.RELEASED) && (lottieAnimationView = this.m) != null) {
                v16 v16Var = this.f2228i;
                long jB = v16Var != null ? (long) v16Var.b() : 0L;
                if (this.f.a() && jB > 0) {
                    qf7 qf7Var = this.f;
                    if (qf7Var.a()) {
                        try {
                            px8 px8Var = Result.Companion;
                            com.newleaf.app.android.victor.interackPlayer.bgm.a aVar2 = qf7Var.b;
                            if (aVar2 != null) {
                                aVar2.start();
                                unit = Unit.a;
                            } else {
                                unit = null;
                            }
                            Result.m806constructorimpl(unit);
                        } catch (Throwable th) {
                            px8 px8Var2 = Result.Companion;
                            js1.u(th);
                        }
                        try {
                            objH = Result.m806constructorimpl(Integer.valueOf((!qf7Var.c || qf7Var.d || (aVar = qf7Var.b) == null) ? 0 : aVar.getCurrentPosition()));
                        } catch (Throwable th2) {
                            px8 px8Var3 = Result.Companion;
                            objH = y02.h(th2);
                        }
                        if (Result.m812isFailureimpl(objH)) {
                            objH = 0;
                        }
                        iIntValue = ((Number) objH).intValue();
                    } else {
                        iIntValue = 0;
                    }
                    lottieAnimationView.setProgress(jg8.c(iIntValue / jB, 0.0f, 1.0f));
                }
                try {
                    px8 px8Var4 = Result.Companion;
                    lottieAnimationView.k();
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th3) {
                    px8 px8Var5 = Result.Companion;
                    js1.u(th3);
                }
                this.y = -1.0f;
                this.z = 0;
                this.e.postDelayed(this.B, 500L);
                this.e.postDelayed(this.C, this.A);
            }
        }
    }

    public final void g() {
        File file;
        Object objH;
        OpeningAnimInterceptor$State openingAnimInterceptor$State = this.g;
        OpeningAnimInterceptor$State openingAnimInterceptor$State2 = OpeningAnimInterceptor$State.IDLE;
        if (openingAnimInterceptor$State == openingAnimInterceptor$State2 && ((Boolean) this.a.invoke()).booleanValue() && !((Boolean) this.d.invoke()).booleanValue() && !r32.z().booleanValue()) {
            kotlinx.coroutines.sync.a aVar = i.a;
            UserSysConfigInfo userSysConfigInfoT = k.k.t();
            vf7 vf7Var = null;
            OpeningAnimConfig openingAnimCfg = userSysConfigInfoT != null ? userSysConfigInfoT.getOpeningAnimCfg() : null;
            if (openingAnimCfg != null && i.b(openingAnimCfg) && f(openingAnimCfg, null)) {
                if (i.b(openingAnimCfg)) {
                    wf7 wf7Var = i.b;
                    if (wf7Var == null || !Intrinsics.b(wf7Var.a, openingAnimCfg.getAnimationVersion())) {
                        i.c();
                    } else {
                        File file2 = wf7Var.b;
                        if (file2 != null && (file = wf7Var.c) != null) {
                            vf7Var = new vf7(file2, file);
                        }
                    }
                }
                vf7 vf7Var2 = vf7Var;
                if (vf7Var2 == null) {
                    i.c();
                    return;
                }
                this.f2227h = openingAnimCfg;
                this.g = OpeningAnimInterceptor$State.PREPARING;
                int i2 = this.v + 1;
                this.v = i2;
                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.a(new OpeningAnimInterceptor$preparePlayResources$3(this, openingAnimCfg, vf7Var2, i2, null));
                File file3 = vf7Var2.b;
                if (file3 == null) {
                    this.j = false;
                    this.g = openingAnimInterceptor$State2;
                    j();
                    return;
                }
                final qf7 qf7Var = this.f;
                String absolutePath = file3.getAbsolutePath();
                absolutePath.getClass();
                final lp0 lp0Var = new lp0(i2, this, 4);
                final c cVar = new c(i2, this, file3);
                qf7Var.getClass();
                qf7Var.b();
                qf7Var.d = false;
                qf7Var.c = false;
                qf7Var.e++;
                final int i3 = qf7Var.e;
                try {
                    px8 px8Var = Result.Companion;
                    com.newleaf.app.android.victor.interackPlayer.bgm.a aVar2 = new com.newleaf.app.android.victor.interackPlayer.bgm.a();
                    qf7Var.b = aVar2;
                    aVar2.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build());
                    aVar2.setLooping(false);
                    aVar2.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: nf7
                        @Override // android.media.MediaPlayer.OnPreparedListener
                        public final void onPrepared(MediaPlayer mediaPlayer) {
                            qf7 qf7Var2 = qf7Var;
                            qf7Var2.a.post(new u11(i3, qf7Var2, lp0Var, 14));
                        }
                    });
                    aVar2.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: of7
                        @Override // android.media.MediaPlayer.OnErrorListener
                        public final boolean onError(MediaPlayer mediaPlayer, final int i4, final int i5) {
                            final qf7 qf7Var2 = qf7Var;
                            Handler handler = qf7Var2.a;
                            final int i6 = i3;
                            final c cVar2 = cVar;
                            handler.post(new Runnable() { // from class: pf7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i7 = i6;
                                    qf7 qf7Var3 = qf7Var2;
                                    int i8 = i4;
                                    int i9 = i5;
                                    c cVar3 = cVar2;
                                    if (i7 != qf7Var3.e) {
                                        return;
                                    }
                                    rv.C("OpeningAnim", "audio error what=" + i8 + " extra=" + i9);
                                    cVar3.invoke();
                                }
                            });
                            return true;
                        }
                    });
                    objH = Result.m806constructorimpl(com.newleaf.app.android.victor.util.c.a(new OpeningAnimAudioController$prepare$1$3(i3, qf7Var, aVar2, absolutePath, cVar, null)));
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                if (thM809exceptionOrNullimpl != null) {
                    rv.C("OpeningAnim", "audio prepare failed: " + thM809exceptionOrNullimpl);
                    cVar.invoke();
                }
            }
        }
    }

    public final void h() {
        if (this.o) {
            return;
        }
        this.o = true;
        qf7 qf7Var = this.f;
        if (!qf7Var.a() || qf7Var.d) {
            qf7Var.b();
        } else {
            for (int i2 = 1; i2 < 5; i2++) {
                qf7Var.a.postDelayed(new s20(qf7Var, i2, 17), 50 * ((long) i2));
            }
        }
        if (this.g == OpeningAnimInterceptor$State.PLAYING) {
            this.g = OpeningAnimInterceptor$State.RELEASED;
        }
        Function0 function0 = this.n;
        this.n = null;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void i(String str, String str2) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "chap_play_scene");
        linkedHashMapN.put("_page_name", "player");
        linkedHashMapN.put("_story_id", this.r);
        linkedHashMapN.put("_chap_id", this.s);
        linkedHashMapN.put("_chap_order_id", Integer.valueOf(this.u));
        linkedHashMapN.put("shelf_id", Integer.valueOf(this.t));
        if (str2 != null) {
            linkedHashMapN.put("_err_info", str2);
        }
        lt8.a.I("m_custom_event", "start_play_anime_stat", linkedHashMapN);
    }

    public final void j() {
        sf7 sf7Var = this.w;
        if (sf7Var == null) {
            return;
        }
        this.w = null;
        this.e.removeCallbacks(this.x);
        ((Set) this.b.invoke()).add(sf7Var.a);
        sf7Var.e.invoke();
        i("fail", "anim parse fail");
    }

    public final boolean k(String str, String str2, int i2, int i3, Function0 function0) {
        if (str.length() == 0) {
            return false;
        }
        sf7 sf7Var = this.w;
        if (sf7Var != null) {
            String str3 = sf7Var.b;
            String str4 = sf7Var.a;
            if (str4.equals(str) && str3.equals(str2)) {
                this.w = new sf7(str4, str3, sf7Var.c, sf7Var.d, function0);
                return true;
            }
        }
        OpeningAnimInterceptor$State openingAnimInterceptor$State = this.g;
        OpeningAnimInterceptor$State openingAnimInterceptor$State2 = OpeningAnimInterceptor$State.PLAYING;
        if (openingAnimInterceptor$State == openingAnimInterceptor$State2 && !this.o && Intrinsics.b(this.r, str)) {
            if (!this.p) {
                this.n = function0;
                if (str2.length() > 0) {
                    this.s = str2;
                }
            }
            return true;
        }
        if (!((Boolean) this.a.invoke()).booleanValue()) {
            return 0;
        }
        tv7 tv7Var = this.b;
        if (((Set) tv7Var.invoke()).contains(str)) {
            return 0;
        }
        OpeningAnimInterceptor$State openingAnimInterceptor$State3 = this.g;
        OpeningAnimInterceptor$State openingAnimInterceptor$State4 = OpeningAnimInterceptor$State.READY;
        Handler handler = this.e;
        if (openingAnimInterceptor$State3 != openingAnimInterceptor$State4) {
            if (openingAnimInterceptor$State3 == OpeningAnimInterceptor$State.IDLE) {
                g();
            }
            if (this.g != OpeningAnimInterceptor$State.PREPARING) {
                ((Set) tv7Var.invoke()).add(str);
                return 0;
            }
            this.w = new sf7(str, str2, i2, i3, function0);
            rf7 rf7Var = this.x;
            handler.removeCallbacks(rf7Var);
            handler.postDelayed(rf7Var, 500L);
            return true;
        }
        if (((Boolean) this.d.invoke()).booleanValue()) {
            ((Set) tv7Var.invoke()).add(str);
            return 0;
        }
        OpeningAnimConfig openingAnimConfig = this.f2227h;
        if (openingAnimConfig == null) {
            return 0;
        }
        if (!f(openingAnimConfig, str)) {
            ((Set) tv7Var.invoke()).add(str);
            return 0;
        }
        View viewL = PlayerContainerView2.l(this.c.b);
        final LottieAnimationView lottieAnimationView = viewL != null ? (LottieAnimationView) viewL.findViewById(R.id.lottie_opening_anim) : null;
        v16 v16Var = this.f2228i;
        if (viewL == null || lottieAnimationView == null || v16Var == null) {
            ((Set) tv7Var.invoke()).add(str);
            return 0;
        }
        ((Set) tv7Var.invoke()).add(str);
        this.k = viewL;
        this.l = viewL.findViewById(R.id.opening_anim_bg);
        this.m = lottieAnimationView;
        this.n = function0;
        this.o = 0;
        this.p = 0;
        this.g = openingAnimInterceptor$State2;
        this.q = 0;
        this.r = str;
        this.s = str2;
        this.u = i2;
        this.t = i3;
        long jB = (long) v16Var.b();
        if (jB < 1) {
            jB = 1;
        }
        this.A = jB + 2000;
        lottieAnimationView.setComposition(v16Var);
        lottieAnimationView.setRepeatCount(0);
        lottieAnimationView.setProgress(0.0f);
        lottieAnimationView.animate().cancel();
        lottieAnimationView.setAlpha(1.0f);
        View view = this.l;
        if (view != null) {
            view.animate().cancel();
            view.setAlpha(1.0f);
        }
        viewL.animate().cancel();
        viewL.setAlpha(1.0f);
        viewL.setVisibility(0);
        com.airbnb.lottie.b bVar = lottieAnimationView.e;
        v26 v26Var = bVar.b;
        v26Var.removeAllUpdateListeners();
        v26Var.addUpdateListener(bVar.P);
        lottieAnimationView.j();
        lottieAnimationView.c(new f(this, str));
        handler.post(new Runnable() { // from class: com.newleaf.app.android.victor.player.opening.a
            @Override // java.lang.Runnable
            public final void run() {
                Object objH;
                Unit unit;
                h hVar = this.a;
                OpeningAnimInterceptor$State openingAnimInterceptor$State5 = hVar.g;
                Handler handler2 = hVar.e;
                if (openingAnimInterceptor$State5 != OpeningAnimInterceptor$State.PLAYING) {
                    return;
                }
                qf7 qf7Var = hVar.f;
                if (qf7Var.a()) {
                    try {
                        px8 px8Var = Result.Companion;
                        com.newleaf.app.android.victor.interackPlayer.bgm.a aVar = qf7Var.b;
                        if (aVar != null) {
                            aVar.setVolume(1.0f, 1.0f);
                        }
                        com.newleaf.app.android.victor.interackPlayer.bgm.a aVar2 = qf7Var.b;
                        if (aVar2 != null) {
                            aVar2.start();
                            unit = Unit.a;
                        } else {
                            unit = null;
                        }
                        objH = Result.m806constructorimpl(unit);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        objH = y02.h(th);
                    }
                    Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                    if (thM809exceptionOrNullimpl != null) {
                        rv.C("OpeningAnim", "audio start failed: " + thM809exceptionOrNullimpl);
                    }
                }
                lottieAnimationView.i();
                hVar.y = -1.0f;
                hVar.z = 0;
                handler2.postDelayed(hVar.B, 500L);
                handler2.postDelayed(hVar.C, hVar.A);
                hVar.i("start", null);
            }
        });
        return true;
    }

    public final void l(tv7 tv7Var) {
        sf7 sf7Var = this.w;
        if (sf7Var != null) {
            this.w = null;
            this.e.removeCallbacks(this.x);
            ((Set) this.b.invoke()).add(sf7Var.a);
            tv7Var.invoke();
            return;
        }
        if (this.g != OpeningAnimInterceptor$State.PLAYING || this.o) {
            tv7Var.invoke();
        } else {
            this.p = true;
            this.n = tv7Var;
        }
    }

    public final void m() {
        Unit unit;
        OpeningAnimInterceptor$State openingAnimInterceptor$State = this.g;
        if (openingAnimInterceptor$State == OpeningAnimInterceptor$State.PLAYING || openingAnimInterceptor$State == OpeningAnimInterceptor$State.RELEASED) {
            this.g = OpeningAnimInterceptor$State.FINISHED;
            try {
                px8 px8Var = Result.Companion;
                LottieAnimationView lottieAnimationView = this.m;
                if (lottieAnimationView != null) {
                    lottieAnimationView.d();
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                Result.m806constructorimpl(unit);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
            b(true);
            this.f.b();
            h();
        }
    }
}
