package defpackage;

import android.os.Bundle;
import com.tiktok.util.TTConst;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class tp3 implements dd7, ed7 {
    public final /* synthetic */ int a;
    public long b;
    public long c;
    public Object d;
    public Object e;

    public tp3(int i2, int i3, long j) {
        this.a = i3;
        switch (i3) {
            case 3:
                jna.h(((oj) this.d) == null);
                this.b = j;
                this.c = j + ((long) i2);
                break;
            default:
                bxb.m(((nj) this.d) == null);
                this.b = j;
                this.c = j + ((long) i2);
                break;
        }
    }

    public boolean a(long j, boolean z, boolean z2) {
        pgc pgcVar = (pgc) this.d;
        ngc ngcVar = (ngc) this.e;
        ngcVar.I();
        ngcVar.N();
        oec oecVar = (oec) ngcVar.b;
        if (oecVar.f()) {
            ngcVar.G().r.g(oecVar.n.currentTimeMillis());
        }
        long j2 = j - this.b;
        if (!z && j2 < 1000) {
            ngcVar.zzj().o.b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j2));
            return false;
        }
        if (!z2) {
            j2 = j - this.c;
            this.c = j;
        }
        ngcVar.zzj().o.b("Recording user engagement, ms", Long.valueOf(j2));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j2);
        hhc.l0(ngcVar.K().P(!oecVar.g.T()), bundle, true);
        if (!z2) {
            ngcVar.J().l0(bundle, TTConst.TRACK_TYPE_AUTO, "_e");
        }
        this.b = j;
        pgcVar.a();
        pgcVar.b(((Long) vbc.k0.a(null)).longValue());
        return true;
    }

    @Override // defpackage.ed7
    public long b(ei3 ei3Var) {
        long j = this.c;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.c = -1L;
        return j2;
    }

    @Override // defpackage.ed7
    /* JADX INFO: renamed from: createSeekMap */
    public n99 mo0createSeekMap() {
        jna.h(this.b != -1);
        return new oa0((wp3) this.d, this.b, 1);
    }

    @Override // defpackage.dd7
    public long d(di3 di3Var) {
        long j = this.c;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.c = -1L;
        return j2;
    }

    @Override // defpackage.dd7, defpackage.ed7
    public void startSeek(long j) {
        switch (this.a) {
            case 0:
                long[] jArr = (long[]) ((b72) this.e).b;
                this.c = jArr[jya.e(jArr, j, true)];
                break;
            default:
                long[] jArr2 = (long[]) ((j72) this.e).b;
                this.c = jArr2[iya.e(jArr2, j, true)];
                break;
        }
    }

    @Override // defpackage.dd7
    public m99 createSeekMap() {
        bxb.m(this.b != -1);
        return new na0((wp3) this.d, this.b, 1);
    }

    public tp3(ngc ngcVar) {
        this.a = 4;
        this.e = ngcVar;
        oec oecVar = (oec) ngcVar.b;
        this.d = new pgc(this, oecVar, 0);
        long jElapsedRealtime = oecVar.n.elapsedRealtime();
        this.b = jElapsedRealtime;
        this.c = jElapsedRealtime;
    }
}
