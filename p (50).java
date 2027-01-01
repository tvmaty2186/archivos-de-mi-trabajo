package com.facebook.appevents;

import com.facebook.FacebookException;
import defpackage.oz;
import defpackage.t76;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class p {
    public static final Map b = t76.c(new Pair(OperationalDataEnum.IAPParameters, new Pair(oz.Q(new String[]{"fb_iap_package_name", "fb_iap_subs_auto_renewing", "fb_free_trial_period", "fb_intro_price_amount_micros", "fb_intro_price_cycles", "fb_iap_base_plan", "is_implicit_purchase_logging_enabled", "fb_iap_sdk_supported_library_versions", "is_autolog_app_events_enabled", "fb_iap_client_library_version", "fb_iap_subs_period", "fb_iap_purchase_token", "fb_iap_non_deduped_event_time", "fb_iap_actual_dedup_result", "fb_iap_actual_dedup_key_used", "fb_iap_test_dedup_result", "fb_iap_test_dedup_key_used"}), oz.Q(new String[]{"fb_iap_product_id", "fb_iap_product_type", "fb_iap_purchase_time"}))));
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a(OperationalDataEnum operationalDataEnum, String str, Object obj) {
        LinkedHashMap linkedHashMap = this.a;
        operationalDataEnum.getClass();
        str.getClass();
        obj.getClass();
        try {
            AppEvent.Companion.getClass();
            d.a(str);
            if (!(obj instanceof String) && !(obj instanceof Number)) {
                throw new FacebookException(String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{obj, str}, 2)));
            }
            if (!linkedHashMap.containsKey(operationalDataEnum)) {
                linkedHashMap.put(operationalDataEnum, new LinkedHashMap());
            }
            Map map = (Map) linkedHashMap.get(operationalDataEnum);
            if (map != null) {
                map.put(str, obj);
            }
        } catch (Exception unused) {
        }
    }
}
