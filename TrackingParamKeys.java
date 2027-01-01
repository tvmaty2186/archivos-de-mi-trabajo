package com.crazymaple.eventtracking;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b!\bÆ\u0002\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004R\u0014\u0010\u0016\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0004R\u0014\u0010\u0018\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0004R\u0014\u0010\u001a\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0004R\u0014\u0010\u001b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0004R\u0014\u0010\u001c\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0004R\u0014\u0010\u001d\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0004R\u0014\u0010\u001e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0004R\u0014\u0010\u001f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0004R\u0014\u0010 \u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0004R\u0014\u0010!\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0004R\u0014\u0010\"\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0004¨\u0006#"}, d2 = {"Lcom/crazymaple/eventtracking/TrackingParamKeys;", "", "", "UNIQUE_EVENT_ID", "Ljava/lang/String;", "SCHEMA_VERSION", "APP_ID", "PACKAGE_NAME", "APP_CHANNEL_ID", "APP_VERSION", "APP_GAME_VERSION", "APP_RES_VERSION", "APP_INSTALL_ID", "APP_ACTIVATE_ID", "DEVICE_ID", "AD_ID", "OS_TYPE", "OS_VERSION", "OS_TIMEZONE_OFFSET", "OS_TIMESTAMP", "APP_USER_ID", "APP_LANG", "DEVICE_NETWORK_TYPE", "DEVICE_BRAND", "DEVICE_MODEL", "IDFV", "IDENTIFIER", "EVENT_TYPE", "PAYLOAD", "EVENT_NAME", "SUB_EVENT_NAME", "PROPERTIES_JSON", "PROPERTIES", "FRONT_BACK_TYPE", "APP_PROCESS_ID", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TrackingParamKeys {

    @NotNull
    public static final String AD_ID = "_ad_id";

    @NotNull
    public static final String APP_ACTIVATE_ID = "_app_activate_id";

    @NotNull
    public static final String APP_CHANNEL_ID = "_app_channel_id";

    @NotNull
    public static final String APP_GAME_VERSION = "_app_game_version";

    @NotNull
    public static final String APP_ID = "_app_id";

    @NotNull
    public static final String APP_INSTALL_ID = "_app_install_id";

    @NotNull
    public static final String APP_LANG = "_app_lang";

    @NotNull
    public static final String APP_PROCESS_ID = "app_process_id";

    @NotNull
    public static final String APP_RES_VERSION = "_app_res_version";

    @NotNull
    public static final String APP_USER_ID = "_app_user_id";

    @NotNull
    public static final String APP_VERSION = "_app_version";

    @NotNull
    public static final String DEVICE_BRAND = "_device_brand";

    @NotNull
    public static final String DEVICE_ID = "_device_id";

    @NotNull
    public static final String DEVICE_MODEL = "_device_model";

    @NotNull
    public static final String DEVICE_NETWORK_TYPE = "_device_network_type";

    @NotNull
    public static final String EVENT_NAME = "_event_name";

    @NotNull
    public static final String EVENT_TYPE = "_event_type";

    @NotNull
    public static final String FRONT_BACK_TYPE = "front_back_type";

    @NotNull
    public static final String IDENTIFIER = "_indentifier";

    @NotNull
    public static final String IDFV = "_idfv";

    @NotNull
    public static final TrackingParamKeys INSTANCE = new TrackingParamKeys();

    @NotNull
    public static final String OS_TIMESTAMP = "_os_timestamp";

    @NotNull
    public static final String OS_TIMEZONE_OFFSET = "_os_timezone_offset";

    @NotNull
    public static final String OS_TYPE = "_os_type";

    @NotNull
    public static final String OS_VERSION = "_os_version";

    @NotNull
    public static final String PACKAGE_NAME = "_package_name";

    @NotNull
    public static final String PAYLOAD = "_payload";

    @NotNull
    public static final String PROPERTIES = "properties";

    @NotNull
    public static final String PROPERTIES_JSON = "_properties_json";

    @NotNull
    public static final String SCHEMA_VERSION = "_schema_version";

    @NotNull
    public static final String SUB_EVENT_NAME = "_sub_event_name";

    @NotNull
    public static final String UNIQUE_EVENT_ID = "_unique_event_id";
}
