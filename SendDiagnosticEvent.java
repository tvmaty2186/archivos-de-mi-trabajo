package com.unity3d.ads.core.domain;

import androidx.core.app.NotificationCompat;
import com.appsflyer.AdRevenueScheme;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.model.AdObject;
import defpackage.ws1;
import defpackage.zg0;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016J\u0082\u0001\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012H¦\u0002¢\u0006\u0002\u0010\u0013J\u0082\u0001\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00142\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012H¦\u0002¢\u0006\u0002\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "", "invoke", "", NotificationCompat.CATEGORY_EVENT, "", "value", "", "tags", "", "intTags", "", "adObject", "Lcom/unity3d/ads/core/data/model/AdObject;", "tokenNumber", "errorToken", "Lcom/google/protobuf/ByteString;", "mediationInfo", "Lcom/unity3d/ads/MediationInfo;", "(Ljava/lang/String;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lcom/google/protobuf/ByteString;Lcom/unity3d/ads/MediationInfo;)V", "Lgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticEventType;", "(Lgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticEventType;Ljava/lang/Double;Ljava/util/Map;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/AdObject;Ljava/lang/Integer;Lcom/google/protobuf/ByteString;Lcom/unity3d/ads/MediationInfo;)V", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SendDiagnosticEvent {

    @NotNull
    public static final String APP_ACTIVE = "app_active";

    @NotNull
    public static final String ATTEMPT_INSERT_NULL_DIAGNOSTIC_EVENT = "attempt_insert_null_diagnostic_event";

    @NotNull
    public static final String AVAILABLE = "available";

    @NotNull
    public static final String AWAITED_INIT = "awaited_init";

    @NotNull
    public static final String BANNER_DESTROYED = "native_banner_destroyed";

    @NotNull
    public static final String BRIDGE_SEND_EVENT_FAILED = "bridge_send_event_failed";

    @NotNull
    public static final String CACHE_SOURCE = "cache_source";

    @NotNull
    public static final String COHERENCE_EXECUTE_WASM_TIME = "native_coherence_execute_wasm_time";

    @NotNull
    public static final String COHERENCE_GET_COMMON_ATTRIBUTES_TIME = "native_coherence_get_common_attributes_time";

    @NotNull
    public static final String COHERENCE_INIT_TIME = "native_coherence_init_time";

    @NotNull
    public static final String COHERENCE_WARM_WASM_TIME = "native_coherence_warm_wasm_time";

    @NotNull
    public static final String COMPLETE_STATE = "complete_state";

    @NotNull
    public static final String COROUTINE_NAME = "coroutine_name";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String EAGER_PRESHOW_PRELOAD_FAILURE_TIME = "native_eager_preshow_preload_failure_time";

    @NotNull
    public static final String EAGER_PRESHOW_PRELOAD_SUCCESS_TIME = "native_eager_preshow_preload_success_time";

    @NotNull
    public static final String GAME_ID = "game_id";

    @NotNull
    public static final String IMPRESSION_OPPORTUNITY_ID = "impressionOpportunityId";

    @NotNull
    public static final String INIT_DI_RESOLUTION_TIME = "native_init_di_resolution_time";

    @NotNull
    public static final String INIT_GAME_ID_CHANGED = "native_initialize_game_id_changed";

    @NotNull
    public static final String INIT_GAME_ID_SAME = "native_initialize_game_id_same";

    @NotNull
    public static final String INIT_MISSED_NATIVE_PARSING = "native_initialize_missed_native_parsing";

    @NotNull
    public static final String INIT_PAYLOAD_BUILD_TIME = "native_init_payload_build_time";

    @NotNull
    public static final String INIT_TEST_MODE_CHANGED = "native_initialize_test_mode_changed";

    @NotNull
    public static final String INIT_TEST_MODE_SAME = "native_initialize_test_mode_same";

    @NotNull
    public static final String INIT_TOTAL_TIME = "native_init_total_time";

    @NotNull
    public static final String INSTALL_REFERRAL_FETCH_COMPLETED = "install_referral_fetch_completed";

    @NotNull
    public static final String INSTALL_REFERRAL_FETCH_FAILED = "install_referral_fetch_failed";

    @NotNull
    public static final String INSTALL_REFERRAL_FETCH_TIMED_OUT = "install_referral_fetch_timed_out";

    @NotNull
    public static final String IS_RETRY = "is_retry";

    @NotNull
    public static final String KOTLIN_VERSION = "kotlin_version";

    @NotNull
    public static final String LOAD_CONFIG_FAILURE_TIME = "native_load_config_failure_time";

    @NotNull
    public static final String LOAD_CONFIG_SUCCESS_TIME = "native_load_config_success_time";

    @NotNull
    public static final String MEDIATION_ADAPTER_VERSION = "mediation_adapter_version";

    @NotNull
    public static final String MEDIATION_PROVIDER = "mediation_provider";

    @NotNull
    public static final String MEDIATION_VERSION = "mediation_version";

    @NotNull
    public static final String MODULES_INIT_ENABLED = "modules_init_enabled";

    @NotNull
    public static final String MODULE_COUNT = "module_count";

    @NotNull
    public static final String MODULE_NAME = "module_name";

    @NotNull
    public static final String NETWORK_CLIENT = "network_client";

    @NotNull
    public static final String NETWORK_FAILURE = "native_network_failure_time";

    @NotNull
    public static final String NETWORK_PARSE = "native_network_parse_failure";

    @NotNull
    public static final String NEW_API = "new_api";

    @NotNull
    public static final String NULL_DIAGNOSTIC_EVENT = "null_diagnostic_event";

    @NotNull
    public static final String OM_ACTIVATE_FAILURE = "om_activate_failure_time";

    @NotNull
    public static final String OM_ACTIVATE_STARTED = "om_activate_started";

    @NotNull
    public static final String OM_ACTIVATE_SUCCESS = "om_activate_success_time";

    @NotNull
    public static final String OM_IMPRESSION_OCCURRED_FAILURE = "om_impression_occurred_failure";

    @NotNull
    public static final String OM_IMPRESSION_OCCURRED_SUCCESS = "om_impression_occurred_success";

    @NotNull
    public static final String OM_SESSION_FINISH_FAILURE = "om_session_finish_failure";

    @NotNull
    public static final String OM_SESSION_FINISH_SUCCESS = "om_session_finish_success";

    @NotNull
    public static final String OM_SESSION_START_FAILURE = "om_session_start_failure";

    @NotNull
    public static final String OM_SESSION_START_SUCCESS = "om_session_start_success";

    @NotNull
    public static final String OPERATION = "operation";

    @NotNull
    public static final String PREVIOUS_GAME_ID = "previous_game_id";

    @NotNull
    public static final String PREVIOUS_TEST_MODE = "previous_test_mode";

    @NotNull
    public static final String PROTOCOL = "protocol";

    @NotNull
    public static final String REASON = "reason";

    @NotNull
    public static final String REASON_AD_MARKUP_PARSE = "invalid_admarkup";

    @NotNull
    public static final String REASON_AD_OBJECT_EXPIRED = "ad_object_expired";

    @NotNull
    public static final String REASON_AD_OBJECT_NOT_FOUND = "ad_object_not_found";

    @NotNull
    public static final String REASON_AD_PLAYER_SCOPE = "ad_player_scope_not_active";

    @NotNull
    public static final String REASON_AD_VIEWER = "adviewer";

    @NotNull
    public static final String REASON_ALREADY_SHOWING = "already_showing";

    @NotNull
    public static final String REASON_BACKGROUND_AGE_EXCEEDED = "background_age_exceeded";

    @NotNull
    public static final String REASON_CODE = "reason_code";

    @NotNull
    public static final String REASON_CONFIRM_TIMEOUT = "confirm_timeout";

    @NotNull
    public static final String REASON_DEBUG = "reason_debug";

    @NotNull
    public static final String REASON_FAILED = "failed";

    @NotNull
    public static final String REASON_FOREGROUND_TIMEOUT = "foreground_timeout";

    @NotNull
    public static final String REASON_GATEWAY = "gateway";

    @NotNull
    public static final String REASON_HOST_MISMATCH = "host_mismatch";

    @NotNull
    public static final String REASON_INVALID_ENTRY_POINT = "invalid_url";

    @NotNull
    public static final String REASON_INVALID_GAME_ID = "invalid_game_id";

    @NotNull
    public static final String REASON_LISTENER_NULL = "listener_null";

    @NotNull
    public static final String REASON_NETWORK = "network";

    @NotNull
    public static final String REASON_NOT_INITIALIZED = "not_initialized";

    @NotNull
    public static final String REASON_NO_CONFIG = "no_config";

    @NotNull
    public static final String REASON_NO_FILL = "no_fill";

    @NotNull
    public static final String REASON_NO_WEBVIEW_ENTRY_POINT = "no_webview_entry_point";

    @NotNull
    public static final String REASON_OM_ALREADY_ACTIVE = "om_already_active";

    @NotNull
    public static final String REASON_OM_CREATIVE_TYPE_INVALID = "om_creative_type_invalid";

    @NotNull
    public static final String REASON_OM_CREATIVE_TYPE_NULL = "om_creative_type_null";

    @NotNull
    public static final String REASON_OM_NOT_ACTIVE = "om_not_active";

    @NotNull
    public static final String REASON_OM_SESSION_ALREADY_EXISTS = "om_session_already_exists";

    @NotNull
    public static final String REASON_OM_SESSION_NOT_FOUND = "om_session_not_found";

    @NotNull
    public static final String REASON_OPPORTUNITY_ID = "no_opportunity_id";

    @NotNull
    public static final String REASON_OPPORTUNITY_USED = "opportunity_id_used";

    @NotNull
    public static final String REASON_PLACEMENT_NOT_LOADED = "placement_not_loaded";

    @NotNull
    public static final String REASON_PLACEMENT_NULL = "placement_null";

    @NotNull
    public static final String REASON_PLACEMENT_VALIDATION = "placement_validation";

    @NotNull
    public static final String REASON_PROTOBUF_PARSING = "protobuf_parsing";

    @NotNull
    public static final String REASON_TASK_REMOVED = "task_removed";

    @NotNull
    public static final String REASON_TIMEOUT = "timeout";

    @NotNull
    public static final String REASON_TIMEOUT_INITIALIZATION = "timeout_initialization";

    @NotNull
    public static final String REASON_UNCAUGHT_EXCEPTION = "uncaught_exception";

    @NotNull
    public static final String REASON_UNKNOWN = "unknown";

    @NotNull
    public static final String REASON_WEBVIEWLESS_AD_NOT_FOUND = "webviewless_ad_not_found";

    @NotNull
    public static final String REASON_WEBVIEW_LESS_SHOW_FAIL = "webview_less_show_fail";

    @NotNull
    public static final String REASON_WEBVIEW_LESS_UNSUPPORTED = "webview_less_unsupported";

    @NotNull
    public static final String REASON_WEBVIEW_RENDER_PROCESS_GONE = "webview_render_process_gone";

    @NotNull
    public static final String RETRIES = "retries";

    @NotNull
    public static final String SAME_SESSION = "same_session";

    @NotNull
    public static final String SHOW_ACTIVITY_MISMATCH = "native_show_activity_mismatch";

    @NotNull
    public static final String SHOW_ACTIVITY_NOT_AVAILABLE = "native_show_activity_not_available";

    @NotNull
    public static final String SHOW_AD_VIEWER_FULLSCREEN = "native_show_ad_viewer_fullscreen";

    @NotNull
    public static final String SHOW_CANCEL_TIMEOUT = "native_show_cancel_timeout";

    @NotNull
    public static final String SHOW_CURRENT_ACTIVITY_NULL = "native_show_current_activity_null";

    @NotNull
    public static final String SHOW_DISPLAY_EXTERNAL_DESTROY = "native_show_display_external_destroy";

    @NotNull
    public static final String SHOW_DISPLAY_RECOVERY_ATTEMPT = "native_show_display_recovery_attempt";

    @NotNull
    public static final String SHOW_DISPLAY_RECOVERY_FAILURE = "native_show_display_recovery_failure";

    @NotNull
    public static final String SHOW_DISPLAY_RECOVERY_SUCCESS = "native_show_display_recovery_success";

    @NotNull
    public static final String SHOW_IS_FILE_CACHED_FAILURE = "native_show_is_file_cached_failure_time";

    @NotNull
    public static final String SHOW_IS_FILE_CACHED_SUCCESS = "native_show_is_file_cached_success_time";

    @NotNull
    public static final String SHOW_START_ACTIVITY_RETRIED_WITH_CURRENT_ACTIVITY = "native_show_start_activity_retried_with_current_activity";

    @NotNull
    public static final String SIZE_KB = "size_kb";

    @NotNull
    public static final String SOURCE = "source";

    @NotNull
    public static final String SOURCE_GET_TOKEN_API = "get_token";

    @NotNull
    public static final String SOURCE_INIT_API = "init";

    @NotNull
    public static final String SOURCE_LOAD_API = "load";

    @NotNull
    public static final String SOURCE_PUBLIC_API = "api";

    @NotNull
    public static final String SOURCE_SHOW_API = "show";

    @NotNull
    public static final String STATE = "state";

    @NotNull
    public static final String STATIC_DEVICE_INFO_BUILD_TIME = "native_static_device_info_build_time";

    @NotNull
    public static final String SYNC = "sync";

    @NotNull
    public static final String SYSTEM_CRONET_ENGINE_ERROR = "native_cronet_engine_error";

    @NotNull
    public static final String SYSTEM_CRONET_FAILURE = "native_cronet_failure_time";

    @NotNull
    public static final String SYSTEM_CRONET_FALLBACK_AVAILABLE = "native_cronet_fallback_available";

    @NotNull
    public static final String SYSTEM_CRONET_INSTALL_ERROR = "native_cronet_install_error";

    @NotNull
    public static final String SYSTEM_CRONET_SUCCESS = "native_cronet_success_time";

    @NotNull
    public static final String SYSTEM_CRONET_TIMEOUT = "native_cronet_timeout";

    @NotNull
    public static final String TEST_MODE = "test_mode";

    @NotNull
    public static final String URL = "url";

    @NotNull
    public static final String WARM_NON_INIT_SIGNALS_FAILURE_TIME = "native_warm_non_init_signals_failure_time";

    @NotNull
    public static final String WARM_NON_INIT_SIGNALS_SUCCESS_TIME = "native_warm_non_init_signals_success_time";

    @NotNull
    public static final String WEBVIEW_COULD_NOT_HANDLE_INTERCEPTED_URL = "webview_could_not_handle_intercepted_url";

    @NotNull
    public static final String WEBVIEW_ERROR = "webview_error";

    @NotNull
    public static final String WEBVIEW_ERROR_CODE = "webview_error_code";

    @NotNull
    public static final String WEBVIEW_INVOCATION = "webview_invocation";

    @NotNull
    public static final String WEBVIEW_INVOCATION_ERROR = "native_webview_invocation_error";

    @NotNull
    public static final String WEBVIEW_LESS = "webviewless";

    @NotNull
    public static final String WEBVIEW_LESS_AD_ACTIVITY_LAUNCHED = "native_webview_less_ad_activity_launched";

    @NotNull
    public static final String WEBVIEW_LESS_AD_DISPLAY_STARTED = "native_webview_less_ad_display_started";

    @NotNull
    public static final String WEBVIEW_LESS_ASSET_CACHE_FAIL = "native_webview_less_asset_cache_fail";

    @NotNull
    public static final String WEBVIEW_LESS_ASSET_CACHE_TIMEOUT = "native_webview_less_asset_cache_timeout";

    @NotNull
    public static final String WEBVIEW_LESS_SHOW_STARTED = "native_webview_less_show_started";

    @NotNull
    public static final String WEBVIEW_PROBE_FAILURE = "native_webview_probe_failure";

    @NotNull
    public static final String WEBVIEW_PROBE_TIME = "native_webview_probe_time";

    @NotNull
    public static final String WEBVIEW_URL = "webview_url";

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u00007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0003\b\u0094\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0002¤\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0099\u0001\u001a\u00030\u009a\u00012\b\u0010\u009b\u0001\u001a\u00030\u009c\u00012\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u009e\u0001\u001a\u00030\u009f\u00012\n\b\u0002\u0010 \u0001\u001a\u00030¡\u00012\n\b\u0002\u0010¢\u0001\u001a\u00030£\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008b\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008c\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008e\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0092\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0093\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0094\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0095\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0096\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0097\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000f\u0010\u0098\u0001\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006¥\u0001"}, d2 = {"Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$Companion;", "", "<init>", "()V", "INIT_MISSED_NATIVE_PARSING", "", "INIT_GAME_ID_CHANGED", "INIT_GAME_ID_SAME", "INIT_TEST_MODE_CHANGED", "INIT_TEST_MODE_SAME", "INIT_DI_RESOLUTION_TIME", "INIT_PAYLOAD_BUILD_TIME", "INIT_TOTAL_TIME", "STATIC_DEVICE_INFO_BUILD_TIME", "WARM_NON_INIT_SIGNALS_SUCCESS_TIME", "WARM_NON_INIT_SIGNALS_FAILURE_TIME", "LOAD_CONFIG_SUCCESS_TIME", "LOAD_CONFIG_FAILURE_TIME", "COHERENCE_INIT_TIME", "COHERENCE_GET_COMMON_ATTRIBUTES_TIME", "COHERENCE_WARM_WASM_TIME", "COHERENCE_EXECUTE_WASM_TIME", "SHOW_ACTIVITY_MISMATCH", "SHOW_CURRENT_ACTIVITY_NULL", "SHOW_START_ACTIVITY_RETRIED_WITH_CURRENT_ACTIVITY", "SHOW_AD_VIEWER_FULLSCREEN", "SHOW_CANCEL_TIMEOUT", "SHOW_IS_FILE_CACHED_SUCCESS", "SHOW_IS_FILE_CACHED_FAILURE", "SHOW_ACTIVITY_NOT_AVAILABLE", "SHOW_DISPLAY_EXTERNAL_DESTROY", "SHOW_DISPLAY_RECOVERY_ATTEMPT", "SHOW_DISPLAY_RECOVERY_SUCCESS", "SHOW_DISPLAY_RECOVERY_FAILURE", "WEBVIEW_LESS_ASSET_CACHE_FAIL", "WEBVIEW_LESS_ASSET_CACHE_TIMEOUT", "WEBVIEW_LESS_SHOW_STARTED", "WEBVIEW_LESS_AD_ACTIVITY_LAUNCHED", "WEBVIEW_LESS_AD_DISPLAY_STARTED", "EAGER_PRESHOW_PRELOAD_SUCCESS_TIME", "EAGER_PRESHOW_PRELOAD_FAILURE_TIME", "BANNER_DESTROYED", "NETWORK_FAILURE", "NETWORK_PARSE", "WEBVIEW_PROBE_TIME", "WEBVIEW_PROBE_FAILURE", "WEBVIEW_ERROR", "WEBVIEW_INVOCATION_ERROR", "SYSTEM_CRONET_SUCCESS", "SYSTEM_CRONET_FAILURE", "SYSTEM_CRONET_ENGINE_ERROR", "SYSTEM_CRONET_INSTALL_ERROR", "SYSTEM_CRONET_TIMEOUT", "SYSTEM_CRONET_FALLBACK_AVAILABLE", "REASON", "AVAILABLE", "REASON_DEBUG", "REASON_CODE", "COROUTINE_NAME", "IMPRESSION_OPPORTUNITY_ID", "WEBVIEW_URL", "WEBVIEW_ERROR_CODE", "WEBVIEW_INVOCATION", "OPERATION", "RETRIES", "PROTOCOL", "NETWORK_CLIENT", "SYNC", "STATE", "COMPLETE_STATE", "SAME_SESSION", "APP_ACTIVE", "CACHE_SOURCE", "SIZE_KB", "URL", "AWAITED_INIT", "GAME_ID", "PREVIOUS_GAME_ID", "TEST_MODE", "PREVIOUS_TEST_MODE", "IS_RETRY", "KOTLIN_VERSION", "NEW_API", "WEBVIEW_LESS", "MODULE_NAME", "MODULE_COUNT", "MODULES_INIT_ENABLED", "MEDIATION_PROVIDER", "MEDIATION_VERSION", "MEDIATION_ADAPTER_VERSION", "BRIDGE_SEND_EVENT_FAILED", "OM_ACTIVATE_STARTED", "OM_ACTIVATE_FAILURE", "OM_ACTIVATE_SUCCESS", "OM_SESSION_START_SUCCESS", "OM_SESSION_START_FAILURE", "OM_SESSION_FINISH_SUCCESS", "OM_SESSION_FINISH_FAILURE", "OM_IMPRESSION_OCCURRED_SUCCESS", "OM_IMPRESSION_OCCURRED_FAILURE", "SOURCE", "SOURCE_PUBLIC_API", "SOURCE_LOAD_API", "SOURCE_GET_TOKEN_API", "SOURCE_INIT_API", "SOURCE_SHOW_API", "REASON_UNKNOWN", "REASON_TIMEOUT", "REASON_TIMEOUT_INITIALIZATION", "REASON_NO_FILL", "REASON_NETWORK", "REASON_GATEWAY", "REASON_INVALID_GAME_ID", "REASON_ALREADY_SHOWING", "REASON_NOT_INITIALIZED", "REASON_PLACEMENT_NULL", "REASON_PLACEMENT_NOT_LOADED", "REASON_OPPORTUNITY_ID", "REASON_OPPORTUNITY_USED", "REASON_AD_MARKUP_PARSE", "REASON_UNCAUGHT_EXCEPTION", "REASON_NO_WEBVIEW_ENTRY_POINT", "REASON_WEBVIEWLESS_AD_NOT_FOUND", "REASON_INVALID_ENTRY_POINT", "REASON_AD_VIEWER", "REASON_AD_OBJECT_NOT_FOUND", "REASON_AD_OBJECT_EXPIRED", "REASON_AD_PLAYER_SCOPE", "REASON_PLACEMENT_VALIDATION", "REASON_OM_NOT_ACTIVE", "REASON_OM_ALREADY_ACTIVE", "REASON_OM_SESSION_NOT_FOUND", "REASON_OM_SESSION_ALREADY_EXISTS", "REASON_OM_CREATIVE_TYPE_NULL", "REASON_OM_CREATIVE_TYPE_INVALID", "REASON_LISTENER_NULL", "REASON_PROTOBUF_PARSING", "REASON_FOREGROUND_TIMEOUT", "REASON_CONFIRM_TIMEOUT", "REASON_BACKGROUND_AGE_EXCEEDED", "REASON_TASK_REMOVED", "REASON_HOST_MISMATCH", "REASON_WEBVIEW_LESS_UNSUPPORTED", "REASON_WEBVIEW_LESS_SHOW_FAIL", "REASON_WEBVIEW_RENDER_PROCESS_GONE", "REASON_NO_CONFIG", "REASON_FAILED", "ATTEMPT_INSERT_NULL_DIAGNOSTIC_EVENT", "NULL_DIAGNOSTIC_EVENT", "WEBVIEW_COULD_NOT_HANDLE_INTERCEPTED_URL", "INSTALL_REFERRAL_FETCH_COMPLETED", "INSTALL_REFERRAL_FETCH_TIMED_OUT", "INSTALL_REFERRAL_FETCH_FAILED", "getTmpAdObjectForEventSending", "Lcom/unity3d/ads/core/data/model/AdObject;", "opportunityId", "Lcom/google/protobuf/ByteString;", AdRevenueScheme.PLACEMENT, HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "Lcom/unity3d/ads/UnityAdsLoadOptions;", "adType", "Lgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticAdType;", "NoScopeCoroutineScope", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String APP_ACTIVE = "app_active";

        @NotNull
        public static final String ATTEMPT_INSERT_NULL_DIAGNOSTIC_EVENT = "attempt_insert_null_diagnostic_event";

        @NotNull
        public static final String AVAILABLE = "available";

        @NotNull
        public static final String AWAITED_INIT = "awaited_init";

        @NotNull
        public static final String BANNER_DESTROYED = "native_banner_destroyed";

        @NotNull
        public static final String BRIDGE_SEND_EVENT_FAILED = "bridge_send_event_failed";

        @NotNull
        public static final String CACHE_SOURCE = "cache_source";

        @NotNull
        public static final String COHERENCE_EXECUTE_WASM_TIME = "native_coherence_execute_wasm_time";

        @NotNull
        public static final String COHERENCE_GET_COMMON_ATTRIBUTES_TIME = "native_coherence_get_common_attributes_time";

        @NotNull
        public static final String COHERENCE_INIT_TIME = "native_coherence_init_time";

        @NotNull
        public static final String COHERENCE_WARM_WASM_TIME = "native_coherence_warm_wasm_time";

        @NotNull
        public static final String COMPLETE_STATE = "complete_state";

        @NotNull
        public static final String COROUTINE_NAME = "coroutine_name";

        @NotNull
        public static final String EAGER_PRESHOW_PRELOAD_FAILURE_TIME = "native_eager_preshow_preload_failure_time";

        @NotNull
        public static final String EAGER_PRESHOW_PRELOAD_SUCCESS_TIME = "native_eager_preshow_preload_success_time";

        @NotNull
        public static final String GAME_ID = "game_id";

        @NotNull
        public static final String IMPRESSION_OPPORTUNITY_ID = "impressionOpportunityId";

        @NotNull
        public static final String INIT_DI_RESOLUTION_TIME = "native_init_di_resolution_time";

        @NotNull
        public static final String INIT_GAME_ID_CHANGED = "native_initialize_game_id_changed";

        @NotNull
        public static final String INIT_GAME_ID_SAME = "native_initialize_game_id_same";

        @NotNull
        public static final String INIT_MISSED_NATIVE_PARSING = "native_initialize_missed_native_parsing";

        @NotNull
        public static final String INIT_PAYLOAD_BUILD_TIME = "native_init_payload_build_time";

        @NotNull
        public static final String INIT_TEST_MODE_CHANGED = "native_initialize_test_mode_changed";

        @NotNull
        public static final String INIT_TEST_MODE_SAME = "native_initialize_test_mode_same";

        @NotNull
        public static final String INIT_TOTAL_TIME = "native_init_total_time";

        @NotNull
        public static final String INSTALL_REFERRAL_FETCH_COMPLETED = "install_referral_fetch_completed";

        @NotNull
        public static final String INSTALL_REFERRAL_FETCH_FAILED = "install_referral_fetch_failed";

        @NotNull
        public static final String INSTALL_REFERRAL_FETCH_TIMED_OUT = "install_referral_fetch_timed_out";

        @NotNull
        public static final String IS_RETRY = "is_retry";

        @NotNull
        public static final String KOTLIN_VERSION = "kotlin_version";

        @NotNull
        public static final String LOAD_CONFIG_FAILURE_TIME = "native_load_config_failure_time";

        @NotNull
        public static final String LOAD_CONFIG_SUCCESS_TIME = "native_load_config_success_time";

        @NotNull
        public static final String MEDIATION_ADAPTER_VERSION = "mediation_adapter_version";

        @NotNull
        public static final String MEDIATION_PROVIDER = "mediation_provider";

        @NotNull
        public static final String MEDIATION_VERSION = "mediation_version";

        @NotNull
        public static final String MODULES_INIT_ENABLED = "modules_init_enabled";

        @NotNull
        public static final String MODULE_COUNT = "module_count";

        @NotNull
        public static final String MODULE_NAME = "module_name";

        @NotNull
        public static final String NETWORK_CLIENT = "network_client";

        @NotNull
        public static final String NETWORK_FAILURE = "native_network_failure_time";

        @NotNull
        public static final String NETWORK_PARSE = "native_network_parse_failure";

        @NotNull
        public static final String NEW_API = "new_api";

        @NotNull
        public static final String NULL_DIAGNOSTIC_EVENT = "null_diagnostic_event";

        @NotNull
        public static final String OM_ACTIVATE_FAILURE = "om_activate_failure_time";

        @NotNull
        public static final String OM_ACTIVATE_STARTED = "om_activate_started";

        @NotNull
        public static final String OM_ACTIVATE_SUCCESS = "om_activate_success_time";

        @NotNull
        public static final String OM_IMPRESSION_OCCURRED_FAILURE = "om_impression_occurred_failure";

        @NotNull
        public static final String OM_IMPRESSION_OCCURRED_SUCCESS = "om_impression_occurred_success";

        @NotNull
        public static final String OM_SESSION_FINISH_FAILURE = "om_session_finish_failure";

        @NotNull
        public static final String OM_SESSION_FINISH_SUCCESS = "om_session_finish_success";

        @NotNull
        public static final String OM_SESSION_START_FAILURE = "om_session_start_failure";

        @NotNull
        public static final String OM_SESSION_START_SUCCESS = "om_session_start_success";

        @NotNull
        public static final String OPERATION = "operation";

        @NotNull
        public static final String PREVIOUS_GAME_ID = "previous_game_id";

        @NotNull
        public static final String PREVIOUS_TEST_MODE = "previous_test_mode";

        @NotNull
        public static final String PROTOCOL = "protocol";

        @NotNull
        public static final String REASON = "reason";

        @NotNull
        public static final String REASON_AD_MARKUP_PARSE = "invalid_admarkup";

        @NotNull
        public static final String REASON_AD_OBJECT_EXPIRED = "ad_object_expired";

        @NotNull
        public static final String REASON_AD_OBJECT_NOT_FOUND = "ad_object_not_found";

        @NotNull
        public static final String REASON_AD_PLAYER_SCOPE = "ad_player_scope_not_active";

        @NotNull
        public static final String REASON_AD_VIEWER = "adviewer";

        @NotNull
        public static final String REASON_ALREADY_SHOWING = "already_showing";

        @NotNull
        public static final String REASON_BACKGROUND_AGE_EXCEEDED = "background_age_exceeded";

        @NotNull
        public static final String REASON_CODE = "reason_code";

        @NotNull
        public static final String REASON_CONFIRM_TIMEOUT = "confirm_timeout";

        @NotNull
        public static final String REASON_DEBUG = "reason_debug";

        @NotNull
        public static final String REASON_FAILED = "failed";

        @NotNull
        public static final String REASON_FOREGROUND_TIMEOUT = "foreground_timeout";

        @NotNull
        public static final String REASON_GATEWAY = "gateway";

        @NotNull
        public static final String REASON_HOST_MISMATCH = "host_mismatch";

        @NotNull
        public static final String REASON_INVALID_ENTRY_POINT = "invalid_url";

        @NotNull
        public static final String REASON_INVALID_GAME_ID = "invalid_game_id";

        @NotNull
        public static final String REASON_LISTENER_NULL = "listener_null";

        @NotNull
        public static final String REASON_NETWORK = "network";

        @NotNull
        public static final String REASON_NOT_INITIALIZED = "not_initialized";

        @NotNull
        public static final String REASON_NO_CONFIG = "no_config";

        @NotNull
        public static final String REASON_NO_FILL = "no_fill";

        @NotNull
        public static final String REASON_NO_WEBVIEW_ENTRY_POINT = "no_webview_entry_point";

        @NotNull
        public static final String REASON_OM_ALREADY_ACTIVE = "om_already_active";

        @NotNull
        public static final String REASON_OM_CREATIVE_TYPE_INVALID = "om_creative_type_invalid";

        @NotNull
        public static final String REASON_OM_CREATIVE_TYPE_NULL = "om_creative_type_null";

        @NotNull
        public static final String REASON_OM_NOT_ACTIVE = "om_not_active";

        @NotNull
        public static final String REASON_OM_SESSION_ALREADY_EXISTS = "om_session_already_exists";

        @NotNull
        public static final String REASON_OM_SESSION_NOT_FOUND = "om_session_not_found";

        @NotNull
        public static final String REASON_OPPORTUNITY_ID = "no_opportunity_id";

        @NotNull
        public static final String REASON_OPPORTUNITY_USED = "opportunity_id_used";

        @NotNull
        public static final String REASON_PLACEMENT_NOT_LOADED = "placement_not_loaded";

        @NotNull
        public static final String REASON_PLACEMENT_NULL = "placement_null";

        @NotNull
        public static final String REASON_PLACEMENT_VALIDATION = "placement_validation";

        @NotNull
        public static final String REASON_PROTOBUF_PARSING = "protobuf_parsing";

        @NotNull
        public static final String REASON_TASK_REMOVED = "task_removed";

        @NotNull
        public static final String REASON_TIMEOUT = "timeout";

        @NotNull
        public static final String REASON_TIMEOUT_INITIALIZATION = "timeout_initialization";

        @NotNull
        public static final String REASON_UNCAUGHT_EXCEPTION = "uncaught_exception";

        @NotNull
        public static final String REASON_UNKNOWN = "unknown";

        @NotNull
        public static final String REASON_WEBVIEWLESS_AD_NOT_FOUND = "webviewless_ad_not_found";

        @NotNull
        public static final String REASON_WEBVIEW_LESS_SHOW_FAIL = "webview_less_show_fail";

        @NotNull
        public static final String REASON_WEBVIEW_LESS_UNSUPPORTED = "webview_less_unsupported";

        @NotNull
        public static final String REASON_WEBVIEW_RENDER_PROCESS_GONE = "webview_render_process_gone";

        @NotNull
        public static final String RETRIES = "retries";

        @NotNull
        public static final String SAME_SESSION = "same_session";

        @NotNull
        public static final String SHOW_ACTIVITY_MISMATCH = "native_show_activity_mismatch";

        @NotNull
        public static final String SHOW_ACTIVITY_NOT_AVAILABLE = "native_show_activity_not_available";

        @NotNull
        public static final String SHOW_AD_VIEWER_FULLSCREEN = "native_show_ad_viewer_fullscreen";

        @NotNull
        public static final String SHOW_CANCEL_TIMEOUT = "native_show_cancel_timeout";

        @NotNull
        public static final String SHOW_CURRENT_ACTIVITY_NULL = "native_show_current_activity_null";

        @NotNull
        public static final String SHOW_DISPLAY_EXTERNAL_DESTROY = "native_show_display_external_destroy";

        @NotNull
        public static final String SHOW_DISPLAY_RECOVERY_ATTEMPT = "native_show_display_recovery_attempt";

        @NotNull
        public static final String SHOW_DISPLAY_RECOVERY_FAILURE = "native_show_display_recovery_failure";

        @NotNull
        public static final String SHOW_DISPLAY_RECOVERY_SUCCESS = "native_show_display_recovery_success";

        @NotNull
        public static final String SHOW_IS_FILE_CACHED_FAILURE = "native_show_is_file_cached_failure_time";

        @NotNull
        public static final String SHOW_IS_FILE_CACHED_SUCCESS = "native_show_is_file_cached_success_time";

        @NotNull
        public static final String SHOW_START_ACTIVITY_RETRIED_WITH_CURRENT_ACTIVITY = "native_show_start_activity_retried_with_current_activity";

        @NotNull
        public static final String SIZE_KB = "size_kb";

        @NotNull
        public static final String SOURCE = "source";

        @NotNull
        public static final String SOURCE_GET_TOKEN_API = "get_token";

        @NotNull
        public static final String SOURCE_INIT_API = "init";

        @NotNull
        public static final String SOURCE_LOAD_API = "load";

        @NotNull
        public static final String SOURCE_PUBLIC_API = "api";

        @NotNull
        public static final String SOURCE_SHOW_API = "show";

        @NotNull
        public static final String STATE = "state";

        @NotNull
        public static final String STATIC_DEVICE_INFO_BUILD_TIME = "native_static_device_info_build_time";

        @NotNull
        public static final String SYNC = "sync";

        @NotNull
        public static final String SYSTEM_CRONET_ENGINE_ERROR = "native_cronet_engine_error";

        @NotNull
        public static final String SYSTEM_CRONET_FAILURE = "native_cronet_failure_time";

        @NotNull
        public static final String SYSTEM_CRONET_FALLBACK_AVAILABLE = "native_cronet_fallback_available";

        @NotNull
        public static final String SYSTEM_CRONET_INSTALL_ERROR = "native_cronet_install_error";

        @NotNull
        public static final String SYSTEM_CRONET_SUCCESS = "native_cronet_success_time";

        @NotNull
        public static final String SYSTEM_CRONET_TIMEOUT = "native_cronet_timeout";

        @NotNull
        public static final String TEST_MODE = "test_mode";

        @NotNull
        public static final String URL = "url";

        @NotNull
        public static final String WARM_NON_INIT_SIGNALS_FAILURE_TIME = "native_warm_non_init_signals_failure_time";

        @NotNull
        public static final String WARM_NON_INIT_SIGNALS_SUCCESS_TIME = "native_warm_non_init_signals_success_time";

        @NotNull
        public static final String WEBVIEW_COULD_NOT_HANDLE_INTERCEPTED_URL = "webview_could_not_handle_intercepted_url";

        @NotNull
        public static final String WEBVIEW_ERROR = "webview_error";

        @NotNull
        public static final String WEBVIEW_ERROR_CODE = "webview_error_code";

        @NotNull
        public static final String WEBVIEW_INVOCATION = "webview_invocation";

        @NotNull
        public static final String WEBVIEW_INVOCATION_ERROR = "native_webview_invocation_error";

        @NotNull
        public static final String WEBVIEW_LESS = "webviewless";

        @NotNull
        public static final String WEBVIEW_LESS_AD_ACTIVITY_LAUNCHED = "native_webview_less_ad_activity_launched";

        @NotNull
        public static final String WEBVIEW_LESS_AD_DISPLAY_STARTED = "native_webview_less_ad_display_started";

        @NotNull
        public static final String WEBVIEW_LESS_ASSET_CACHE_FAIL = "native_webview_less_asset_cache_fail";

        @NotNull
        public static final String WEBVIEW_LESS_ASSET_CACHE_TIMEOUT = "native_webview_less_asset_cache_timeout";

        @NotNull
        public static final String WEBVIEW_LESS_SHOW_STARTED = "native_webview_less_show_started";

        @NotNull
        public static final String WEBVIEW_PROBE_FAILURE = "native_webview_probe_failure";

        @NotNull
        public static final String WEBVIEW_PROBE_TIME = "native_webview_probe_time";

        @NotNull
        public static final String WEBVIEW_URL = "webview_url";

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/unity3d/ads/core/domain/SendDiagnosticEvent$Companion$NoScopeCoroutineScope;", "Lws1;", "<init>", "()V", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NoScopeCoroutineScope implements ws1 {

            @NotNull
            public static final NoScopeCoroutineScope INSTANCE = new NoScopeCoroutineScope();

            private NoScopeCoroutineScope() {
            }

            @Override // defpackage.ws1
            @NotNull
            /* JADX INFO: renamed from: getCoroutineContext */
            public CoroutineContext getB() {
                throw new IllegalStateException("Scope access not allowed for temporary diagnostic AdObjects");
            }
        }

        private Companion() {
        }

        public static /* synthetic */ AdObject getTmpAdObjectForEventSending$default(Companion companion, ByteString byteString, String str, boolean z, UnityAdsLoadOptions unityAdsLoadOptions, DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                z = false;
            }
            boolean z2 = z;
            if ((i2 & 8) != 0) {
                unityAdsLoadOptions = new UnityAdsLoadOptions();
            }
            UnityAdsLoadOptions unityAdsLoadOptions2 = unityAdsLoadOptions;
            if ((i2 & 16) != 0) {
                diagnosticAdType = DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_UNSPECIFIED;
            }
            return companion.getTmpAdObjectForEventSending(byteString, str, z2, unityAdsLoadOptions2, diagnosticAdType);
        }

        @NotNull
        public final AdObject getTmpAdObjectForEventSending(@NotNull ByteString opportunityId, @Nullable String placement, boolean isHeaderBidding, @NotNull UnityAdsLoadOptions loadOptions, @NotNull DiagnosticEventRequestOuterClass.DiagnosticAdType adType) {
            opportunityId.getClass();
            loadOptions.getClass();
            adType.getClass();
            String str = placement == null ? "" : placement;
            ByteString byteString = ByteString.EMPTY;
            byteString.getClass();
            return new AdObject(NoScopeCoroutineScope.INSTANCE, opportunityId, str, byteString, false, null, null, null, loadOptions, isHeaderBidding, adType, null, null, null, null, null, null, 129200, null);
        }
    }

    void invoke(@NotNull DiagnosticEventRequestOuterClass.DiagnosticEventType event, @Nullable Double value, @Nullable Map<String, String> tags, @Nullable Map<String, Integer> intTags, @Nullable AdObject adObject, @Nullable Integer tokenNumber, @Nullable ByteString errorToken, @Nullable MediationInfo mediationInfo);

    void invoke(@NotNull String event, @Nullable Double value, @Nullable Map<String, String> tags, @Nullable Map<String, Integer> intTags, @Nullable AdObject adObject, @Nullable Integer tokenNumber, @Nullable ByteString errorToken, @Nullable MediationInfo mediationInfo);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void invoke$default(SendDiagnosticEvent sendDiagnosticEvent, String str, Double d, Map map, Map map2, AdObject adObject, Integer num, ByteString byteString, MediationInfo mediationInfo, int i2, Object obj) {
            if (obj != null) {
                zg0.v("Super calls with default arguments not supported in this target, function: invoke");
                return;
            }
            if ((i2 & 2) != 0) {
                d = null;
            }
            if ((i2 & 4) != 0) {
                map = null;
            }
            if ((i2 & 8) != 0) {
                map2 = null;
            }
            if ((i2 & 16) != 0) {
                adObject = null;
            }
            if ((i2 & 32) != 0) {
                num = null;
            }
            if ((i2 & 64) != 0) {
                byteString = null;
            }
            if ((i2 & 128) != 0) {
                mediationInfo = null;
            }
            sendDiagnosticEvent.invoke(str, d, (Map<String, String>) map, (Map<String, Integer>) map2, adObject, num, byteString, mediationInfo);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void invoke$default(SendDiagnosticEvent sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType, Double d, Map map, Map map2, AdObject adObject, Integer num, ByteString byteString, MediationInfo mediationInfo, int i2, Object obj) {
            if (obj != null) {
                zg0.v("Super calls with default arguments not supported in this target, function: invoke");
                return;
            }
            if ((i2 & 2) != 0) {
                d = null;
            }
            if ((i2 & 4) != 0) {
                map = null;
            }
            if ((i2 & 8) != 0) {
                map2 = null;
            }
            if ((i2 & 16) != 0) {
                adObject = null;
            }
            if ((i2 & 32) != 0) {
                num = null;
            }
            if ((i2 & 64) != 0) {
                byteString = null;
            }
            if ((i2 & 128) != 0) {
                mediationInfo = null;
            }
            sendDiagnosticEvent.invoke(diagnosticEventType, d, (Map<String, String>) map, (Map<String, Integer>) map2, adObject, num, byteString, mediationInfo);
        }
    }
}
