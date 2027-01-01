package defpackage;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.newleaf.app.android.victor.share.bean.ShareReportParams;
import com.tiktok.util.TTConst;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ppb implements c2c {
    public Object a;

    public /* synthetic */ ppb(Object obj) {
        this.a = obj;
    }

    public void a() {
        String shareUrl;
        String reportInfo;
        String userScene;
        String traceId;
        String tBookId;
        String chapterId;
        String bookId;
        String pageName;
        String sceneName;
        b72 b72Var = xi9.a;
        ShareReportParams shareReportParams = (ShareReportParams) this.a;
        String str = (shareReportParams == null || (sceneName = shareReportParams.getSceneName()) == null) ? "" : sceneName;
        ShareReportParams shareReportParams2 = (ShareReportParams) this.a;
        String str2 = (shareReportParams2 == null || (pageName = shareReportParams2.getPageName()) == null) ? "" : pageName;
        ShareReportParams shareReportParams3 = (ShareReportParams) this.a;
        String str3 = (shareReportParams3 == null || (bookId = shareReportParams3.getBookId()) == null) ? "" : bookId;
        ShareReportParams shareReportParams4 = (ShareReportParams) this.a;
        String str4 = (shareReportParams4 == null || (chapterId = shareReportParams4.getChapterId()) == null) ? "" : chapterId;
        ShareReportParams shareReportParams5 = (ShareReportParams) this.a;
        int chapOrder = shareReportParams5 != null ? shareReportParams5.getChapOrder() : -1;
        ShareReportParams shareReportParams6 = (ShareReportParams) this.a;
        String str5 = (shareReportParams6 == null || (tBookId = shareReportParams6.getTBookId()) == null) ? "" : tBookId;
        ShareReportParams shareReportParams7 = (ShareReportParams) this.a;
        String str6 = (shareReportParams7 == null || (traceId = shareReportParams7.getTraceId()) == null) ? "" : traceId;
        ShareReportParams shareReportParams8 = (ShareReportParams) this.a;
        String str7 = (shareReportParams8 == null || (userScene = shareReportParams8.getUserScene()) == null) ? "" : userScene;
        ShareReportParams shareReportParams9 = (ShareReportParams) this.a;
        String str8 = (shareReportParams9 == null || (reportInfo = shareReportParams9.getReportInfo()) == null) ? "" : reportInfo;
        ShareReportParams shareReportParams10 = (ShareReportParams) this.a;
        if (shareReportParams10 == null || (shareUrl = shareReportParams10.getShareUrl()) == null) {
            shareUrl = "";
        }
        String strA = xi9.a(shareUrl, "tw");
        ShareReportParams shareReportParams11 = (ShareReportParams) this.a;
        String watchListId = shareReportParams11 != null ? shareReportParams11.getWatchListId() : null;
        xi9.c("status_callback", str, str2, str3, str4, chapOrder, str5, str6, str7, str8, "tw", strA, 1, watchListId == null ? "" : watchListId);
    }

    public void b() {
        ngc ngcVar = (ngc) this.a;
        ngcVar.I();
        ydc ydcVarG = ngcVar.G();
        oec oecVar = (oec) ngcVar.b;
        if (ydcVarG.M(oecVar.n.currentTimeMillis())) {
            ngcVar.G().n.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                ngcVar.zzj().o.a("Detected application was in foreground");
                d(oecVar.n.currentTimeMillis());
            }
        }
    }

    public void c(long j) {
        ngc ngcVar = (ngc) this.a;
        ngcVar.I();
        ngcVar.P();
        if (ngcVar.G().M(j)) {
            ngcVar.G().n.a(true);
            ((oec) ngcVar.b).j().R();
        }
        ngcVar.G().r.g(j);
        if (ngcVar.G().n.b()) {
            d(j);
        }
    }

    public void d(long j) {
        ngc ngcVar = (ngc) this.a;
        ngcVar.I();
        oec oecVar = (oec) ngcVar.b;
        if (oecVar.f()) {
            ngcVar.G().r.g(j);
            ngcVar.zzj().o.b("Session started, time", Long.valueOf(oecVar.n.elapsedRealtime()));
            long j2 = j / 1000;
            ngcVar.J().P(j, Long.valueOf(j2), TTConst.TRACK_TYPE_AUTO, "_sid");
            ngcVar.G().s.g(j2);
            ngcVar.G().n.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j2);
            ngcVar.J().S(bundle, TTConst.TRACK_TYPE_AUTO, "_s", j);
            String strJ = ngcVar.G().x.j();
            if (TextUtils.isEmpty(strJ)) {
                return;
            }
            ngcVar.J().S(k5c.f("_ffr", strJ), TTConst.TRACK_TYPE_AUTO, "_ssr", j);
        }
    }
}
