package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzeb;
import com.tiktok.util.TTConst;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class mfc implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ bfc a;

    public mfc(bfc bfcVar) {
        this.a = bfcVar;
    }

    public final void a(zzeb zzebVar) {
        tfc tfcVarK = this.a.K();
        synchronized (tfcVarK.m) {
            try {
                if (Objects.equals(tfcVarK.f4195h, zzebVar)) {
                    tfcVarK.f4195h = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((oec) tfcVarK.b).g.T()) {
            tfcVarK.g.remove(Integer.valueOf(zzebVar.zza));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    public final void b(zzeb zzebVar, Bundle bundle) {
        bfc bfcVar = this.a;
        try {
            try {
                bfcVar.zzj().o.a("onActivityCreated");
                Intent intent = zzebVar.zzc;
                if (intent == null) {
                    return;
                }
                Uri data = intent.getData();
                if (data == null || !data.isHierarchical()) {
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        String string = extras.getString("com.android.vending.referral_url");
                        if (TextUtils.isEmpty(string)) {
                            data = null;
                        } else {
                            data = Uri.parse(string);
                        }
                    } else {
                        data = null;
                    }
                }
                Uri uri = data;
                if (uri != null && uri.isHierarchical()) {
                    bfcVar.H();
                    bfcVar.zzl().R(new xdc(this, bundle == null, uri, hhc.q0(intent) ? "gs" : TTConst.TRACK_TYPE_AUTO, uri.getQueryParameter("referrer")));
                }
            } catch (RuntimeException e) {
                bfcVar.zzj().g.b("Throwable caught in onActivityCreated", e);
            }
        } finally {
            bfcVar.K().Q(zzebVar, bundle);
        }
    }

    public final void c(zzeb zzebVar) {
        int i2;
        tfc tfcVarK = this.a.K();
        synchronized (tfcVarK.m) {
            tfcVarK.l = false;
            i2 = 1;
            tfcVarK.f4196i = true;
        }
        long jElapsedRealtime = ((oec) tfcVarK.b).n.elapsedRealtime();
        if (((oec) tfcVarK.b).g.T()) {
            sfc sfcVarV = tfcVarK.V(zzebVar);
            tfcVarK.e = tfcVarK.d;
            tfcVarK.d = null;
            tfcVarK.zzl().R(new lu8(2, jElapsedRealtime, tfcVarK, sfcVarV));
        } else {
            tfcVarK.d = null;
            tfcVarK.zzl().R(new rcc(tfcVarK, jElapsedRealtime, i2));
        }
        ngc ngcVarL = this.a.L();
        ngcVarL.zzl().R(new mgc(ngcVarL, ((oec) ngcVarL.b).n.elapsedRealtime(), i2));
    }

    public final void d(zzeb zzebVar, Bundle bundle) {
        sfc sfcVar;
        tfc tfcVarK = this.a.K();
        if (!((oec) tfcVarK.b).g.T() || bundle == null || (sfcVar = (sfc) tfcVarK.g.get(Integer.valueOf(zzebVar.zza))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", sfcVar.c);
        bundle2.putString("name", sfcVar.a);
        bundle2.putString("referrer_name", sfcVar.b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    public final void e(zzeb zzebVar) {
        ngc ngcVarL = this.a.L();
        int i2 = 0;
        ngcVarL.zzl().R(new mgc(ngcVarL, ((oec) ngcVarL.b).n.elapsedRealtime(), i2));
        tfc tfcVarK = this.a.K();
        synchronized (tfcVarK.m) {
            tfcVarK.l = true;
            if (!Objects.equals(zzebVar, tfcVarK.f4195h)) {
                synchronized (tfcVarK.m) {
                    tfcVarK.f4195h = zzebVar;
                    tfcVarK.f4196i = false;
                }
                if (((oec) tfcVarK.b).g.T()) {
                    tfcVarK.j = null;
                    tfcVarK.zzl().R(new vfc(tfcVarK, 1));
                }
            }
        }
        if (!((oec) tfcVarK.b).g.T()) {
            tfcVarK.d = tfcVarK.j;
            tfcVarK.zzl().R(new vfc(tfcVarK, 0));
            return;
        }
        tfcVarK.R(zzebVar.zzb, tfcVarK.V(zzebVar), false);
        n9c n9cVar = ((oec) tfcVarK.b).q;
        oec.d(n9cVar);
        n9cVar.zzl().R(new rcc(n9cVar, ((oec) n9cVar.b).n.elapsedRealtime(), i2));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        b(zzeb.zza(activity), bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        a(zzeb.zza(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        c(zzeb.zza(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        e(zzeb.zza(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        d(zzeb.zza(activity), bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
