package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.RendererConfiguration;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.measurer.VastAdMeasurer;
import io.bidmachine.iab.vast.VideoType;
import io.bidmachine.iab.vast.activity.VastActivity;
import io.bidmachine.iab.vast.activity.VastView;
import io.bidmachine.internal.P;
import io.bidmachine.internal.q;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class pza extends sra {
    public final VideoType a;
    public P b;
    public q c;
    public yza d;
    public qza e;
    public rza f;
    public VastView g;

    public pza(VideoType videoType) {
        videoType.getClass();
        this.a = videoType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.nra
    public final void b(ContextProvider contextProvider, ora oraVar, pra praVar, ld ldVar, NetworkAdUnit networkAdUnit) {
        NetworkInfo activeNetworkInfo;
        tra traVar = (tra) oraVar;
        contextProvider.getClass();
        traVar.getClass();
        ((ura) praVar).getClass();
        ldVar.getClass();
        networkAdUnit.getClass();
        String strP = ldVar.p("creativeAdm");
        CacheControl cacheControl = cr4.a;
        CacheControl cacheControlA = cr4.a(ldVar.k("cacheControl", null));
        Float fC = ((fo4) ldVar.b).C(ldVar.k("placeholderTimeoutSec", Float.valueOf(0.0f)));
        float fFloatValue = fC != null ? fC.floatValue() : 0.0f;
        int i2 = ldVar.i("skipOffset");
        int i3 = ldVar.i("companionSkipOffset");
        boolean zG = ldVar.g("useNativeClose", false);
        boolean z = ldVar.g("omsdk_enabled", true) && t6c.b.get();
        if (strP == null || strP.length() == 0) {
            ((AdProcessCallback) ((ve) traVar).b).processLoadFail(eb0.d("creativeAdm"));
            return;
        }
        if (z) {
            this.b = new P();
            this.c = new q();
        }
        Context applicationContext = contextProvider.getApplicationContext();
        applicationContext.getClass();
        this.e = new qza(traVar);
        this.g = new VastView(applicationContext, null);
        yza yzaVar = new yza();
        yzaVar.b = cacheControlA;
        yzaVar.f4674h = fFloatValue;
        yzaVar.f4675i = Float.valueOf(i2);
        yzaVar.j = i3;
        yzaVar.k = zG;
        yzaVar.g = this.b;
        this.d = yzaVar;
        qza qzaVar = this.e;
        uza.a("VastRequest", "loadVideoWithData\n%s", strP);
        yzaVar.d = null;
        Handler handler = sya.a;
        bi1.a("Testing connectivity:", new Object[0]);
        ConnectivityManager connectivityManager = (ConnectivityManager) applicationContext.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) {
            bi1.a("No Internet connection", new Object[0]);
            yzaVar.b(yq4.c, qzaVar);
            return;
        }
        bi1.a("Connected to Internet", new Object[0]);
        try {
            new wza(yzaVar, applicationContext, strP, qzaVar).start();
        } catch (Exception e) {
            uza.c("VastRequest", e);
            yzaVar.b(yq4.b("Exception during creating background thread", e), qzaVar);
        }
    }

    @Override // defpackage.nra
    public final void c() {
        Unit unit;
        this.e = null;
        this.f = null;
        P p = this.b;
        if (p != null) {
            p.a();
        }
        this.b = null;
        q qVar = this.c;
        if (qVar != null) {
            qVar.destroy(new rz9(this, 16));
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            VastView vastView = this.g;
            if (vastView != null) {
                vastView.t();
            }
            this.g = null;
        }
        this.c = null;
        if (this.d != null) {
            this.d = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sra
    public final void f(ContextProvider contextProvider, tra traVar, RendererConfiguration rendererConfiguration) {
        contextProvider.getClass();
        traVar.getClass();
        yza yzaVar = this.d;
        if (yzaVar == null || !yzaVar.t.get() || (yzaVar.b == CacheControl.FullLoad && !yzaVar.f())) {
            ((AdProcessCallback) ((ve) traVar).b).processShowFail(eb0.c("VAST fullscreen object is null or can not find video file"));
            return;
        }
        this.f = new rza(traVar, this.b, this.c);
        Context context = contextProvider.getContext();
        VideoType videoType = this.a;
        rza rzaVar = this.f;
        VastView vastView = this.g;
        P p = this.b;
        q qVar = this.c;
        uza.a("VastRequest", "display", new Object[0]);
        yzaVar.u.set(true);
        if (yzaVar.d == null) {
            yq4 yq4VarA = yq4.a("VastAd is null during display VastActivity");
            uza.a("VastRequest", "sendShowFailed - %s", yq4VarA);
            sya.g(new y7a(yzaVar, rzaVar, yq4VarA));
            return;
        }
        yzaVar.e = videoType;
        yzaVar.l = context.getResources().getConfiguration().orientation;
        VastAdMeasurer vastAdMeasurer = yzaVar.g;
        yq4 yq4VarB = null;
        try {
            WeakHashMap weakHashMap = zza.a;
            synchronized (zza.class) {
                zza.a.put(yzaVar, Boolean.TRUE);
            }
            Intent intent = new Intent(context, (Class<?>) VastActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            intent.putExtra("vast_request_id", yzaVar.a);
            if (rzaVar != null) {
                VastActivity.f3171i.put(yzaVar.a, new WeakReference(rzaVar));
            }
            if (vastView != null) {
                VastActivity.j.put(yzaVar.a, new WeakReference(vastView));
            }
            if (p != null) {
                VastActivity.k = new WeakReference(p);
            } else {
                VastActivity.k = null;
            }
            if (vastAdMeasurer != null) {
                VastActivity.l = new WeakReference(vastAdMeasurer);
            } else {
                VastActivity.l = null;
            }
            if (qVar != null) {
                VastActivity.m = new WeakReference(qVar);
            } else {
                VastActivity.m = null;
            }
            context.startActivity(intent);
        } catch (Throwable th) {
            uza.c("VastActivity", th);
            VastActivity.f3171i.remove(yzaVar.a);
            VastActivity.j.remove(yzaVar.a);
            VastActivity.k = null;
            VastActivity.l = null;
            VastActivity.m = null;
            yq4VarB = yq4.b("Exception during displaying VastActivity", th);
        }
        if (yq4VarB != null) {
            uza.a("VastRequest", "sendShowFailed - %s", yq4VarB);
            sya.g(new y7a(yzaVar, rzaVar, yq4VarB));
        }
    }
}
