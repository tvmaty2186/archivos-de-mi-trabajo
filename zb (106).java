package com.bytedance.sdk.openadsdk.core.ok.ycx;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Process;
import android.util.ArrayMap;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.utils.thx;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.oty.sya;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    private static volatile zb ycx;
    private final ArrayList<String> zb = new ArrayList<>();
    private final AtomicBoolean sya = new AtomicBoolean(false);
    private long dj = System.currentTimeMillis();
    private long lud = 0;
    private long lt = 0;
    private String ul = "";
    private String fby = "";
    private String jw = "";
    private boolean jc = false;
    private boolean ea = false;

    public String ycx(String str, long j, int i2) {
        String string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = jCurrentTimeMillis - this.lud;
        long j3 = jCurrentTimeMillis - j;
        int i3 = j3 < 500 ? 1 : 0;
        if (this.sya.get() && this.ea) {
            i3 |= 2;
        }
        if (!this.sya.get() && this.lt >= DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS && j2 < 1000) {
            i3 = this.fby.equals(this.jw) ? i3 | 4 : i3 | 8;
        }
        try {
            string = new JSONObject().put("rst", i3).put("adtag", str).put("bakdur", this.lt).put("rit", i2).put("poptime", j2).put("unlocktime", j3).put("bakground", this.sya).put("alert", this.ea).put(NotificationCompat.CATEGORY_SYSTEM, this.jc).put("actsize", this.zb.size()).put("mutiproc", true ^ thx.ycx(pmi.ycx())).toString();
        } catch (JSONException e) {
            sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiWTaxoyYdG0lyeHK86", "euoenQyrSs+FSdx7gwOTLVg=", "XOs5twK/YuaEed9SmzKoLVjlH5AQqWXT", Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE);
            string = "";
        }
        this.ul = "";
        this.lt = 0L;
        this.lud = 0L;
        this.dj = System.currentTimeMillis();
        return string;
    }

    public void zb(Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.zb.contains(localClassName)) {
            this.zb.remove(localClassName);
        }
        if (this.zb.size() == 0) {
            this.dj = System.currentTimeMillis();
            this.sya.set(true);
            this.fby = localClassName;
        }
    }

    private static int ycx(Context context, String str) {
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiWTaxoyYdG0lyeHK86", "euoenQyrSs+FSdx7gwOTLVg=", "WOYolgiPbMuGetJPgRizO1LhIw==", 68);
            return -1;
        }
    }

    private static boolean ycx(Context context) {
        ApplicationInfo applicationInfo;
        return (context == null || (applicationInfo = context.getApplicationInfo()) == null || (applicationInfo.flags & 1) <= 0) ? false : true;
    }

    public void ycx(Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.zb.size() == 0) {
            this.ul = localClassName;
            this.lud = System.currentTimeMillis();
            this.lt = System.currentTimeMillis() - this.dj;
            this.sya.set(false);
        }
        if (!this.zb.contains(localClassName)) {
            this.zb.add(localClassName);
        }
        if (localClassName.contains("com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity") || localClassName.contains("com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity")) {
            return;
        }
        this.jw = localClassName;
    }

    private void ycx() {
        int size;
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", null);
            boolean z = true;
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            ArrayMap arrayMap = (ArrayMap) declaredField.get(objInvoke);
            if (arrayMap != null && (size = arrayMap.size()) > 0) {
                Class<?> cls2 = Class.forName("android.app.ActivityThread$ActivityClientRecord");
                Field declaredField2 = cls2.getDeclaredField("stopped");
                declaredField2.setAccessible(true);
                Field declaredField3 = cls2.getDeclaredField("activity");
                declaredField3.setAccessible(true);
                for (int i2 = 0; i2 < size; i2++) {
                    Object objValueAt = arrayMap.valueAt(i2);
                    if (!((Boolean) declaredField2.get(objValueAt)).booleanValue()) {
                        String localClassName = ((Activity) declaredField3.get(objValueAt)).getLocalClassName();
                        if (!this.zb.contains(localClassName)) {
                            this.zb.add(localClassName);
                        }
                    }
                }
                AtomicBoolean atomicBoolean = this.sya;
                if (this.zb.size() > 0) {
                    z = false;
                }
                atomicBoolean.set(z);
            }
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiWTaxoyYdG0lyeHK86", "euoenQyrSs+FSdx7gwOTLVg=", "UuAkgSK/fc6WQ8NEpR+mJw==", 162);
        }
    }

    public static zb ycx(Application application) {
        if (ycx == null) {
            synchronized (zb.class) {
                try {
                    if (ycx == null) {
                        zb zbVar = new zb();
                        ycx = zbVar;
                        zbVar.jc = ycx((Context) application);
                        ycx.ea = ycx(application.getApplicationContext(), "android.permission.SYSTEM_ALERT_WINDOW") == 0;
                        ycx.ycx();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }
}
