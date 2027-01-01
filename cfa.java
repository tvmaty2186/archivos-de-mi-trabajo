package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.IInterface;
import android.util.Log;
import android.view.Menu;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.viewpager.widget.ViewPager;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.b;
import com.google.android.gms.measurement.internal.zzq;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.iab.omid.library.appodeal.Omid;
import com.iab.omid.library.appodeal.adsession.Partner;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.BuildConfig;
import io.bidmachine.TrackEventType;
import io.bidmachine.v;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class cfa implements Runnable {
    public final /* synthetic */ int a;
    public Object b;

    public cfa(w6c w6cVar) {
        this.a = 10;
        this.b = new WeakReference(w6cVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iDelete;
        int i2 = 2;
        int i3 = 4;
        switch (this.a) {
            case 0:
                dfa dfaVar = (dfa) this.b;
                Window.Callback callback = dfaVar.b;
                Menu menuP = dfaVar.p();
                hh6 hh6Var = menuP instanceof hh6 ? (hh6) menuP : null;
                if (hh6Var != null) {
                    hh6Var.B();
                }
                try {
                    menuP.clear();
                    if (!callback.onCreatePanelMenu(0, menuP) || !callback.onPreparePanel(0, null, menuP)) {
                        menuP.clear();
                    }
                    if (hh6Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (hh6Var != null) {
                        hh6Var.A();
                    }
                }
                break;
            case 1:
                qza qzaVar = (qza) this.b;
                qzaVar.getClass();
                ((AdProcessCallback) ((d44) ((tra) qzaVar.a)).b).processLoadSuccess();
                return;
            case 2:
                i0b i0bVar = (i0b) this.b;
                i0bVar.a(i0bVar.d);
                return;
            case 3:
                synchronized (this) {
                    ((w7b) this.b).b = false;
                    break;
                }
                while (true) {
                    Reference referencePoll = w7b.o.poll();
                    if (referencePoll == null) {
                        break;
                    } else if (referencePoll instanceof omb) {
                        ((omb) referencePoll).a();
                    }
                }
                boolean zIsAttachedToWindow = ((w7b) this.b).d.isAttachedToWindow();
                w7b w7bVar = (w7b) this.b;
                if (zIsAttachedToWindow) {
                    w7bVar.h();
                    return;
                }
                View view = w7bVar.d;
                u7b u7bVar = w7b.p;
                view.removeOnAttachStateChangeListener(u7bVar);
                ((w7b) this.b).d.addOnAttachStateChangeListener(u7bVar);
                return;
            case 4:
                ((h8b) this.b).r(0);
                return;
            case 5:
                ViewPager viewPager = (ViewPager) this.b;
                viewPager.setScrollState(0);
                viewPager.populate();
                return;
            case 6:
                ((Function0) this.b).invoke();
                return;
            case 7:
                zy5.a.f("WebView", "load timeout");
                WebActivity webActivity = (WebActivity) this.b;
                webActivity.O = true;
                ((wa) webActivity.C()).q.i();
                return;
            case 8:
                zy5.a.f("WebView", "load timeout");
                WebFragment2 webFragment2 = (WebFragment2) this.b;
                webFragment2.f2428h = true;
                webFragment2.I("welfare_webview_load_fail", "load_timeout|timeout_ms=15000");
                webFragment2.L();
                return;
            case 9:
                try {
                    if (Omid.isActive()) {
                        return;
                    }
                    Omid.activate((Context) this.b);
                    Omid.updateLastActivity();
                    t6c.c = Partner.createPartner("Appodeal", BuildConfig.OMSDK_VERSION_NAME);
                    t6c.b.set(true);
                    return;
                } catch (Throwable th) {
                    az5.i(th);
                    return;
                }
            case 10:
                w6c w6cVar = (w6c) ((WeakReference) this.b).get();
                if (w6cVar != null) {
                    w6cVar.c.eventStart(TrackEventType.InitLoading, null);
                    rya.k(new v(w6cVar));
                    return;
                }
                return;
            case 11:
                glb glbVar = (glb) this.b;
                synchronized (glbVar.a) {
                    try {
                        if (glbVar.b()) {
                            Log.e("WakeLock", String.valueOf(glbVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                            glbVar.d();
                            if (glbVar.b()) {
                                glbVar.c = 1;
                                glbVar.e();
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 12:
                ((TaskCompletionSource) this.b).trySetException(new IOException("TIMEOUT"));
                return;
            case 13:
                sac sacVar = (sac) this.b;
                Activity activity = (Activity) sacVar.b;
                View view2 = (View) sacVar.d;
                if (view2 == null) {
                    return;
                }
                if (activity.isInPictureInPictureMode()) {
                    sacVar.c();
                    return;
                }
                try {
                    WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) view2.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = Math.min(activity.getResources().getDimensionPixelSize(R.dimen.sdk_hsdp_loading_ui_height), (int) (n39.N(activity) * 0.6f));
                        if (activity.getResources().getConfiguration().screenWidthDp > 640) {
                            layoutParams.width = n39.M(activity, 640);
                        } else {
                            layoutParams.width = -1;
                        }
                        ((WindowManager) sacVar.c).updateViewLayout(view2, layoutParams);
                        Log.i("HsdpLoadingPanel", "updateLoadingView: updated window size.");
                        return;
                    }
                    return;
                } catch (RuntimeException e) {
                    Log.e("HsdpLoadingPanel", "updateLoadingView: error updating window size.", e);
                    return;
                }
            case 14:
                wbc wbcVar = (wbc) ((zp6) this.b).b;
                if (wbcVar.k != null) {
                    if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                        Log.i("ServiceConnMgrImpl", "unlinkToDeath");
                    }
                    IInterface iInterface = wbcVar.k;
                    iInterface.getClass();
                    iInterface.asBinder().unlinkToDeath(wbcVar.f4481i, 0);
                    wbcVar.k = null;
                    Log.i("ServiceConnMgrImpl", "notifyOnDisconnected in onServiceDisconnected()");
                    wbcVar.b();
                }
                wbcVar.f = false;
                return;
            case 15:
                ((udc) this.b).a.G();
                return;
            case 16:
                ((zgc) this.b).a(2, "Service disconnected");
                return;
            case 17:
                ogc ogcVar = (ogc) this.b;
                y8c y8cVar = ogcVar.c;
                long j = ogcVar.a;
                long j2 = ogcVar.b;
                ((ngc) y8cVar.c).I();
                ngc ngcVar = (ngc) y8cVar.c;
                tp3 tp3Var = ngcVar.g;
                ngcVar.zzj().n.a("Application going to the background");
                ngcVar.G().u.a(true);
                ngcVar.I();
                ngcVar.e = true;
                oec oecVar = (oec) ngcVar.b;
                fac facVar = oecVar.g;
                Context context = oecVar.a;
                fac facVar2 = oecVar.g;
                if (!facVar.T()) {
                    tp3Var.a(j2, false, false);
                    ((pgc) tp3Var.d).a();
                }
                ngcVar.zzj().m.b("Application backgrounded at: timestamp_millis", Long.valueOf(j));
                bfc bfcVarJ = ngcVar.J();
                bfcVarJ.I();
                bfcVarJ.N();
                oec oecVar2 = (oec) bfcVarJ.b;
                xfc xfcVarN = oecVar2.n();
                xfcVarN.I();
                xfcVarN.N();
                if (!xfcVarN.X() || xfcVarN.H().N0() >= 242600) {
                    xfc xfcVarN2 = oecVar2.n();
                    xfcVarN2.I();
                    xfcVarN2.N();
                    xfcVarN2.S(new egc(xfcVarN2, xfcVarN2.a0(true), i2));
                }
                if (facVar2.R(null, vbc.M0)) {
                    long jN = ngcVar.H().K0(context.getPackageName(), facVar2.d) ? 1000L : facVar2.N(context.getPackageName(), vbc.A);
                    ngcVar.zzj().o.b("[sgtm] Scheduling batch upload with minimum latency in millis", Long.valueOf(jN));
                    oecVar.m().P(jN);
                    return;
                }
                return;
            case 18:
                b bVar = (b) this.b;
                bVar.zzl().I();
                bVar.k = new bec(bVar);
                kac kacVar = new kac(bVar);
                kacVar.N();
                bVar.c = kacVar;
                bVar.T().e = (gac) Preconditions.checkNotNull(bVar.a);
                kgc kgcVar = new kgc(bVar);
                kgcVar.N();
                bVar.f997i = kgcVar;
                zhc zhcVar = new zhc(bVar);
                zhcVar.N();
                bVar.f = zhcVar;
                rfc rfcVar = new rfc(bVar);
                rfcVar.N();
                bVar.f996h = rfcVar;
                rgc rgcVar = new rgc(bVar);
                rgcVar.N();
                bVar.e = rgcVar;
                bVar.d = new udc(bVar);
                if (bVar.r != bVar.s) {
                    bVar.zzj().g.c("Not all upload components initialized", Integer.valueOf(bVar.r), Integer.valueOf(bVar.s));
                }
                bVar.m = true;
                bVar.zzl().I();
                kac kacVar2 = bVar.c;
                b.w(kacVar2);
                kacVar2.X0();
                kac kacVar3 = bVar.c;
                b.w(kacVar3);
                kacVar3.I();
                kacVar3.M();
                if (kacVar3.u0()) {
                    zcc zccVar = vbc.p0;
                    if (((Long) zccVar.a(null)).longValue() != 0 && (iDelete = kacVar3.P().delete("trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", new String[]{String.valueOf(((oec) kacVar3.b).n.currentTimeMillis()), String.valueOf(zccVar.a(null))})) > 0) {
                        kacVar3.zzj().o.b("Deleted stale trigger uris. rowsDeleted", Integer.valueOf(iDelete));
                    }
                }
                if (bVar.f997i.f3488i.f() == 0) {
                    bVar.f997i.f3488i.g(bVar.zzb().currentTimeMillis());
                }
                bVar.G();
                return;
            case 19:
                oec oecVar3 = (oec) this.b;
                hhc hhcVar = oecVar3.l;
                bfc bfcVar = oecVar3.p;
                oec.b(hhcVar);
                hhcVar.I();
                if (hhcVar.Q0() != 1) {
                    odc odcVar = oecVar3.f3800i;
                    oec.e(odcVar);
                    odcVar.j.a("registerTrigger called but app not eligible");
                    return;
                }
                oec.c(bfcVar);
                bfcVar.I();
                ifc ifcVar = bfcVar.m;
                if (ifcVar != null) {
                    ifcVar.a();
                }
                oec.c(bfcVar);
                nec necVar = new nec(i3);
                necVar.b = bfcVar;
                new Thread(necVar).start();
                return;
            case 20:
                ((zzq) this.b).a.m().P(((Long) vbc.z.a(null)).longValue());
                return;
            default:
                Iterator it = ((eac) this.b).c.values().iterator();
                while (it.hasNext()) {
                    ((tac) it.next()).a(4);
                    it.remove();
                }
                return;
        }
    }

    public /* synthetic */ cfa(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public cfa(yza yzaVar, qza qzaVar) {
        this.a = 1;
        this.b = qzaVar;
    }

    public cfa(b bVar, ehc ehcVar) {
        this.a = 18;
        this.b = bVar;
    }

    public cfa(udc udcVar, boolean z) {
        this.a = 15;
        this.b = udcVar;
    }
}
