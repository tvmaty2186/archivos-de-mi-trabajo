package com.cms.ad.sdk.core;

import androidx.core.app.NotificationCompat;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001¨\u0006\b"}, d2 = {"Lcom/cms/ad/sdk/core/NotifyWithTool;", "", "<init>", "()V", NotificationCompat.CATEGORY_CALL, "code", "", "any", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NotifyWithTool {
    public static /* synthetic */ Object call$default(NotifyWithTool notifyWithTool, int i2, Object obj, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            obj = null;
        }
        return notifyWithTool.call(i2, obj);
    }

    @Nullable
    public final Object call(int code, @Nullable Object any) {
        AdServiceConfig adServiceConfig;
        if (code != 10000 || (adServiceConfig = AdSdkCore.INSTANCE.getAdServiceConfig()) == null) {
            return null;
        }
        return adServiceConfig.getJson();
    }
}
