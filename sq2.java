package defpackage;

import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.common.i;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class sq2 implements Function0 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ HallBannerInfo b;
    public final /* synthetic */ nf4 c;
    public final /* synthetic */ uq2 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4139h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ArrayList f4140i;

    public /* synthetic */ sq2(uq2 uq2Var, HallBannerInfo hallBannerInfo, nf4 nf4Var, int i2, int i3, int i4, int i5, ArrayList arrayList) {
        this.d = uq2Var;
        this.b = hallBannerInfo;
        this.c = nf4Var;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.f4139h = i5;
        this.f4140i = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        uq2 uq2Var = this.d;
        nf4 nf4Var = this.c;
        switch (i2) {
            case 0:
                c cVar = uq2Var.b;
                String strS = cVar.s();
                HallBannerInfo hallBannerInfo = this.b;
                StartPlay startPlay = hallBannerInfo.getStartPlay();
                BookMarkInfo book_mark = hallBannerInfo.getBook_mark();
                Integer numValueOf = book_mark != null ? Integer.valueOf(book_mark.getType()) : null;
                int i3 = nf4Var.d;
                int i4 = cVar.n;
                int i5 = this.e;
                i.a(hallBannerInfo, i5, null, null, this.f, this.g, this.f4139h, startPlay, numValueOf, "homeBanner", null, i3, i4, strS, null, null, 100380);
                String strValueOf = String.valueOf(cVar.n);
                com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                String strD = ji1.D(hallBannerInfo);
                BookMarkInfo book_mark2 = hallBannerInfo.getBook_mark();
                com.newleaf.app.android.victor.report.kissreport.c.w(cVar2, "click", "main_scene", "discover", strD, null, null, 0, null, 0, 0, 0, i5, strValueOf, this.f4140i, book_mark2 != null ? Integer.valueOf(book_mark2.getType()) : null, 0, strS, Integer.valueOf(nf4Var.d), null, 264176);
                break;
            default:
                HallBannerInfo hallBannerInfo2 = this.b;
                StartPlay startPlay2 = hallBannerInfo2.getStartPlay();
                BookMarkInfo book_mark3 = hallBannerInfo2.getBook_mark();
                Integer numValueOf2 = book_mark3 != null ? Integer.valueOf(book_mark3.getType()) : null;
                int i6 = nf4Var.d;
                c cVar3 = uq2Var.b;
                int i7 = cVar3.n;
                String strS2 = cVar3.s();
                int i8 = this.e;
                i.a(hallBannerInfo2, i8, null, null, this.f, this.g, this.f4139h, startPlay2, numValueOf2, "homeBanner", null, i6, i7, strS2, null, null, 100380);
                String strValueOf2 = String.valueOf(cVar3.n);
                String strS3 = cVar3.s();
                com.newleaf.app.android.victor.report.kissreport.c cVar4 = lt8.a;
                String strD2 = ji1.D(hallBannerInfo2);
                BookMarkInfo book_mark4 = hallBannerInfo2.getBook_mark();
                com.newleaf.app.android.victor.report.kissreport.c.w(cVar4, "click", "main_scene", "discover", strD2, null, null, 0, null, 0, 0, 0, i8, strValueOf2, this.f4140i, book_mark4 != null ? Integer.valueOf(book_mark4.getType()) : null, 0, strS3, Integer.valueOf(nf4Var.d), null, 264176);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ sq2(HallBannerInfo hallBannerInfo, nf4 nf4Var, uq2 uq2Var, int i2, int i3, int i4, int i5, ArrayList arrayList) {
        this.b = hallBannerInfo;
        this.c = nf4Var;
        this.d = uq2Var;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.f4139h = i5;
        this.f4140i = arrayList;
    }
}
