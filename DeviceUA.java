package com.cms.ad.sdk.device;

import android.content.Context;
import android.webkit.WebSettings;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/cms/ad/sdk/device/DeviceUA;", "", "<init>", "()V", "TAG", "", "cachedSystemUA", "getSystemUserAgent", "context", "Landroid/content/Context;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeviceUA {

    @NotNull
    private final String TAG = "DeviceUA";

    @Nullable
    private String cachedSystemUA;

    @NotNull
    public final String getSystemUserAgent(@NotNull Context context) {
        context.getClass();
        String str = this.cachedSystemUA;
        if (str != null) {
            str.getClass();
            return str;
        }
        try {
            this.cachedSystemUA = WebSettings.getDefaultUserAgent(context);
        } catch (Exception unused) {
            String property = System.getProperty("http.agent");
            if (property == null) {
                property = "";
            }
            this.cachedSystemUA = property;
        }
        String str2 = this.cachedSystemUA;
        str2.getClass();
        return str2;
    }
}
