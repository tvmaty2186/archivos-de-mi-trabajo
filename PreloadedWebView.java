package com.unity3d.ads.core.domain.adload;

import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.WebViewBridge;
import com.unity3d.ads.adplayer.model.LoadEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/unity3d/ads/core/domain/adload/PreloadedWebView;", "", "adPlayer", "Lcom/unity3d/ads/adplayer/AdPlayer;", "bridge", "Lcom/unity3d/ads/adplayer/WebViewBridge;", "loadEvent", "Lcom/unity3d/ads/adplayer/model/LoadEvent;", "<init>", "(Lcom/unity3d/ads/adplayer/AdPlayer;Lcom/unity3d/ads/adplayer/WebViewBridge;Lcom/unity3d/ads/adplayer/model/LoadEvent;)V", "getAdPlayer", "()Lcom/unity3d/ads/adplayer/AdPlayer;", "getBridge", "()Lcom/unity3d/ads/adplayer/WebViewBridge;", "getLoadEvent", "()Lcom/unity3d/ads/adplayer/model/LoadEvent;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PreloadedWebView {

    @NotNull
    private final AdPlayer adPlayer;

    @NotNull
    private final WebViewBridge bridge;

    @NotNull
    private final LoadEvent loadEvent;

    public PreloadedWebView(@NotNull AdPlayer adPlayer, @NotNull WebViewBridge webViewBridge, @NotNull LoadEvent loadEvent) {
        adPlayer.getClass();
        webViewBridge.getClass();
        loadEvent.getClass();
        this.adPlayer = adPlayer;
        this.bridge = webViewBridge;
        this.loadEvent = loadEvent;
    }

    public static /* synthetic */ PreloadedWebView copy$default(PreloadedWebView preloadedWebView, AdPlayer adPlayer, WebViewBridge webViewBridge, LoadEvent loadEvent, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            adPlayer = preloadedWebView.adPlayer;
        }
        if ((i2 & 2) != 0) {
            webViewBridge = preloadedWebView.bridge;
        }
        if ((i2 & 4) != 0) {
            loadEvent = preloadedWebView.loadEvent;
        }
        return preloadedWebView.copy(adPlayer, webViewBridge, loadEvent);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AdPlayer getAdPlayer() {
        return this.adPlayer;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WebViewBridge getBridge() {
        return this.bridge;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LoadEvent getLoadEvent() {
        return this.loadEvent;
    }

    @NotNull
    public final PreloadedWebView copy(@NotNull AdPlayer adPlayer, @NotNull WebViewBridge bridge, @NotNull LoadEvent loadEvent) {
        adPlayer.getClass();
        bridge.getClass();
        loadEvent.getClass();
        return new PreloadedWebView(adPlayer, bridge, loadEvent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreloadedWebView)) {
            return false;
        }
        PreloadedWebView preloadedWebView = (PreloadedWebView) other;
        return Intrinsics.b(this.adPlayer, preloadedWebView.adPlayer) && Intrinsics.b(this.bridge, preloadedWebView.bridge) && Intrinsics.b(this.loadEvent, preloadedWebView.loadEvent);
    }

    @NotNull
    public final AdPlayer getAdPlayer() {
        return this.adPlayer;
    }

    @NotNull
    public final WebViewBridge getBridge() {
        return this.bridge;
    }

    @NotNull
    public final LoadEvent getLoadEvent() {
        return this.loadEvent;
    }

    public int hashCode() {
        return this.loadEvent.hashCode() + ((this.bridge.hashCode() + (this.adPlayer.hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "PreloadedWebView(adPlayer=" + this.adPlayer + ", bridge=" + this.bridge + ", loadEvent=" + this.loadEvent + ')';
    }
}
