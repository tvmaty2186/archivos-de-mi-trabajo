package defpackage;

import com.google.ads.interactivemedia.v3.api.player.AdMediaInfo;
import com.newleaf.app.android.victor.ad.mapleAd.MapleAdInfo;
import com.newleaf.app.android.victor.ad.mapleAd.a;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.io.File;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c76 extends jl3 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c76(int i2, Object obj, Object obj2) {
        this.b = i2;
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.qy2
    public final void b(pz2 pz2Var) {
        String absolutePath;
        int i2 = this.b;
        pz2Var.getClass();
        switch (i2) {
            case 0:
                a aVar = a.a;
                a.d(pz2Var);
                a.e = null;
                File fileI = pz2Var.i();
                rv.r("MapleAdManager", "cancel download " + (fileI != null ? fileI.getAbsolutePath() : null));
                break;
            case 1:
                a aVar2 = a.a;
                a.d(pz2Var);
                a.f = null;
                File fileI2 = pz2Var.i();
                rv.r("MapleAdManager", "cancel download episodeMapleAd " + (fileI2 != null ? fileI2.getAbsolutePath() : null));
                break;
            default:
                go4 go4Var = (go4) this.c;
                File fileI3 = pz2Var.i();
                if (fileI3 != null && (absolutePath = fileI3.getAbsolutePath()) != null) {
                    ex0.c(absolutePath);
                }
                go4Var.f2877h = null;
                File fileI4 = pz2Var.i();
                rv.r("IMAPreRollManger", "cancel download " + (fileI4 != null ? fileI4.getAbsolutePath() : null));
                break;
        }
    }

    @Override // defpackage.qy2
    public final void m(final pz2 pz2Var) {
        Object obj;
        int i2 = this.b;
        final int i3 = 0;
        Object obj2 = this.c;
        switch (i2) {
            case 0:
                pz2Var.getClass();
                File fileI = pz2Var.i();
                rv.r("MapleAdManager", "completed: " + (fileI != null ? fileI.getAbsolutePath() : null));
                a aVar = a.a;
                File fileI2 = pz2Var.i();
                a.a(fileI2 != null ? fileI2.getAbsolutePath() : null, (MapleAdInfo) obj2, new Function0() { // from class: b76
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i3;
                        pz2 pz2Var2 = pz2Var;
                        switch (i4) {
                            case 0:
                                if (a.e == pz2Var2) {
                                    a.e = null;
                                }
                                break;
                            default:
                                if (a.f == pz2Var2) {
                                    a.f = null;
                                }
                                break;
                        }
                        return Unit.a;
                    }
                });
                break;
            case 1:
                pz2Var.getClass();
                File fileI3 = pz2Var.i();
                rv.r("MapleAdManager", "episodeMapleAd completed: " + (fileI3 != null ? fileI3.getAbsolutePath() : null));
                a aVar2 = a.a;
                File fileI4 = pz2Var.i();
                final int i4 = 1;
                a.a(fileI4 != null ? fileI4.getAbsolutePath() : null, (MapleAdInfo) obj2, new Function0() { // from class: b76
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i5 = i4;
                        pz2 pz2Var2 = pz2Var;
                        switch (i5) {
                            case 0:
                                if (a.e == pz2Var2) {
                                    a.e = null;
                                }
                                break;
                            default:
                                if (a.f == pz2Var2) {
                                    a.f = null;
                                }
                                break;
                        }
                        return Unit.a;
                    }
                });
                break;
            default:
                go4 go4Var = (go4) obj2;
                no4 no4Var = go4Var.l;
                pz2Var.getClass();
                File fileI5 = pz2Var.i();
                rv.r("IMAManger", "completed: " + (fileI5 != null ? fileI5.getAbsolutePath() : null));
                AdMediaInfo adMediaInfo = (AdMediaInfo) this.d;
                File fileI6 = pz2Var.i();
                String absolutePath = fileI6 != null ? fileI6.getAbsolutePath() : null;
                no4Var.getClass();
                ArrayList arrayList = no4Var.u;
                int size = arrayList.size();
                do {
                    if (i3 >= size) {
                        obj = null;
                        break;
                    } else {
                        obj = arrayList.get(i3);
                        i3++;
                    }
                } while (!Intrinsics.b(((rp6) obj).b.getUrl(), adMediaInfo.getUrl()));
                rp6 rp6Var = (rp6) obj;
                if (rp6Var != null) {
                    rp6Var.a = absolutePath;
                }
                c.n1(lt8.a, "preload", null, 20004, null, null, null, null, null, null, null, null, Integer.valueOf((int) (System.currentTimeMillis() - go4Var.f)), "ima", null, no4Var.x0(), null, null, null, null, null, null, null, null, null, null, null, 67086330);
                go4Var.f2877h = null;
                break;
        }
    }

    @Override // defpackage.qy2
    public final void o(pz2 pz2Var, Exception exc) {
        String absolutePath;
        int i2 = this.b;
        Object obj = this.c;
        pz2Var.getClass();
        exc.getClass();
        switch (i2) {
            case 0:
                a aVar = a.a;
                a.d(pz2Var);
                a.e = null;
                rv.r("MapleAdManager", "down error: " + exc.getMessage());
                c.n1(lt8.a, "fail", null, null, null, null, null, null, null, null, null, exc.getMessage(), null, "rs_ad", ((MapleAdInfo) obj).getAd_id(), 0, null, null, null, null, null, null, null, null, null, null, null, 67095550);
                break;
            case 1:
                a aVar2 = a.a;
                a.d(pz2Var);
                a.f = null;
                rv.r("MapleAdManager", "down episodeMapleAd error: " + exc.getMessage());
                c.n1(lt8.a, "fail", null, null, null, null, null, null, null, null, null, exc.getMessage(), null, "rs_ad", ((MapleAdInfo) obj).getAd_id(), 0, null, null, null, null, null, null, null, null, null, null, null, 67095550);
                break;
            default:
                go4 go4Var = (go4) obj;
                File fileI = pz2Var.i();
                if (fileI != null && (absolutePath = fileI.getAbsolutePath()) != null) {
                    ex0.c(absolutePath);
                }
                go4Var.f2877h = null;
                rv.r("IMAPreRollManger", "down error: " + exc.getMessage());
                c.n1(lt8.a, "fail", null, 20004, null, null, null, null, null, null, null, exc.getMessage(), null, "ima", null, go4Var.l.x0(), null, null, null, null, null, null, null, null, null, null, null, 67087354);
                break;
        }
    }

    @Override // defpackage.qy2
    public final void r(pz2 pz2Var) {
        int i2 = this.b;
        Object obj = this.d;
        pz2Var.getClass();
        switch (i2) {
            case 0:
                rv.r("MapleAdManager", "started download mapleAd url ".concat((String) obj));
                break;
            case 1:
                rv.r("MapleAdManager", "started download episodeMapleAd url " + ((String) obj));
                break;
        }
    }
}
