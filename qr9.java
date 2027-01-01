package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import androidx.lifecycle.b;
import com.crazymaple.common.base.AppConfig;
import com.google.gson.Gson;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.SplashFragment;
import com.newleaf.app.android.victor.SplashFragment$startSplashFlow$lambda$0$0$0$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.SplashFragment$startSplashFlow$lambda$1$0$0$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.bean.AppLinkDetail;
import com.newleaf.app.android.victor.common.h;
import com.newleaf.app.android.victor.deeplink.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class qr9 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SplashFragment b;

    public /* synthetic */ qr9(SplashFragment splashFragment, int i2) {
        this.a = i2;
        this.b = splashFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Integer numIsFromH5;
        ClipData.Item itemAt;
        int i2 = this.a;
        int i3 = 0;
        int i4 = 3;
        SplashFragment splashFragment = this.b;
        switch (i2) {
            case 0:
                try {
                    ki1.C(b.a(splashFragment), null, null, new SplashFragment$startSplashFlow$lambda$1$0$0$$inlined$withOnResumed$1(splashFragment, null, splashFragment), 3);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case 1:
                splashFragment.n(new qr9(splashFragment, i4));
                break;
            case 2:
                splashFragment.c = true;
                splashFragment.n(new qr9(splashFragment, i3));
                break;
            default:
                com.newleaf.app.android.victor.deeplink.b bVar = com.newleaf.app.android.victor.deeplink.b.I;
                bVar.getClass();
                try {
                    Object systemService = AppConfig.INSTANCE.getApplication().getSystemService("clipboard");
                    systemService.getClass();
                    ClipboardManager clipboardManager = (ClipboardManager) systemService;
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    CharSequence text = (primaryClip == null || (itemAt = primaryClip.getItemAt(0)) == null) ? null : itemAt.getText();
                    if (!TextUtils.isEmpty(text)) {
                        Gson gson = qc4.a;
                        text.getClass();
                        Object objFromJson = gson.fromJson(text.toString(), new d52().getType());
                        objFromJson.getClass();
                        AppLinkDetail appLinkDetail = (AppLinkDetail) objFromJson;
                        if (TextUtils.equals("cmsvictor", appLinkDetail.getScheme()) && (numIsFromH5 = appLinkDetail.isFromH5()) != null && numIsFromH5.intValue() == 2) {
                            bVar.e = appLinkDetail;
                            h hVar = h.a;
                            h.c();
                            a.a(bVar.h(), TtmlNode.END, 1, text.toString(), null, 0L, 0, 56);
                            clipboardManager.setPrimaryClip(ClipData.newPlainText(null, null));
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                try {
                    ki1.C(b.a(splashFragment), null, null, new SplashFragment$startSplashFlow$lambda$0$0$0$$inlined$withOnResumed$1(splashFragment, null, splashFragment), 3);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                break;
        }
        return Unit.a;
    }
}
