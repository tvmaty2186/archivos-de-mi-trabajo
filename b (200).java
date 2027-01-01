package com.moloco.sdk.internal.client_metrics_data;

import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum b {
    SDKInitAttempt("sdk_init_attempt"),
    SDKInitSuccess("sdk_init_success"),
    SDKInitFailure("sdk_init_failure"),
    SDKPerformInitAttempt("sdk_perform_init_attempt"),
    SDKFetchInitAttempt("sdk_fetch_init_attempt"),
    SDKInitCacheRead("sdk_init_cache_read"),
    SDKInitCacheWrite("sdk_init_cache_write"),
    SDKInitCacheClear("sdk_init_cache_clear"),
    SDKInitFailureDifferentAppKey("sdk_init_failure_different_app_key"),
    CreateAd("create_ad"),
    LoadAdAttempt("load_ad_attempted"),
    LoadAdSuccess("load_ad_success"),
    LoadAdFailed("load_ad_failed"),
    NativeAdLoadAdAttempted("native_ad_load_attempted"),
    NativeLoadAd("native_ad_load"),
    BidTokenGetRequest("bid_token_get_request"),
    BidTokenGetResponse("bid_token_get_response"),
    BidTokenFetch("bid_token_fetch"),
    BidTokenDurationTimeoutOneSecond("bid_token_duration_crossed_1s"),
    BidTokenDurationTimeoutThreeSecond("bid_token_duration_crossed_3s"),
    ServerBidTokenFetch("sbt_fetch"),
    ServerBidTokenCached("sbt_cached"),
    ServerBidTokenApiFetch("sbt_api_fetch"),
    ServerBidTokenAsyncRefresh("sbt_async_fetch"),
    ClientBidTokenBuild("bid_token_build"),
    ClientBidTokenCached("cbt_cached"),
    ShowAdAttempt("show_ad_attempted"),
    ShowAdSuccess("show_ad_success"),
    ShowAdFailed("show_ad_failed"),
    AdClicked("ad_clicked"),
    AdClickedDeduped("ad_clicked_deduped"),
    CrashDetected("crash_detected"),
    WebviewLoadAd("webview_load_ad"),
    WebviewHtmlAdError("webview_html_ad_error"),
    WebviewHtmlAdRetryAttempt("webview_html_ad_retry_attempt"),
    WebviewHtmlAdIgnoredError("webview_html_ad_ignored_error"),
    WebviewEventHandled("webview_event_handled"),
    WebviewEventMultipleHandlers("webview_event_multiple_handlers"),
    WebviewPageLoadStart("webview_page_load_start"),
    WebviewPageLoadEnd("webview_page_load_end"),
    WebviewPageLoadFinishCallback("webview_page_load_finish_callback"),
    WebviewRequiredContentLoaded("webview_required_content_loaded"),
    StoreLaunchStarted("store_launch_started"),
    StoreLaunchComplete("store_launch_complete"),
    TemplateBridgeNotifyReadyInvoked("template_bridge_notify_ready_invoked"),
    TemplateBridgeNotifyReadyCompleted("template_bridge_notify_ready_completed"),
    TemplateBridgeViewVisibleInvoked("template_bridge_view_visible_invoked"),
    TemplateBridgeViewVisibleCompleted("template_bridge_view_visible_completed"),
    FullscreenWebviewActivityOnCreate("fullscreen_webview_activity_create"),
    RewardIssued("reward_issued"),
    UnknownCreativeType("unknown_creative_type"),
    WebViewNotAvailable("webview_not_available"),
    VastShowFileNotExists("vast_show_file_not_exists"),
    SoftwareRenderingDetected("software_rendering_detected"),
    ExoPlayerError("exoplayer_error"),
    AdHidden("ad_hidden"),
    NativeAdComposeViewNotAvailable("native_ad_compose_not_available"),
    FullscreenAdComposeViewNotAvailable("fullscreen_ad_compose_not_available"),
    CreativeRenderingCheck("creative_rendering_check"),
    BannerNonHtmlAdm("banner_non_html_adm");

    public static final /* synthetic */ EnumEntries j0 = a.a(a());

    @NotNull
    public final String k0;

    b(String str) {
        this.k0 = str;
    }

    @NotNull
    public static EnumEntries b() {
        return j0;
    }

    @NotNull
    public final String c() {
        return this.k0;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.k0;
    }
}
