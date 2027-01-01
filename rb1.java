package defpackage;

import android.view.View;
import android.view.WindowInsets;
import com.applovin.impl.k8;
import com.applovin.impl.sdk.l;
import com.cms.ad.sdk.splashfullscreen.CmsSplashFullScreenAdActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rb1 implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rb1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return CmsSplashFullScreenAdActivity.applySystemBarInsets$lambda$0((CmsSplashFullScreenAdActivity) obj, view, windowInsets);
            default:
                return k8.a((l) obj, view, windowInsets);
        }
    }
}
