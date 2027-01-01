package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzjj$zza;
import java.math.BigInteger;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class idc extends ucc {
    public String d;
    public String e;
    public int f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f3016h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3017i;
    public long j;
    public List k;
    public String l;
    public int m;
    public String n;
    public String o;
    public String p;
    public long q;
    public String r;

    @Override // defpackage.ucc
    public final boolean M() {
        return true;
    }

    public final String P() {
        N();
        Preconditions.checkNotNull(this.d);
        return this.d;
    }

    public final String Q() {
        I();
        N();
        Preconditions.checkNotNull(this.n);
        return this.n;
    }

    public final void R() {
        String str;
        I();
        if (G().R().i(zzjj$zza.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            H().U0().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            zzj().n.a("Analytics Storage consent is not granted");
            str = null;
        }
        zzj().n.a("Resetting session stitching token to ".concat(str == null ? "null" : "not null"));
        this.p = str;
        this.q = ((oec) this.b).n.currentTimeMillis();
    }
}
