package defpackage;

import android.os.ProfilingResult;
import android.view.View;
import android.widget.ImageView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.fragment.app.Fragment;
import com.applovin.impl.m5;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.crazymaple.eventtracking.apm.EventResult;
import com.crazymaple.eventtracking.apm.IngestStatus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.appchannel.AppDescImageDetailView;
import com.newleaf.app.android.victor.xbanner.XBanner;
import java.util.ConcurrentModificationException;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cp implements tp, XBanner.XBannerAdapter, d54 {
    public final /* synthetic */ int a;

    public /* synthetic */ cp(int i2) {
        this.a = i2;
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedCallback d(Object obj) {
        return (OnBackInvokedCallback) obj;
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedDispatcher e(Object obj) {
        return (OnBackInvokedDispatcher) obj;
    }

    public static /* bridge */ /* synthetic */ Class f() {
        return ProfilingResult.class;
    }

    public static /* synthetic */ void g() {
        throw new UnsupportedOperationException();
    }

    public static /* synthetic */ void h(int i2, String str) {
        throw new IllegalStateException(str + i2);
    }

    public static /* synthetic */ void j(Fragment fragment, String str) {
        throw new IllegalStateException(str + ((Object) fragment.toString()) + ((Object) " is already attached to a FragmentManager."));
    }

    public static /* synthetic */ void k(String str, Object obj, Object obj2) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    public static /* synthetic */ void m() {
        throw new ConcurrentModificationException();
    }

    @Override // defpackage.tp
    public boolean a(EventResult eventResult) {
        switch (this.a) {
            case 18:
                return eventResult.getStatus() == IngestStatus.INGEST_STATUS_ACCEPTED || eventResult.getStatus() == IngestStatus.INGEST_STATUS_REJECTED;
            default:
                return false;
        }
    }

    @Override // defpackage.d54
    public Object apply(Object obj) {
        return AppLovinNativeAdImpl.lambda$getCustomTabsSettings$1((m5) obj);
    }

    @Override // com.newleaf.app.android.victor.xbanner.XBanner.XBannerAdapter
    public void loadBanner(XBanner xBanner, Object obj, View view, int i2) {
        int i3 = AppDescImageDetailView.f;
        obj.getClass();
        ImageView imageView = (ImageView) view.findViewById(R.id.iv_app_detail_image);
        Set set = x94.a;
        String str = ((ov) obj).a;
        imageView.getClass();
        x94.m(str, imageView, z69.a(10.0f), Integer.valueOf(R.drawable.img_place_width150_height325_corner10), null, null, null, new Pair(Integer.valueOf(z69.i()), Integer.valueOf(z69.h() - 87)), false, false, false, null, 16240);
    }
}
