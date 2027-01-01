package defpackage;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import com.google.common.collect.c2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class sb2 implements Spatializer$OnSpatializerStateChangedListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sb2(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                c2 c2Var = cc2.f424i;
                ((cc2) obj).d();
                break;
            default:
                c2 c2Var2 = dc2.j;
                ((dc2) obj).e();
                break;
        }
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                c2 c2Var = cc2.f424i;
                ((cc2) obj).d();
                break;
            default:
                c2 c2Var2 = dc2.j;
                ((dc2) obj).e();
                break;
        }
    }
}
