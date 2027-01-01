package defpackage;

import com.crazymaple.apm.ApmNativeCredentials;
import com.newleaf.app.android.victor.ad.f;
import com.unity3d.ads.adplayer.WebViewAdPlayer;
import com.unity3d.ads.core.domain.adquality.AndroidUpdateAdQualitySessionToken;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class sc implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ sc(String str, int i2) {
        this.a = i2;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        String str = this.b;
        switch (i2) {
            case 0:
                LinkedHashSet linkedHashSet = f.a;
                qc qcVarH = f.h("onCatalogOpened");
                if (qcVarH != null) {
                    int i3 = qcVarH.b;
                    long j = qcVarH.a;
                    StringBuilder sbL = v10.l(i3, "AdJoe onCatalogOpened, type=", str, ", activityHash=", ", requestId=");
                    sbL.append(j);
                    rv.S("AdJoeOfferWallManager", sbL.toString());
                    f.d(qcVarH, false);
                }
                return Unit.a;
            case 1:
                return AndroidUpdateAdQualitySessionToken.invoke$lambda$0(str);
            case 2:
                return new br(str, ApmNativeCredentials.secret());
            case 3:
                return "handleJsCommand - ".concat(str);
            default:
                return WebViewAdPlayer.onBroadcastEvent$lambda$23(str);
        }
    }
}
