package defpackage;

import android.webkit.WebView;
import com.applovin.impl.b;
import com.applovin.impl.h5;
import com.applovin.impl.i5;
import com.applovin.impl.t8;
import com.applovin.impl.u5;
import com.applovin.impl.x2;
import com.applovin.impl.x4;
import com.applovin.impl.y1;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdReviewListener;
import io.bidmachine.DeviceInfo;
import io.bidmachine.internal.j;
import io.bidmachine.protobuf.sdk.MaskedSignals;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class v6c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ v6c(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                DeviceInfo deviceInfo = (DeviceInfo) obj3;
                MaskedSignals.Builder builder = (MaskedSignals.Builder) obj2;
                j jVar = (j) obj;
                String model = deviceInfo.getModel();
                if (model != null) {
                    builder.setModel(jr0.Y(jVar.a(tv.S(model))));
                }
                String hwv = deviceInfo.getHWV();
                if (hwv != null) {
                    builder.setHwv(jr0.Y(jVar.a(tv.S(hwv))));
                }
                break;
            case 1:
                t8.a((WebView) obj3, (String) obj2, (x4) obj);
                break;
            case 2:
                ((u5) obj3).b((i5) obj2, (h5.a) obj);
                break;
            case 3:
                x2.a((MaxAdReviewListener) obj3, (String) obj2, (MaxAd) obj);
                break;
            case 4:
                ((x4) obj3).b((Executor) obj2, (x4.b) obj);
                break;
            default:
                ((y1) obj3).a((b) obj2, (x4) obj);
                break;
        }
    }
}
