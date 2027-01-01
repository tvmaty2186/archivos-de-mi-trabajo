package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.crazymaple.eventtracking.CommonPropertiesProvider;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.crazymaple.im.config.CmImConfig;
import com.crazymaple.im.tracking.e;
import io.bidmachine.BuildInfo;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class st0 implements kq5, CommonPropertiesProvider, u2a {
    public final /* synthetic */ Context a;

    public /* synthetic */ st0(Context context) {
        this.a = context;
    }

    @Override // defpackage.u2a
    public v2a b(t2a t2aVar) {
        Context context = this.a;
        context.getClass();
        String str = t2aVar.b;
        c09 c09Var = t2aVar.c;
        c09Var.getClass();
        if (str != null && str.length() != 0) {
            return new o34(context, str, c09Var, true, true);
        }
        zg0.p("Must set a non-null database name to a configuration that uses the no backup directory.");
        return null;
    }

    @Override // defpackage.kq5
    public Object get() {
        return BuildInfo.lambda$new$0(this.a);
    }

    @Override // com.crazymaple.eventtracking.CommonPropertiesProvider
    public Map getProperties() {
        boolean z = e.f.get();
        Object obj = e.g.get();
        obj.getClass();
        Map map = (Map) obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        TimeZone timeZone = TimeZone.getDefault();
        String string = StringsKt.x0(CmImConfig.lang).toString();
        String str = CmImConfig.appId;
        String str2 = CmImConfig.channelId;
        String str3 = CmImConfig.clientVersion;
        String str4 = CmImConfig.deviceId;
        String str5 = Build.VERSION.RELEASE;
        if (str5 == null) {
            str5 = "";
        }
        String id = timeZone.getID();
        id.getClass();
        int offset = timeZone.getOffset(jCurrentTimeMillis) / 3600000;
        String str6 = CmImConfig.uid;
        if (string.length() == 0) {
            string = Locale.getDefault().getLanguage();
        }
        string.getClass();
        int iMyPid = Process.myPid();
        String str7 = Build.MODEL;
        String str8 = str7 != null ? str7 : "";
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str6.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(TrackingParamKeys.APP_ID, str);
        linkedHashMap.put(TrackingParamKeys.APP_CHANNEL_ID, str2);
        linkedHashMap.put(TrackingParamKeys.APP_VERSION, str3);
        linkedHashMap.put(TrackingParamKeys.DEVICE_ID, str4);
        linkedHashMap.put(TrackingParamKeys.OS_TYPE, "android");
        linkedHashMap.put(TrackingParamKeys.OS_VERSION, str5);
        linkedHashMap.put(TrackingParamKeys.OS_TIMEZONE_OFFSET, id + ",utc_offset" + String.format(Locale.US, "%+03d", Arrays.copyOf(new Object[]{Integer.valueOf(offset)}, 1)));
        linkedHashMap.put(TrackingParamKeys.OS_TIMESTAMP, Long.valueOf(jCurrentTimeMillis));
        linkedHashMap.put(TrackingParamKeys.APP_USER_ID, str6);
        yz0.t(linkedHashMap, TrackingParamKeys.APP_LANG, string, 0, TrackingParamKeys.DEVICE_NETWORK_TYPE);
        linkedHashMap.put(TrackingParamKeys.FRONT_BACK_TYPE, Integer.valueOf(z ? 1 : 0));
        linkedHashMap.put(TrackingParamKeys.APP_PROCESS_ID, Integer.valueOf(iMyPid));
        linkedHashMap.put(TrackingParamKeys.DEVICE_MODEL, str8);
        linkedHashMap.putAll(map);
        return linkedHashMap;
    }
}
