package defpackage;

import com.applovin.impl.r8;
import com.applovin.impl.s3;
import com.applovin.impl.w2;
import com.vungle.ads.internal.ui.z;
import com.vungle.ads.internal.v2;
import io.adjoe.foundation.x1;
import io.adjoe.foundation.y1;
import io.bidmachine.protobuf.InitRequest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p6c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p6c(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((r8) obj).a();
                break;
            case 1:
                ((s3) obj).notifyDataSetChanged();
                break;
            case 2:
                ((InitRequest.Builder) obj).setIfa("00000000-0000-0000-0000-000000000000");
                break;
            case 3:
                v2.a((v2) obj);
                break;
            case 4:
                ((w2) obj).notifyDataSetChanged();
                break;
            case 5:
                x1.a((y1) obj);
                break;
            default:
                z.a(true, (z) obj);
                break;
        }
    }
}
