package defpackage;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.bumptech.glide.a;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.imagepipeline.request.ImageRequest$CacheChoice;
import com.facebook.internal.FeatureManager$Feature;
import com.facebook.internal.instrument.InstrumentData$Type;
import com.facebook.internal.w;
import com.facebook.j0;
import com.facebook.y0;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import j$.util.DesugarTimeZone;
import java.net.URLDecoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.apache.http.util.CharArrayBuffer;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c94 {
    public static ExecutorService c;
    public static boolean q;
    public final /* synthetic */ int a;
    public static final Object b = new Object();
    public static final xrb d = new xrb(0.31006f, 0.31616f);
    public static final xrb e = new xrb(0.34567f, 0.3585f);
    public static final xrb f = new xrb(0.32168f, 0.33767f);
    public static final xrb g = new xrb(0.31271f, 0.32902f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float[] f418h = {0.964212f, 1.0f, 0.825188f};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ra2 f419i = new ra2("STATE_REG");
    public static final ra2 j = new ra2("STATE_COMPLETED");
    public static final ra2 k = new ra2("STATE_CANCELLED");
    public static final ra2 l = new ra2("NO_RESULT");
    public static final String[] m = {"ad_activeview", "ad_click", "ad_exposure", "ad_query", "ad_reward", "adunit_exposure", "app_clear_data", "app_exception", "app_remove", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "app_upgrade", "app_update", "ga_campaign", "error", "first_open", "first_visit", "in_app_purchase", "notification_dismiss", "notification_foreground", "notification_open", "notification_receive", "os_update", "session_start", "session_start_with_rollout", "user_engagement", "ad_impression", "screen_view", "ga_extra_parameter", "app_background", "firebase_campaign"};
    public static final String[] n = {"ad_impression"};
    public static final String[] o = {"_aa", "_ac", "_xa", "_aq", "_ar", "_xu", "_cd", "_ae", "_ui", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "_ug", "_au", "_cmp", "_err", "_f", "_v", "_iap", "_nd", "_nf", "_no", "_nr", "_ou", "_s", "_ssr", "_e", "_ai", "_vs", "_ep", "_ab", "_cmp"};
    public static final String[] p = {"purchase", "refund", "add_payment_info", "add_shipping_info", "add_to_cart", "add_to_wishlist", "begin_checkout", "remove_from_cart", "select_item", "select_promotion", "view_cart", "view_item", "view_item_list", "view_promotion", "ecommerce_purchase", "purchase_refund", "set_checkout_option", "checkout_progress", "select_content", "view_search_results"};

    public /* synthetic */ c94(int i2) {
        this.a = i2;
    }

    public static long A(long j2, long j3) {
        if (j3 < 0) {
            return Long.compare(j2 ^ Long.MIN_VALUE, j3 ^ Long.MIN_VALUE) < 0 ? j2 : j2 - j3;
        }
        if (j2 >= 0) {
            return j2 % j3;
        }
        long j4 = j2 - ((((j2 >>> 1) / j3) << 1) * j3);
        if (Long.compare(j4 ^ Long.MIN_VALUE, j3 ^ Long.MIN_VALUE) < 0) {
            j3 = 0;
        }
        return j4 - j3;
    }

    public static void B(int i2, int i3, int i4, String str, String str2) {
        str2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_scene_name", "chap_play_scene");
        linkedHashMap.put("_page_name", "player");
        linkedHashMap.put("_story_id", str);
        yz0.t(linkedHashMap, "_chap_id", str2, i2, "_chap_order_id");
        linkedHashMap.put(RequestParameters.POSITION, Integer.valueOf(i3));
        linkedHashMap.put("pre_position", Integer.valueOf(i4));
        lt8.a.I("m_custom_event", "progress_bar_click", linkedHashMap);
    }

    public static final void C(float[] fArr) {
        int i2 = 0;
        while (i2 < 4) {
            int i3 = 0;
            while (i3 < 4) {
                fArr[(i3 * 4) + i2] = i2 == i3 ? 1.0f : 0.0f;
                i3++;
            }
            i2++;
        }
    }

    public static final int D(int i2, int i3) {
        return (i2 >>> (32 - i3)) & ((-i3) >> 31);
    }

    public static int E(int i2, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i2});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static final EpisodeEntity F(CatalogBean catalogBean, String str) {
        str.getClass();
        EpisodeEntity episodeEntity = new EpisodeEntity(0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, 0L, false, false, 0, false, 0, 0, 0, 0, 0, null, 0, 0, false, null, false, 0, 0, 0, 0, null, null, 0, 0L, false, 0, null, false, null, null, null, null, 0, null, 0, -1, 16383, null);
        episodeEntity.setVideo_id(catalogBean.getVideo_id());
        episodeEntity.set_lock(catalogBean.is_lock());
        episodeEntity.setBook_id(str);
        episodeEntity.setChapter_id(catalogBean.getChapter_id());
        episodeEntity.setVideo_pic(catalogBean.getVideo_pic());
        episodeEntity.setVideo_type(catalogBean.getVideo_type());
        episodeEntity.setSerial_number(catalogBean.getSerial_number());
        episodeEntity.setPreviewTimeSec(catalogBean.getPreviewTimeSec());
        episodeEntity.setDuration(catalogBean.getDuration());
        episodeEntity.setScreen_mode(catalogBean.getScreen_mode());
        episodeEntity.setLike_count(catalogBean.getLike_count());
        episodeEntity.setAspectRatio(catalogBean.getAspectRatio());
        episodeEntity.setAd_vip_locked(catalogBean.getAd_vip_locked());
        episodeEntity.setVipSneakPeek(catalogBean.getVipSneakPeek());
        return episodeEntity;
    }

    public static final String G(NativeProtocol nativeProtocol) {
        String json = qc4.a.toJson(nativeProtocol);
        json.getClass();
        return json;
    }

    public static final String H(Object obj) {
        obj.getClass();
        String json = qc4.a.toJson(obj);
        json.getClass();
        return json;
    }

    public static String I(int i2, long j2) {
        xz8.g(i2, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", i2 >= 2 && i2 <= 36);
        if (j2 == 0) {
            return MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        if (j2 > 0) {
            return Long.toString(j2, i2);
        }
        int i3 = 64;
        char[] cArr = new char[64];
        int i4 = i2 - 1;
        if ((i2 & i4) == 0) {
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i2);
            do {
                i3--;
                cArr[i3] = Character.forDigit(((int) j2) & i4, i2);
                j2 >>>= iNumberOfTrailingZeros;
            } while (j2 != 0);
        } else {
            long jK = (i2 & 1) == 0 ? (j2 >>> 1) / ((long) (i2 >>> 1)) : k(j2, i2);
            long j3 = i2;
            int i5 = 63;
            cArr[63] = Character.forDigit((int) (j2 - (jK * j3)), i2);
            while (jK > 0) {
                i5--;
                cArr[i5] = Character.forDigit((int) (jK % j3), i2);
                jK /= j3;
            }
            i3 = i5;
        }
        return new String(cArr, i3, 64 - i3);
    }

    public static final String J(byte[] bArr) {
        bArr.getClass();
        return new String(bArr, Charsets.UTF_8);
    }

    public static void K(float[] fArr, float f2, float f3) {
        float f4 = (fArr[8] * 0.0f) + (fArr[4] * f3) + (fArr[0] * f2) + fArr[12];
        float f5 = (fArr[9] * 0.0f) + (fArr[5] * f3) + (fArr[1] * f2) + fArr[13];
        float f6 = (fArr[10] * 0.0f) + (fArr[6] * f3) + (fArr[2] * f2) + fArr[14];
        float f7 = (fArr[11] * 0.0f) + (fArr[7] * f3) + (fArr[3] * f2) + fArr[15];
        fArr[12] = f4;
        fArr[13] = f5;
        fArr[14] = f6;
        fArr[15] = f7;
    }

    public static String L(String str) {
        return qhc.e0(str, o, m);
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, Object obj, int i2, int i3) {
        for (Object obj2 : spannableStringBuilder.getSpans(i2, i3, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i2 && spannableStringBuilder.getSpanEnd(obj2) == i3 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i2, i3, 33);
    }

    public static final boolean b(Context context) {
        return r87.a(new y87(context).b);
    }

    public static final byte[] c(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        return bytes;
    }

    public static final String d(Number number, Number number2) {
        return "Random range is empty: [" + number + ", " + number2 + ").";
    }

    public static db7 e(String str) {
        String string;
        boolean z;
        String strQ0 = StringsKt.q0('.', str, str);
        StringBuilder sb = new StringBuilder(strQ0.length() * 6);
        int length = strQ0.length();
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                string = sb.toString();
                break;
            }
            int iS = StringsKt.S("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", strQ0.charAt(i2), 0, 6);
            if (iS < 0) {
                string = null;
                break;
            }
            String string2 = Integer.toString(iS, CharsKt.checkRadix(2));
            string2.getClass();
            sb.append(StringsKt.Z(string2, 6, '0'));
            i2++;
        }
        if (string == null) {
            return null;
        }
        pm4 pm4Var = new pm4(string);
        pm4Var.d(6);
        pm4Var.f(36);
        pm4Var.f(36);
        pm4Var.f(12);
        pm4Var.f(12);
        pm4Var.f(6);
        pm4Var.f(12);
        pm4Var.f(12);
        pm4Var.f(6);
        pm4Var.f(1);
        pm4Var.f(1);
        pm4Var.f(12);
        boolean[] zArr = new boolean[24];
        for (int i3 = 0; i3 < 24; i3++) {
            zArr[i3] = pm4Var.b();
        }
        pm4Var.f(24);
        pm4Var.f(1);
        pm4Var.f(12);
        int iD = pm4Var.d(16);
        if (pm4Var.b()) {
            int iD2 = pm4Var.d(12);
            z = false;
            for (int i4 = 0; i4 < iD2; i4++) {
                boolean zB = pm4Var.b();
                int iD3 = pm4Var.d(16);
                int iD4 = zB ? pm4Var.d(16) : iD3;
                if (iD3 <= 736 && 736 <= iD4) {
                    z = true;
                }
            }
        } else {
            int i5 = 0;
            z = false;
            while (i5 < iD) {
                boolean zB2 = pm4Var.b();
                i5++;
                if (i5 == 736) {
                    z = zB2;
                }
            }
        }
        if (Boolean.valueOf(zArr[0]).equals(Boolean.TRUE) && z) {
            z2 = true;
        }
        return new db7(z2);
    }

    public static final void f(double d2, double d3) {
        if (d3 > d2) {
            return;
        }
        gha.i(d(Double.valueOf(d2), Double.valueOf(d3)));
    }

    public static final void g(int i2, int i3) {
        if (i3 > i2) {
            return;
        }
        gha.i(d(Integer.valueOf(i2), Integer.valueOf(i3)));
    }

    public static final void h(long j2, long j3) {
        if (j3 > j2) {
            return;
        }
        gha.i(d(Long.valueOf(j2), Long.valueOf(j3)));
    }

    public static final it0 i(ut4 ut4Var, it0 it0Var, it0 it0Var2, ImmutableMap immutableMap) {
        ut4Var.getClass();
        ImageRequest$CacheChoice imageRequest$CacheChoice = ut4Var.a;
        if (imageRequest$CacheChoice == ImageRequest$CacheChoice.SMALL) {
            return it0Var;
        }
        if (imageRequest$CacheChoice == ImageRequest$CacheChoice.DEFAULT) {
            return it0Var2;
        }
        ImageRequest$CacheChoice imageRequest$CacheChoice2 = ImageRequest$CacheChoice.SMALL;
        return null;
    }

    public static float[] j() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static long k(long j2, long j3) {
        if (j3 < 0) {
            return Long.compare(j2 ^ Long.MIN_VALUE, j3 ^ Long.MIN_VALUE) < 0 ? 0L : 1L;
        }
        if (j2 >= 0) {
            return j2 / j3;
        }
        long j4 = ((j2 >>> 1) / j3) << 1;
        return j4 + ((long) (Long.compare((j2 - (j4 * j3)) ^ Long.MIN_VALUE, j3 ^ Long.MIN_VALUE) < 0 ? 0 : 1));
    }

    public static final void l(Throwable th) {
        HashMap map;
        FeatureManager$Feature featureManager$Feature;
        if (!q || th == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        StackTraceElement[] stackTrace = th.getStackTrace();
        stackTrace.getClass();
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            className.getClass();
            synchronized (w.a) {
                map = w.b;
                if (map.isEmpty()) {
                    map.put(FeatureManager$Feature.AAM, new String[]{"com.facebook.appevents.aam."});
                    map.put(FeatureManager$Feature.CodelessEvents, new String[]{"com.facebook.appevents.codeless."});
                    map.put(FeatureManager$Feature.CloudBridge, new String[]{"com.facebook.appevents.cloudbridge."});
                    map.put(FeatureManager$Feature.ErrorReport, new String[]{"com.facebook.internal.instrument.errorreport."});
                    map.put(FeatureManager$Feature.AnrReport, new String[]{"com.facebook.internal.instrument.anrreport."});
                    map.put(FeatureManager$Feature.PrivacyProtection, new String[]{"com.facebook.appevents.ml."});
                    map.put(FeatureManager$Feature.SuggestedEvents, new String[]{"com.facebook.appevents.suggestedevents."});
                    map.put(FeatureManager$Feature.RestrictiveDataFiltering, new String[]{"com.facebook.appevents.restrictivedatafilter.RestrictiveDataManager"});
                    map.put(FeatureManager$Feature.IntelligentIntegrity, new String[]{"com.facebook.appevents.integrity.IntegrityManager"});
                    map.put(FeatureManager$Feature.ProtectedMode, new String[]{"com.facebook.appevents.integrity.ProtectedModeManager"});
                    map.put(FeatureManager$Feature.MACARuleMatching, new String[]{"com.facebook.appevents.integrity.MACARuleMatchingManager"});
                    map.put(FeatureManager$Feature.BlocklistEvents, new String[]{"com.facebook.appevents.integrity.BlocklistEventsManager"});
                    map.put(FeatureManager$Feature.FilterRedactedEvents, new String[]{"com.facebook.appevents.integrity.RedactedEventsManager"});
                    map.put(FeatureManager$Feature.FilterSensitiveParams, new String[]{"com.facebook.appevents.integrity.SensitiveParamsManager"});
                    map.put(FeatureManager$Feature.EventDeactivation, new String[]{"com.facebook.appevents.eventdeactivation."});
                    map.put(FeatureManager$Feature.OnDeviceEventProcessing, new String[]{"com.facebook.appevents.ondeviceprocessing."});
                    map.put(FeatureManager$Feature.IapLogging, new String[]{"com.facebook.appevents.iap."});
                    map.put(FeatureManager$Feature.Monitoring, new String[]{"com.facebook.internal.logging.monitor"});
                    map.put(FeatureManager$Feature.GPSARATriggers, new String[]{"com.facebook.appevents.gps.ara.GpsARAManager"});
                    map.put(FeatureManager$Feature.GPSPACAProcessing, new String[]{"com.facebook.appevents.gps.pa.PACustomAudienceClient"});
                    map.put(FeatureManager$Feature.GPSTopicsObservation, new String[]{"com.facebook.appevents.gps.topics.GpsTopicsManager"});
                }
            }
            Iterator it = map.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    featureManager$Feature = FeatureManager$Feature.Unknown;
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                featureManager$Feature = (FeatureManager$Feature) entry.getKey();
                for (String str : (String[]) entry.getValue()) {
                    if (d.y(className, str, false)) {
                        break;
                    }
                }
            }
            if (featureManager$Feature != FeatureManager$Feature.Unknown) {
                featureManager$Feature.getClass();
                j0.a().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).edit().putString(featureManager$Feature.toKey(), "18.0.3").apply();
                hashSet.add(featureManager$Feature.toString());
            }
        }
        j0 j0Var = j0.a;
        if (!y0.c() || hashSet.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray((Collection) hashSet);
        rz4 rz4Var = new rz4();
        rz4Var.b = InstrumentData$Type.Analysis;
        Long lValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
        rz4Var.g = lValueOf;
        rz4Var.c = jSONArray;
        StringBuffer stringBuffer = new StringBuffer("analysis_log_");
        stringBuffer.append(String.valueOf(lValueOf));
        stringBuffer.append(".json");
        String string = stringBuffer.toString();
        string.getClass();
        rz4Var.a = string;
        rz4Var.b();
    }

    public static final int m(int i2) {
        return 31 - Integer.numberOfLeadingZeros(i2);
    }

    public static final boolean n(Context context, Intent intent) {
        Object next;
        context.getClass();
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        listQueryIntentActivities.getClass();
        ComponentName componentName = null;
        if (!listQueryIntentActivities.isEmpty()) {
            Iterator<T> it = listQueryIntentActivities.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.b(((ResolveInfo) next).activityInfo.packageName, "com.android.vending"));
            ResolveInfo resolveInfo = (ResolveInfo) next;
            if (resolveInfo != null) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
            }
            if (componentName == null) {
                componentName = new ComponentName(listQueryIntentActivities.get(0).activityInfo.packageName, listQueryIntentActivities.get(0).activityInfo.name);
            }
        }
        if (componentName == null) {
            return false;
        }
        intent.setComponent(componentName);
        return true;
    }

    public static void o(CharArrayBuffer charArrayBuffer, su6 su6Var, boolean z) {
        yk7.G(su6Var, "Name / value pair");
        int length = su6Var.getName().length();
        String value = su6Var.getValue();
        if (value != null) {
            length = js1.d(3, length, value);
        }
        charArrayBuffer.ensureCapacity(length);
        charArrayBuffer.append(su6Var.getName());
        String value2 = su6Var.getValue();
        if (value2 != null) {
            charArrayBuffer.append('=');
            if (!z) {
                for (int i2 = 0; i2 < value2.length() && !z; i2++) {
                    z = " ;,:@()<>\\\"/[]?={}\t".indexOf(value2.charAt(i2)) >= 0;
                }
            }
            if (z) {
                charArrayBuffer.append('\"');
            }
            for (int i3 = 0; i3 < value2.length(); i3++) {
                char cCharAt = value2.charAt(i3);
                if ("\"\\".indexOf(cCharAt) >= 0) {
                    charArrayBuffer.append('\\');
                }
                charArrayBuffer.append(cCharAt);
            }
            if (z) {
                charArrayBuffer.append('\"');
            }
        }
    }

    public static final Intent p(Context context) {
        context.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getApplicationContext().getPackageName());
            intent.putExtra("android.provider.extra.CHANNEL_ID", context.getApplicationInfo().uid);
            return intent;
        }
        Intent intent2 = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
        intent2.putExtra("app_package", context.getPackageName());
        intent2.putExtra("app_uid", context.getApplicationInfo().uid);
        return intent2;
    }

    public static final ViewParent q(View view) {
        ViewParent parent = view.getParent();
        if (parent != null) {
            return parent;
        }
        Object tag = view.getTag(com.newleaf.app.android.victor.R.id.view_tree_disjoint_parent);
        if (tag instanceof ViewParent) {
            return (ViewParent) tag;
        }
        return null;
    }

    public static final long r(long j2, float[] fArr) {
        float fB = vc7.b(j2);
        float fC = vc7.c(j2);
        float f2 = 1.0f / (((fArr[7] * fC) + (fArr[3] * fB)) + fArr[15]);
        if (Float.isInfinite(f2) || Float.isNaN(f2)) {
            f2 = 0.0f;
        }
        return lu0.c(((fArr[4] * fC) + (fArr[0] * fB) + fArr[12]) * f2, ((fArr[5] * fC) + (fArr[1] * fB) + fArr[13]) * f2);
    }

    public static final void s(float[] fArr, rr6 rr6Var) {
        long jR = r(lu0.c(rr6Var.b, rr6Var.c), fArr);
        long jR2 = r(lu0.c(rr6Var.b, rr6Var.e), fArr);
        long jR3 = r(lu0.c(rr6Var.d, rr6Var.c), fArr);
        long jR4 = r(lu0.c(rr6Var.d, rr6Var.e), fArr);
        rr6Var.b = Math.min(Math.min(vc7.b(jR), vc7.b(jR2)), Math.min(vc7.b(jR3), vc7.b(jR4)));
        rr6Var.c = Math.min(Math.min(vc7.c(jR), vc7.c(jR2)), Math.min(vc7.c(jR3), vc7.c(jR4)));
        rr6Var.d = Math.max(Math.max(vc7.b(jR), vc7.b(jR2)), Math.max(vc7.b(jR3), vc7.b(jR4)));
        rr6Var.e = Math.max(Math.max(vc7.c(jR), vc7.c(jR2)), Math.max(vc7.c(jR3), vc7.c(jR4)));
    }

    public static final int t(Random random, IntRange intRange) {
        random.getClass();
        if (intRange.isEmpty()) {
            ho3.g(intRange, "Cannot get random in empty range: ");
            return 0;
        }
        int i2 = intRange.b;
        int i3 = intRange.a;
        if (i2 < Integer.MAX_VALUE) {
            return random.nextInt(i3, i2 + 1);
        }
        return i3 > Integer.MIN_VALUE ? random.nextInt(i3 - 1, i2) + 1 : random.nextInt();
    }

    public static final t78 u(Context context, String str) {
        t78 t78Var;
        context.getClass();
        t78 t78Var2 = t78.d;
        if (str == null || str.length() == 0) {
            return t78Var2;
        }
        try {
            Uri uri = Uri.parse(str);
            uri.getClass();
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            intent.setFlags(268435456);
            if (!n(context, intent)) {
                String strDecode = URLDecoder.decode(str, Charsets.UTF_8.name());
                strDecode.getClass();
                Uri uri2 = Uri.parse(strDecode);
                uri2.getClass();
                intent = new Intent("android.intent.action.VIEW", uri2);
                intent.setFlags(268435456);
                n(context, intent);
            }
            context.startActivity(intent);
            t78Var = t78.c;
        } catch (Throwable unused) {
            t78Var = null;
        }
        return t78Var == null ? t78Var2 : t78Var;
    }

    public static boolean v(long j2, long j3, long j4, boolean z) {
        if (j2 <= 0 || j3 < 0 || j4 < j2) {
            return false;
        }
        return z || j4 - j2 <= j3;
    }

    public static String w(Map map) {
        String str = (String) map.get("Content-Type");
        if (str == null) {
            return "ISO-8859-1";
        }
        String[] strArrSplit = str.split(";", 0);
        for (int i2 = 1; i2 < strArrSplit.length; i2++) {
            String[] strArrSplit2 = strArrSplit[i2].trim().split("=", 0);
            if (strArrSplit2.length == 2 && strArrSplit2[0].equals("charset")) {
                return strArrSplit2[1];
            }
        }
        return "ISO-8859-1";
    }

    public static long x(String str) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        } catch (ParseException e2) {
            Log.e("Volley", vib.a("Unable to parse dateStr: %s, falling back to 0", str), e2);
            return 0L;
        }
    }

    public static void y(Throwable th) throws Throwable {
        if (Error.class.isInstance(th)) {
            throw ((Throwable) Error.class.cast(th));
        }
        if (!RuntimeException.class.isInstance(th)) {
            throw new RuntimeException(th);
        }
        throw ((Throwable) RuntimeException.class.cast(th));
    }

    public int hashCode() {
        switch (this.a) {
            case 21:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.a) {
            case 21:
                String simpleName = wq8.a(getClass()).getSimpleName();
                simpleName.getClass();
                return simpleName;
            default:
                return super.toString();
        }
    }

    public void z(Context context, a aVar, kr8 kr8Var) {
    }
}
