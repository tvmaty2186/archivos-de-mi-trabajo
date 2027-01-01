package com.newleaf.app.android.victor.fcm;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import android.os.Bundle;
import com.appsflyer.AppsFlyerProperties;
import com.crazymaple.common.base.AppConfig;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.fcm.b;
import com.newleaf.app.android.victor.util.c;
import defpackage.ap3;
import defpackage.b73;
import defpackage.d94;
import defpackage.id8;
import defpackage.ji1;
import defpackage.ld2;
import defpackage.lt8;
import defpackage.os6;
import defpackage.pq1;
import defpackage.qc4;
import defpackage.qy9;
import defpackage.yc8;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static String a;
    public static FcmPushParam b;
    public static NotificationManager c;
    public static yc8 d;
    public static yc8 e;
    public static String f;
    public static String g;

    public static Unit a(String str, int i2, Bundle bundle) {
        String str2;
        CharSequence name;
        String string = "Other";
        if (Build.VERSION.SDK_INT < 26) {
            str2 = string;
        } else {
            String string2 = bundle.getString(AppsFlyerProperties.CHANNEL);
            if (string2 != null) {
                if (string2.length() <= 0) {
                    string2 = null;
                }
                if (string2 != null) {
                    str2 = string2;
                }
            }
            String strO = ji1.o(R.string.fcm_notification_channel);
            strO.getClass();
            NotificationChannel notificationChannelF = f(strO);
            if (notificationChannelF != null && (name = notificationChannelF.getName()) != null) {
                string = name.toString();
            }
            str2 = string;
        }
        g(i2, str, c(bundle), "", str2, bundle);
        return Unit.a;
    }

    public static void b() {
        String str = a;
        if (str != null && str.length() != 0) {
            String str2 = a;
            str2.getClass();
            Lazy lazy = c.a;
            c.c(null, "api/video/user/updateUserToken", new FcmMessageManager$sendToken$1(null), new FcmMessageManager$sendToken$2(str2, null));
            return;
        }
        FirebaseMessaging firebaseMessagingD = ap3.d();
        if (firebaseMessagingD != null) {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            firebaseMessagingD.f.execute(new ld2(21, firebaseMessagingD, taskCompletionSource));
            Task task = taskCompletionSource.getTask();
            if (task != null) {
                task.addOnCompleteListener(new OnCompleteListener() { // from class: com.newleaf.app.android.victor.fcm.a
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task2) {
                        task2.getClass();
                        if (task2.isSuccessful()) {
                            String str3 = (String) task2.getResult();
                            str3.getClass();
                            Lazy lazy2 = c.a;
                            c.c(null, "api/video/user/updateUserToken", new FcmMessageManager$sendToken$1(null), new FcmMessageManager$sendToken$2(str3, null));
                            b.a = str3;
                        }
                    }
                });
            }
        }
    }

    public static String c(Bundle bundle) {
        bundle.getClass();
        try {
            return qc4.a.toJson(d94.U(bundle, new b73(8)));
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    public static boolean d(final Bundle bundle, boolean z) {
        int i2;
        boolean z2;
        Integer num;
        int iIntValue;
        if (bundle == 0) {
            return false;
        }
        String string = bundle.getString("google.message_id");
        if (string == null) {
            string = bundle.getString("message_id");
        }
        final String str = string;
        if (str == null || str.length() == 0) {
            return false;
        }
        String string2 = bundle.getString("jump_type");
        String string3 = bundle.getString("report_info");
        String string4 = bundle.getString("book_id");
        try {
            String string5 = bundle.getString("book_type", MBridgeConstans.ENDCARD_URL_TYPE_PL);
            string5.getClass();
            i2 = Integer.parseInt(string5);
        } catch (Exception unused) {
            i2 = 0;
        }
        String string6 = bundle.getString("chapter_id");
        String string7 = bundle.getString("url");
        String string8 = bundle.getString("event_version");
        String string9 = bundle.getString("event_id");
        String string10 = bundle.getString("bs_id");
        Integer intOrNull = string10 != null ? StringsKt.toIntOrNull(string10) : null;
        String string11 = bundle.getString("ranking_period");
        Integer intOrNull2 = string11 != null ? StringsKt.toIntOrNull(string11) : null;
        String string12 = bundle.getString("bs_name");
        String string13 = bundle.getString("rule_style");
        Integer intOrNull3 = string13 != null ? StringsKt.toIntOrNull(string13) : null;
        String string14 = bundle.getString("ranking_rule");
        Integer intOrNull4 = string14 != null ? StringsKt.toIntOrNull(string14) : null;
        String string15 = bundle.getString("bookShelfType");
        String string16 = bundle.getString("tab_id");
        Integer intOrNull5 = string16 != null ? StringsKt.toIntOrNull(string16) : null;
        String string17 = bundle.getString("back_page");
        Integer intOrNull6 = string17 != null ? StringsKt.toIntOrNull(string17) : null;
        String string18 = bundle.getString("push_flag");
        Integer num2 = intOrNull;
        int i3 = bundle.getInt("cms.v.local.fcm_local_push_type", 0);
        int i4 = AppConfig.INSTANCE.isKeyguardLocked() ? 1 : 2;
        String string19 = bundle.getString("tab_id_2");
        String string20 = bundle.getString("back_tab_id");
        Integer intOrNull7 = string20 != null ? StringsKt.toIntOrNull(string20) : null;
        String string21 = bundle.getString("back_tab_id_2");
        String string22 = bundle.getString("vote_id");
        String string23 = bundle.getString("rank_id");
        String string24 = bundle.getString("playlist_id");
        String string25 = bundle.getString("recall_param");
        f = string25;
        g = string25;
        if (i3 != 1) {
            final int i5 = 2;
            if (i3 != 2) {
                final int i6 = i4;
                id8.a(new Function0() { // from class: lk3
                    /* JADX WARN: Code duplicated, block: B:25:0x007e  */
                    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
                    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() throws JSONException {
                        String string26;
                        String str2;
                        int i7 = i5;
                        Bundle bundle2 = bundle;
                        switch (i7) {
                            case 0:
                                String string27 = bundle2.getString("cms.v.local.fcm_local_push_extend", "");
                                JSONObject jSONObject = new JSONObject(string27);
                                String string28 = jSONObject.getString("ui_type");
                                String string29 = jSONObject.getString(AppsFlyerProperties.CHANNEL);
                                int i8 = bundle2.getInt("cms.v.local.fcm_local_push_click_button_id", 0);
                                boolean z3 = bundle2.getBoolean("cms.v.local.fcm_local_push_is_full_intent_click", false);
                                String str3 = str;
                                if (z3) {
                                    com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                                    Lazy lazy = qy9.a;
                                    String str4 = string28 == null ? "" : string28;
                                    String str5 = string29 == null ? "Other" : string29;
                                    String string30 = bundle2.getString("cms.v.fcm_analytics_label");
                                    String str6 = null;
                                    if (string30 == null) {
                                        string26 = bundle2.getString("google.c.a.m_l");
                                        if (string26 != null && string26.length() > 0) {
                                            str6 = string26;
                                        }
                                        if (str6 == null) {
                                            str2 = "";
                                        } else {
                                            str2 = str6;
                                        }
                                    } else {
                                        if (string30.length() <= 0) {
                                            string30 = null;
                                        }
                                        if (string30 != null) {
                                            str2 = string30;
                                        } else {
                                            string26 = bundle2.getString("google.c.a.m_l");
                                            if (string26 != null) {
                                                str6 = string26;
                                            }
                                            if (str6 == null) {
                                                str2 = "";
                                            } else {
                                                str2 = str6;
                                            }
                                        }
                                    }
                                    cVar.u(str3, string27, str4, str5, 0, i8, str2);
                                } else {
                                    com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                                    Lazy lazy2 = qy9.a;
                                    String str7 = string28 == null ? "" : string28;
                                    if (string29 == null) {
                                        string29 = "Other";
                                    }
                                    com.newleaf.app.android.victor.report.kissreport.c.k(cVar2, "click", str3, string27, str7, i6, string29, null, i8, 64);
                                }
                                return Unit.a;
                            case 1:
                                Bundle bundle3 = bundle;
                                String string31 = bundle3.getString(AppsFlyerProperties.CHANNEL, "");
                                String string32 = bundle3.getString("ui_type", "");
                                String strC = b.c(bundle3);
                                string32.getClass();
                                string31.getClass();
                                b.g(i6, str, strC, string32, string31, bundle3);
                                return Unit.a;
                            default:
                                return b.a(str, i6, bundle2);
                        }
                    }
                });
            } else {
                final int i7 = i4;
                final int i8 = 1;
                id8.a(new Function0() { // from class: lk3
                    /* JADX WARN: Code duplicated, block: B:25:0x007e  */
                    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
                    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() throws JSONException {
                        String string26;
                        String str2;
                        int i9 = i8;
                        Bundle bundle2 = bundle;
                        switch (i9) {
                            case 0:
                                String string27 = bundle2.getString("cms.v.local.fcm_local_push_extend", "");
                                JSONObject jSONObject = new JSONObject(string27);
                                String string28 = jSONObject.getString("ui_type");
                                String string29 = jSONObject.getString(AppsFlyerProperties.CHANNEL);
                                int i10 = bundle2.getInt("cms.v.local.fcm_local_push_click_button_id", 0);
                                boolean z3 = bundle2.getBoolean("cms.v.local.fcm_local_push_is_full_intent_click", false);
                                String str3 = str;
                                if (z3) {
                                    com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                                    Lazy lazy = qy9.a;
                                    String str4 = string28 == null ? "" : string28;
                                    String str5 = string29 == null ? "Other" : string29;
                                    String string30 = bundle2.getString("cms.v.fcm_analytics_label");
                                    String str6 = null;
                                    if (string30 == null) {
                                        string26 = bundle2.getString("google.c.a.m_l");
                                        if (string26 != null && string26.length() > 0) {
                                            str6 = string26;
                                        }
                                        if (str6 == null) {
                                            str2 = "";
                                        } else {
                                            str2 = str6;
                                        }
                                    } else {
                                        if (string30.length() <= 0) {
                                            string30 = null;
                                        }
                                        if (string30 != null) {
                                            str2 = string30;
                                        } else {
                                            string26 = bundle2.getString("google.c.a.m_l");
                                            if (string26 != null) {
                                                str6 = string26;
                                            }
                                            if (str6 == null) {
                                                str2 = "";
                                            } else {
                                                str2 = str6;
                                            }
                                        }
                                    }
                                    cVar.u(str3, string27, str4, str5, 0, i10, str2);
                                } else {
                                    com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                                    Lazy lazy2 = qy9.a;
                                    String str7 = string28 == null ? "" : string28;
                                    if (string29 == null) {
                                        string29 = "Other";
                                    }
                                    com.newleaf.app.android.victor.report.kissreport.c.k(cVar2, "click", str3, string27, str7, i7, string29, null, i10, 64);
                                }
                                return Unit.a;
                            case 1:
                                Bundle bundle3 = bundle;
                                String string31 = bundle3.getString(AppsFlyerProperties.CHANNEL, "");
                                String string32 = bundle3.getString("ui_type", "");
                                String strC = b.c(bundle3);
                                string32.getClass();
                                string31.getClass();
                                b.g(i7, str, strC, string32, string31, bundle3);
                                return Unit.a;
                            default:
                                return b.a(str, i7, bundle2);
                        }
                    }
                });
            }
            z2 = 0;
        } else {
            intOrNull6 = intOrNull6;
            intOrNull2 = intOrNull2;
            final int i9 = i4;
            z2 = 0;
            final Object[] objArr = 0 == true ? 1 : 0;
            id8.a(new Function0() { // from class: lk3
                /* JADX WARN: Code duplicated, block: B:25:0x007e  */
                /* JADX WARN: Code duplicated, block: B:31:0x008f  */
                /* JADX WARN: Code duplicated, block: B:32:0x0091  */
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() throws JSONException {
                    String string26;
                    String str2;
                    int i10 = objArr;
                    Bundle bundle2 = bundle;
                    switch (i10) {
                        case 0:
                            String string27 = bundle2.getString("cms.v.local.fcm_local_push_extend", "");
                            JSONObject jSONObject = new JSONObject(string27);
                            String string28 = jSONObject.getString("ui_type");
                            String string29 = jSONObject.getString(AppsFlyerProperties.CHANNEL);
                            int i11 = bundle2.getInt("cms.v.local.fcm_local_push_click_button_id", 0);
                            boolean z3 = bundle2.getBoolean("cms.v.local.fcm_local_push_is_full_intent_click", false);
                            String str3 = str;
                            if (z3) {
                                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                                Lazy lazy = qy9.a;
                                String str4 = string28 == null ? "" : string28;
                                String str5 = string29 == null ? "Other" : string29;
                                String string30 = bundle2.getString("cms.v.fcm_analytics_label");
                                String str6 = null;
                                if (string30 == null) {
                                    string26 = bundle2.getString("google.c.a.m_l");
                                    if (string26 != null && string26.length() > 0) {
                                        str6 = string26;
                                    }
                                    if (str6 == null) {
                                        str2 = "";
                                    } else {
                                        str2 = str6;
                                    }
                                } else {
                                    if (string30.length() <= 0) {
                                        string30 = null;
                                    }
                                    if (string30 != null) {
                                        str2 = string30;
                                    } else {
                                        string26 = bundle2.getString("google.c.a.m_l");
                                        if (string26 != null) {
                                            str6 = string26;
                                        }
                                        if (str6 == null) {
                                            str2 = "";
                                        } else {
                                            str2 = str6;
                                        }
                                    }
                                }
                                cVar.u(str3, string27, str4, str5, 0, i11, str2);
                            } else {
                                com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                                Lazy lazy2 = qy9.a;
                                String str7 = string28 == null ? "" : string28;
                                if (string29 == null) {
                                    string29 = "Other";
                                }
                                com.newleaf.app.android.victor.report.kissreport.c.k(cVar2, "click", str3, string27, str7, i9, string29, null, i11, 64);
                            }
                            return Unit.a;
                        case 1:
                            Bundle bundle3 = bundle;
                            String string31 = bundle3.getString(AppsFlyerProperties.CHANNEL, "");
                            String string32 = bundle3.getString("ui_type", "");
                            String strC = b.c(bundle3);
                            string32.getClass();
                            string31.getClass();
                            b.g(i9, str, strC, string32, string31, bundle3);
                            return Unit.a;
                        default:
                            return b.a(str, i9, bundle2);
                    }
                }
            });
        }
        if (bundle.getInt("cms.v.local.fcm_local_push_click_button_id", z2) == 2) {
            return z2;
        }
        if (string2 != null && string2.length() != 0) {
            int i10 = bundle.getBoolean("cms.v.local.fcm_local_push_is_full_intent_click", z2) ? 90007 : 90002;
            int i11 = i3 != 1 ? 1 : 2;
            int iIntValue2 = num2 != null ? num2.intValue() : 0;
            if (intOrNull2 != null) {
                Integer num3 = intOrNull5;
                iIntValue = intOrNull2.intValue();
                num = num3;
            } else {
                num = intOrNull5;
                iIntValue = 0;
            }
            int iIntValue3 = intOrNull3 != null ? intOrNull3.intValue() : 19;
            int iIntValue4 = intOrNull4 != null ? intOrNull4.intValue() : 87;
            int iIntValue5 = num != null ? num.intValue() : -1;
            int iIntValue6 = intOrNull6 != null ? intOrNull6.intValue() : 0;
            int iIntValue7 = intOrNull7 != null ? intOrNull7.intValue() : -1;
            b = new FcmPushParam(str, i11, string2, string4, i2, string6, string7, i10, string8, string9, iIntValue2, iIntValue, string12, iIntValue3, iIntValue4, string15, iIntValue5, iIntValue7, string19, string21, string3, iIntValue6, string18, string22, string23, string24);
            if (!z && os6.a.i()) {
                LiveEventBus.get(EventBusConfigKt.EVENT_FCM_JUMP_ACTION).post(b);
                return true;
            }
        }
        return false;
    }

    public static String e(Bundle bundle) {
        if (bundle == null) {
            return "";
        }
        String string = bundle.getString("cms.v.fcm_analytics_label");
        String str = null;
        if (string != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        String string2 = bundle.getString("google.c.a.m_l");
        if (string2 != null && string2.length() > 0) {
            str = string2;
        }
        return str == null ? "" : str;
    }

    public static NotificationChannel f(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        if (c == null) {
            c = (NotificationManager) pq1.getSystemService(AppConfig.INSTANCE.getApplication(), NotificationManager.class);
        }
        NotificationManager notificationManager = c;
        if (notificationManager != null) {
            return notificationManager.getNotificationChannel(str);
        }
        return null;
    }

    public static void g(int i2, String str, String str2, String str3, String str4, Bundle bundle) {
        int i3 = bundle.getInt("cms.v.local.fcm_local_push_click_button_id", 0);
        if (bundle.getBoolean("cms.v.local.fcm_local_push_is_full_intent_click", false)) {
            lt8.a.u(str, str2, qy9.b(str3), str4, 1, i3, e(bundle));
        } else {
            com.newleaf.app.android.victor.report.kissreport.c.t(lt8.a, "click", str, str2, e(bundle), str3, i2, str4, null, i3, 128);
        }
    }
}
