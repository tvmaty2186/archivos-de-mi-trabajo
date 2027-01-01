package defpackage;

import android.content.Intent;
import android.net.Uri;
import com.newleaf.app.android.victor.ad.backup.AdBackupBean;
import com.newleaf.app.android.victor.ad.backup.AdBackupPlayActivity;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.WebPageConfig;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ac implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ AdBackupPlayActivity b;

    public /* synthetic */ ac(AdBackupPlayActivity adBackupPlayActivity, int i2) {
        this.a = i2;
        this.b = adBackupPlayActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        AdBackupPlayActivity adBackupPlayActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = AdBackupPlayActivity.J;
                adBackupPlayActivity.M("click");
                Lazy lazy = g.u;
                uc.f(n39.o().t, "", adBackupPlayActivity.K(), 4);
                AdBackupBean adBackupBeanJ = ((fc) adBackupPlayActivity.D()).j();
                if (adBackupBeanJ != null) {
                    String landing_page = adBackupBeanJ.getLanding_page();
                    if (adBackupBeanJ.getJump_type() == 2) {
                        try {
                            Intent intent = new Intent("android.intent.action.VIEW");
                            intent.setData(Uri.parse(landing_page));
                            adBackupPlayActivity.startActivity(intent);
                        } catch (Exception unused) {
                            WebPageConfig webPageConfig = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                            webPageConfig.setPageUrl(landing_page);
                            Unit unit = Unit.a;
                            Intent intent2 = new Intent(adBackupPlayActivity, (Class<?>) WebActivity.class);
                            intent2.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig);
                            adBackupPlayActivity.startActivity(intent2);
                        }
                    } else {
                        WebPageConfig webPageConfig2 = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                        webPageConfig2.setPageUrl(landing_page);
                        Unit unit2 = Unit.a;
                        Intent intent3 = new Intent(adBackupPlayActivity, (Class<?>) WebActivity.class);
                        intent3.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig2);
                        adBackupPlayActivity.startActivity(intent3);
                    }
                    break;
                }
                return Unit.a;
            default:
                int i4 = AdBackupPlayActivity.J;
                wi wiVar = new wi(adBackupPlayActivity);
                wiVar.c(Controller.AD_BACKUP);
                return wiVar;
        }
    }
}
