package com.moloco.sdk.publisher;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.moloco.sdk.internal.ilrd.g;
import com.moloco.sdk.internal.publisher.w;
import com.moloco.sdk.internal.services.i;
import com.moloco.sdk.internal.services.init.m;
import com.moloco.sdk.internal.services.k;
import com.moloco.sdk.internal.services.n;
import com.moloco.sdk.internal.services.o;
import com.moloco.sdk.internal.services.p;
import com.moloco.sdk.internal.services.q;
import com.moloco.sdk.internal.services.s;
import com.moloco.sdk.internal.services.u;
import com.moloco.sdk.internal.services.v;
import com.moloco.sdk.internal.services.y;
import com.moloco.sdk.service_locator.h;
import com.moloco.sdk.service_locator.j;
import com.moloco.sdk.service_locator.l;
import defpackage.abc;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rv;
import defpackage.u82;
import io.ktor.client.HttpClientJvmKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ b(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = 0;
        switch (this.a) {
            case 0:
                return Moloco.adCreator_delegate$lambda$9();
            case 1:
                return Moloco.scope_delegate$lambda$10();
            case 2:
                Context contextB = w.b(null);
                com.moloco.sdk.acm.recorder.b.Companion.getClass();
                return new i(contextB, com.moloco.sdk.acm.recorder.a.b());
            case 3:
                return new com.moloco.sdk.internal.services.analytics.a(j.b(), l.a(), (com.moloco.sdk.internal.services.events.c) l.c.getValue());
            case 4:
                return new com.moloco.sdk.internal.services.j((com.moloco.sdk.internal.services.analytics.a) com.moloco.sdk.service_locator.b.a.getValue(), h.b());
            case 5:
                ProcessLifecycleOwner.Companion.getClass();
                return new p(ProcessLifecycleOwner.newInstance.getLifecycle(), (com.moloco.sdk.internal.services.j) com.moloco.sdk.service_locator.b.b.getValue());
            case 6:
                return new com.moloco.sdk.internal.error.b((com.moloco.sdk.internal.services.config.a) com.moloco.sdk.service_locator.c.a.getValue(), new com.facebook.d(h.b(), (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.a) com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.b.a.getValue()));
            case 7:
                return new g(w.b(null));
            case 8:
                return new com.moloco.sdk.internal.services.config.a();
            case 9:
                List listB = kotlin.collections.a.b(new com.moloco.sdk.internal.error.crash.filters.a());
                com.facebook.d dVar = new com.facebook.d(h.b(), (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.a) com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.b.a.getValue());
                com.moloco.sdk.acm.recorder.b.Companion.getClass();
                return new com.moloco.sdk.internal.error.crash.b(new com.facebook.d(listB, dVar, com.moloco.sdk.acm.recorder.a.b()));
            case 10:
                return new s(w.b(null));
            case 11:
                return new q(w.b(null));
            case 12:
                return new u(w.b(null));
            case 13:
                return new com.moloco.sdk.internal.services.f(w.b(null));
            case 14:
                return new y(w.b(null));
            case 15:
                return new v(w.b(null));
            case 16:
                return new k(w.b(null));
            case 17:
                return new m((com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.a) com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.b.a.getValue());
            case 18:
                return new com.moloco.sdk.internal.services.init.e(com.moloco.sdk.service_locator.e.b(), com.moloco.sdk.service_locator.e.a(), (com.moloco.sdk.internal.services.usertracker.b) l.b.getValue(), j.a(), (n) h.c.getValue());
            case 19:
                com.moloco.sdk.internal.services.init.d dVar2 = (com.moloco.sdk.internal.services.init.d) com.moloco.sdk.service_locator.f.d.getValue();
                SharedPreferences sharedPreferences = w.b(null).getSharedPreferences("moloco_sdk_init_cache", 0);
                sharedPreferences.getClass();
                pa2 pa2Var = ow2.a;
                u82 u82Var = u82.b;
                return new com.moloco.sdk.internal.services.init.j(dVar2, new com.moloco.sdk.internal.services.init.f(sharedPreferences, u82Var), abc.b(u82Var.plus(rv.b())));
            case 20:
                return (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j) ((com.moloco.sdk.internal.services.config.a) com.moloco.sdk.service_locator.c.a.getValue()).a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j.class, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.k.a);
            case 21:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j jVarB = com.moloco.sdk.service_locator.g.b();
                Lazy lazy = com.moloco.sdk.service_locator.e.e;
                return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.i(com.moloco.sdk.service_locator.g.b(), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.d((y) lazy.getValue(), com.moloco.sdk.service_locator.b.b(), j.a()), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.c(jVarB, (y) lazy.getValue(), com.moloco.sdk.service_locator.b.b(), j.a()), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.e(w.b(null), 0));
            case 22:
                return new com.moloco.sdk.internal.services.g();
            case 23:
                return new com.moloco.sdk.internal.services.proto.a();
            case 24:
                return new o(w.b(null));
            case 25:
                return new com.moloco.sdk.internal.d();
            case 26:
                Object systemService = w.b(null).getSystemService("activity");
                systemService.getClass();
                return (ActivityManager) systemService;
            case 27:
                return HttpClientJvmKt.a(new com.moloco.sdk.internal.http.a(com.moloco.sdk.service_locator.e.a().a(), com.moloco.sdk.service_locator.e.b().a(), i2));
            case 28:
                return new com.moloco.sdk.internal.services.c(w.b(null), com.moloco.sdk.service_locator.e.b());
            default:
                return new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.g(w.b(null));
        }
    }
}
