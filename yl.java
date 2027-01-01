package defpackage;

import android.util.SparseArray;
import com.unity3d.ads.core.domain.adquality.AndroidInitializeAdQuality;
import io.bidmachine.iab.mraid.MraidActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class yl implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Throwable b;

    public /* synthetic */ yl(Throwable th, int i2) {
        this.a = i2;
        this.b = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Throwable th = this.b;
        switch (i2) {
            case 0:
                return AndroidInitializeAdQuality.reportLoadFailure$lambda$3(th);
            default:
                SparseArray sparseArray = MraidActivity.e;
                return "Exception during showing MraidActivity: " + th;
        }
    }
}
