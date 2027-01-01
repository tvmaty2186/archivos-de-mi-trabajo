package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import com.google.android.gms.internal.playcore_hsdp.zzg;
import com.google.android.gms.internal.playcore_hsdp.zzj;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class wbc {
    public final zzg a;
    public final Context b;
    public final String c;
    public boolean f;
    public final Intent g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final gbc f4480h;
    public zp6 j;
    public IInterface k;
    public final ArrayList d = new ArrayList();
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final sbc f4481i = new IBinder.DeathRecipient() { // from class: sbc
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            wbc wbcVar = this.a;
            if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                Log.i("ServiceConnMgrImpl", "Binder has died: ".concat(wbcVar.c));
            }
            ArrayList arrayList = wbcVar.d;
            synchronized (arrayList) {
                arrayList.clear();
            }
            wbcVar.c(new nbc(wbcVar, 1));
        }
    };

    /* JADX WARN: Type inference failed for: r2v3, types: [sbc] */
    public wbc(Context context, String str, Intent intent, gbc gbcVar) {
        this.b = context;
        this.c = str;
        this.g = intent;
        this.f4480h = gbcVar;
        this.a = zzj.zza(new tx2(str));
    }

    public final void a(Runnable runnable) {
        c(new y7a(11, this, runnable));
    }

    public final void b() {
        for (eac eacVar : this.e) {
            eacVar.getClass();
            Log.i("HsdpClientImpl", "HSDP bound service disconnected");
            ((Handler) eacVar.b.a.zza()).post(new cfa(eacVar, 21));
        }
    }

    public final void c(Runnable runnable) {
        ((Handler) this.a.zza()).post(new b6(runnable, 1));
    }
}
