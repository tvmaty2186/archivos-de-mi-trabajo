package com.vungle.ads.internal.privacy;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.ServiceLocator;
import com.vungle.ads.internal.model.o2;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.internal.v;
import defpackage.l2c;
import defpackage.px8;
import defpackage.y02;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/vungle/ads/internal/privacy/PrivacyManager;", "", "Lcom/vungle/ads/internal/privacy/PrivacyConsent;", "consent", "", "updateCcpaConsent", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final class PrivacyManager {

    @NotNull
    public static final PrivacyManager INSTANCE = new PrivacyManager();
    public static final AtomicReference a = new AtomicReference();
    public static final AtomicReference b = new AtomicReference();
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static String d;
    public static String e;
    public static String f;
    public static Long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static PrivacyConsent f2543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static FilePreferences f2544i;
    public static SharedPreferences j;

    public static String b() {
        String str = d;
        return str == null ? "unknown" : str;
    }

    public static COPPA c() {
        AtomicReference atomicReference = b;
        if (atomicReference.get() == null) {
            return COPPA.COPPA_NOTSET;
        }
        if (Intrinsics.b(atomicReference.get(), Boolean.TRUE)) {
            return COPPA.COPPA_ENABLED;
        }
        return Intrinsics.b(atomicReference.get(), Boolean.FALSE) ? COPPA.COPPA_DISABLED : COPPA.COPPA_NOTSET;
    }

    public static Boolean d() {
        Object objH;
        String string;
        try {
            px8 px8Var = Result.Companion;
            SharedPreferences sharedPreferences = j;
            objH = Result.m806constructorimpl(sharedPreferences != null ? Integer.valueOf(sharedPreferences.getInt("IABTCF_gdprApplies", -1)) : null);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m809exceptionOrNullimpl(objH) != null) {
            try {
                SharedPreferences sharedPreferences2 = j;
                objH = Result.m806constructorimpl((sharedPreferences2 == null || (string = sharedPreferences2.getString("IABTCF_gdprApplies", "-1")) == null) ? null : Integer.valueOf(Integer.parseInt(string)));
            } catch (Throwable th2) {
                px8 px8Var3 = Result.Companion;
                objH = y02.h(th2);
            }
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        Integer num = (Integer) objH;
        if (num != null && num.intValue() == 1) {
            return Boolean.TRUE;
        }
        if (num != null && num.intValue() == 0) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static boolean e() {
        Boolean bool;
        int iA = v.a(a());
        if (iA == 0) {
            bool = (Boolean) a.get();
            if (bool == null && !bool.booleanValue()) {
                return true;
            }
        } else if (iA != 1) {
            if (iA != 2) {
                l2c.g();
                return false;
            }
            bool = (Boolean) a.get();
            if (bool == null) {
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    public static boolean f() {
        SharedPreferences sharedPreferences;
        String string;
        String str;
        FilePreferences filePreferences;
        FilePreferences filePreferences2;
        if (Intrinsics.b(d(), Boolean.TRUE)) {
            ConfigManager.INSTANCE.getClass();
            o2 o2VarP = ConfigManager.p();
            int i2 = o2VarP == null ? -1 : a.a[o2VarP.ordinal()];
            if (i2 == -1) {
                sharedPreferences = j;
                if (sharedPreferences != null) {
                    string = sharedPreferences.getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, "");
                } else {
                    string = null;
                }
                str = string != null ? string : "";
                filePreferences = f2544i;
                if (!Intrinsics.b(filePreferences != null ? filePreferences.c() : null, str)) {
                    if (str.length() != 0 && (filePreferences2 = f2544i) != null) {
                        filePreferences2.a("previous_tcf_token", str).b();
                    }
                }
            } else if (i2 != 1 && i2 != 2) {
                if (i2 != 3) {
                    l2c.g();
                    return false;
                }
                sharedPreferences = j;
                if (sharedPreferences != null) {
                    string = sharedPreferences.getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, "");
                } else {
                    string = null;
                }
                if (string != null) {
                }
                filePreferences = f2544i;
                if (!Intrinsics.b(filePreferences != null ? filePreferences.c() : null, str)) {
                    if (str.length() != 0) {
                        filePreferences2.a("previous_tcf_token", str).b();
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final synchronized void a(Context context) {
        context.getClass();
        AtomicBoolean atomicBoolean = c;
        if (atomicBoolean.get()) {
            boolean z = u.a;
            t.c("PrivacyManager", "PrivacyManager already initialized");
            return;
        }
        j = PreferenceManager.getDefaultSharedPreferences(context);
        FilePreferences filePreferences = (FilePreferences) ServiceLocator.d.a(context).getService(FilePreferences.class);
        f2544i = filePreferences;
        AtomicReference atomicReference = a;
        Boolean bool = (Boolean) atomicReference.get();
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            FilePreferences filePreferences2 = f2544i;
            if (filePreferences2 != null) {
                filePreferences2.a(zBooleanValue, "disable_ad_id").b();
            }
        } else {
            Boolean boolA = filePreferences.a("disable_ad_id");
            if (boolA != null) {
                atomicReference.set(boolA);
            }
        }
        String str = d;
        if (str != null) {
            String str2 = e;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = f;
            if (str3 == null) {
                str3 = "";
            }
            Long l = g;
            long jLongValue = l != null ? l.longValue() : 0L;
            FilePreferences filePreferences3 = f2544i;
            if (filePreferences3 != null) {
                filePreferences3.a("gdpr_status", str).a("gdpr_source", str2).a("gdpr_message_version", str3).b("gdpr_timestamp", jLongValue).b();
            }
        } else {
            String string = filePreferences.getString("gdpr_status");
            PrivacyConsent privacyConsent = PrivacyConsent.OPT_IN;
            if (Intrinsics.b(string, privacyConsent.getValue())) {
                string = privacyConsent.getValue();
            } else {
                PrivacyConsent privacyConsent2 = PrivacyConsent.OPT_OUT;
                if (Intrinsics.b(string, privacyConsent2.getValue())) {
                    string = privacyConsent2.getValue();
                }
            }
            d = string;
            e = filePreferences.getString("gdpr_source");
            f = filePreferences.getString("gdpr_message_version");
            g = Long.valueOf(filePreferences.a("gdpr_timestamp", 0L));
        }
        PrivacyConsent privacyConsent3 = f2543h;
        if (privacyConsent3 != null) {
            FilePreferences filePreferences4 = f2544i;
            if (filePreferences4 != null) {
                filePreferences4.a("ccpa_status", privacyConsent3.getValue()).b();
            }
        } else {
            String string2 = filePreferences.getString("ccpa_status");
            PrivacyConsent privacyConsent4 = PrivacyConsent.OPT_OUT;
            if (!Intrinsics.b(privacyConsent4.getValue(), string2)) {
                privacyConsent4 = PrivacyConsent.OPT_IN;
            }
            f2543h = privacyConsent4;
        }
        AtomicReference atomicReference2 = b;
        Boolean bool2 = (Boolean) atomicReference2.get();
        if (bool2 != null) {
            boolean zBooleanValue2 = bool2.booleanValue();
            FilePreferences filePreferences5 = f2544i;
            if (filePreferences5 != null) {
                filePreferences5.a(zBooleanValue2, "is_coppa").b();
            }
        } else {
            Boolean boolA2 = filePreferences.a("is_coppa");
            if (boolA2 != null) {
                atomicReference2.set(boolA2);
            }
        }
        atomicBoolean.set(true);
    }

    public final void updateCcpaConsent(@NotNull PrivacyConsent consent) {
        consent.getClass();
        f2543h = consent;
        FilePreferences filePreferences = f2544i;
        if (filePreferences != null) {
            filePreferences.a("ccpa_status", consent.getValue()).b();
        }
    }

    public static void a(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        d = str;
        e = str2;
        f = str3;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        g = Long.valueOf(jCurrentTimeMillis);
        String str4 = f;
        if (str4 == null) {
            str4 = "";
        }
        FilePreferences filePreferences = f2544i;
        if (filePreferences != null) {
            filePreferences.a("gdpr_status", str).a("gdpr_source", str2).a("gdpr_message_version", str4).b("gdpr_timestamp", jCurrentTimeMillis).b();
        }
    }

    public static void a(boolean z) {
        a.set(Boolean.valueOf(z));
        FilePreferences filePreferences = f2544i;
        if (filePreferences != null) {
            filePreferences.a(z, "disable_ad_id").b();
        }
    }

    public static int a() {
        Boolean boolD = d();
        if (!Intrinsics.b(boolD, Boolean.TRUE)) {
            return boolD == null ? 3 : 1;
        }
        ConfigManager.INSTANCE.getClass();
        o2 o2VarP = ConfigManager.p();
        int i2 = o2VarP == null ? -1 : a.a[o2VarP.ordinal()];
        if (i2 != -1) {
            if (i2 == 1) {
                return 2;
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    l2c.g();
                    return 0;
                }
            }
        }
    }
}
