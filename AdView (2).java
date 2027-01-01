package io.bidmachine.rendering.ad.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import defpackage.af;
import defpackage.ao;
import defpackage.b1c;
import defpackage.be;
import defpackage.bf;
import defpackage.c33;
import defpackage.ci2;
import defpackage.d33;
import defpackage.d3c;
import defpackage.df;
import defpackage.eb3;
import defpackage.ef;
import defpackage.ez9;
import defpackage.f2c;
import defpackage.fra;
import defpackage.gra;
import defpackage.gz6;
import defpackage.hf;
import defpackage.ib0;
import defpackage.k3c;
import defpackage.lp;
import defpackage.m5;
import defpackage.mq5;
import defpackage.nd;
import defpackage.od;
import defpackage.r0c;
import defpackage.rv;
import defpackage.u6c;
import defpackage.vfb;
import defpackage.wj1;
import defpackage.xc4;
import defpackage.ye;
import defpackage.yfb;
import defpackage.ze;
import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.rendering.internal.AdActivity;
import io.bidmachine.rendering.internal.repository.b;
import io.bidmachine.rendering.internal.state.a;
import io.bidmachine.rendering.internal.view.d;
import io.bidmachine.rendering.model.EventType;
import io.bidmachine.rendering.model.Orientation;
import io.bidmachine.rendering.model.WatermarkParams$Location;
import io.bidmachine.rendering.view.SdkWatermarkView;
import io.bidmachine.rendering.view.WatermarkView;
import io.bidmachine.util.c;
import io.bidmachine.util.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0003\u0015\u0016\u0017J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lio/bidmachine/rendering/ad/view/AdView;", "Landroid/widget/FrameLayout;", "Landroid/graphics/drawable/Drawable;", "drawable", "", "setWatermark", "(Landroid/graphics/drawable/Drawable;)V", "Lio/bidmachine/rendering/model/Orientation;", "getRequiredOrientation", "()Lio/bidmachine/rendering/model/Orientation;", "Landroid/app/Activity;", "getAttachedActivity", "()Landroid/app/Activity;", "Lhf;", "m", "Lhf;", "getAdViewListener", "()Lhf;", "setAdViewListener", "(Lhf;)V", "adViewListener", "df", "ef", "gz6", "bidmachine-android-sdk_bb_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AdView extends FrameLayout {
    public static final /* synthetic */ int q = 0;
    public final nd a;
    public final c b;
    public final wj1 c;
    public final FrameLayout d;
    public final WatermarkView e;
    public final io.bidmachine.rendering.internal.state.a f;
    public final io.bidmachine.rendering.internal.controller.c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f3230h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final vfb f3231i;
    public final io.bidmachine.rendering.internal.a j;
    public final io.bidmachine.rendering.internal.c k;
    public final CopyOnWriteArrayList l;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public hf adViewListener;
    public boolean n;
    public boolean o;
    public WeakReference p;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class a extends Lambda implements Function0 {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.util.cache.a invoke() {
            Function0 function0 = io.bidmachine.rendering.a.d;
            if (function0 != null) {
                return (io.bidmachine.util.cache.a) function0.invoke();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class e extends Lambda implements Function0 {
        final /* synthetic */ boolean b;
        final /* synthetic */ Function0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z, Function0 function0) {
            super(0);
            this.b = z;
            this.c = function0;
        }

        public final void a() {
            AdView.this.e();
            final AdView adView = AdView.this;
            final boolean z = this.b;
            final Function0 function0 = this.c;
            fra.a(new u6c() { // from class: ff
                @Override // defpackage.h49
                public final void p() {
                    Object objCast;
                    Object objCast2;
                    Object objCast3;
                    ViewGroup viewGroup;
                    AdView adView2 = adView;
                    boolean z2 = z;
                    Function0 function1 = function0;
                    adView2.getClass();
                    wj1 wj1Var = adView2.c;
                    wj1Var.getClass();
                    WeakReference weakReference = (WeakReference) wj1Var.c;
                    if (weakReference != null && (viewGroup = (ViewGroup) weakReference.get()) != null) {
                        e.b(wj1Var.b, adView2, (ViewGroup.LayoutParams) wj1Var.d, viewGroup);
                    }
                    WeakReference weakReference2 = (WeakReference) wj1Var.c;
                    if (weakReference2 != null) {
                        weakReference2.clear();
                    }
                    Object objCast4 = null;
                    wj1Var.c = null;
                    wj1Var.d = null;
                    wj1Var.b = -1;
                    a aVar = adView2.f;
                    boolean zCompareAndSet = aVar.p.compareAndSet(true, false);
                    if (zCompareAndSet) {
                        aVar.a(a.EnumC0481a.Collapsed);
                    }
                    if (zCompareAndSet || z2) {
                        io.bidmachine.rendering.internal.controller.c cVar = adView2.g;
                        mq5.b(cVar.c, "onCollapsed", false, new Object[0]);
                        f2c f2cVar = cVar.e;
                        if (f2cVar.p.compareAndSet(true, false)) {
                            f2cVar.a(a.EnumC0481a.Collapsed);
                        }
                        d3c d3cVar = cVar.m;
                        if (d3cVar != null) {
                            io.bidmachine.rendering.internal.controller.d dVar = (io.bidmachine.rendering.internal.controller.d) d3cVar;
                            mq5.b(dVar.b, "AdPhase - onCollapsed", false, new Object[0]);
                            dVar.x().a.b(EventType.OnCollapse, null, null);
                            Iterator it = dVar.n.iterator();
                            while (it.hasNext()) {
                                try {
                                    objCast3 = v0c.class.cast((v0c) it.next());
                                } catch (Throwable unused) {
                                    objCast3 = null;
                                }
                                if (objCast3 != null) {
                                    gra.a(new m3c(objCast3, 13));
                                }
                            }
                            Iterator it2 = dVar.o.iterator();
                            while (it2.hasNext()) {
                                try {
                                    objCast2 = v0c.class.cast((v0c) it2.next());
                                } catch (Throwable unused2) {
                                    objCast2 = null;
                                }
                                if (objCast2 != null) {
                                    gra.a(new m3c(objCast2, 14));
                                }
                            }
                            Iterator it3 = dVar.p.iterator();
                            while (it3.hasNext()) {
                                try {
                                    objCast = v0c.class.cast((e7c) it3.next());
                                } catch (Throwable unused3) {
                                    objCast = null;
                                }
                                if (objCast != null) {
                                    gra.a(new m3c(objCast, 15));
                                }
                            }
                            try {
                                objCast4 = v0c.class.cast(dVar.x());
                            } catch (Throwable unused4) {
                            }
                            if (objCast4 != null) {
                                gra.a(new m3c(objCast4, 16));
                            }
                        }
                    }
                    if (function1 != null) {
                        function1.invoke();
                    }
                }
            });
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class f extends Lambda implements Function1 {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, String str2, String str3) {
            super(1);
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        public final String a(int i2) {
            if (i2 == 0) {
                return "";
            }
            if (i2 < this.c.length() + this.b.length() + this.a.length()) {
                return ez9.J(ez9.K(Math.min(i2, this.a.length()), ez9.J(this.a).toString())).toString();
            }
            return this.b + this.c + this.a;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdView(Context context, nd ndVar) {
        super(context);
        context.getClass();
        ndVar.getClass();
        this.a = ndVar;
        c cVar = new c("AdView");
        this.b = cVar;
        wj1 wj1Var = new wj1(19);
        wj1Var.b = -1;
        this.c = wj1Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        WatermarkView watermarkView = new WatermarkView(context);
        this.e = watermarkView;
        SdkWatermarkView sdkWatermarkView = new SdkWatermarkView(context);
        sdkWatermarkView.setVisibility(8);
        this.f3231i = new vfb(ndVar.c, ndVar.d, new gz6(this));
        this.k = new io.bidmachine.rendering.internal.c();
        this.l = new CopyOnWriteArrayList();
        addView(new ef(this, context));
        addView(frameLayout, ci2.a());
        addView(sdkWatermarkView, ci2.a());
        addView(watermarkView, ci2.a());
        io.bidmachine.rendering.internal.d dVar = io.bidmachine.rendering.internal.d.f3246i;
        io.bidmachine.rendering.internal.state.a aVar = new io.bidmachine.rendering.internal.state.a(cVar.toString(), dVar);
        this.f = aVar;
        b1c b1cVarI = aVar.i();
        df dfVar = new df();
        dfVar.a = new WeakReference(this);
        this.g = new io.bidmachine.rendering.internal.controller.c(context, ndVar, dfVar);
        d dVar2 = new d(context);
        this.f3230h = dVar2;
        addView(dVar2, ci2.a());
        dVar2.a();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        ib0 ib0Var = ndVar.g;
        this.j = ib0Var != null ? new io.bidmachine.rendering.internal.a(applicationContext, new b(a.a, b1cVarI, dVar), ib0Var) : null;
        wj1 wj1Var2 = ndVar.f3717h;
        if (wj1Var2 == null) {
            sdkWatermarkView.setVisibility(8);
        } else {
            c33 c33Var = d33.b;
            String strValueOf = String.valueOf(d33.k(rv.q0(System.currentTimeMillis(), DurationUnit.MILLISECONDS), DurationUnit.SECONDS));
            sdkWatermarkView.setVisibility(0);
            sdkWatermarkView.setLocation((WatermarkParams$Location) wj1Var2.d);
            sdkWatermarkView.setBaseColor(wj1Var2.b);
            String str = (String) wj1Var2.c;
            strValueOf.getClass();
            sdkWatermarkView.setPayloadProvider(new f(str, strValueOf, ":"));
        }
        this.n = false;
        setBackgroundColor(-16777216);
    }

    public static final void c(AdView adView) {
        io.bidmachine.rendering.internal.state.a aVar = adView.f;
        aVar.o.set(true);
        int i2 = 0;
        boolean zCompareAndSet = aVar.l.compareAndSet(false, true);
        if (zCompareAndSet) {
            aVar.a(io.bidmachine.rendering.internal.state.a.EnumC0481a.Finished);
        }
        if (zCompareAndSet) {
            mq5.b(adView.b, "notifyAdFinished", false, new Object[0]);
            fra.a(new ye(adView, i2));
        }
    }

    public static void f(AdView adView, ao aoVar, Function0 function0) {
        adView.k.c(adView, aoVar, io.bidmachine.rendering.internal.e.a(adView.new e(false, function0)));
    }

    public final void a(m5 m5Var, eb3 eb3Var) {
        if (this.f.f.get()) {
            return;
        }
        int i2 = 1;
        c cVar = this.b;
        if (eb3Var != null) {
            mq5.b(cVar, "notifyViewabilityEvent - %s, error - %s", true, m5Var, eb3Var);
        } else {
            mq5.b(cVar, "notifyViewabilityEvent - %s", false, m5Var);
        }
        fra.a(new be(this, i2, m5Var, eb3Var));
    }

    public final void b(boolean z) {
        AdView adView;
        mq5.b(this.b, "onViewOnScreen (isViewability - %s)", false, Boolean.valueOf(z));
        io.bidmachine.rendering.internal.a aVar = this.j;
        if (aVar != null) {
            adView = this;
            io.bidmachine.rendering.internal.a.g(aVar, this.b, adView, null, null, new xc4(), 12);
        } else {
            adView = this;
        }
        adView.g.e();
        io.bidmachine.rendering.internal.controller.c cVar = adView.g;
        mq5.b(cVar.c, "onShown (isViewability - %s)", false, Boolean.valueOf(z));
        d3c d3cVar = cVar.m;
        int i2 = 1;
        if (d3cVar != null) {
            if (z) {
                f2c f2cVar = cVar.e;
                boolean zCompareAndSet = f2cVar.f2732h.compareAndSet(false, true);
                if (zCompareAndSet) {
                    f2cVar.a(io.bidmachine.rendering.internal.state.a.EnumC0481a.ViewabilityShow);
                }
                if (zCompareAndSet) {
                    cVar.h(d3cVar);
                    cVar.f(null, null);
                    AdView adView2 = (AdView) cVar.b.a.get();
                    if (adView2 != null && adView2.f.h()) {
                        mq5.b(adView2.b, "notifyAdShown", false, new Object[0]);
                        fra.a(new ye(adView2, i2));
                    }
                }
            }
            if (!z && cVar.e.h()) {
                cVar.h(d3cVar);
                cVar.i(d3cVar);
            }
        }
        if (adView.f.d(true)) {
            mq5.b(adView.b, "notifyAdAppeared", false, new Object[0]);
            fra.a(new ye(adView, 3));
        }
    }

    public final void d(eb3 eb3Var) {
        io.bidmachine.rendering.internal.state.a aVar = this.f;
        int i2 = 1;
        boolean zCompareAndSet = aVar.j.compareAndSet(false, true);
        if (zCompareAndSet) {
            aVar.a(io.bidmachine.rendering.internal.state.a.EnumC0481a.FailedToShow);
        }
        if (zCompareAndSet) {
            mq5.b(this.b, "notifyAdFailToShow - %s", true, eb3Var);
            fra.a(new ze(this, eb3Var, i2));
        }
    }

    public final void e() {
        lp.f(getAttachedActivity());
        WeakReference weakReference = this.p;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.p = null;
    }

    public final void g() {
        int i2 = 0;
        mq5.b(this.b, "destroy", false, new Object[0]);
        if (this.f.d.get() && !this.f.e.get()) {
            j(new eb3("Ad closed before the content commit visible"));
        }
        this.l.clear();
        this.k.e();
        io.bidmachine.rendering.internal.a aVar = this.j;
        if (aVar != null) {
            aVar.i();
        }
        this.adViewListener = null;
        wj1 wj1Var = this.c;
        WeakReference weakReference = (WeakReference) wj1Var.c;
        if (weakReference != null) {
            weakReference.clear();
        }
        wj1Var.c = null;
        wj1Var.d = null;
        wj1Var.b = -1;
        io.bidmachine.rendering.internal.controller.c cVar = this.g;
        mq5.b(cVar.c, "destroy", false, new Object[0]);
        cVar.k.e();
        d3c d3cVar = cVar.m;
        if (d3cVar != null) {
            cVar.d(d3cVar);
        }
        for (d3c d3cVar2 : cVar.f) {
            d3cVar2.getClass();
            cVar.d(d3cVar2);
        }
        cVar.f.clear();
        io.bidmachine.rendering.internal.view.f fVar = cVar.l;
        if (fVar != null) {
            fVar.d = null;
            fVar.b.s();
            gra.a(new k3c(fVar, i2));
        }
        cVar.l = null;
        Function0 function0 = io.bidmachine.rendering.a.d;
        if (function0 != null) {
            ((io.bidmachine.util.cache.a) function0.invoke()).k(cVar.c);
        }
        cVar.e.f();
        this.f3231i.a();
        fra.a(new bf(this, 1));
        this.f.f();
        e();
    }

    @Nullable
    public final hf getAdViewListener() {
        return this.adViewListener;
    }

    @Nullable
    public final Activity getAttachedActivity() {
        WeakReference weakReference = this.p;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    @Nullable
    public final Orientation getRequiredOrientation() {
        return this.g.o;
    }

    public final void h() {
        AdView adView;
        if (this.f.b()) {
            io.bidmachine.rendering.internal.a aVar = this.j;
            if (aVar != null) {
                adView = this;
                io.bidmachine.rendering.internal.a.g(aVar, this.b, adView, null, null, null, 60);
            } else {
                adView = this;
            }
            io.bidmachine.rendering.internal.controller.c cVar = adView.g;
            ConcurrentLinkedQueue concurrentLinkedQueue = cVar.f;
            nd ndVar = cVar.a;
            f2c f2cVar = cVar.e;
            df dfVar = cVar.b;
            mq5.b(cVar.c, "load (cacheType - %s)", false, ndVar.a);
            LinkedList<od> linkedList = ndVar.b;
            if (linkedList.isEmpty()) {
                dfVar.b(cVar, new eb3("Ad phase queue is empty"));
                return;
            }
            if (f2cVar.e()) {
                dfVar.a(cVar);
                return;
            }
            if (f2cVar.b()) {
                for (od odVar : linkedList) {
                    c cVar2 = new c("AdPhaseController");
                    concurrentLinkedQueue.add(new io.bidmachine.rendering.internal.controller.d(cVar.d, odVar, cVar.c, cVar2, new io.bidmachine.rendering.internal.state.a(cVar2.toString(), io.bidmachine.rendering.internal.d.f3246i), new io.bidmachine.rendering.internal.controller.a(cVar)));
                }
                cVar.g.addAll(concurrentLinkedQueue);
                int i2 = r0c.a[ndVar.a.ordinal()];
                if (i2 == 1) {
                    cVar.j();
                    return;
                }
                int i3 = 7;
                if (i2 == 2) {
                    gra.a(new af(i3, cVar, ndVar.e));
                    cVar.j();
                } else {
                    if (i2 != 3) {
                        return;
                    }
                    gra.a(new af(i3, cVar, ndVar.e));
                }
            }
        }
    }

    public final void i() {
        if (!this.n || getVisibility() != 0) {
            vfb vfbVar = this.f3231i;
            io.bidmachine.util.viewabilitytracker.a aVar = vfbVar.b;
            if (aVar != null) {
                aVar.b();
            }
            vfbVar.c.b();
            vfbVar.e.set(false);
        }
        io.bidmachine.rendering.internal.controller.c cVar = this.g;
        mq5.b(cVar.c, "performHide", false, new Object[0]);
        d3c d3cVar = cVar.m;
        if (d3cVar != null) {
            ((io.bidmachine.rendering.internal.controller.d) d3cVar).o(false);
        }
        io.bidmachine.rendering.internal.view.f fVar = cVar.l;
        if (fVar != null && cVar.j.compareAndSet(true, false)) {
            fVar.b.o(true);
            AdView adView = (AdView) cVar.b.a.get();
            if (adView != null) {
                mq5.b(adView.b, "hidePlaceholder (%s)", false, fVar);
                io.bidmachine.util.e.g(fVar);
            }
        }
        if (this.f.d(false)) {
            mq5.b(this.b, "notifyAdDisappeared", false, new Object[0]);
            fra.a(new ye(this, 5));
        }
    }

    public final void j(eb3 eb3Var) {
        eb3Var.getClass();
        if (this.f.g()) {
            mq5.b(this.b, "onAdCommitVisibleFailed - %s", true, eb3Var);
            this.l.clear();
            ArrayList arrayList = this.a.c.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                m5 m5Var = ((yfb) obj).a;
                if (m5Var.b) {
                    a(m5Var, eb3Var);
                }
            }
            d(eb3Var);
        }
    }

    public final void k() {
        if (this.n && getVisibility() == 0) {
            io.bidmachine.rendering.internal.state.a aVar = this.f;
            aVar.d.set(true);
            aVar.a(io.bidmachine.rendering.internal.state.a.EnumC0481a.ShowInitiated);
            if (!this.o) {
                this.g.e();
                return;
            }
            boolean z = aVar.m.get();
            vfb vfbVar = this.f3231i;
            if (z) {
                if (vfbVar.d.get()) {
                    mq5.b(this.b, "onViewabilityShown", false, new Object[0]);
                    b(true);
                }
                if (vfbVar.e.get()) {
                    b(false);
                }
            }
            vfbVar.getClass();
            io.bidmachine.util.viewabilitytracker.a aVar2 = vfbVar.b;
            if (aVar2 != null) {
                aVar2.a(this);
            }
            vfbVar.c.a(this);
        }
    }

    public final void l(AdActivity adActivity, ao aoVar, Function0 function0) {
        e();
        this.p = new WeakReference(adActivity);
        Orientation requiredOrientation = getRequiredOrientation();
        adActivity.setRequestedOrientation(requiredOrientation != null ? requiredOrientation.getActivityOrientation() : 4);
        lp.g(adActivity);
        io.bidmachine.util.e.h(this);
        if (Build.VERSION.SDK_INT >= 35) {
            Window window = adActivity.getWindow();
            View decorView = window != null ? window.getDecorView() : null;
            if (decorView == null) {
                decorView = this;
            }
            setPadding(0, 0, 0, 0);
            ci2.k(decorView);
        }
        adActivity.setContentView(this, ci2.a());
        lp.a(adActivity);
        io.bidmachine.rendering.internal.c cVar = this.k;
        cVar.a(this);
        if (aoVar != null) {
            cVar.b(this, true, true, aoVar, function0);
        } else if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        mq5.b(this.b, "onAttachedToWindow", false, new Object[0]);
        this.n = true;
        k();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        String str;
        view.getClass();
        super.onVisibilityChanged(view, i2);
        if (i2 == 0) {
            str = "VISIBLE";
        } else if (i2 != 4) {
            str = i2 != 8 ? "unknown" : "GONE";
        } else {
            str = "INVISIBLE";
        }
        mq5.b(this.b, "onVisibilityChanged - %s", false, str);
        if (i2 == 0) {
            k();
        } else {
            i();
        }
    }

    public final void setAdViewListener(@Nullable hf hfVar) {
        this.adViewListener = hfVar;
    }

    public final void setWatermark(@Nullable Drawable drawable) {
        this.e.setWatermark(drawable);
    }

    @Override // android.view.View
    public final String toString() {
        return this.b.toString();
    }
}
