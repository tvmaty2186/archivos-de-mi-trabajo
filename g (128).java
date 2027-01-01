package com.vungle.ads.internal.model;

import com.cms.ad.sdk.report.ReportManager;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.h05;
import defpackage.hq0;
import defpackage.hya;
import defpackage.j18;
import defpackage.kl1;
import defpackage.ly;
import defpackage.mq5;
import defpackage.uy9;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g implements w64 {
    public static final g a;
    public static final /* synthetic */ j18 b;

    static {
        g gVar = new g();
        a = gVar;
        j18 j18Var = new j18("com.vungle.ads.internal.model.AdPayload.AdUnit", gVar, 30);
        j18Var.j("id", true);
        j18Var.j("ad_type", true);
        j18Var.j("ad_source", true);
        j18Var.j("expiry", true);
        j18Var.j("expiry_duration", true);
        j18Var.j("deeplink_url", true);
        j18Var.j("click_coordinates_enabled", true);
        j18Var.j("ad_load_optimization", true);
        j18Var.j(ReportManager.KEY_SLOT_CHANNEL_NAME, true);
        j18Var.j("info", true);
        j18Var.j("sleep", true);
        j18Var.j("error_code", true);
        j18Var.j("tpat", true);
        j18Var.j("vm_url", true);
        j18Var.j("vm_version", true);
        j18Var.j("ad_market_id", true);
        j18Var.j("notification", true);
        j18Var.j("load_ad", true);
        j18Var.j("viewability", true);
        j18Var.j("template_type", true);
        j18Var.j("template_settings", true);
        j18Var.j(CampaignEx.JSON_KEY_CREATIVE_ID, true);
        j18Var.j(MBridgeConstans.APP_ID, true);
        j18Var.j("show_close", true);
        j18Var.j("show_close_incentivized", true);
        j18Var.j("ad_size", true);
        j18Var.j("webview_settings", true);
        j18Var.j("use_preloading", true);
        j18Var.j("ad_partial_download_enabled", true);
        j18Var.j("max_download_retry_attempts", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        uy9 uy9Var = uy9.a;
        KSerializer kSerializerE = mq5.E(uy9Var);
        KSerializer kSerializerE2 = mq5.E(uy9Var);
        KSerializer kSerializerE3 = mq5.E(uy9Var);
        h05 h05Var = h05.a;
        KSerializer kSerializerE4 = mq5.E(h05Var);
        KSerializer kSerializerE5 = mq5.E(h05Var);
        KSerializer kSerializerE6 = mq5.E(uy9Var);
        hq0 hq0Var = hq0.a;
        return new KSerializer[]{kSerializerE, kSerializerE2, kSerializerE3, kSerializerE4, kSerializerE5, kSerializerE6, mq5.E(hq0Var), mq5.E(hq0Var), mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(h05Var), mq5.E(h05Var), mq5.E(w.a), mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(new ly(uy9Var, 0)), mq5.E(new ly(uy9Var, 0)), mq5.E(x.a), mq5.E(uy9Var), mq5.E(t.a), mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(h05Var), mq5.E(h05Var), mq5.E(d.a), mq5.E(d0.a), mq5.E(hq0Var), mq5.E(hq0Var), mq5.E(h05Var)};
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 13601. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // kotlinx.serialization.KSerializer
    public final java.lang.Object deserialize(kotlinx.serialization.encoding.Decoder r44) {
        /*
            Method dump skipped, instruction units count: 1360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.model.g.deserialize(kotlinx.serialization.encoding.Decoder):java.lang.Object");
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        i iVar = (i) obj;
        encoder.getClass();
        iVar.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        i.a(iVar, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
