package defpackage;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.b;
import com.google.android.gms.measurement.internal.zzae;
import com.google.android.gms.measurement.internal.zzlv;
import com.google.android.gms.measurement.internal.zzon;
import com.google.android.gms.measurement.internal.zzp;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class sac implements ofc, rdc {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;

    public sac(Activity activity) {
        this.a = 0;
        this.d = null;
        this.b = activity;
        this.c = (WindowManager) activity.getSystemService("window");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0087 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:8:0x0033, B:25:0x008b, B:29:0x00b0, B:17:0x0045, B:19:0x006d, B:21:0x0078, B:23:0x0083, B:24:0x0087), top: B:34:0x0033 }] */
    @Override // defpackage.rdc
    public void a(String str, int i2, Throwable th, byte[] bArr, Map map) throws Throwable {
        byte[] bArr2;
        switch (this.a) {
            case 2:
                b bVar = (b) this.d;
                String str2 = (String) this.b;
                long j = ((fhc) this.c).a;
                k5c.r(bVar);
                if (bArr == null) {
                    try {
                        bArr2 = new byte[0];
                    } finally {
                        bVar.u = false;
                        bVar.D();
                    }
                } else {
                    bArr2 = bArr;
                }
                if ((i2 == 200 || i2 == 204) && th == null) {
                    kac kacVar = bVar.c;
                    b.w(kacVar);
                    kacVar.g0(Long.valueOf(j));
                    bVar.zzj().o.c("Successfully uploaded batch from upload queue. appId, status", str2, Integer.valueOf(i2));
                    if (bVar.T().R(null, vbc.H0)) {
                        sdc sdcVar = bVar.b;
                        b.w(sdcVar);
                        if (sdcVar.R()) {
                            kac kacVar2 = bVar.c;
                            b.w(kacVar2);
                            if (kacVar2.V0(str2)) {
                                bVar.U(str2);
                            } else {
                                bVar.G();
                            }
                        } else {
                            bVar.G();
                        }
                    } else {
                        bVar.G();
                    }
                } else {
                    String str3 = new String(bArr2, StandardCharsets.UTF_8);
                    Object objSubstring = str3.substring(0, Math.min(32, str3.length()));
                    pdc pdcVar = bVar.zzj().l;
                    Integer numValueOf = Integer.valueOf(i2);
                    if (th != null) {
                        objSubstring = th;
                    }
                    pdcVar.d("Network upload failed. Will retry later. appId, status, error", str2, numValueOf, objSubstring);
                    kac kacVar3 = bVar.c;
                    b.w(kacVar3);
                    kacVar3.B0(Long.valueOf(j));
                    bVar.G();
                }
                return;
            default:
                ((b) this.d).x(true, i2, th, bArr, (String) this.b, (ArrayList) this.c);
                return;
        }
    }

    @Override // defpackage.ofc
    public void b(int i2, Throwable th, byte[] bArr) {
        bfc bfcVar = (bfc) this.b;
        AtomicReference atomicReference = (AtomicReference) this.c;
        zzon zzonVar = (zzon) this.d;
        bfcVar.I();
        boolean z = (i2 == 200 || i2 == 204 || i2 == 304) && th == null;
        if (z) {
            bfcVar.zzj().o.b("[sgtm] Upload succeeded for row_id", Long.valueOf(zzonVar.zza));
        } else {
            bfcVar.zzj().j.d("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(zzonVar.zza), Integer.valueOf(i2), th);
        }
        xfc xfcVarN = ((oec) bfcVar.b).n();
        zzae zzaeVar = new zzae(zzonVar.zza, z ? zzlv.SUCCESS.zza() : zzlv.FAILURE.zza(), zzonVar.zze);
        xfcVarN.I();
        xfcVarN.N();
        zzp zzpVarA0 = xfcVarN.a0(true);
        Preconditions.checkNotNull(zzpVarA0);
        ky0 ky0Var = new ky0(24);
        ky0Var.b = xfcVarN;
        ky0Var.c = zzpVarA0;
        ky0Var.d = zzaeVar;
        xfcVarN.S(ky0Var);
        bfcVar.zzj().o.c("[sgtm] Updated status for row_id", Long.valueOf(zzonVar.zza), z ? "SUCCESS" : "FAILURE");
        synchronized (atomicReference) {
            atomicReference.set(Boolean.valueOf(z));
            atomicReference.notifyAll();
        }
    }

    public void c() {
        Log.i("HsdpLoadingPanel", "try to hideLoading");
        View view = (View) this.d;
        if (view == null) {
            return;
        }
        ((Activity) this.b).runOnUiThread(new y7a(9, this, view));
    }

    public boolean d() {
        return (((Activity) this.b).getResources().getConfiguration().uiMode & 48) == 32;
    }

    public /* synthetic */ sac(b bVar, String str, Object obj, int i2) {
        this.a = i2;
        this.b = str;
        this.c = obj;
        this.d = bVar;
    }

    public /* synthetic */ sac() {
        this.a = 1;
    }
}
