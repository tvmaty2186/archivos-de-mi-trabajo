package defpackage;

import android.graphics.Bitmap;
import com.applovin.impl.g3;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.facebook.internal.n0;
import com.facebook.login.widget.ProfilePictureView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ba6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ba6(int i2, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.a = i2;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
        this.f = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        boolean z = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (i2) {
            case 0:
                ((MaxFullscreenAdImpl.b) obj4).a((MaxAd) obj3, z, (g3) obj2, (MaxError) obj);
                break;
            default:
                n0 n0Var = (n0) obj4;
                n0Var.getClass();
                ProfilePictureView.a((ProfilePictureView) ((kw3) obj).b, new h20(n0Var, (Exception) obj3, z, (Bitmap) obj2));
                break;
        }
    }
}
