package io.adjoe.core.net;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import defpackage.qub;
import defpackage.r77;
import defpackage.s09;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.R;
import java.util.Locale;
import kotlin.Pair;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class y6 {
    public static final LogTag a = f7.s;

    public static void a(Context context, qg qgVar) {
        String string;
        a(context);
        r77 r77Var = new r77(context, "playtime_default");
        r77Var.g(qgVar.f);
        r77Var.r(qgVar.f);
        String str = "en";
        if (qgVar.e == og.TIME_BASED) {
            string = context.getResources().getString(R.string.fg_notification_2_title_value_currency, qgVar.b, qgVar.a);
            string.getClass();
            LogTag logTag = io.adjoe.sdk.internal.o.a;
            String language = Locale.getDefault().getLanguage();
            if (language != null) {
                switch (language) {
                    case "de":
                    case "en":
                    case "es":
                    case "fr":
                    case "in":
                    case "it":
                    case "ja":
                    case "ko":
                    case "pl":
                    case "pt":
                    case "tr":
                        str = language;
                        break;
                }
            }
            cf cfVar = (cf) z3.Z.getValue();
            String strConcat = str.concat("_playtime_reward_notification");
            cfVar.getClass();
            String str2 = cfVar.a.get(strConcat, "");
            if (str2 == null) {
                str2 = "";
            }
            if (str2.length() != 0) {
                string = new Regex("\\{([^{}]*)\\}").replace(str2, new pg(kotlin.collections.b.h(new Pair(CampaignEx.JSON_KEY_REWARD_AMOUNT, qgVar.b), new Pair("currency", qgVar.a), new Pair("app_name", qgVar.c))));
            }
        } else {
            string = context.getResources().getString(R.string.fg_notification_2_title_value_currency, qgVar.b, qgVar.a);
            string.getClass();
            LogTag logTag2 = io.adjoe.sdk.internal.o.a;
            String language2 = Locale.getDefault().getLanguage();
            if (language2 != null) {
                switch (language2) {
                    case "de":
                    case "en":
                    case "es":
                    case "fr":
                    case "in":
                    case "it":
                    case "ja":
                    case "ko":
                    case "pl":
                    case "pt":
                    case "tr":
                        str = language2;
                        break;
                }
            }
            cf cfVar2 = (cf) z3.Z.getValue();
            String strConcat2 = str.concat("_advance_reward_notification");
            cfVar2.getClass();
            String str3 = cfVar2.a.get(strConcat2, "");
            if (str3 == null) {
                str3 = "";
            }
            if (str3.length() != 0) {
                string = new Regex("\\{([^{}]*)\\}").replace(str3, new pg(kotlin.collections.b.h(new Pair(CampaignEx.JSON_KEY_REWARD_AMOUNT, qgVar.b), new Pair("currency", qgVar.a), new Pair("app_name", qgVar.c))));
            }
        }
        r77Var.h(string);
        r77Var.P.icon = R.drawable.adjoe_sdk_ic_games;
        Bitmap bitmapA = o1.a(context, qgVar.d);
        if (bitmapA != null) {
            s09 s09Var = new s09(context.getResources(), bitmapA);
            s09Var.a();
            r77Var.k(o1.a(s09Var));
        }
        r77Var.l = 2;
        r77Var.L = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
        r77Var.j(2, false);
        r77Var.d(true);
        int iHashCode = qgVar.d.hashCode();
        Object systemService = context.getSystemService("notification");
        systemService.getClass();
        ((NotificationManager) systemService).notify(qgVar.d, iHashCode + 84751, r77Var.b());
    }

    public static final void b(Context context, qg qgVar) {
        context.getClass();
        qgVar.getClass();
        try {
            if (io.adjoe.sdk.internal.o.r(context)) {
                a(context, qgVar);
            } else {
                kf.a(context, qgVar);
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Exception while displaying reward toast"), new LogTag[]{a}, e);
        }
    }

    public static final void a(Context context) {
        context.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            String string = context.getString(R.string.adjoe_sdk_channel_default_name);
            string.getClass();
            String string2 = context.getString(R.string.adjoe_sdk_channel_default_description);
            string2.getClass();
            NotificationChannel notificationChannel = new NotificationChannel("playtime_default", string, 4);
            notificationChannel.setDescription(string2);
            Object systemService = context.getSystemService("notification");
            systemService.getClass();
            ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
        }
    }
}
