package com.cms.ad.sdk.report;

import android.app.Application;
import android.content.Context;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.cms.ad.sdk.BuildConfig;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.UserInfo;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.device.DeviceManager;
import com.cms.ad.sdk.device.TimeZoneManager;
import com.cms.ad.sdk.lifecycle.AppLifecycleMonitor;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.cms.ad.sdk.serviceconfig.ReportConfig;
import com.cms.ad.sdk.util.UniqueIdGenerator;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.unity3d.services.core.fid.Constants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xh5;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 +2\u00020\u0001:\u0001+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u0003J\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u0003J%\u0010!\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b%\u0010$J+\u0010&\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0004\b&\u0010\u0018R\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010'R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010(R\u0018\u0010)\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(¨\u0006,"}, d2 = {"Lcom/cms/ad/sdk/report/ReportManager;", "", "<init>", "()V", "", "Lcom/cms/ad/sdk/store/AdPoint;", "pointsToReport", "", "realUploadPoint", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "", "initDeviceId", "(Landroid/content/Context;)V", "Lorg/json/JSONObject;", "json", "commonParam", "(Lorg/json/JSONObject;)V", "", "eventName", "", "param", "startReport", "(Ljava/lang/String;Ljava/util/Map;)V", "reportPointForService", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "startAutoCheck", "stopAutoCheck", "Lxh5;", "dbInitJob", "Lcom/cms/ad/sdk/api/CmsSdkConfig;", "config", "initPointManager", "(Landroid/content/Context;Lxh5;Lcom/cms/ad/sdk/api/CmsSdkConfig;)V", "isRealTimeUploadPoint", "(Ljava/lang/String;)Z", "isNoUploadPoint", "addPoint", "Lcom/cms/ad/sdk/api/CmsSdkConfig;", "Lxh5;", "deviceInitJob", "autoUploadJob", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReportManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EVENT_SDK_C_ACTION = "sdk_c_action";

    @NotNull
    public static final String EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_CLICKED = "sdk_c_ad_unit_action_onAdClicked";

    @NotNull
    public static final String EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_CLOSED = "sdk_c_ad_unit_action_onAdClosed";

    @NotNull
    public static final String EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_COLLAPSED = "sdk_c_ad_unit_action_onAdCollapsed";

    @NotNull
    public static final String EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_DISPLAYED = "sdk_c_ad_unit_action_onAdDisplayed";

    @NotNull
    public static final String EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_DISPLAY_FAILED = "sdk_c_ad_unit_action_onAdDisplayFailed";

    @NotNull
    public static final String EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_EXPANDED = "sdk_c_ad_unit_action_onAdExpanded";

    @NotNull
    public static final String EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_FAILED_TO_LOAD = "sdk_c_ad_unit_action_onAdFailedToLoad";

    @NotNull
    public static final String EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_HIDDEN = "sdk_c_ad_unit_action_onAdHidden";

    @NotNull
    public static final String EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_IMPRESSION = "sdk_c_ad_unit_action_onAdImpression";

    @NotNull
    public static final String EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_LOADED = "sdk_c_ad_unit_action_onAdLoaded";

    @NotNull
    public static final String EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_OPENED = "sdk_c_ad_unit_action_onAdOpened";

    @NotNull
    public static final String EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_REVENUE_PAID = "sdk_c_ad_unit_action_onAdRevenuePaid";

    @NotNull
    public static final String EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_SWIPE_GESTURE_CLICKED = "sdk_c_ad_unit_action_onAdSwipeGestureClicked";

    @NotNull
    public static final String EVENT_SDK_C_AD_UNIT_ACTION_ON_NATIVE_AD_CLICKED = "sdk_c_ad_unit_action_onNativeAdClicked";

    @NotNull
    public static final String EVENT_SDK_C_AD_UNIT_ACTION_ON_NATIVE_AD_EXPIRED = "sdk_c_ad_unit_action_onNativeAdExpired";

    @NotNull
    public static final String EVENT_SDK_C_AD_UNIT_ACTION_ON_USER_REWARDED = "sdk_c_ad_unit_action_onUserRewarded";

    @NotNull
    public static final String EVENT_SDK_C_AD_UNIT_REQUEST_FAIL = "sdk_c_ad_unit_request_fail";

    @NotNull
    public static final String EVENT_SDK_C_AD_UNIT_REQUEST_START = "sdk_c_ad_unit_request_start";

    @NotNull
    public static final String EVENT_SDK_C_AD_UNIT_REQUEST_SUCCESS = "sdk_c_ad_unit_request_success";

    @NotNull
    public static final String EVENT_SDK_C_APP_START = "sdk_c_app_start";

    @NotNull
    public static final String EVENT_SDK_C_CAN_SHOW_END = "sdk_c_can_show_end";

    @NotNull
    public static final String EVENT_SDK_C_CAN_SHOW_START = "sdk_c_can_show_start";

    @NotNull
    public static final String EVENT_SDK_C_ERROR_EVENT = "sdk_c_error_event";

    @NotNull
    public static final String EVENT_SDK_C_FILTER_USER_TYPE_DATA = "sdk_c_filter_user_type_data";

    @NotNull
    public static final String EVENT_SDK_C_GET_INIT_CONFIG_END = "sdk_c_get_init_config_end";

    @NotNull
    public static final String EVENT_SDK_C_GET_INIT_CONFIG_START = "sdk_c_get_init_config_start";

    @NotNull
    public static final String EVENT_SDK_C_INIT_END = "sdk_c_init_end";

    @NotNull
    public static final String EVENT_SDK_C_INIT_MEDIATION_END = "sdk_c_init_mediation_end";

    @NotNull
    public static final String EVENT_SDK_C_INIT_MEDIATION_START = "sdk_c_init_mediation_start";

    @NotNull
    public static final String EVENT_SDK_C_INIT_START = "sdk_c_init_start";

    @NotNull
    public static final String EVENT_SDK_C_RECEIVE_SHOW_REQUEST = "sdk_c_receive_show_request";

    @NotNull
    public static final String EVENT_SDK_C_SLOT_CLICK = "sdk_c_subdp_click";

    @NotNull
    public static final String EVENT_SDK_C_SLOT_CLOSE = "sdk_c_subdp_close";

    @NotNull
    public static final String EVENT_SDK_C_SLOT_EARN_MONEY = "sdk_c_subdp_earn_money";

    @NotNull
    public static final String EVENT_SDK_C_SLOT_REQUEST = "sdk_c_subdp_request_start";

    @NotNull
    public static final String EVENT_SDK_C_SLOT_REQUEST_END = "sdk_c_subdp_request_end";

    @NotNull
    public static final String EVENT_SDK_C_SLOT_REQUEST_FAIL = "sdk_c_subdp_request_fail";

    @NotNull
    public static final String EVENT_SDK_C_SLOT_REQUEST_SUCCESS = "sdk_c_subdp_request_success";

    @NotNull
    public static final String EVENT_SDK_C_SLOT_SHOW = "sdk_c_subdp_show";

    @NotNull
    public static final String EVENT_SDK_C_SLOT_SHOW_END = "sdk_c_slot_show_end";

    @NotNull
    public static final String EVENT_SDK_C_SLOT_SHOW_LISTEN_FAIL = "sdk_c_subdp_show_listen_fail";

    @NotNull
    public static final String EVENT_SDK_C_SLOT_SHOW_LISTEN_SUCCESS = "sdk_c_subdp_show_listen_success";

    @NotNull
    public static final String EVENT_SDK_C_UPDATE_DEVICE_INFO_END = "sdk_c_update_device_info_end";

    @NotNull
    public static final String EVENT_SDK_C_UPDATE_DEVICE_INFO_START = "sdk_c_update_device_info_start";

    @NotNull
    public static final String EVENT_SDK_C_UPDATE_USER_INFO_END = "sdk_c_update_user_info_end";

    @NotNull
    public static final String EVENT_SDK_C_UPDATE_USER_INFO_START = "sdk_c_update_user_info_start";

    @NotNull
    public static final String EVENT_SHOW_AD_PAGE = "show_ad_page";

    @Nullable
    private static volatile ReportManager INSTANCE = null;

    @NotNull
    public static final String KEY_ACTION_GET_ECPM = "get_ecpm";

    @NotNull
    public static final String KEY_ACTION_ON_PAID_EVENT = "on_paid_event";

    @NotNull
    public static final String KEY_ACTION_ON_USER_EARNED_REWARD_LISTENER = "on_user_earned_reward_listener";

    @NotNull
    public static final String KEY_AD_ECPM = "ad_ecpm";

    @NotNull
    public static final String KEY_AD_NETWORK_ID = "adnetwork_id";

    @NotNull
    public static final String KEY_AD_NETWORK_NAME = "adnetwork_name";

    @NotNull
    public static final String KEY_AD_SOURCE_NAME = "adsource_name";

    @NotNull
    public static final String KEY_AD_UNIT = "ad_unit";

    @NotNull
    public static final String KEY_AD_UNIT_ID = "unit_id";

    @NotNull
    public static final String KEY_AD_UNIT_TYPE = "ad_unit_type";

    @NotNull
    public static final String KEY_AD_VALUE_CURRENCY_CODE = "ad_value_currency_code";

    @NotNull
    public static final String KEY_AD_VALUE_PRECISION_TYPE = "ad_value_precision_type";

    @NotNull
    public static final String KEY_AD_VALUE_TYPE = "ad_value_type";

    @NotNull
    public static final String KEY_CACHE_TYPE = "cache_type";

    @NotNull
    public static final String KEY_CLEAR_CAN_NOT_SHOW_AD_IN_SUB_SLOT = "clear_can_not_show_ad_in_sub_slot";

    @NotNull
    public static final String KEY_CLEAR_CAN_NOT_SHOW_AD_IN_UNIT = "clear_can_not_show_ad_in_unit";

    @NotNull
    public static final String KEY_DELETE_SUB_SLOT_FOR_USER_TYPE = "delete_sub_slot_for_user_type";

    @NotNull
    public static final String KEY_DELETE_UNIT_FOR_USER_TYPE = "delete_unit_for_user_type";

    @NotNull
    public static final String KEY_EVENT_NAME = "_event_name";

    @NotNull
    public static final String KEY_EVENT_TIME = "_event_time";

    @NotNull
    public static final String KEY_GET_AD_UNIT = "get_ad_unit";

    @NotNull
    public static final String KEY_IS_RETRY = "is_retry";

    @NotNull
    public static final String KEY_POINT_ID = "_point_id";

    @NotNull
    public static final String KEY_SLOT = "slot";

    @NotNull
    public static final String KEY_SLOT_AD_TYPE = "ad_type";

    @NotNull
    public static final String KEY_SLOT_CHANNEL_NAME = "mediation_name";

    @NotNull
    public static final String KEY_SUB_SLOT_ID = "subdp_id";

    @NotNull
    public static final String KEY_SUB_SLOT_LINK_ID = "subdp_link_id";

    @NotNull
    private static final String TAG = "ReportManager";

    @Nullable
    private xh5 autoUploadJob;

    @Nullable
    private CmsSdkConfig config;

    @Nullable
    private xh5 dbInitJob;

    @Nullable
    private xh5 deviceInitJob;

    /* JADX INFO: renamed from: com.cms.ad.sdk.report.ReportManager$initDeviceId$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.report.ReportManager$initDeviceId$1", f = "ReportManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            DeviceManager deviceManager = DeviceManager.INSTANCE;
            UniqueIdGenerator uniqueIdGenerator = UniqueIdGenerator.INSTANCE;
            Context applicationContext = this.$context.getApplicationContext();
            applicationContext.getClass();
            deviceManager.setDeviceId(uniqueIdGenerator.getDeviceId(applicationContext));
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.report.ReportManager$realUploadPoint$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.report.ReportManager", f = "ReportManager.kt", i = {0, 0, 1, 1, 1}, l = {195, 198}, m = "realUploadPoint", n = {"pointsToReport", "jsonArray", "pointsToReport", "jsonArray", "response"}, nl = {196, 199}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, v = 2)
    public static final class C05891 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C05891(Continuation<? super C05891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReportManager.this.realUploadPoint(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.report.ReportManager$startAutoCheck$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.report.ReportManager$startAutoCheck$1", f = "ReportManager.kt", i = {0, 1, 2, 2, 3, 3, 4, 4, 4, 5, 5}, l = {159, 163, 166, 168, 170, 175}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch", "uploadPoint", "$this$launch", "uploadPoint", "$this$launch", "uploadPoint", "success", "$this$launch", "e"}, nl = {160, 164, 168, 169, TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 178}, s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "Z$0", "L$0", "L$1"}, v = 2)
    public static final class C05901 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        boolean Z$0;
        int label;

        public C05901(Continuation<? super C05901> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05901 c05901 = ReportManager.this.new C05901(continuation);
            c05901.L$0 = obj;
            return c05901;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05901) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:19:0x0041 A[Catch: all -> 0x0027, TRY_ENTER, TryCatch #0 {all -> 0x0027, blocks: (B:8:0x0023, B:19:0x0041, B:21:0x0049, B:23:0x0053, B:24:0x00a2, B:26:0x00aa, B:28:0x00b0, B:30:0x00b6, B:33:0x00c5, B:35:0x00cf, B:37:0x00d5, B:39:0x00dc, B:42:0x00eb, B:44:0x00f3, B:47:0x00fa, B:50:0x010f, B:52:0x0117, B:54:0x011f, B:56:0x0125, B:58:0x012b, B:61:0x0140, B:63:0x0148, B:65:0x014e, B:67:0x0154, B:13:0x002e, B:14:0x0033), top: B:84:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x0049 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:8:0x0023, B:19:0x0041, B:21:0x0049, B:23:0x0053, B:24:0x00a2, B:26:0x00aa, B:28:0x00b0, B:30:0x00b6, B:33:0x00c5, B:35:0x00cf, B:37:0x00d5, B:39:0x00dc, B:42:0x00eb, B:44:0x00f3, B:47:0x00fa, B:50:0x010f, B:52:0x0117, B:54:0x011f, B:56:0x0125, B:58:0x012b, B:61:0x0140, B:63:0x0148, B:65:0x014e, B:67:0x0154, B:13:0x002e, B:14:0x0033), top: B:84:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0053 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:8:0x0023, B:19:0x0041, B:21:0x0049, B:23:0x0053, B:24:0x00a2, B:26:0x00aa, B:28:0x00b0, B:30:0x00b6, B:33:0x00c5, B:35:0x00cf, B:37:0x00d5, B:39:0x00dc, B:42:0x00eb, B:44:0x00f3, B:47:0x00fa, B:50:0x010f, B:52:0x0117, B:54:0x011f, B:56:0x0125, B:58:0x012b, B:61:0x0140, B:63:0x0148, B:65:0x014e, B:67:0x0154, B:13:0x002e, B:14:0x0033), top: B:84:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x00aa A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:8:0x0023, B:19:0x0041, B:21:0x0049, B:23:0x0053, B:24:0x00a2, B:26:0x00aa, B:28:0x00b0, B:30:0x00b6, B:33:0x00c5, B:35:0x00cf, B:37:0x00d5, B:39:0x00dc, B:42:0x00eb, B:44:0x00f3, B:47:0x00fa, B:50:0x010f, B:52:0x0117, B:54:0x011f, B:56:0x0125, B:58:0x012b, B:61:0x0140, B:63:0x0148, B:65:0x014e, B:67:0x0154, B:13:0x002e, B:14:0x0033), top: B:84:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:29:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:35:0x00cf A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:8:0x0023, B:19:0x0041, B:21:0x0049, B:23:0x0053, B:24:0x00a2, B:26:0x00aa, B:28:0x00b0, B:30:0x00b6, B:33:0x00c5, B:35:0x00cf, B:37:0x00d5, B:39:0x00dc, B:42:0x00eb, B:44:0x00f3, B:47:0x00fa, B:50:0x010f, B:52:0x0117, B:54:0x011f, B:56:0x0125, B:58:0x012b, B:61:0x0140, B:63:0x0148, B:65:0x014e, B:67:0x0154, B:13:0x002e, B:14:0x0033), top: B:84:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:38:0x00da  */
        /* JADX WARN: Code duplicated, block: B:41:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:44:0x00f3 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:8:0x0023, B:19:0x0041, B:21:0x0049, B:23:0x0053, B:24:0x00a2, B:26:0x00aa, B:28:0x00b0, B:30:0x00b6, B:33:0x00c5, B:35:0x00cf, B:37:0x00d5, B:39:0x00dc, B:42:0x00eb, B:44:0x00f3, B:47:0x00fa, B:50:0x010f, B:52:0x0117, B:54:0x011f, B:56:0x0125, B:58:0x012b, B:61:0x0140, B:63:0x0148, B:65:0x014e, B:67:0x0154, B:13:0x002e, B:14:0x0033), top: B:84:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x0148 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:8:0x0023, B:19:0x0041, B:21:0x0049, B:23:0x0053, B:24:0x00a2, B:26:0x00aa, B:28:0x00b0, B:30:0x00b6, B:33:0x00c5, B:35:0x00cf, B:37:0x00d5, B:39:0x00dc, B:42:0x00eb, B:44:0x00f3, B:47:0x00fa, B:50:0x010f, B:52:0x0117, B:54:0x011f, B:56:0x0125, B:58:0x012b, B:61:0x0140, B:63:0x0148, B:65:0x014e, B:67:0x0154, B:13:0x002e, B:14:0x0033), top: B:84:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:66:0x0153  */
        /* JADX WARN: Code duplicated, block: B:86:0x01b6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:87:0x00c5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:88:0x00c3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:89:? A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:90:? A[LOOP:0: B:17:0x003b->B:90:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0115 -> B:17:0x003b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x013c -> B:17:0x003b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0163 -> B:17:0x003b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x01b3 -> B:17:0x003b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 460
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.report.ReportManager.C05901.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.report.ReportManager$startReport$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.report.ReportManager$startReport$1", f = "ReportManager.kt", i = {2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5}, l = {285, 286, Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY_VALUE, Sdk.SDKError.Reason.AD_CLOSED_TEMPLATE_ERROR_VALUE, Sdk.SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 324}, m = "invokeSuspend", n = {"json", "realJson", "propertiesJson", "dbPoint", "json", "realJson", "propertiesJson", "dbPoint", "jsonArray", "json", "realJson", "propertiesJson", "dbPoint", "jsonArray", "response", "json", "realJson", "propertiesJson", "dbPoint"}, nl = {286, MBSupportMuteAdType.INTERSTITIAL_VIDEO, Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE, Sdk.SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE, Sdk.SDKError.Reason.MRAID_UNRECOGNIZED_COMMAND_VALUE, 326}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    public static final class C05911 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $eventName;
        final /* synthetic */ Map<String, Object> $param;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05911(String str, Map<String, ? extends Object> map, Continuation<? super C05911> continuation) {
            super(2, continuation);
            this.$eventName = str;
            this.$param = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReportManager.this.new C05911(this.$eventName, this.$param, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05911) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0098  */
        /* JADX WARN: Code duplicated, block: B:19:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:22:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:25:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:30:0x00f1 A[LOOP:1: B:28:0x00eb->B:30:0x00f1, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:34:0x0133  */
        /* JADX WARN: Code duplicated, block: B:35:0x013b  */
        /* JADX WARN: Code duplicated, block: B:37:0x013e  */
        /* JADX WARN: Code duplicated, block: B:38:0x0146  */
        /* JADX WARN: Code duplicated, block: B:40:0x0149  */
        /* JADX WARN: Code duplicated, block: B:41:0x0151  */
        /* JADX WARN: Code duplicated, block: B:45:0x017e  */
        /* JADX WARN: Code duplicated, block: B:48:0x018a  */
        /* JADX WARN: Code duplicated, block: B:50:0x019c  */
        /* JADX WARN: Code duplicated, block: B:54:0x01fb A[PHI: r2 r4 r5 r6 r7 r8
          0x01fb: PHI (r2v19 com.cms.ad.sdk.store.AdPoint) = (r2v16 com.cms.ad.sdk.store.AdPoint), (r2v22 com.cms.ad.sdk.store.AdPoint) binds: [B:52:0x01f8, B:8:0x0044] A[DONT_GENERATE, DONT_INLINE]
          0x01fb: PHI (r4v17 org.json.JSONObject) = (r4v14 org.json.JSONObject), (r4v20 org.json.JSONObject) binds: [B:52:0x01f8, B:8:0x0044] A[DONT_GENERATE, DONT_INLINE]
          0x01fb: PHI (r5v12 org.json.JSONObject) = (r5v9 org.json.JSONObject), (r5v15 org.json.JSONObject) binds: [B:52:0x01f8, B:8:0x0044] A[DONT_GENERATE, DONT_INLINE]
          0x01fb: PHI (r6v4 org.json.JSONObject) = (r6v1 org.json.JSONObject), (r6v7 org.json.JSONObject) binds: [B:52:0x01f8, B:8:0x0044] A[DONT_GENERATE, DONT_INLINE]
          0x01fb: PHI (r7v12 org.json.JSONArray) = (r7v11 org.json.JSONArray), (r7v19 org.json.JSONArray) binds: [B:52:0x01f8, B:8:0x0044] A[DONT_GENERATE, DONT_INLINE]
          0x01fb: PHI (r8v14 java.lang.Object) = (r8v10 java.lang.Object), (r8v17 java.lang.Object) binds: [B:52:0x01f8, B:8:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:56:0x0203  */
        /* JADX WARN: Code duplicated, block: B:59:0x022f A[PHI: r2 r4 r5 r6
          0x022f: PHI (r2v23 com.cms.ad.sdk.store.AdPoint) = 
          (r2v16 com.cms.ad.sdk.store.AdPoint)
          (r2v19 com.cms.ad.sdk.store.AdPoint)
          (r2v19 com.cms.ad.sdk.store.AdPoint)
          (r2v29 com.cms.ad.sdk.store.AdPoint)
         binds: [B:47:0x0188, B:55:0x0201, B:57:0x022c, B:7:0x0027] A[DONT_GENERATE, DONT_INLINE]
          0x022f: PHI (r4v21 org.json.JSONObject) = (r4v14 org.json.JSONObject), (r4v17 org.json.JSONObject), (r4v17 org.json.JSONObject), (r4v25 org.json.JSONObject) binds: [B:47:0x0188, B:55:0x0201, B:57:0x022c, B:7:0x0027] A[DONT_GENERATE, DONT_INLINE]
          0x022f: PHI (r5v16 org.json.JSONObject) = (r5v9 org.json.JSONObject), (r5v12 org.json.JSONObject), (r5v12 org.json.JSONObject), (r5v19 org.json.JSONObject) binds: [B:47:0x0188, B:55:0x0201, B:57:0x022c, B:7:0x0027] A[DONT_GENERATE, DONT_INLINE]
          0x022f: PHI (r6v8 org.json.JSONObject) = (r6v1 org.json.JSONObject), (r6v4 org.json.JSONObject), (r6v4 org.json.JSONObject), (r6v11 org.json.JSONObject) binds: [B:47:0x0188, B:55:0x0201, B:57:0x022c, B:7:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:61:0x0239  */
        /* JADX WARN: Code duplicated, block: B:67:0x0105 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:68:0x00da A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x025e, code lost:
        
            if (r7.deletePoint(r2, r18) == r1) goto L63;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:50:0x019c, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) throws org.json.JSONException, java.io.IOException {
            /*
                Method dump skipped, instruction units count: 630
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.report.ReportManager.C05911.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ ReportManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void addPoint$default(ReportManager reportManager, String str, Map map, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            map = kotlin.collections.b.d();
        }
        reportManager.addPoint(str, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void commonParam(JSONObject json) throws JSONException {
        UserInfo userInfo;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = UniqueIdGenerator.INSTANCE.generateCompactUUID() + '_' + jCurrentTimeMillis;
        DeviceManager deviceManager = DeviceManager.INSTANCE;
        String deviceId = deviceManager.getDeviceId();
        CmsSdkConfig cmsSdkConfig = this.config;
        json.put(TrackingParamKeys.APP_ID, cmsSdkConfig != null ? cmsSdkConfig.getAppId() : null);
        Application applicationContext = AdSdkCoreKt.getApplicationContext();
        json.put(TrackingParamKeys.PACKAGE_NAME, applicationContext != null ? applicationContext.getPackageName() : null);
        CmsSdkConfig cmsSdkConfig2 = this.config;
        json.put(TrackingParamKeys.APP_CHANNEL_ID, cmsSdkConfig2 != null ? cmsSdkConfig2.getAppChannelId() : null);
        CmsSdkConfig cmsSdkConfig3 = this.config;
        json.put(TrackingParamKeys.APP_VERSION, cmsSdkConfig3 != null ? cmsSdkConfig3.getAppVersion() : null);
        CmsSdkConfig cmsSdkConfig4 = this.config;
        json.put(TrackingParamKeys.APP_INSTALL_ID, cmsSdkConfig4 != null ? cmsSdkConfig4.getInstallId() : null);
        CmsSdkConfig cmsSdkConfig5 = this.config;
        json.put(TrackingParamKeys.APP_ACTIVATE_ID, cmsSdkConfig5 != null ? cmsSdkConfig5.getActivateId() : null);
        CmsSdkConfig cmsSdkConfig6 = this.config;
        json.put(TrackingParamKeys.DEVICE_ID, cmsSdkConfig6 != null ? cmsSdkConfig6.getAppDeviceId() : null);
        CmsSdkConfig cmsSdkConfig7 = this.config;
        json.put(TrackingParamKeys.AD_ID, cmsSdkConfig7 != null ? cmsSdkConfig7.getAdId() : null);
        CmsSdkConfig cmsSdkConfig8 = this.config;
        json.put("_androidid", cmsSdkConfig8 != null ? cmsSdkConfig8.getAndroidId() : null);
        json.put(TrackingParamKeys.OS_TYPE, "Android");
        json.put(TrackingParamKeys.OS_VERSION, deviceManager.getAndroidVersion());
        json.put(TrackingParamKeys.OS_TIMEZONE_OFFSET, String.valueOf(TimeZoneManager.INSTANCE.getTimeZoneOffset()));
        json.put(TrackingParamKeys.OS_TIMESTAMP, jCurrentTimeMillis);
        json.put(KEY_EVENT_TIME, jCurrentTimeMillis);
        json.put(TrackingParamKeys.DEVICE_NETWORK_TYPE, deviceManager.getNetworkType().getValue());
        CmsSdkConfig cmsSdkConfig9 = this.config;
        json.put(TrackingParamKeys.APP_USER_ID, (cmsSdkConfig9 == null || (userInfo = cmsSdkConfig9.getUserInfo()) == null) ? null : userInfo.getUserId());
        CmsSdkConfig cmsSdkConfig10 = this.config;
        json.put(TrackingParamKeys.APP_LANG, cmsSdkConfig10 != null ? cmsSdkConfig10.getLang() : null);
        json.put(TrackingParamKeys.DEVICE_BRAND, deviceManager.getBrand());
        json.put(TrackingParamKeys.DEVICE_MODEL, deviceManager.getModel());
        json.put("_device_category", deviceManager.getDeviceType());
        json.put("_device_screen_h", deviceManager.getScreenHeight());
        json.put("_device_screen_w", deviceManager.getScreenWidth());
        json.put("_device_lang", deviceManager.getDeviceLanguage());
        json.put("_device_network_carrier", deviceManager.getCarrierName());
        json.put(KEY_POINT_ID, str);
        json.put("_back_ground", AppLifecycleMonitor.INSTANCE.getInstance().getIsInForeground() ? 1 : 0);
        CmsSdkConfig cmsSdkConfig11 = this.config;
        String processId = cmsSdkConfig11 != null ? cmsSdkConfig11.getProcessId() : null;
        if (processId == null) {
            processId = "";
        }
        json.put("_process_id", processId);
        json.put("_country", deviceManager.getCountry());
        json.put("_device_ua", deviceManager.getUA());
        json.put("_sdk_device_id", deviceId);
        json.put("_cms_adsdk_version", BuildConfig.SDK_VERSION);
    }

    private final void initDeviceId(Context context) {
        this.deviceInitJob = ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AnonymousClass1(context, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0126, code lost:
    
        if (r2.deletePoints(r14, r0) == r15) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object realUploadPoint(java.util.List<com.cms.ad.sdk.store.AdPoint> r14, kotlin.coroutines.Continuation<? super java.lang.Boolean> r15) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.report.ReportManager.realUploadPoint(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject reportPointForService(JSONObject json) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = json.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = json.get(next);
            next.getClass();
            if (d.y(next, "_", false)) {
                jSONObject.put(next, obj);
            } else if (next.equals(KEY_AD_ECPM)) {
                jSONObject2.put(next, "");
                jSONObject2.put("ad_value", obj);
            } else {
                jSONObject2.put(next, obj);
            }
        }
        jSONObject.put(TrackingParamKeys.PROPERTIES, jSONObject2);
        return jSONObject;
    }

    private final void startReport(String eventName, Map<String, ? extends Object> param) {
        ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C05911(eventName, param, null), 3);
    }

    public final void addPoint(@NotNull String eventName, @NotNull Map<String, ? extends Object> param) {
        eventName.getClass();
        param.getClass();
        if (ReportManagerKt.getAppStartPair() != null) {
            Pair<String, Map<String, Object>> appStartPair = ReportManagerKt.getAppStartPair();
            if (appStartPair != null) {
                startReport(appStartPair.getFirst(), (Map) appStartPair.getSecond());
            }
            ReportManagerKt.setAppStartPair(null);
        }
        startReport(eventName, param);
    }

    public final void initPointManager(@NotNull Context context, @NotNull xh5 dbInitJob, @NotNull CmsSdkConfig config) {
        context.getClass();
        dbInitJob.getClass();
        config.getClass();
        this.config = config;
        this.dbInitJob = dbInitJob;
        initDeviceId(context);
    }

    public final boolean isNoUploadPoint(@NotNull String eventName) {
        ReportConfig reportConfig;
        List<String> noUploadPointList;
        eventName.getClass();
        AdServiceConfig adServiceConfig = AdSdkCore.INSTANCE.getAdServiceConfig();
        if (adServiceConfig == null || (reportConfig = adServiceConfig.getReportConfig()) == null || (noUploadPointList = reportConfig.getNoUploadPointList()) == null) {
            return false;
        }
        return noUploadPointList.contains(eventName);
    }

    public final boolean isRealTimeUploadPoint(@NotNull String eventName) {
        ReportConfig reportConfig;
        List<String> realTimeUploadPointList;
        eventName.getClass();
        AdServiceConfig adServiceConfig = AdSdkCore.INSTANCE.getAdServiceConfig();
        if (adServiceConfig == null || (reportConfig = adServiceConfig.getReportConfig()) == null || (realTimeUploadPointList = reportConfig.getRealTimeUploadPointList()) == null) {
            return true;
        }
        return realTimeUploadPointList.contains(eventName);
    }

    public final void startAutoCheck() {
        xh5 xh5Var = this.autoUploadJob;
        if (xh5Var == null || !xh5Var.isActive()) {
            this.autoUploadJob = ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C05901(null), 3);
        }
    }

    public final void stopAutoCheck() {
        xh5 xh5Var = this.autoUploadJob;
        if (xh5Var != null) {
            xh5Var.h(null);
        }
        this.autoUploadJob = null;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bM\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010T\u001a\u00020SR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010R\u001a\u0004\u0018\u00010SX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006U"}, d2 = {"Lcom/cms/ad/sdk/report/ReportManager$Companion;", "", "<init>", "()V", "TAG", "", "EVENT_SDK_C_APP_START", "EVENT_SDK_C_INIT_START", "EVENT_SDK_C_INIT_END", "EVENT_SDK_C_INIT_MEDIATION_START", "EVENT_SDK_C_INIT_MEDIATION_END", "EVENT_SDK_C_GET_INIT_CONFIG_START", "EVENT_SDK_C_GET_INIT_CONFIG_END", "EVENT_SDK_C_SLOT_REQUEST", "EVENT_SDK_C_SLOT_REQUEST_SUCCESS", "EVENT_SDK_C_SLOT_REQUEST_FAIL", "EVENT_SDK_C_SLOT_REQUEST_END", "EVENT_SDK_C_CAN_SHOW_START", "EVENT_SDK_C_CAN_SHOW_END", "EVENT_SDK_C_RECEIVE_SHOW_REQUEST", "EVENT_SDK_C_SLOT_SHOW", "EVENT_SDK_C_SLOT_SHOW_LISTEN_SUCCESS", "EVENT_SDK_C_SLOT_SHOW_LISTEN_FAIL", "EVENT_SDK_C_SLOT_SHOW_END", "EVENT_SDK_C_AD_UNIT_REQUEST_START", "EVENT_SDK_C_AD_UNIT_REQUEST_SUCCESS", "EVENT_SDK_C_AD_UNIT_REQUEST_FAIL", "EVENT_SDK_C_SLOT_CLICK", "EVENT_SDK_C_SLOT_CLOSE", "EVENT_SDK_C_SLOT_EARN_MONEY", "EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_FAILED_TO_LOAD", "EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_CLICKED", "EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_CLOSED", "EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_IMPRESSION", "EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_LOADED", "EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_OPENED", "EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_SWIPE_GESTURE_CLICKED", "EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_DISPLAYED", "EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_HIDDEN", "EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_DISPLAY_FAILED", "EVENT_SDK_C_AD_UNIT_ACTION_ON_USER_REWARDED", "EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_REVENUE_PAID", "EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_EXPANDED", "EVENT_SDK_C_AD_UNIT_ACTION_ON_AD_COLLAPSED", "EVENT_SDK_C_AD_UNIT_ACTION_ON_NATIVE_AD_CLICKED", "EVENT_SDK_C_AD_UNIT_ACTION_ON_NATIVE_AD_EXPIRED", "EVENT_SDK_C_ERROR_EVENT", "EVENT_SDK_C_ACTION", "EVENT_SDK_C_UPDATE_USER_INFO_START", "EVENT_SDK_C_UPDATE_USER_INFO_END", "EVENT_SDK_C_UPDATE_DEVICE_INFO_START", "EVENT_SDK_C_UPDATE_DEVICE_INFO_END", "EVENT_SHOW_AD_PAGE", "EVENT_SDK_C_FILTER_USER_TYPE_DATA", "KEY_EVENT_NAME", "KEY_EVENT_TIME", "KEY_SUB_SLOT_LINK_ID", "KEY_SLOT_CHANNEL_NAME", "KEY_SUB_SLOT_ID", "KEY_SLOT_AD_TYPE", "KEY_AD_UNIT_ID", "KEY_AD_UNIT_TYPE", "KEY_SLOT", "KEY_AD_UNIT", "KEY_CACHE_TYPE", "KEY_IS_RETRY", "KEY_POINT_ID", "KEY_AD_NETWORK_ID", "KEY_AD_NETWORK_NAME", "KEY_AD_SOURCE_NAME", "KEY_AD_ECPM", "KEY_AD_VALUE_TYPE", "KEY_AD_VALUE_PRECISION_TYPE", "KEY_AD_VALUE_CURRENCY_CODE", "KEY_CLEAR_CAN_NOT_SHOW_AD_IN_UNIT", "KEY_CLEAR_CAN_NOT_SHOW_AD_IN_SUB_SLOT", "KEY_GET_AD_UNIT", "KEY_ACTION_ON_USER_EARNED_REWARD_LISTENER", "KEY_ACTION_GET_ECPM", "KEY_ACTION_ON_PAID_EVENT", "KEY_DELETE_UNIT_FOR_USER_TYPE", "KEY_DELETE_SUB_SLOT_FOR_USER_TYPE", "INSTANCE", "Lcom/cms/ad/sdk/report/ReportManager;", Constants.GET_INSTANCE, "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ReportManager getInstance() {
            ReportManager reportManager;
            ReportManager reportManager2 = ReportManager.INSTANCE;
            if (reportManager2 != null) {
                return reportManager2;
            }
            synchronized (this) {
                reportManager = ReportManager.INSTANCE;
                if (reportManager == null) {
                    reportManager = new ReportManager(null);
                    ReportManager.INSTANCE = reportManager;
                }
            }
            return reportManager;
        }

        private Companion() {
        }
    }

    private ReportManager() {
    }
}
