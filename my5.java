package defpackage;

import android.adservices.measurement.MeasurementManager;
import android.media.MediaCodecInfo;
import android.os.Bundle;
import com.crazymaple.im.client.ClientLogger;
import com.facebook.login.widget.LoginButton;
import com.facebook.react.views.drawer.ReactDrawerLayoutManager;
import com.facebook.react.views.image.ReactImageManager;
import com.facebook.react.views.modal.ReactModalHostManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.facebook.react.views.safeareaview.ReactSafeAreaViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollViewManager;
import com.facebook.react.views.scroll.ReactScrollViewManager;
import com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager;
import com.facebook.react.views.switchview.ReactSwitchManager;
import com.facebook.react.views.text.PreparedLayoutTextViewManager;
import com.facebook.react.views.text.ReactTextViewManager;
import com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageViewManager;
import com.facebook.react.views.textinput.ReactTextInputManager;
import com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager;
import com.facebook.react.views.view.ReactViewManager;
import com.google.android.material.carousel.MaskableFrameLayout;
import com.mbridge.msdk.config.component.log.LogCpt;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.tracker.e;
import com.mbridge.msdk.tracker.f;
import com.newleaf.app.android.victor.MainActivity;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class my5 implements f, y9, ClientLogger.Logger, Provider, ah9, lc6, mc6, ju0 {
    public final /* synthetic */ int a;

    public /* synthetic */ my5(int i2) {
        this.a = i2;
    }

    public static /* bridge */ /* synthetic */ MeasurementManager e(Object obj) {
        return (MeasurementManager) obj;
    }

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint f(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static /* bridge */ /* synthetic */ Class g() {
        return MeasurementManager.class;
    }

    public static /* synthetic */ void h(String str) {
        throw new RuntimeException(str);
    }

    public static /* synthetic */ void i(String str, Object obj, Object obj2) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    public static /* synthetic */ void j(String str, Object obj, Object obj2, Object obj3) {
        throw new RuntimeException(str + obj + obj2 + obj3);
    }

    @Override // defpackage.lc6, defpackage.mc6
    public int a(Object obj) {
        switch (this.a) {
            case 26:
                String str = ((yb6) obj).a;
                if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
                    return 1;
                }
                return (jya.a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
            case 27:
                String str2 = ((xb6) obj).a;
                if (str2.startsWith("OMX.google") || str2.startsWith("c2.android")) {
                    return 1;
                }
                return (iya.a >= 26 || !str2.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
            default:
                return ((xb6) obj).a.startsWith("OMX.google") ? 1 : 0;
        }
    }

    @Override // defpackage.ju0
    public ku0 b(Bundle bundle) {
        String string = bundle.getString(Integer.toString(0, 36), "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(Integer.toString(1, 36));
        md6 md6Var = bundle2 == null ? md6.f : new md6(bundle2.getLong(Integer.toString(0, 36), C.TIME_UNSET), bundle2.getLong(Integer.toString(1, 36), C.TIME_UNSET), bundle2.getLong(Integer.toString(2, 36), C.TIME_UNSET), bundle2.getFloat(Integer.toString(3, 36), -3.4028235E38f), bundle2.getFloat(Integer.toString(4, 36), -3.4028235E38f));
        Bundle bundle3 = bundle.getBundle(Integer.toString(2, 36));
        be6 be6Var = bundle3 == null ? be6.G : (be6) be6.H.b(bundle3);
        Bundle bundle4 = bundle.getBundle(Integer.toString(3, 36));
        jd6 jd6Var = bundle4 == null ? jd6.g : (jd6) hd6.f.b(bundle4);
        Bundle bundle5 = bundle.getBundle(Integer.toString(4, 36));
        return new td6(string, jd6Var, null, md6Var, be6Var, bundle5 == null ? qd6.c : (qd6) qd6.d.b(bundle5));
    }

    @Override // defpackage.ah9
    public hs1 c(hs1 hs1Var) {
        int i2 = MaskableFrameLayout.f;
        return hs1Var instanceof h0 ? new y71(((h0) hs1Var).a) : hs1Var;
    }

    @Override // com.crazymaple.im.client.ClientLogger.Logger
    public void d(String str, String str2) {
        boolean z = MainActivity.P;
        str.getClass();
        str2.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // javax.inject.Provider
    public Object get() {
        switch (this.a) {
            case 6:
                return new ReactSafeAreaViewManager();
            case 7:
                return new ReactScrollViewManager(null, 1, 0 == true ? 1 : 0);
            case 8:
                return new ReactSwitchManager();
            case 9:
                return new SwipeRefreshLayoutManager();
            case 10:
                return new FrescoBasedReactTextInlineImageViewManager(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            case 11:
                return new ReactImageManager(null, null, null, 7, null);
            case 12:
                return new ReactDrawerLayoutManager();
            case 13:
                return new ReactModalHostManager();
            case 14:
                return new ReactTextInputManager();
            case 15:
                int i2 = 1;
                return d12.c.enablePreparedTextLayout() ? new PreparedLayoutTextViewManager(null, i2, 0 == true ? 1 : 0) : new ReactTextViewManager(0 == true ? 1 : 0, i2, 0 == true ? 1 : 0);
            case 16:
                return new ReactViewManager();
            case 17:
                return new ReactUnimplementedViewManager();
            case 18:
                return new ReactHorizontalScrollViewManager(null, 1, 0 == true ? 1 : 0);
            case 19:
                return new ReactHorizontalScrollContainerViewManager();
            default:
                return new ReactProgressBarViewManager();
        }
    }

    public void k(Throwable th) {
        boolean z = MainActivity.P;
    }

    @Override // defpackage.y9
    public void onActivityResult(Object obj) {
        int i2 = LoginButton.y;
    }

    @Override // com.mbridge.msdk.tracker.f
    public boolean a(e eVar) {
        return LogCpt.a(eVar);
    }
}
