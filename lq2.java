package defpackage;

import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.common.i;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.util.c;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.VictorApiUtils$addCollectBook$job$3;
import net.VictorApiUtils$addCollectBook$job$4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class lq2 implements Function0 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ HallBannerInfo b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f3591h;

    public /* synthetic */ lq2(HallBannerInfo hallBannerInfo, qq2 qq2Var, int i2, int i3, int i4, int i5, h65 h65Var) {
        this.b = hallBannerInfo;
        this.g = qq2Var;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.f3591h = h65Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        qr5 lifecycle;
        int i2 = this.a;
        Object obj = this.f3591h;
        Object obj2 = this.g;
        switch (i2) {
            case 0:
                qq2 qq2Var = (qq2) obj2;
                h65 h65Var = (h65) obj;
                HallBannerInfo hallBannerInfo = this.b;
                boolean z = hallBannerInfo.is_collect() == 1;
                ds5 ds5Var = qq2Var.a;
                rh1 rh1Var = new rh1();
                rh1Var.a = !z;
                rh1Var.b = hallBannerInfo.getBook_id();
                rh1Var.e = "main_scene";
                rh1Var.f = "discover";
                rh1Var.g = hallBannerInfo.tBookId();
                rh1Var.f4051i = "banner";
                rh1Var.k = hallBannerInfo.reportInfo();
                rh1Var.j = ji1.k(this.c + 1, this.d, this.e + 1, String.valueOf(this.f));
                rh1Var.l = new ve1(z, h65Var, hallBannerInfo, 4);
                Lazy lazy = c.a;
                yt9 yt9VarC = c.c(null, rh1Var.a ? "api/video/book/addBookCollect" : "api/video/book/delBookCollect", new VictorApiUtils$addCollectBook$job$3(rh1Var, null), new VictorApiUtils$addCollectBook$job$4(rh1Var, null));
                if (ds5Var != null && (lifecycle = ds5Var.getLifecycle()) != null) {
                    lifecycle.a(new m2b(yt9VarC, 1));
                }
                break;
            default:
                of4 of4Var = (of4) obj2;
                vq2 vq2Var = (vq2) obj;
                HallBannerInfo hallBannerInfo2 = this.b;
                StartPlay startPlay = hallBannerInfo2.getStartPlay();
                BookMarkInfo book_mark = hallBannerInfo2.getBook_mark();
                Integer numValueOf = book_mark != null ? Integer.valueOf(book_mark.getType()) : null;
                int i3 = of4Var.d;
                com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar = vq2Var.b;
                int i4 = cVar.n;
                String strS = cVar.s();
                int i5 = this.c;
                i.a(hallBannerInfo2, i5, null, null, this.d, this.e, this.f, startPlay, numValueOf, "homeBanner", null, i3, i4, strS, null, null, 100380);
                com.newleaf.app.android.victor.report.kissreport.c.w(lt8.a, "click", "main_scene", "discover", ji1.D(hallBannerInfo2), null, null, 0, null, 0, 0, 0, i5, String.valueOf(cVar.n), null, null, 0, cVar.s(), Integer.valueOf(of4Var.d), null, 288752);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ lq2(HallBannerInfo hallBannerInfo, of4 of4Var, vq2 vq2Var, int i2, int i3, int i4, int i5) {
        this.b = hallBannerInfo;
        this.g = of4Var;
        this.f3591h = vq2Var;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
    }
}
