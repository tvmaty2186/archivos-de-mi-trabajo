package io.bidmachine.rendering.internal.controller;

import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import android.view.ViewParent;
import defpackage.a91;
import defpackage.ae;
import defpackage.ao;
import defpackage.be;
import defpackage.bf;
import defpackage.bs8;
import defpackage.d3c;
import defpackage.df;
import defpackage.eb3;
import defpackage.f2c;
import defpackage.f94;
import defpackage.fra;
import defpackage.h78;
import defpackage.i07;
import defpackage.ig3;
import defpackage.k16;
import defpackage.mq5;
import defpackage.opb;
import defpackage.p53;
import defpackage.ps0;
import defpackage.qyb;
import defpackage.u4c;
import defpackage.u6c;
import defpackage.v0c;
import defpackage.ve9;
import defpackage.wj1;
import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.rendering.ad.view.AdView.e;
import io.bidmachine.rendering.internal.e;
import io.bidmachine.rendering.model.EventType;
import io.bidmachine.util.SystemComponent;
import io.bidmachine.util.network.Method;
import io.bidmachine.util.network.Redirect;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b implements u4c {
    public final Object a;
    public final /* synthetic */ Object b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class e extends Lambda implements Function0 {
        final /* synthetic */ d3c a;
        final /* synthetic */ c b;
        final /* synthetic */ Function0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d3c d3cVar, c cVar, Function0 function0) {
            super(0);
            this.a = d3cVar;
            this.b = cVar;
            this.c = function0;
        }

        public final void a() {
            try {
                d3c d3cVar = this.a;
                if (d3cVar != null) {
                    ((d) d3cVar).o(true);
                }
                AdView adView = (AdView) this.b.b.a.get();
                if (adView != null) {
                    AdView.c(adView);
                }
            } finally {
                Function0 function0 = this.c;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class f extends Lambda implements Function0 {
        final /* synthetic */ d3c a;
        final /* synthetic */ c b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(d3c d3cVar, c cVar) {
            super(0);
            this.a = d3cVar;
            this.b = cVar;
        }

        public final void a() {
            ((d) this.a).o(true);
            c cVar = this.b;
            d3c d3cVar = this.a;
            cVar.getClass();
            d3cVar.getClass();
            mq5.b(cVar.c, "removeAndDestroyAdPhaseController (%s)", false, d3cVar);
            cVar.f.remove(d3cVar);
            cVar.d(d3cVar);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class g extends Lambda implements Function0 {
        final /* synthetic */ c a;
        final /* synthetic */ Function0 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(c cVar, Function0 function0) {
            super(0);
            this.a = cVar;
            this.b = function0;
        }

        public final void a() {
            AdView adView = (AdView) this.a.b.a.get();
            if (adView != null) {
                eb3 eb3Var = new eb3("Ad loading timeout after display");
                int i2 = AdView.q;
                adView.d(eb3Var);
                AdView.c(adView);
            }
            this.b.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class h extends Lambda implements Function0 {
        final /* synthetic */ io.bidmachine.rendering.internal.view.f a;
        final /* synthetic */ c b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(io.bidmachine.rendering.internal.view.f fVar, c cVar) {
            super(0);
            this.a = fVar;
            this.b = cVar;
        }

        public final void a() {
            this.a.b.o(true);
            df dfVar = this.b.b;
            io.bidmachine.rendering.internal.view.f fVar = this.a;
            fVar.getClass();
            AdView adView = (AdView) dfVar.a.get();
            if (adView != null) {
                mq5.b(adView.b, "removePlaceholder (%s)", false, fVar);
                fra.a(new bf(fVar, 0));
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class i extends Lambda implements Function0 {
        final /* synthetic */ c a;
        final /* synthetic */ d3c b;
        final /* synthetic */ Function0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(c cVar, d3c d3cVar, Function0 function0) {
            super(0);
            this.a = cVar;
            this.b = d3cVar;
            this.c = function0;
        }

        public final void a() {
            try {
                c cVar = this.a;
                d3c d3cVar = this.b;
                cVar.getClass();
                d dVar = (d) d3cVar;
                dVar.n();
                cVar.i(dVar);
            } finally {
                Function0 function0 = this.c;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    public b(d dVar, Context context) {
        context.getClass();
        this.b = dVar;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
    }

    @Override // defpackage.u4c
    public void a() {
        AdView adView = (AdView) ((df) this.a).a.get();
        if (adView != null) {
            adView.f3230h.b();
        }
    }

    @Override // defpackage.u4c
    public void b(final ao aoVar, final Function0 function0) {
        Unit unit;
        c cVar = (c) this.b;
        cVar.getClass();
        f2c f2cVar = cVar.e;
        boolean zCompareAndSet = f2cVar.p.compareAndSet(false, true);
        if (zCompareAndSet) {
            f2cVar.a(io.bidmachine.rendering.internal.state.a.EnumC0481a.Expanded);
        }
        if (!zCompareAndSet) {
            function0.invoke();
            return;
        }
        final AdView adView = (AdView) cVar.b.a.get();
        if (adView != null) {
            int i2 = AdView.q;
            fra.a(new u6c() { // from class: io.bidmachine.rendering.ad.view.a
                @Override // defpackage.h49
                public final void p() {
                    ao aoVar2 = aoVar;
                    Function0 function1 = function0;
                    int i3 = AdView.q;
                    AdView adView2 = adView;
                    wj1 wj1Var = adView2.c;
                    wj1Var.getClass();
                    ViewParent parent = adView2.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        wj1Var.c = new WeakReference(viewGroup);
                        wj1Var.d = adView2.getLayoutParams();
                        wj1Var.b = viewGroup.indexOfChild(adView2);
                    }
                    WeakHashMap weakHashMap = ig3.a;
                    try {
                        try {
                            String string = adView2.b.toString();
                            ig3.a.put(adView2, new qyb(string, aoVar2, function1));
                            Context context = adView2.getContext();
                            Context context2 = adView2.getContext();
                            context2.getClass();
                            Intent intentB = f94.b(context2, ExpandActivity.class);
                            intentB.putExtra("ad_view_tag", string);
                            context.startActivity(intentB);
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        ig3.a.remove(adView2);
                        adView2.k.c(adView2, null, e.a(adView2.new e(true, function1)));
                        Unit unit2 = Unit.a;
                    }
                }
            });
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            function0.invoke();
        }
    }

    @Override // defpackage.u4c
    public void c(ao aoVar, Function0 function0) {
        Unit unit;
        c cVar = (c) this.b;
        cVar.getClass();
        f2c f2cVar = cVar.e;
        boolean zCompareAndSet = f2cVar.p.compareAndSet(true, false);
        if (zCompareAndSet) {
            f2cVar.a(io.bidmachine.rendering.internal.state.a.EnumC0481a.Collapsed);
        }
        if (!zCompareAndSet) {
            function0.invoke();
            return;
        }
        AdView adView = (AdView) cVar.b.a.get();
        if (adView != null) {
            AdView.f(adView, aoVar, function0);
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            function0.invoke();
        }
    }

    @Override // defpackage.u4c
    public void d(ao aoVar, Function0 function0) {
        c cVar = (c) this.b;
        if (((d3c) cVar.f.peek()) == null) {
            e(aoVar, function0);
        } else {
            cVar.c(aoVar);
            cVar.f(aoVar, function0);
        }
    }

    @Override // defpackage.u4c
    public void e(ao aoVar, Function0 function0) {
        c cVar = (c) this.b;
        d3c d3cVar = cVar.m;
        Function0 function0A = io.bidmachine.rendering.internal.e.a(new e(d3cVar, cVar, function0));
        if (d3cVar == null) {
            function0A.invoke();
        } else {
            cVar.k.f(((d) d3cVar).v().c, aoVar, function0A);
        }
    }

    @Override // defpackage.u4c
    public void f(ps0 ps0Var) {
        ((c) this.b).a(ps0Var);
    }

    @Override // defpackage.u4c
    public void g(SystemComponent systemComponent, a91 a91Var) {
        AdView adView = (AdView) ((df) this.a).a.get();
        if (adView != null) {
            io.bidmachine.rendering.internal.state.a aVar = adView.f;
            if (aVar.k.compareAndSet(false, true)) {
                aVar.a(io.bidmachine.rendering.internal.state.a.EnumC0481a.Clicked);
            }
            mq5.b(adView.b, "notifyAdClicked", false, new Object[0]);
            fra.a(new be(adView, 2, systemComponent, a91Var));
        }
    }

    @Override // defpackage.u4c
    public void h(h78 h78Var) {
        AdView adView = (AdView) ((df) this.a).a.get();
        if (adView != null) {
            mq5.b(adView.b, "onOpenPrivacySheet", false, new Object[0]);
            fra.a(new ae(2, adView, h78Var));
        }
    }

    public void i(String str, p53 p53Var, ao aoVar, Function0 function0) {
        str.getClass();
        d dVar = (d) this.b;
        CopyOnWriteArrayList copyOnWriteArrayList = dVar.n;
        v0c v0cVarB = d.b(str, copyOnWriteArrayList);
        if (v0cVarB == null) {
            copyOnWriteArrayList = dVar.o;
            v0cVarB = d.b(str, copyOnWriteArrayList);
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = copyOnWriteArrayList;
        v0c v0cVar = v0cVarB;
        if (v0cVar == null) {
            function0.invoke();
        } else {
            dVar.v().a(v0cVar, copyOnWriteArrayList2, p53Var, aoVar, new f$j(dVar.x().a), function0);
        }
    }

    public void j(String str, EventType eventType, String str2, List list, String str3, k16 k16Var) {
        str.getClass();
        eventType.getClass();
        list.getClass();
        str3.getClass();
        if (io.bidmachine.rendering.a.c == null) {
            mq5.b(((d) this.b).b, "Can't request PermissionRequest. NetworkRequestBuilder is null", true, new Object[0]);
            k16Var.invoke(null);
        } else {
            Method method = Method.Post;
            method.getClass();
            new i07(str3, method, new HashMap(), new HashMap(), Redirect.Manual, null, new ve9(eventType, str, str2, list), new bs8(4), new opb(k16Var, 4), null).e(i07.u);
        }
    }

    public b(c cVar, df dfVar) {
        this.b = cVar;
        this.a = dfVar;
    }

    @Override // defpackage.u4c
    public void d() {
        AdView adView = (AdView) ((df) this.a).a.get();
        if (adView != null) {
            int i2 = AdView.q;
            adView.f3230h.a();
        }
    }

    @Override // defpackage.u4c
    public void e() {
        AdView adView = (AdView) ((df) this.a).a.get();
        if (adView != null) {
            int i2 = AdView.q;
            adView.f3230h.a();
        }
    }

    @Override // defpackage.u4c
    public void b() {
        AdView adView = (AdView) ((df) this.a).a.get();
        if (adView != null) {
            adView.f3230h.b();
        }
    }
}
