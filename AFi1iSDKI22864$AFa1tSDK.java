package com.appsflyer.internal;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFi1iSDKI22864$AFa1tSDK implements OnCompleteListener<IntegrityTokenResponse> {
    private /* synthetic */ AFi1fSDK getCurrencyIso4217Code;
    private final long getRevenue;

    public AFi1iSDKI22864$AFa1tSDK(AFi1fSDK aFi1fSDK, long j) {
        this.getCurrencyIso4217Code = aFi1fSDK;
        this.getRevenue = j;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(@NotNull Task<IntegrityTokenResponse> task) throws Throwable {
        Object objInvoke;
        String strA;
        task.getClass();
        long j = 0;
        if (task.isSuccessful()) {
            strA = task.getResult().a();
            j = 0;
            objInvoke = null;
        } else {
            try {
                Object[] objArr = {this.getCurrencyIso4217Code, task.getException()};
                Map map = AFi1jSDK.unregisterClient;
                Object method = map.get(-787587360);
                if (method == null) {
                    method = ((Class) AFi1jSDK.getCurrencyIso4217Code((char) View.MeasureSpec.getMode(0), ViewConfiguration.getTouchSlop() >> 8, 37 - View.MeasureSpec.getMode(0))).getMethod("getMediationNetwork", (Class) AFi1jSDK.getCurrencyIso4217Code((char) (ViewConfiguration.getTapTimeout() >> 16), 1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 37 - (ViewConfiguration.getLongPressTimeout() >> 16)), Exception.class);
                    map.put(-787587360, method);
                }
                objInvoke = ((Method) method).invoke(null, objArr);
                strA = null;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        Object[] objArr2 = {this.getCurrencyIso4217Code, Long.valueOf(this.getRevenue), strA, objInvoke};
        Map map2 = AFi1jSDK.unregisterClient;
        Object method2 = map2.get(-2107485570);
        if (method2 == null) {
            method2 = ((Class) AFi1jSDK.getCurrencyIso4217Code((char) View.MeasureSpec.makeMeasureSpec(0, 0), Color.red(0), 36 - TextUtils.lastIndexOf("", '0', 0, 0))).getMethod("getRevenue", (Class) AFi1jSDK.getCurrencyIso4217Code((char) TextUtils.getOffsetBefore("", 0), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 36 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), Long.TYPE, String.class, String.class);
            map2.put(-2107485570, method2);
        }
        ((Method) method2).invoke(null, objArr2);
        Object[] objArr3 = {this.getCurrencyIso4217Code};
        Object method3 = map2.get(649143009);
        if (method3 == null) {
            method3 = ((Class) AFi1jSDK.getCurrencyIso4217Code((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), (ViewConfiguration.getGlobalActionKeyTimeout() > j ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == j ? 0 : -1)) - 1, 37 - TextUtils.indexOf("", ""))).getMethod("getCurrencyIso4217Code", (Class) AFi1jSDK.getCurrencyIso4217Code((char) (ViewConfiguration.getTapTimeout() >> 16), (-1) - TextUtils.lastIndexOf("", '0', 0, 0), 'U' - AndroidCharacter.getMirror('0')));
            map2.put(649143009, method3);
        }
        ((CountDownLatch) ((Method) method3).invoke(null, objArr3)).countDown();
    }
}
