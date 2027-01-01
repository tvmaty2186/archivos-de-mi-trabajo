package com.newleaf.app.android.victor.services;

import android.app.NotificationChannel;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.work.impl.a;
import com.appsflyer.AppsFlyerProperties;
import com.crazymaple.common.base.AppConfig;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.common.h;
import com.newleaf.app.android.victor.config.ExtrasKt;
import com.newleaf.app.android.victor.fcm.b;
import com.newleaf.app.android.victor.notification.FcmCustomPushWorker;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.d94;
import defpackage.hf7;
import defpackage.if7;
import defpackage.iy4;
import defpackage.l02;
import defpackage.lt8;
import defpackage.os6;
import defpackage.pq1;
import defpackage.rv;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/newleaf/app/android/victor/services/FcmMessageService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FcmMessageService extends FirebaseMessagingService {
    @Override // com.google.firebase.messaging.FirebaseMessagingService, com.google.firebase.messaging.EnhancedIntentService
    public final void handleIntent(Intent intent) {
        Bundle extras;
        Bundle extras2;
        rv.S("FcmMessageService", "handleIntent start");
        h hVar = h.a;
        h.f(1);
        if (intent != null && (extras2 = intent.getExtras()) != null) {
            String string = extras2.getString("google.c.a.m_l");
            if (string != null) {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    extras2.putString("cms.v.fcm_analytics_label", string);
                }
            }
            String string2 = extras2.getString("is_call_type");
            Integer intOrNull = string2 != null ? StringsKt.toIntOrNull(string2) : null;
            if (intOrNull == null || intOrNull.intValue() != 1) {
                extras2.putString("gcm.n.android_channel_id", "Default_channel_id");
                extras2.putString(AppsFlyerProperties.CHANNEL, "Default");
            }
            intent.replaceExtras(extras2);
        }
        super.handleIntent(intent);
        if (intent != null && (extras = intent.getExtras()) != null) {
            boolean zB0 = iy4.b0(extras);
            boolean zG = os6.a.g();
            String string3 = extras.getString("google.message_id");
            if (string3 == null) {
                string3 = extras.getString("message_id");
            }
            String str = string3;
            int i2 = AppConfig.INSTANCE.isKeyguardLocked() ? 1 : 2;
            String strC = b.c(extras);
            String string4 = extras.getString(AppsFlyerProperties.CHANNEL, "Other");
            string4.getClass();
            String str2 = string4.length() == 0 ? "Other" : string4;
            String string5 = !zB0 ? extras.getString("ui_type", "") : "";
            c cVar = lt8.a;
            String string6 = extras.getString("google.c.a.m_l", "");
            string6.getClass();
            string5.getClass();
            c.t(cVar, "delivered", str, strC, string6, string5, i2, str2, null, 0, 384);
            String str3 = str2;
            ArrayList arrayList = new ArrayList();
            if (!zG) {
                arrayList.add("1");
            }
            if (pq1.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") != 0) {
                arrayList.add("2");
            }
            NotificationChannel notificationChannelF = b.f(str3.concat("_channel_id"));
            if (Build.VERSION.SDK_INT >= 26 && notificationChannelF != null && notificationChannelF.getImportance() == 0) {
                arrayList.add(ExtrasKt.KISS_TYPE_COMIC_STR);
            }
            if (!arrayList.isEmpty()) {
                String string7 = extras.getString("google.c.a.m_l", "");
                string7.getClass();
                c.t(cVar, "hide", str, strC, string7, string5, i2, str3, CollectionsKt.U(arrayList, "-", null, null, null, 62), 0, 256);
            } else if (zB0) {
                String string8 = extras.getString("google.c.a.m_l", "");
                string8.getClass();
                c.t(cVar, "show", str, strC, string8, string5, i2, str3, null, 0, 384);
            } else {
                l02 l02Var = new l02(0);
                l02Var.c(d94.U(extras, null));
                if7 if7Var = (if7) ((hf7) new hf7(FcmCustomPushWorker.class).k(l02Var.a())).c();
                try {
                    a aVarB = a.b(this);
                    aVarB.getClass();
                    aVarB.a(if7Var);
                } catch (Exception unused) {
                }
            }
        }
        rv.S("FcmMessageService", "handleIntent end");
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onMessageReceived(RemoteMessage remoteMessage) {
        remoteMessage.getClass();
        super.onMessageReceived(remoteMessage);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onNewToken(String str) {
        str.getClass();
        str.getClass();
        b.a = str;
    }
}
