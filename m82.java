package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.datasource.DataSourceException;
import io.bidmachine.media3.datasource.HttpDataSource$CleartextNotPermittedException;
import io.bidmachine.media3.exoplayer.upstream.Loader$UnexpectedLoaderException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class m82 implements kw5 {
    public static final o52 o = new o52(7);
    public final h9c a;
    public final hk4 b;
    public final mf9 c;
    public u13 f;
    public mna g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f3622h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public bk4 f3623i;
    public ek4 j;
    public Uri k;
    public ak4 l;
    public boolean m;
    public final CopyOnWriteArrayList e = new CopyOnWriteArrayList();
    public final HashMap d = new HashMap();
    public long n = C.TIME_UNSET;

    public m82(h9c h9cVar, mf9 mf9Var, hk4 hk4Var) {
        this.a = h9cVar;
        this.b = hk4Var;
        this.c = mf9Var;
    }

    public final ak4 a(boolean z, Uri uri) {
        HashMap map = this.d;
        ak4 ak4Var = ((l82) map.get(uri)).d;
        if (ak4Var != null && z) {
            if (!uri.equals(this.k)) {
                List list = this.j.e;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (uri.equals(((dk4) list.get(i2)).a)) {
                        ak4 ak4Var2 = this.l;
                        if (ak4Var2 != null && ak4Var2.o) {
                            break;
                        }
                        this.k = uri;
                        l82 l82Var = (l82) map.get(uri);
                        ak4 ak4Var3 = l82Var.d;
                        if (ak4Var3 != null && ak4Var3.o) {
                            this.l = ak4Var3;
                            this.f3623i.u(ak4Var3);
                            break;
                        }
                        l82Var.e(b(uri));
                        break;
                    }
                }
            }
            l82 l82Var2 = (l82) map.get(uri);
            ak4 ak4Var4 = l82Var2.d;
            if (!l82Var2.k) {
                l82Var2.k = true;
                if (ak4Var4 != null && !ak4Var4.o) {
                    l82Var2.c(true);
                }
            }
        }
        return ak4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Uri b(Uri uri) {
        wj4 wj4Var;
        ak4 ak4Var = this.l;
        if (ak4Var == null || !ak4Var.v.e || (wj4Var = (wj4) ak4Var.t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(wj4Var.b));
        int i2 = wj4Var.c;
        if (i2 != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i2));
        }
        return builderBuildUpon.build();
    }

    public final boolean c(Uri uri) {
        int i2;
        l82 l82Var = (l82) this.d.get(uri);
        if (l82Var.d == null) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jMax = Math.max(30000L, jya.b0(l82Var.d.u));
        ak4 ak4Var = l82Var.d;
        return ak4Var.o || (i2 = ak4Var.d) == 2 || i2 == 1 || l82Var.e + jMax > jElapsedRealtime;
    }

    @Override // defpackage.kw5
    public final void h(nw5 nw5Var, long j, long j2, boolean z) {
        ll7 ll7Var = (ll7) nw5Var;
        long j3 = ll7Var.a;
        fw9 fw9Var = ll7Var.d;
        Uri uri = fw9Var.c;
        ew5 ew5Var = new ew5(j2, fw9Var.d);
        this.c.getClass();
        this.f.c(ew5Var, 4, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
    }

    @Override // defpackage.kw5
    public final void l(nw5 nw5Var, long j, long j2, int i2) {
        ew5 ew5Var;
        ll7 ll7Var = (ll7) nw5Var;
        if (i2 == 0) {
            long j3 = ll7Var.a;
            ew5Var = new ew5(ll7Var.b);
        } else {
            long j4 = ll7Var.a;
            fw9 fw9Var = ll7Var.d;
            Uri uri = fw9Var.c;
            ew5Var = new ew5(j2, fw9Var.d);
        }
        this.f.g(ew5Var, ll7Var.c, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, i2);
    }

    @Override // defpackage.kw5
    public final dw5 m(nw5 nw5Var, long j, long j2, IOException iOException, int i2) {
        ll7 ll7Var = (ll7) nw5Var;
        long j3 = ll7Var.a;
        fw9 fw9Var = ll7Var.d;
        Uri uri = fw9Var.c;
        ew5 ew5Var = new ew5(j2, fw9Var.d);
        int i3 = ll7Var.c;
        this.c.getClass();
        long jMin = ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource$CleartextNotPermittedException) || (iOException instanceof Loader$UnexpectedLoaderException) || DataSourceException.isCausedByPositionOutOfRange(iOException)) ? -9223372036854775807L : Math.min((i2 - 1) * 1000, 5000);
        boolean z = jMin == C.TIME_UNSET;
        this.f.f(ew5Var, i3, iOException, z);
        return z ? mna.j : new dw5(0, jMin, false);
    }

    @Override // defpackage.kw5
    public final void u(nw5 nw5Var, long j, long j2) {
        ek4 ek4Var;
        ll7 ll7Var = (ll7) nw5Var;
        fk4 fk4Var = (fk4) ll7Var.f;
        boolean z = fk4Var instanceof ak4;
        if (z) {
            String str = fk4Var.a;
            ek4 ek4Var2 = ek4.n;
            Uri uri = Uri.parse(str);
            mx3 mx3Var = new mx3();
            mx3Var.a = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            mx3Var.l = rk6.p(MimeTypes.APPLICATION_M3U8);
            List listSingletonList = Collections.singletonList(new dk4(uri, new b(mx3Var), null, null, null, null));
            List list = Collections.EMPTY_LIST;
            ek4Var = new ek4("", list, listSingletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list);
        } else {
            ek4Var = (ek4) fk4Var;
        }
        this.j = ek4Var;
        this.k = ((dk4) ek4Var.e.get(0)).a;
        this.e.add(new k82(this));
        List list2 = ek4Var.d;
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            Uri uri2 = (Uri) list2.get(i2);
            this.d.put(uri2, new l82(this, uri2));
        }
        fw9 fw9Var = ll7Var.d;
        Uri uri3 = fw9Var.c;
        ew5 ew5Var = new ew5(j2, fw9Var.d);
        l82 l82Var = (l82) this.d.get(this.k);
        if (z) {
            l82Var.f((ak4) fk4Var, ew5Var);
        } else {
            l82Var.c(false);
        }
        this.c.getClass();
        this.f.d(ew5Var, 4, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
    }
}
