package defpackage;

import com.unity3d.ads.adplayer.WebViewAdPlayer;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class cqb implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ byte[] b;

    public /* synthetic */ cqb(byte[] bArr, int i2) {
        this.a = i2;
        this.b = bArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        byte[] bArr = this.b;
        switch (i2) {
            case 0:
                return WebViewAdPlayer.sendUserConsentChange$lambda$21(bArr);
            case 1:
                return WebViewAdPlayer.sendPrivacyFsmChange$lambda$22(bArr);
            default:
                return WebViewAdPlayer.onAllowedPiiChange$lambda$24(bArr);
        }
    }
}
