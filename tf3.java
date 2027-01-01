package defpackage;

import com.google.android.exoplayer2.a;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class tf3 implements k2a {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tf3(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.k2a
    public final Object get() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(((AtomicBoolean) obj).get());
            case 1:
                return Boolean.valueOf(((a) obj).y);
            default:
                return Boolean.valueOf(((io.bidmachine.media3.exoplayer.a) obj).D);
        }
    }
}
