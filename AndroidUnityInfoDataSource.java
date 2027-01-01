package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import com.tapjoy.TJKeyValueStorageKt;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.preferences.AndroidPreferences;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0012\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\bH\u0002R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidUnityInfoDataSource;", "", "contextProvider", "Lkotlin/Function0;", "Landroid/content/Context;", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "getUnityInstallationId", "", "getUnityMegaSessionId", "getPlayerPrefId", TJKeyValueStorageKt.KEY, "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidUnityInfoDataSource {

    @NotNull
    private final Function0<Context> contextProvider;

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidUnityInfoDataSource(@NotNull Function0<? extends Context> function0) {
        function0.getClass();
        this.contextProvider = function0;
    }

    private final String getPlayerPrefId(String key) {
        String packageName;
        String string;
        Context context = (Context) this.contextProvider.invoke();
        if (context == null || (packageName = context.getPackageName()) == null || (string = AndroidPreferences.getString(packageName.concat(".v2.playerprefs"), key)) == null || StringsKt.V(string)) {
            return null;
        }
        return string;
    }

    @Nullable
    public final String getUnityInstallationId() {
        return getPlayerPrefId(UnityAdsConstants.Preferences.PREF_KEY_UNITY_INSTALLATION_ID);
    }

    @Nullable
    public final String getUnityMegaSessionId() {
        return getPlayerPrefId(UnityAdsConstants.Preferences.PREF_KEY_UNITY_MEGA_SESSION_ID);
    }
}
