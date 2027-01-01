package com.vungle.ads.internal.ui.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.IntentFilter;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.vungle.ads.NativeVideoPlaybackError;
import com.vungle.ads.R;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.l2;
import com.vungle.ads.internal.o1;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.internal.util.v;
import com.vungle.ads.internal.util.w;
import defpackage.dv9;
import defpackage.eya;
import defpackage.js1;
import defpackage.px8;
import defpackage.sz9;
import defpackage.y02;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m extends e implements com.vungle.ads.nativead.a, com.vungle.ads.nativead.b, v {
    public d d;
    public ImageView e;
    public WeakReference f;
    public final AtomicBoolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f2558h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f2559i;
    public final AtomicBoolean j;
    public final AtomicBoolean k;
    public final AtomicBoolean l;
    public final l2 m;
    public final w n;
    public final AtomicBoolean o;
    public final AtomicBoolean p;
    public final l q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, o1 o1Var) {
        super(context, o1Var);
        context.getClass();
        o1Var.getClass();
        this.g = new AtomicBoolean(false);
        this.f2558h = new AtomicBoolean(false);
        this.f2559i = new AtomicBoolean(false);
        this.j = new AtomicBoolean(false);
        this.k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        this.m = new l2(Sdk.SDKMetric.SDKMetricType.NATIVE_VIDEO_PREPARE_DURATION_MS);
        this.n = new w();
        this.o = new AtomicBoolean(false);
        this.p = new AtomicBoolean(false);
        this.q = new l(this);
    }

    @Override // com.vungle.ads.internal.ui.view.e
    public final void a(Context context) {
        Object objH;
        Activity activity;
        context.getClass();
        boolean z = u.a;
        t.a("NativeAd-VideoContentView", "initView");
        ImageView imageView$vungle_ads_release = getImageView$vungle_ads_release();
        if (imageView$vungle_ads_release != null) {
            imageView$vungle_ads_release.setVisibility(8);
        }
        com.vungle.ads.internal.util.d dVar = com.vungle.ads.internal.util.d.f;
        com.vungle.ads.internal.util.a.a(this.q);
        boolean zV = getInternal().v();
        t.a("NativeAd-VideoContentView", "startMuted=" + zV);
        d dVar2 = new d(context);
        this.d = dVar2;
        dVar2.setMuted(zV);
        d dVar3 = this.d;
        if (dVar3 != null) {
            dVar3.setLooping(false);
        }
        d dVar4 = this.d;
        if (dVar4 != null) {
            dVar4.m();
        }
        d dVar5 = this.d;
        if (dVar5 != null) {
            dVar5.setVideoLifecycleCallback(this);
        }
        d dVar6 = this.d;
        if (dVar6 != null) {
            dVar6.setVideoTransformCallback$vungle_ads_release(new eya(this, 23));
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        d dVar7 = this.d;
        if (dVar7 != null) {
            dVar7.setLayoutParams(layoutParams);
        }
        addView(this.d);
        this.e = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(5);
        layoutParams2.addRule(6);
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setLayoutParams(layoutParams2);
        }
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setClickable(true);
        }
        ImageView imageView3 = this.e;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new sz9(this, 15));
        }
        ImageView imageView4 = this.e;
        if (zV) {
            if (imageView4 != null) {
                imageView4.setImageResource(R.drawable.liftoff_icon_mute);
            }
        } else if (imageView4 != null) {
            imageView4.setImageResource(R.drawable.liftoff_icon_unmute);
        }
        addView(this.e);
        ImageView imageView5 = this.e;
        if (imageView5 != null) {
            imageView5.bringToFront();
        }
        requestLayout();
        Unit unit = null;
        try {
            px8 px8Var = Result.Companion;
            if (!(context instanceof Activity)) {
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        activity = null;
                        break;
                    } else if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                        context.getClass();
                    }
                }
            } else {
                activity = (Activity) context;
            }
            if (activity != null) {
                this.f = new WeakReference(activity);
            }
            boolean z2 = u.a;
            StringBuilder sb = new StringBuilder();
            sb.append("adActivity=");
            WeakReference weakReference = this.f;
            sb.append(weakReference != null ? (Activity) weakReference.get() : null);
            Result.m806constructorimpl(Integer.valueOf(t.a("NativeAd-VideoContentView", sb.toString())));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
        this.m.e();
        try {
            Uri uri = Uri.parse(getInternal().p());
            uri.getClass();
            d dVar8 = this.d;
            if (dVar8 != null) {
                dVar8.setSource(uri);
            }
            d dVar9 = this.d;
            if (dVar9 != null) {
                dVar9.i();
                unit = Unit.a;
            }
            objH = Result.m806constructorimpl(unit);
        } catch (Throwable th2) {
            px8 px8Var3 = Result.Companion;
            objH = y02.h(th2);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            a(String.valueOf(thM809exceptionOrNullimpl.getLocalizedMessage()), -2);
        }
    }

    public final void b() throws Throwable {
        this.m.d();
        AnalyticsClient.a(AnalyticsClient.INSTANCE, this.m, getInternal().m, 4);
    }

    public int getCurrentTime() {
        d dVar = this.d;
        if (dVar != null) {
            return dVar.getCurrentPositionMs();
        }
        return 0;
    }

    public int getDuration() {
        d dVar = this.d;
        if (dVar != null) {
            return dVar.getDurationMs();
        }
        return 0;
    }

    @Nullable
    public final d getVideoView() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Object objH;
        super.onAttachedToWindow();
        try {
            px8 px8Var = Result.Companion;
            if (!this.o.getAndSet(true)) {
                boolean z = u.a;
                t.a("NativeAd-VideoContentView", "registerReceiver()");
                this.p.set(false);
                this.n.a(this);
                getContext().registerReceiver(this.n, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
            }
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            boolean z2 = u.a;
            t.a("NativeAd-VideoContentView", "registerReceiver", thM809exceptionOrNullimpl);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Object objH;
        super.onDetachedFromWindow();
        try {
            px8 px8Var = Result.Companion;
            if (this.o.getAndSet(false)) {
                boolean z = u.a;
                t.a("NativeAd-VideoContentView", "unregisterReceiver()");
                this.n.a(null);
                getContext().unregisterReceiver(this.n);
            }
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            boolean z2 = u.a;
            t.a("NativeAd-VideoContentView", "unregisterReceiver", thM809exceptionOrNullimpl);
        }
    }

    public final void setVideoView(@Nullable d dVar) {
        this.d = dVar;
    }

    public static /* synthetic */ void getVideoView$annotations() {
    }

    public static final void a(m mVar, View view) {
        mVar.getClass();
        d dVar = mVar.d;
        if (dVar != null) {
            boolean z = dVar.o;
            dVar.setMuted(!z);
            ImageView imageView = mVar.e;
            if (z) {
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.liftoff_icon_unmute);
                }
            } else if (imageView != null) {
                imageView.setImageResource(R.drawable.liftoff_icon_mute);
            }
        }
    }

    public static final void a(m mVar, float f, float f2) {
        mVar.getClass();
        ImageView imageView = mVar.e;
        if (imageView != null) {
            imageView.setTranslationX(f);
        }
        ImageView imageView2 = mVar.e;
        if (imageView2 == null) {
            return;
        }
        imageView2.setTranslationY(f2);
    }

    @Override // com.vungle.ads.internal.util.v
    public final void a(boolean z) {
        d dVar;
        d dVar2 = this.d;
        Boolean boolValueOf = dVar2 != null ? Boolean.valueOf(dVar2.o) : null;
        boolean z2 = u.a;
        t.a("NativeAd-VideoContentView", "silentModeEnabled=" + z + " currentIsMuted=" + boolValueOf);
        if (!this.p.getAndSet(true) || boolValueOf == null || Boolean.valueOf(z).equals(boolValueOf) || (dVar = this.d) == null) {
            return;
        }
        boolean z3 = dVar.o;
        dVar.setMuted(!z3);
        ImageView imageView = this.e;
        if (z3) {
            if (imageView != null) {
                imageView.setImageResource(R.drawable.liftoff_icon_unmute);
            }
        } else if (imageView != null) {
            imageView.setImageResource(R.drawable.liftoff_icon_mute);
        }
    }

    public final void a(int i2) {
        if (1 <= i2 && i2 < 25) {
            if (this.g.compareAndSet(false, true)) {
                int duration = getDuration();
                Pair pair = new Pair("OM_KEY_DURATION", Integer.valueOf(duration));
                d dVar = this.d;
                Map mapH = kotlin.collections.b.h(pair, new Pair("OM_KEY_VOLUME", Integer.valueOf(!Intrinsics.b(dVar != null ? Boolean.valueOf(dVar.o) : null, Boolean.TRUE) ? 1 : 0)));
                getInternal().a(String.valueOf(duration));
                getInternal().a(4, mapH);
                return;
            }
            return;
        }
        if (25 <= i2 && i2 < 50) {
            if (this.f2558h.compareAndSet(false, true)) {
                o1.a(getInternal(), "checkpoint.25");
                getInternal().a(5, (Map) null);
                return;
            }
            return;
        }
        if (50 <= i2 && i2 < 75) {
            if (this.f2559i.compareAndSet(false, true)) {
                o1.a(getInternal(), "checkpoint.50");
                getInternal().a(6, (Map) null);
                return;
            }
            return;
        }
        if (75 <= i2 && i2 < 100) {
            if (this.j.compareAndSet(false, true)) {
                o1.a(getInternal(), "checkpoint.75");
                getInternal().a(7, (Map) null);
                return;
            }
            return;
        }
        if (i2 < 100 || !this.k.compareAndSet(false, true)) {
            return;
        }
        o1.a(getInternal(), "checkpoint.100");
    }

    public final void a(String str, int i2) {
        str.getClass();
        if (this.l.getAndSet(true)) {
            return;
        }
        Context context = getContext();
        context.getClass();
        super.a(context);
        ImageView imageView$vungle_ads_release = getImageView$vungle_ads_release();
        if (imageView$vungle_ads_release != null) {
            imageView$vungle_ads_release.setVisibility(0);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        d dVar = this.d;
        if (dVar != null) {
            dVar.setVisibility(8);
        }
        StringBuilder sbN = dv9.n(i2, "w=", " e=", str, " url=");
        sbN.append(getInternal().q());
        new NativeVideoPlaybackError(sbN.toString()).setLogEntry$vungle_ads_release(getInternal().e()).logErrorNoReturnValue$vungle_ads_release();
    }

    @Override // com.vungle.ads.internal.ui.view.e
    public final void a() {
        Object objH;
        boolean z = u.a;
        t.a("NativeAd-VideoContentView", "destroy()");
        try {
            px8 px8Var = Result.Companion;
            if (this.o.getAndSet(false)) {
                t.a("NativeAd-VideoContentView", "unregisterReceiver()");
                this.n.a(null);
                getContext().unregisterReceiver(this.n);
            }
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            boolean z2 = u.a;
            t.a("NativeAd-VideoContentView", "unregisterReceiver", thM809exceptionOrNullimpl);
        }
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f = null;
        com.vungle.ads.internal.util.d dVar = com.vungle.ads.internal.util.d.f;
        com.vungle.ads.internal.util.a.b(this.q);
        d dVar2 = this.d;
        if (dVar2 != null) {
            dVar2.l();
        }
        this.d = null;
        super.a();
    }
}
