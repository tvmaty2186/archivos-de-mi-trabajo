package com.mbridge.msdk.video.signal;

import android.app.Activity;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.mbridge.msdk.out.NativeListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public interface a extends e {

    /* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0315a extends NativeListener.NativeTrackingListener {
        void a();

        void a(int i2, String str);

        void a(boolean z);

        void onInitSuccess();
    }

    void a(int i2);

    void a(int i2, String str);

    void a(InterfaceC0315a interfaceC0315a);

    void a(String str);

    void a(boolean z);

    boolean a();

    int b();

    void b(int i2);

    void b(boolean z);

    String c();

    void c(int i2);

    int d();

    void d(int i2);

    String e();

    void e(int i2);

    String f(int i2);

    void f();

    String g();

    void g(int i2);

    void h();

    int i();

    void release();

    void setActivity(Activity activity);

    void setAdEvents(AdEvents adEvents);

    void setAdSession(AdSession adSession);

    void setRewardUnitSetting(com.mbridge.msdk.videocommon.setting.c cVar);

    void setUnitId(String str);

    void setVideoEvents(MediaEvents mediaEvents);

    void setWebViewFront(int i2);
}
