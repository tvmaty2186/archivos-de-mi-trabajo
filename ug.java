package defpackage;

import com.google.android.gms.ads.AdapterResponseInfo;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ug {
    public static void a(String str, String str2, String str3, LoadAdError loadAdError) {
        str.getClass();
        str3.getClass();
        loadAdError.getClass();
        c(loadAdError.getResponseInfo());
    }

    public static void b(String str, String str2, String str3, ResponseInfo responseInfo) {
        str.getClass();
        str3.getClass();
        c(responseInfo);
    }

    public static void c(ResponseInfo responseInfo) {
        if (responseInfo == null) {
            return;
        }
        AdapterResponseInfo loadedAdapterResponseInfo = responseInfo.getLoadedAdapterResponseInfo();
        List<AdapterResponseInfo> adapterResponses = responseInfo.getAdapterResponses();
        adapterResponses.getClass();
        int i2 = 0;
        for (Object obj : adapterResponses) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            AdapterResponseInfo adapterResponseInfo = (AdapterResponseInfo) obj;
            adapterResponseInfo.getAdError();
            if (adapterResponseInfo != loadedAdapterResponseInfo && loadedAdapterResponseInfo != null && Intrinsics.b(adapterResponseInfo.getAdapterClassName(), loadedAdapterResponseInfo.getAdapterClassName())) {
                Intrinsics.b(adapterResponseInfo.getAdSourceInstanceId(), loadedAdapterResponseInfo.getAdSourceInstanceId());
            }
            i2 = i3;
        }
    }
}
