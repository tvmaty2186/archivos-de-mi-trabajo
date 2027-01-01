package defpackage;

import android.content.pm.PackageManager;
import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.measurement.internal.b;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class kgc extends ugc {
    public final HashMap e;
    public final zt9 f;
    public final zt9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zt9 f3487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final zt9 f3488i;
    public final zt9 j;
    public final zt9 k;

    public kgc(b bVar) {
        super(bVar);
        this.e = new HashMap();
        this.f = new zt9(G(), "last_delete_stale", 0L);
        this.g = new zt9(G(), "last_delete_stale_batch", 0L);
        this.f3487h = new zt9(G(), "backoff", 0L);
        this.f3488i = new zt9(G(), "last_upload", 0L);
        this.j = new zt9(G(), "last_upload_attempt", 0L);
        this.k = new zt9(G(), "midnight_offset", 0L);
    }

    @Override // defpackage.ugc
    public final boolean O() {
        return false;
    }

    public final String P(String str, boolean z) {
        I();
        String str2 = z ? (String) Q(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestT0 = hhc.T0();
        if (messageDigestT0 == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestT0.digest(str2.getBytes())));
    }

    public final Pair Q(String str) {
        jgc jgcVar;
        AdvertisingIdClient.Info advertisingIdInfo;
        I();
        oec oecVar = (oec) this.b;
        Clock clock = oecVar.n;
        fac facVar = oecVar.g;
        long jElapsedRealtime = clock.elapsedRealtime();
        HashMap map = this.e;
        jgc jgcVar2 = (jgc) map.get(str);
        if (jgcVar2 != null && jElapsedRealtime < jgcVar2.c) {
            return new Pair(jgcVar2.a, Boolean.valueOf(jgcVar2.b));
        }
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        facVar.getClass();
        long jN = facVar.N(str, vbc.b) + jElapsedRealtime;
        try {
            try {
                advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(oecVar.a);
            } catch (PackageManager.NameNotFoundException unused) {
                if (jgcVar2 != null && jElapsedRealtime < jgcVar2.c + facVar.N(str, vbc.c)) {
                    return new Pair(jgcVar2.a, Boolean.valueOf(jgcVar2.b));
                }
                advertisingIdInfo = null;
            }
            if (advertisingIdInfo == null) {
                return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String id = advertisingIdInfo.getId();
            jgcVar = id != null ? new jgc(jN, id, advertisingIdInfo.isLimitAdTrackingEnabled()) : new jgc(jN, "", advertisingIdInfo.isLimitAdTrackingEnabled());
            map.put(str, jgcVar);
            AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
            return new Pair(jgcVar.a, Boolean.valueOf(jgcVar.b));
        } catch (Exception e) {
            zzj().n.b("Unable to get advertising id", e);
            jgcVar = new jgc(jN, "", false);
        }
    }
}
