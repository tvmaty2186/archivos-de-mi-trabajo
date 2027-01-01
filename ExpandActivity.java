package io.bidmachine.rendering.ad.view;

import android.os.Bundle;
import defpackage.ao;
import defpackage.d3c;
import defpackage.e7c;
import defpackage.f2c;
import defpackage.gra;
import defpackage.ig3;
import defpackage.lp;
import defpackage.m3c;
import defpackage.mq5;
import defpackage.qyb;
import defpackage.u4c;
import defpackage.v0c;
import io.bidmachine.rendering.ad.view.AdView.e;
import io.bidmachine.rendering.internal.AdActivity;
import io.bidmachine.rendering.internal.controller.c;
import io.bidmachine.rendering.internal.controller.d;
import io.bidmachine.rendering.internal.e;
import io.bidmachine.rendering.model.EventType;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/bidmachine/rendering/ad/view/ExpandActivity;", "Lio/bidmachine/rendering/internal/AdActivity;", "<init>", "()V", "bidmachine-android-sdk_bb_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ExpandActivity extends AdActivity {
    public AdView b;

    @Override // io.bidmachine.rendering.internal.AdActivity
    public final void a() {
        AdView adView = this.b;
        if (adView == null || adView.f.f.get()) {
            lp.f(this);
            if (adView != null) {
                adView.k.c(adView, null, e.a(adView.new e(false, null)));
            }
        }
    }

    @Override // io.bidmachine.rendering.internal.AdActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object objCast;
        Object next;
        Object objCast2;
        Object objCast3;
        Object objCast4;
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("ad_view_tag");
        if (stringExtra == null || stringExtra.length() == 0) {
            lp.f(this);
            return;
        }
        Iterator it = ig3.a.entrySet().iterator();
        do {
            objCast = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.b(((qyb) ((Map.Entry) next).getValue()).a, stringExtra));
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            lp.f(this);
            return;
        }
        qyb qybVar = (qyb) entry.getValue();
        ao aoVar = qybVar.b;
        Function0 function0 = qybVar.c;
        AdView adView = (AdView) entry.getKey();
        if (adView.f.f.get()) {
            lp.f(this);
            adView.k.c(adView, null, io.bidmachine.rendering.internal.e.a(adView.new e(true, function0)));
            return;
        }
        this.b = adView;
        adView.l(this, aoVar, function0);
        io.bidmachine.rendering.internal.state.a aVar = adView.f;
        boolean zCompareAndSet = aVar.p.compareAndSet(false, true);
        if (zCompareAndSet) {
            aVar.a(io.bidmachine.rendering.internal.state.a.EnumC0481a.Expanded);
        }
        if (zCompareAndSet) {
            c cVar = adView.g;
            mq5.b(cVar.c, "onExpanded", false, new Object[0]);
            f2c f2cVar = cVar.e;
            if (f2cVar.p.compareAndSet(false, true)) {
                f2cVar.a(io.bidmachine.rendering.internal.state.a.EnumC0481a.Expanded);
            }
            d3c d3cVar = cVar.m;
            if (d3cVar != null) {
                d dVar = (d) d3cVar;
                mq5.b(dVar.b, "AdPhase - onExpanded", false, new Object[0]);
                dVar.x().a.b(EventType.OnExpand, null, null);
                Iterator it2 = dVar.n.iterator();
                while (it2.hasNext()) {
                    try {
                        objCast4 = v0c.class.cast((v0c) it2.next());
                    } catch (Throwable unused) {
                        objCast4 = null;
                    }
                    if (objCast4 != null) {
                        gra.a(new m3c(objCast4, 17));
                    }
                }
                Iterator it3 = dVar.o.iterator();
                while (it3.hasNext()) {
                    try {
                        objCast3 = v0c.class.cast((v0c) it3.next());
                    } catch (Throwable unused2) {
                        objCast3 = null;
                    }
                    if (objCast3 != null) {
                        gra.a(new m3c(objCast3, 18));
                    }
                }
                Iterator it4 = dVar.p.iterator();
                while (it4.hasNext()) {
                    try {
                        objCast2 = v0c.class.cast((e7c) it4.next());
                    } catch (Throwable unused3) {
                        objCast2 = null;
                    }
                    if (objCast2 != null) {
                        gra.a(new m3c(objCast2, 19));
                    }
                }
                try {
                    objCast = v0c.class.cast(dVar.x());
                } catch (Throwable unused4) {
                }
                if (objCast != null) {
                    gra.a(new m3c(objCast, 20));
                }
                u4c u4cVar = dVar.w;
                if (u4cVar != null) {
                    u4cVar.e();
                }
            }
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (isChangingConfigurations()) {
            return;
        }
        AdView adView = this.b;
        if (adView != null) {
            ig3.a.remove(adView);
            adView.k.c(adView, null, io.bidmachine.rendering.internal.e.a(adView.new e(false, null)));
        }
        this.b = null;
    }
}
