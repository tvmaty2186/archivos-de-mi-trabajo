package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.newleaf.app.android.victor.bean.ActivityInfo;
import com.newleaf.app.android.victor.bean.NoticeDetail;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.common.i;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.WebPageConfig;
import com.newleaf.app.android.victor.dialog.g;
import com.newleaf.app.android.victor.webReward.b;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class k67 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ g b;

    public /* synthetic */ k67(g gVar, int i2) {
        this.a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                NoticeDetail noticeDetail = gVar.l;
                if (noticeDetail.getType() == 4) {
                    try {
                        gVar.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/apps/details?id=" + gVar.d.getPackageName())));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (noticeDetail.getVer_force() != 1) {
                        gVar.dismiss();
                    }
                    break;
                } else if (noticeDetail.getJumpType() == 1) {
                    if (noticeDetail.getUrl_type() == 1) {
                        int i3 = WebActivity.R;
                        Activity activityD = os6.a.d();
                        activityD.getClass();
                        WebPageConfig webPageConfig = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                        webPageConfig.setPageTitle(noticeDetail.getTitle());
                        webPageConfig.setPageUrl(noticeDetail.getRedirect_url());
                        Unit unit = Unit.a;
                        Intent intent = new Intent(activityD, (Class<?>) WebActivity.class);
                        intent.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig);
                        activityD.startActivity(intent);
                    } else {
                        try {
                            Uri uri = Uri.parse(noticeDetail.getRedirect_url());
                            Activity activityD2 = os6.a.d();
                            if (activityD2 != null) {
                                activityD2.startActivity(new Intent("android.intent.action.VIEW", uri));
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    gVar.dismiss();
                    break;
                } else if (noticeDetail.getJumpType() == 4) {
                    ActivityInfo activityInfo = noticeDetail.getActivityInfo();
                    if (activityInfo != null) {
                        Lazy lazy = b.d;
                        b bVarP = v57.p();
                        String activityId = activityInfo.getActivityId();
                        if (activityId == null) {
                            activityId = "";
                        }
                        String activityUrl = activityInfo.getActivityUrl();
                        if (activityUrl == null) {
                            activityUrl = "";
                        }
                        String version = activityInfo.getVersion();
                        b.m(bVarP, activityId, activityUrl, version == null ? "" : version, "activity_popup", new h63(27, gVar, noticeDetail), 16);
                    }
                    gVar.dismiss();
                } else {
                    i.a(noticeDetail, noticeDetail.getCoupRecs() == null ? 90004 : 97003, null, null, 0, 0, 0, noticeDetail.getStart_play(), null, "activity_popup", null, 0, 0, null, null, null, 129788);
                    gVar.dismiss();
                }
                noticeDetail.getCoupRecs();
                gVar.r("click");
                break;
            case 1:
                gVar.l.getCoupRecs();
                gVar.r("close");
                break;
            default:
                gVar.dismiss();
                break;
        }
        return Unit.a;
    }
}
