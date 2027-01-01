package defpackage;

import com.facebook.appevents.AppEvent;
import com.facebook.appevents.gps.ara.a;
import com.facebook.appevents.ondeviceprocessing.RemoteServiceWrapper$EventType;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class va4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ AppEvent c;

    public /* synthetic */ va4(String str, AppEvent appEvent, int i2) {
        this.a = i2;
        this.b = str;
        this.c = appEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        AppEvent appEvent = this.c;
        String str = this.b;
        switch (i2) {
            case 0:
                if (!st1.a.contains(a.class)) {
                    try {
                        str.getClass();
                        a.a.c(str, appEvent);
                    } catch (Throwable th) {
                        st1.a(a.class, th);
                        return;
                    }
                    break;
                }
                break;
            default:
                Set set = st1.a;
                if (!set.contains(ge7.class)) {
                    try {
                        str.getClass();
                        List listB = kotlin.collections.a.b(appEvent);
                        ds8 ds8Var = ds8.b;
                        if (!set.contains(ds8.class)) {
                            try {
                                listB.getClass();
                                ds8.b.m(RemoteServiceWrapper$EventType.CUSTOM_APP_EVENTS, str, listB);
                            } catch (Throwable th2) {
                                st1.a(ds8.class, th2);
                                return;
                            }
                            break;
                        }
                    } catch (Throwable th3) {
                        st1.a(ge7.class, th3);
                    }
                }
                break;
        }
    }
}
