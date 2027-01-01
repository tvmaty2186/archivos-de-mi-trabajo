package com.moloco.sdk.internal.ilrd.provider;

import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.google.protobuf.GeneratedMessageLite;
import com.moloco.sdk.internal.ilrd.i;
import com.moloco.sdk.v3;
import com.moloco.sdk.w3;
import defpackage.abc;
import defpackage.ki1;
import defpackage.uq1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b implements AppLovinCommunicatorSubscriber {
    public final /* synthetic */ c a;

    public b(c cVar) {
        this.a = cVar;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public final String getCommunicatorId() {
        return "Moloco";
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public final void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        appLovinCommunicatorMessage.getClass();
        c cVar = this.a;
        uq1 uq1Var = cVar.b;
        if (abc.C(uq1Var) && "max_revenue_events".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle messageData = appLovinCommunicatorMessage.getMessageData();
            messageData.getClass();
            double d = messageData.getDouble("revenue");
            String string = messageData.getString("country_code");
            String string2 = messageData.getString("network_name");
            String string3 = messageData.getString("max_ad_unit_id");
            String string4 = messageData.getString("third_party_ad_placement_id");
            String string5 = messageData.getString("ad_format");
            String string6 = messageData.getString("user_segment");
            String string7 = messageData.getString("id");
            v3 v3VarK = w3.k();
            v3VarK.f(d);
            if (string != null) {
                v3VarK.b(string);
            }
            if (string2 != null) {
                v3VarK.e(string2);
            }
            if (string3 != null) {
                v3VarK.d(string3);
            }
            if (string4 != null) {
                v3VarK.g(string4);
            }
            if (string5 != null) {
                v3VarK.a(string5);
            }
            if (string6 != null) {
                v3VarK.h(string6);
            }
            if (string7 != null) {
                v3VarK.c(string7);
            }
            GeneratedMessageLite generatedMessageLiteBuild = v3VarK.build();
            generatedMessageLiteBuild.getClass();
            ki1.C(uq1Var, null, null, new a$b$a(cVar, new i((w3) generatedMessageLiteBuild), null), 3);
        }
    }
}
