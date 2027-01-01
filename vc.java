package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Trace;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.concurrent.futures.b;
import com.applovin.impl.c3;
import com.applovin.impl.f1;
import com.applovin.impl.g3;
import com.applovin.impl.l6;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.r2;
import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAd;
import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.client.Client;
import com.crazymaple.im.internal.protocol.Protocol;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.ad.backup.a;
import com.vungle.ads.internal.ui.view.n;
import com.vungle.ads.internal.ui.z;
import io.adjoe.core.net.cf;
import io.adjoe.core.net.g;
import io.adjoe.core.net.p;
import io.adjoe.core.net.v5;
import io.adjoe.protection.core.f;
import io.adjoe.protection.core.h;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.custom.PlaytimeCampaignListener;
import io.adjoe.sdk.internal.j;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.iab.mraid.MraidPlacementType;
import io.bidmachine.iab.mraid.MraidView;
import io.bidmachine.iab.mraid.d;
import io.bidmachine.protobuf.InitRequest;
import io.bidmachine.protobuf.sdk.MaskedSignals;
import io.bidmachine.t;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vc(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v17, types: [T, java.lang.String] */
    @Override // java.lang.Runnable
    public final void run() throws IOException {
        switch (this.a) {
            case 0:
                xc xcVar = (xc) this.b;
                Function0 function0 = (Function0) this.c;
                Function0 function1 = (Function0) this.d;
                Function0 function2 = (Function0) this.e;
                AdReportInfo adReportInfo = (AdReportInfo) this.f;
                xcVar.b = null;
                ArrayList arrayList = a.a;
                if (!a.c()) {
                    a.b();
                    function1.invoke();
                    return;
                } else {
                    if (function0 != null && !((Boolean) function0.invoke()).booleanValue()) {
                        function1.invoke();
                        return;
                    }
                    function2.invoke();
                    if (adReportInfo != null) {
                        adReportInfo.setAdName("pocket");
                    }
                    a.d(adReportInfo, null);
                    return;
                }
            case 1:
                Client client = (Client) this.b;
                Protocol.Command command = (Protocol.Command) this.c;
                Throwable th = (Throwable) this.d;
                String str = (String) this.e;
                ResultCallback resultCallback = (ResultCallback) this.f;
                Client.Companion companion = Client.INSTANCE;
                str.getClass();
                resultCallback.getClass();
                client.a(command);
                th.getClass();
                for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                    if (cause instanceof TimeoutException) {
                        client.k(str, th, null);
                        break;
                    }
                }
                resultCallback.onFail(th);
                return;
            case 2:
                ((EventServiceImpl) this.b).b((String) this.c, (Map) this.d, (Map) this.e, (Map) this.f);
                return;
            case 3:
                ((MediationServiceImpl) this.b).a((g3) this.c, (Map) this.d, (Map) this.e, (Activity) this.f);
                return;
            case 4:
                ip6 ip6Var = (ip6) this.b;
                ora oraVar = (rra) this.c;
                ap6 ap6Var = (ap6) this.d;
                Context context = (Context) this.e;
                String str2 = (String) this.f;
                oraVar.getClass();
                context.getClass();
                str2.getClass();
                try {
                    lp6 lp6Var = new lp6(MraidPlacementType.INLINE);
                    lp6Var.b = ip6Var.v;
                    lp6Var.k = ip6Var.w;
                    oraVar.getClass();
                    iy4 iy4Var = new iy4();
                    iy4Var.a = oraVar;
                    lp6Var.e = iy4Var;
                    lp6Var.f = ap6Var.c;
                    lp6Var.r = ip6Var.U(oraVar);
                    MraidView mraidView = new MraidView(context, lp6Var);
                    ap6Var.b = mraidView;
                    mraidView.p(str2);
                    return;
                } catch (Throwable th2) {
                    az5.i(th2);
                    ((AdProcessCallback) ((ve) oraVar).b).processLoadFail(eb0.e("Exception loading MRAID banner object", th2));
                    return;
                }
            case 5:
                cp6 cp6Var = (cp6) this.b;
                ip6 ip6Var2 = (ip6) this.c;
                Context context2 = (Context) this.d;
                tra traVar = (tra) this.e;
                String str3 = (String) this.f;
                context2.getClass();
                traVar.getClass();
                str3.getClass();
                try {
                    d dVar = new d();
                    lp6 lp6Var2 = new lp6(MraidPlacementType.INTERSTITIAL);
                    lp6Var2.b = ip6Var2.v;
                    lp6Var2.k = ip6Var2.w;
                    lp6Var2.l = ip6Var2.x;
                    lp6Var2.n = ip6Var2.t;
                    dVar.f = new i93(context2, traVar, cp6Var.c);
                    lp6Var2.o = ip6Var2.y;
                    lp6Var2.p = ip6Var2.z;
                    lp6Var2.m = ip6Var2.B;
                    lp6Var2.d = ip6Var2.A;
                    lp6Var2.g = ip6Var2.C;
                    lp6Var2.f3587h = ip6Var2.D;
                    lp6Var2.j = ip6Var2.E;
                    lp6Var2.f = cp6Var.c;
                    lp6Var2.q = true;
                    lp6Var2.r = ip6Var2.U(traVar);
                    lp6Var2.e = dVar.d;
                    MraidView mraidView2 = new MraidView(context2, lp6Var2);
                    dVar.e = mraidView2;
                    cp6Var.b = dVar;
                    mraidView2.p(str3);
                    return;
                } catch (Throwable th3) {
                    az5.i(th3);
                    ((AdProcessCallback) ((ve) traVar).b).processLoadFail(eb0.e("Exception loading MRAID fullscreen object", th3));
                    return;
                }
            case 6:
                URL url = (URL) this.b;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.c;
                String str4 = (String) this.d;
                ReentrantLock reentrantLock = (ReentrantLock) this.e;
                Condition condition = (Condition) this.f;
                str4.getClass();
                URLConnection uRLConnectionOpenConnection = url.openConnection();
                uRLConnectionOpenConnection.getClass();
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                try {
                    try {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        inputStream.getClass();
                        String strG = ki1.G(new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192));
                        httpURLConnection.getInputStream().close();
                        ref$ObjectRef.element = new JSONObject(strG).optString(str4);
                        httpURLConnection.disconnect();
                        reentrantLock.lock();
                        try {
                            condition.signal();
                            Unit unit = Unit.a;
                        } finally {
                            reentrantLock.unlock();
                        }
                        break;
                    } catch (Exception e) {
                        e.getMessage();
                        httpURLConnection.disconnect();
                        reentrantLock.lock();
                        try {
                            condition.signal();
                            Unit unit2 = Unit.a;
                        } finally {
                            reentrantLock.unlock();
                        }
                        break;
                    }
                    return;
                } catch (Throwable th4) {
                    httpURLConnection.disconnect();
                    reentrantLock.lock();
                    try {
                        condition.signal();
                        Unit unit3 = Unit.a;
                        throw th4;
                    } finally {
                        reentrantLock.unlock();
                    }
                }
            case 7:
                xj6 xj6Var = (xj6) this.b;
                String str5 = (String) this.d;
                Function0 function3 = (Function0) this.c;
                mr6 mr6Var = (mr6) this.e;
                b bVar = (b) this.f;
                xj6Var.getClass();
                boolean zV = rv.V();
                if (zV) {
                    try {
                        Trace.beginSection(rv.r0(str5));
                    } catch (Throwable th5) {
                        if (zV) {
                            Trace.endSection();
                        }
                        throw th5;
                    }
                }
                try {
                    function3.invoke();
                    tg7 tg7Var = xj6.j;
                    mr6Var.postValue(tg7Var);
                    bVar.a(tg7Var);
                    break;
                } catch (Throwable th6) {
                    mr6Var.postValue(new sg7(th6));
                    bVar.b(th6);
                }
                Unit unit4 = Unit.a;
                if (zV) {
                    Trace.endSection();
                    return;
                }
                return;
            case 8:
                ((io.adjoe.protection.core.b) this.b).a((h) this.c, (io.adjoe.protection.core.a) this.d, (io.adjoe.protection.core.a) this.e, (f) this.f);
                return;
            case 9:
                ((f1) this.b).a((View) this.c, (FrameLayout) this.d, (ViewTreeObserver) this.e, (c4c) this.f);
                return;
            case 10:
                ((io.adjoe.core.net.h) this.b).a((v5) this.c, (g) this.d, (g) this.e, (p) this.f);
                return;
            case 11:
                j.a((Context) this.b, (PlaytimeOptions) this.d, (Function0) this.c, (PlaytimeCampaignListener) this.e, (cf) this.f);
                return;
            case 12:
                ((l6) this.b).a((String) this.c, (c3) this.d, (Activity) this.e, (MaxAdFormat) this.f);
                return;
            case 13:
                ((r2) this.b).a((qr5) this.c, (AppLovinAd) this.d, (ViewGroup) this.e, (Activity) this.f);
                return;
            case 14:
                w6c w6cVar = (w6c) this.b;
                InitRequest.Builder builder = (InitRequest.Builder) this.c;
                MaskedSignals.Builder builder2 = (MaskedSignals.Builder) this.d;
                io.bidmachine.internal.j jVar = (io.bidmachine.internal.j) this.e;
                t tVar = (t) this.f;
                ih.b(w6cVar.a);
                builder.setIfa("00000000-0000-0000-0000-000000000000");
                builder2.setIfa(jr0.Y(jVar.a(tv.S(ih.a(w6cVar.a)))));
                String str6 = (String) tVar.n.a;
                if (TextUtils.isEmpty(str6)) {
                    return;
                }
                builder2.setIfv(jr0.Y(jVar.a(tv.S(str6))));
                return;
            default:
                z.a((n) this.b, (String) this.c, (z) this.d, (WebView) this.e, (Uri) this.f);
                return;
        }
    }

    public /* synthetic */ vc(Object obj, Object obj2, Function0 function0, Object obj3, Object obj4, int i2) {
        this.a = i2;
        this.b = obj;
        this.d = obj2;
        this.c = function0;
        this.e = obj3;
        this.f = obj4;
    }
}
