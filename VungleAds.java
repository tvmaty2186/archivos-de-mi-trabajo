package com.vungle.ads;

import android.app.Application;
import android.content.Context;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.fpd.FirstPartyData;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.v2;
import com.vungle.ads.internal.y2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/vungle/ads/VungleAds;", "", "()V", "Companion", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class VungleAds {

    @NotNull
    public static final String TAG = "VungleAds";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static y2 a = new y2();
    public static v2 b = new v2();

    @NotNull
    public static final FirstPartyData firstPartyData = new FirstPartyData();

    public static final void deInit(@NotNull Context context) {
        INSTANCE.deInit(context);
    }

    public static final void getBiddingToken(@NotNull Context context, @NotNull BidTokenCallback bidTokenCallback) {
        INSTANCE.getBiddingToken(context, bidTokenCallback);
    }

    @NotNull
    public static final String getSdkVersion() {
        return INSTANCE.getSdkVersion();
    }

    public static final void init(@NotNull Context context, @NotNull String str, @NotNull InitializationListener initializationListener) {
        INSTANCE.init(context, str, initializationListener);
    }

    public static final boolean isInitialized() {
        return INSTANCE.isInitialized();
    }

    public static final boolean isInline(@NotNull String str) {
        return INSTANCE.isInline(str);
    }

    public static final void setIntegrationName(@NotNull String str, @NotNull String str2) {
        INSTANCE.setIntegrationName(str, str2);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(bv = {}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\b\u0010\u000b\u001a\u00020\nH\u0007J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\fH\u0007J\b\u0010\u000e\u001a\u00020\u0004H\u0007J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0004H\u0007J\u0018\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0007J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/vungle/ads/VungleAds$Companion;", "", "Landroid/content/Context;", "context", "", "appId", "Lcom/vungle/ads/InitializationListener;", "callback", "", "init", "", "isInitialized", "Lcom/vungle/ads/BidTokenCallback;", "getBiddingToken", "getSdkVersion", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "isInline", "integrationName", "version", "setIntegrationName", "deInit", "TAG", "Ljava/lang/String;", "Lcom/vungle/ads/fpd/FirstPartyData;", "firstPartyData", "Lcom/vungle/ads/fpd/FirstPartyData;", "Lcom/vungle/ads/internal/v2;", "initializer", "Lcom/vungle/ads/internal/v2;", "Lcom/vungle/ads/internal/y2;", "vungleInternal", "Lcom/vungle/ads/internal/y2;", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void deInit(@NotNull Context context) {
            context.getClass();
            VungleAds.b.a();
        }

        public final void getBiddingToken(@NotNull Context context, @NotNull BidTokenCallback callback) {
            context.getClass();
            callback.getClass();
            VungleAds.a.getClass();
            y2.a(context, callback);
        }

        @NotNull
        public final String getSdkVersion() {
            VungleAds.a.getClass();
            return BuildConfig.VERSION_NAME;
        }

        public final void init(@NotNull Context context, @NotNull String appId, @NotNull InitializationListener callback) {
            context.getClass();
            appId.getClass();
            callback.getClass();
            if (!(context instanceof Application)) {
                context = context.getApplicationContext();
            }
            v2 v2Var = VungleAds.b;
            context.getClass();
            v2Var.a(context, appId, callback);
        }

        public final boolean isInitialized() {
            return VungleAds.b.a.get();
        }

        public final boolean isInline(@NotNull String placementId) {
            placementId.getClass();
            ConfigManager.INSTANCE.getClass();
            j3 j3VarA = ConfigManager.a(placementId);
            if (j3VarA != null) {
                return j3VarA.f();
            }
            return false;
        }

        public final void setIntegrationName(@NotNull String integrationName, @NotNull String version) {
            integrationName.getClass();
            version.getClass();
            VungleAds.b.a(integrationName, version);
        }

        public Companion() {
        }
    }
}
