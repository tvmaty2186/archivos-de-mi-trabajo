package com.crazymaple.im.tracking;

import com.crazymaple.im.client.ClientLogger;
import com.crazymaple.im.config.CmImConfig;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.aw0;
import defpackage.ez9;
import defpackage.kb1;
import defpackage.t76;
import java.security.SecureRandom;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public static final AtomicBoolean a = new AtomicBoolean(false);
    public static volatile Function1 b = new CmImTrackingEvents$sink$1(e.a);

    public static void a(Integer num, String str, String str2) {
        str.getClass();
        Map mapC = c(num, str2);
        if (StringsKt.V(str)) {
            str = ServiceProvider.NAMED_SDK;
        }
        e("im_error", "client_error", null, kotlin.collections.b.l(mapC, new Pair("stage", str)));
    }

    public static Map b(long j, String str) {
        return j >= 0 ? t76.c(new Pair(str, Long.valueOf(j))) : kotlin.collections.b.d();
    }

    public static Map c(Integer num, String str) {
        MapBuilder mapBuilder = new MapBuilder();
        String strK = null;
        if (str != null) {
            String strReplace = str.replace('\r', ' ');
            strReplace.getClass();
            String strReplace2 = strReplace.replace('\n', ' ');
            strReplace2.getClass();
            String string = StringsKt.x0(strReplace2).toString();
            if (string != null) {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    strK = ez9.K(256, string);
                }
            }
        }
        if (strK != null) {
            mapBuilder.put("reason", strK);
        }
        if (num != null) {
            mapBuilder.put("code", Integer.valueOf(num.intValue()));
        }
        return mapBuilder.build();
    }

    public static void d(boolean z) {
        a.set(z);
    }

    public static void e(String str, String str2, String str3, Map map) {
        String str4 = CmImConfig.deviceId + ':' + (new SecureRandom().nextInt(90000000) + 10000000) + ':' + System.currentTimeMillis();
        ByteString.Companion.getClass();
        kb1 kb1Var = new kb1(str, map, str2, str3, aw0.c(str4).base64(), Long.valueOf(System.currentTimeMillis()));
        ClientLogger.d("CMS_IM_LOG", "IM tracking: _event_name=" + str + ", _sub_event_name=" + str2);
        b.invoke(kb1Var);
    }

    public static void f(String str, Map map) {
        if (a.get()) {
            e("im_connect", str, null, map);
        }
    }
}
