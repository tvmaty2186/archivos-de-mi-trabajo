package defpackage;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.ad.backup.AdBackupBean;
import com.newleaf.app.android.victor.ad.backup.AdBackupPlayActivity;
import com.newleaf.app.android.victor.ad.backup.a;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.util.c;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.VictorApiUtils$addCollectBook$job$3;
import net.VictorApiUtils$addCollectBook$job$4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class bc implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ AdBackupPlayActivity b;
    public final /* synthetic */ AdBackupBean c;

    public /* synthetic */ bc(AdBackupPlayActivity adBackupPlayActivity, AdBackupBean adBackupBean, int i2) {
        this.a = i2;
        this.b = adBackupPlayActivity;
        this.c = adBackupBean;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        AdBackupBean adBackupBean = this.c;
        AdBackupPlayActivity adBackupPlayActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = AdBackupPlayActivity.J;
                rh1 rh1Var = new rh1();
                int i4 = 1;
                rh1Var.a = adBackupBean.is_collect() == 0;
                String book_id = adBackupBean.getBook_id();
                if (book_id == null) {
                    book_id = "";
                }
                rh1Var.b = book_id;
                String chapter_id = adBackupBean.getChapter_id();
                if (chapter_id == null) {
                    chapter_id = "";
                }
                rh1Var.c = chapter_id;
                rh1Var.e = "main_scene";
                AdReportInfo adReportInfo = ((fc) adBackupPlayActivity.D()).g;
                rh1Var.f = Intrinsics.b(adReportInfo != null ? adReportInfo.getAdName() : null, "content_ad") ? "content_ad" : "ad_story";
                String t_book_id = adBackupBean.getT_book_id();
                if (t_book_id == null) {
                    t_book_id = "";
                }
                rh1Var.g = t_book_id;
                String report = adBackupBean.getReport();
                rh1Var.k = report != null ? report : "";
                Lazy lazy = c.a;
                yt9 yt9VarC = c.c(null, rh1Var.a ? "api/video/book/addBookCollect" : "api/video/book/delBookCollect", new VictorApiUtils$addCollectBook$job$3(rh1Var, null), new VictorApiUtils$addCollectBook$job$4(rh1Var, null));
                qr5 lifecycle = adBackupPlayActivity.getLifecycle();
                if (lifecycle != null) {
                    lifecycle.a(new m2b(yt9VarC, i4));
                }
                adBackupBean.set_collect(adBackupBean.is_collect() != 0 ? 0 : 1);
                adBackupPlayActivity.N(adBackupBean.is_collect());
                break;
            default:
                int i5 = AdBackupPlayActivity.J;
                adBackupPlayActivity.M(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
                ArrayList arrayList = a.a;
                a.a(adBackupBean.getAd_id());
                Lazy lazy2 = g.u;
                sg sgVar = n39.o().t;
                if (sgVar != null) {
                    uc.q(sgVar, "", adBackupPlayActivity.K(), null, 4);
                }
                adBackupPlayActivity.finish();
                break;
        }
        return Unit.a;
    }
}
