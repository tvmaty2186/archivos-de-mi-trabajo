package io.bidmachine.util.network;

import android.os.SystemClock;
import defpackage.c33;
import defpackage.d33;
import defpackage.gf8;
import defpackage.i07;
import defpackage.in7;
import defpackage.lx8;
import defpackage.rv;
import defpackage.tz0;
import defpackage.wj1;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a extends tz0 {
    public final /* synthetic */ i07 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(i07 i07Var) {
        super(0);
        this.c = i07Var;
    }

    @Override // defpackage.tz0
    public final void c() {
        HttpURLConnection httpURLConnectionD;
        wj1 wj1Var;
        final i07 i07Var = this.c;
        AtomicBoolean atomicBoolean = i07Var.n;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        Function0<Unit> function0 = new Function0<Unit>() { // from class: io.bidmachine.util.network.NetworkRequest$sendInternal$finishAction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m803invoke() {
                i07 i07Var2 = i07Var;
                if (i07Var2.k == null) {
                    c33 c33Var = d33.b;
                    i07Var2.k = new d33(rv.q0(SystemClock.elapsedRealtime() - jElapsedRealtime, DurationUnit.MILLISECONDS));
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m803invoke();
                return Unit.a;
            }
        };
        HttpURLConnection httpURLConnection = null;
        try {
            httpURLConnectionD = i07Var.d(new URL(in7.i(i07Var.a, i07Var.d)));
            try {
                if (!atomicBoolean.get()) {
                    int responseCode = httpURLConnectionD.getResponseCode();
                    if (!atomicBoolean.get()) {
                        if (i07Var.j != null) {
                            URL url = httpURLConnectionD.getURL();
                            url.getClass();
                            wj1Var = new wj1(url, responseCode, httpURLConnectionD.getHeaderFields());
                        } else {
                            wj1Var = null;
                        }
                        if (responseCode == 200) {
                            lx8 lx8Var = i07Var.f2978h;
                            Object objB = lx8Var != null ? lx8Var.b(httpURLConnectionD) : null;
                            function0.invoke();
                            i07Var.c(wj1Var, objB);
                        } else if (responseCode != 204) {
                            function0.invoke();
                            i07.b(i07Var, wj1Var, new IllegalResponseException(responseCode), 1);
                        } else {
                            function0.invoke();
                            i07Var.c(wj1Var, null);
                        }
                    }
                }
                function0.invoke();
                gf8.s(httpURLConnectionD);
            } catch (RequestInDestroyedStateException unused) {
                httpURLConnection = httpURLConnectionD;
                function0.invoke();
                gf8.s(httpURLConnection);
            } catch (Throwable th) {
                th = th;
                try {
                    i07.b(i07Var, null, th, 3);
                } finally {
                    function0.invoke();
                    gf8.s(httpURLConnectionD);
                }
            }
        } catch (RequestInDestroyedStateException unused2) {
        } catch (Throwable th2) {
            th = th2;
            httpURLConnectionD = null;
        }
    }
}
