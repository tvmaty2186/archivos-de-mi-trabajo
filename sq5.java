package defpackage;

import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.domain.LegacyShowUseCase;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class sq5 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Listeners b;
    public final /* synthetic */ String c;

    public /* synthetic */ sq5(Listeners listeners, String str, int i2) {
        this.a = i2;
        this.b = listeners;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return LegacyShowUseCase.showClicked$lambda$7(this.b, this.c);
            case 1:
                return LegacyShowUseCase.showStarted$lambda$6(this.b, this.c);
            case 2:
                return LegacyShowUseCase.bannerLeftApplication$lambda$4(this.b, this.c);
            default:
                return LegacyShowUseCase.showReceivedReward$lambda$3(this.b, this.c);
        }
    }
}
