package defpackage;

import com.cms.ad.sdk.store.AdPoint;
import com.cms.ad.sdk.store.AdPointDao_Impl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xd implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ AdPointDao_Impl b;
    public final /* synthetic */ AdPoint c;

    public /* synthetic */ xd(AdPointDao_Impl adPointDao_Impl, AdPoint adPoint, int i2) {
        this.a = i2;
        this.b = adPointDao_Impl;
        this.c = adPoint;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        AdPoint adPoint = this.c;
        AdPointDao_Impl adPointDao_Impl = this.b;
        g29 g29Var = (g29) obj;
        switch (i2) {
            case 0:
                return AdPointDao_Impl.insert$lambda$0(adPointDao_Impl, adPoint, g29Var);
            default:
                return AdPointDao_Impl.update$lambda$0(adPointDao_Impl, adPoint, g29Var);
        }
    }
}
