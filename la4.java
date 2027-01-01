package defpackage;

import com.cms.ad.sdk.strategy.admob.GoogleMobileAdsInitializer;
import io.ktor.http.Url;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class la4 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;

    public /* synthetic */ la4(List list, int i2) {
        this.a = i2;
        this.b = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        List list = this.b;
        switch (i2) {
            case 0:
                return GoogleMobileAdsInitializer.startInitialization$lambda$3(list);
            case 1:
                return ((KType) list.get(0)).getClassifier();
            case 2:
                return ((KType) list.get(0)).getClassifier();
            default:
                return Url.segments_delegate$lambda$1(list);
        }
    }
}
