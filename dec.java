package defpackage;

import com.google.android.gms.internal.measurement.zzm;
import com.google.android.gms.internal.measurement.zzx;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class dec implements Callable {
    public final /* synthetic */ int a;
    public /* synthetic */ cec b;
    public /* synthetic */ String c;

    public /* synthetic */ dec(int i2) {
        this.a = i2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                cec cecVar = this.b;
                String str = this.c;
                dec decVar = new dec(2);
                decVar.b = cecVar;
                decVar.c = str;
                return new zzx("internal.appMetadata", decVar);
            case 1:
                return new zzm("internal.remoteConfig", new fec(this.b, this.c));
            default:
                cec cecVar2 = this.b;
                String str2 = this.c;
                vdc vdcVarH0 = cecVar2.K().H0(str2);
                HashMap mapM = k5c.m("platform", "android", CampaignEx.JSON_KEY_PACKAGE_NAME, str2);
                mapM.put("gmp_version", 114010L);
                if (vdcVarH0 != null) {
                    String strH = vdcVarH0.h();
                    if (strH != null) {
                        mapM.put("app_version", strH);
                    }
                    mapM.put("app_version_int", Long.valueOf(vdcVarH0.y()));
                    mapM.put("dynamite_version", Long.valueOf(vdcVarH0.N()));
                }
                return mapM;
        }
    }
}
