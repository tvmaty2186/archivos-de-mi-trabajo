package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzbg;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.exoplayer.source.BehindLiveWindowException;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class y62 {
    public final /* synthetic */ int a = 0;
    public long b;
    public long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public y62(oec oecVar, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        zzbg zzbgVar;
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotEmpty(str3);
        this.d = str2;
        this.e = str3;
        this.f = TextUtils.isEmpty(str) ? null : str;
        this.b = j;
        this.c = j2;
        if (j2 != 0 && j2 > j) {
            odc odcVar = oecVar.f3800i;
            oec.e(odcVar);
            odcVar.j.b("Event created with reverse previous/current timestamps. appId", odc.O(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            zzbgVar = new zzbg(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    odc odcVar2 = oecVar.f3800i;
                    oec.e(odcVar2);
                    odcVar2.g.a("Param name can't be null");
                    it.remove();
                } else {
                    hhc hhcVar = oecVar.l;
                    oec.b(hhcVar);
                    Object objB0 = hhcVar.B0(bundle2.get(next), next);
                    if (objB0 == null) {
                        odc odcVar3 = oecVar.f3800i;
                        oec.e(odcVar3);
                        odcVar3.j.b("Param value can't be null", oecVar.m.f(next));
                        it.remove();
                    } else {
                        hhc hhcVar2 = oecVar.l;
                        oec.b(hhcVar2);
                        hhcVar2.j0(next, objB0, bundle2);
                    }
                }
            }
            zzbgVar = new zzbg(bundle2);
        }
        this.g = zzbgVar;
    }

    public void a() {
        ((Handler) this.d).removeCallbacks((lw3) this.g);
    }

    public y62 b(long j, ku8 ku8Var) throws BehindLiveWindowException {
        long jK;
        k02 k02VarB = ((ku8) this.e).b();
        k02 k02VarB2 = ku8Var.b();
        Object obj = this.d;
        Object obj2 = this.f;
        if (k02VarB == null) {
            return new y62(j, ku8Var, (nh0) obj2, (nu0) obj, this.c, k02VarB);
        }
        if (!k02VarB.M()) {
            return new y62(j, ku8Var, (nh0) obj2, (nu0) obj, this.c, k02VarB2);
        }
        long jO = k02VarB.o(j);
        if (jO == 0) {
            return new y62(j, ku8Var, (nh0) obj2, (nu0) obj, this.c, k02VarB2);
        }
        bxb.n(k02VarB2);
        long jV = k02VarB.v();
        long timeUs = k02VarB.getTimeUs(jV);
        long j2 = jO + jV;
        long j3 = j2 - 1;
        long jC = k02VarB.c(j3, j) + k02VarB.getTimeUs(j3);
        long jV2 = k02VarB2.v();
        long timeUs2 = k02VarB2.getTimeUs(jV2);
        long j4 = this.c;
        if (jC == timeUs2) {
            jK = (j2 - jV2) + j4;
        } else {
            if (jC < timeUs2) {
                throw new BehindLiveWindowException();
            }
            jK = timeUs2 < timeUs ? j4 - (k02VarB2.k(timeUs, j) - jV) : (k02VarB.k(timeUs2, j) - jV2) + j4;
        }
        return new y62(j, ku8Var, (nh0) obj2, (nu0) obj, jK, k02VarB2);
    }

    public long c(long j) {
        k02 k02Var = (k02) this.g;
        bxb.n(k02Var);
        return k02Var.e(this.b, j) + this.c;
    }

    public long d(long j) {
        long jC = c(j);
        k02 k02Var = (k02) this.g;
        bxb.n(k02Var);
        return (k02Var.O(this.b, j) + jC) - 1;
    }

    public long e() {
        k02 k02Var = (k02) this.g;
        bxb.n(k02Var);
        return k02Var.o(this.b);
    }

    public long f(long j) {
        long jG = g(j);
        k02 k02Var = (k02) this.g;
        bxb.n(k02Var);
        return k02Var.c(j - this.c, this.b) + jG;
    }

    public long g(long j) {
        k02 k02Var = (k02) this.g;
        bxb.n(k02Var);
        return k02Var.getTimeUs(j - this.c);
    }

    public boolean h(long j, long j2) {
        k02 k02Var = (k02) this.g;
        bxb.n(k02Var);
        return k02Var.M() || j2 == C.TIME_UNSET || f(j) <= j2;
    }

    public y62 i(oec oecVar, long j) {
        return new y62(oecVar, (String) this.f, (String) this.d, (String) this.e, this.b, j, (zzbg) this.g);
    }

    public String toString() {
        switch (this.a) {
            case 2:
                String str = (String) this.d;
                String str2 = (String) this.e;
                return dv9.l(dv9.o("Event{appId='", str, "', name='", str2, "', params="), String.valueOf((zzbg) this.g), "}");
            default:
                return super.toString();
        }
    }

    public y62(oec oecVar, String str, String str2, String str3, long j, long j2, zzbg zzbgVar) {
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotEmpty(str3);
        Preconditions.checkNotNull(zzbgVar);
        this.d = str2;
        this.e = str3;
        this.f = TextUtils.isEmpty(str) ? null : str;
        this.b = j;
        this.c = j2;
        if (j2 != 0 && j2 > j) {
            odc odcVar = oecVar.f3800i;
            oec.e(odcVar);
            odcVar.j.c("Event created with reverse previous/current timestamps. appId, name", odc.O(str2), odc.O(str3));
        }
        this.g = zzbgVar;
    }

    public y62(Handler handler, zm5 zm5Var) {
        handler.getClass();
        this.d = handler;
        this.e = zm5Var;
        this.f = new AtomicLong(0L);
        this.b = -1L;
        this.g = new lw3(this, 20);
    }

    public y62(long j, ku8 ku8Var, nh0 nh0Var, nu0 nu0Var, long j2, k02 k02Var) {
        this.b = j;
        this.e = ku8Var;
        this.f = nh0Var;
        this.c = j2;
        this.d = nu0Var;
        this.g = k02Var;
    }
}
