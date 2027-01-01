package com.cms.ad.sdk.strategy.metas2s;

import android.util.Log;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.net.NetManager;
import com.cms.ad.sdk.net.NetManagerKt;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.cg6;
import defpackage.dv9;
import defpackage.fx8;
import defpackage.fy0;
import defpackage.iy0;
import defpackage.j2b;
import defpackage.jd7;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.mu8;
import defpackage.ou8;
import defpackage.su8;
import defpackage.tu8;
import defpackage.ws1;
import defpackage.xz8;
import java.io.IOException;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import net.premiumads.sdk.PremiumAdConstants;
import okhttp3.internal.connection.RealCall;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ?\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0014\u0010\u001f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\u0014\u0010 \u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0017¨\u0006!"}, d2 = {"Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sNoticeTracker;", "", "<init>", "()V", "", HandleInvocationsFromAdViewer.KEY_PAYLOAD, "auctionId", "phase", "result", "", "attempt", "", "send", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "reason", "scheduleRetryOrLog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "", "clearingPrice", "lossCode", "report", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DI)V", "TAG", "Ljava/lang/String;", "MAX_ATTEMPTS", "I", "Lcg6;", "jsonType", "Lcg6;", "PHASE_AUCTION", "PHASE_DISPLAY", "RESULT_WIN", "RESULT_LOSS", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MetaS2sNoticeTracker {

    @NotNull
    public static final MetaS2sNoticeTracker INSTANCE = new MetaS2sNoticeTracker();
    private static final int MAX_ATTEMPTS = 3;

    @NotNull
    public static final String PHASE_AUCTION = "auction";

    @NotNull
    public static final String PHASE_DISPLAY = "display";

    @NotNull
    public static final String RESULT_LOSS = "loss";

    @NotNull
    public static final String RESULT_WIN = "win";

    @NotNull
    private static final String TAG = "MetaS2sNoticeTracker";

    @NotNull
    private static final cg6 jsonType;

    /* JADX INFO: renamed from: com.cms.ad.sdk.strategy.metas2s.MetaS2sNoticeTracker$scheduleRetryOrLog$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.strategy.metas2s.MetaS2sNoticeTracker$scheduleRetryOrLog$2", f = "MetaS2sNoticeTracker.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, nl = {PremiumAdConstants.ERROR_PREMIUMADS_NOT_INITIALIZED}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $attempt;
        final /* synthetic */ String $auctionId;
        final /* synthetic */ String $payload;
        final /* synthetic */ String $phase;
        final /* synthetic */ String $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i2, String str, String str2, String str3, String str4, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$attempt = i2;
            this.$payload = str;
            this.$auctionId = str2;
            this.$phase = str3;
            this.$result = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$attempt, this.$payload, this.$auctionId, this.$phase, this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                long jCalculateBackoffDelay = NetManagerKt.calculateBackoffDelay(this.$attempt + 1);
                this.label = 1;
                if (l8c.e(jCalculateBackoffDelay, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            MetaS2sNoticeTracker.INSTANCE.send(this.$payload, this.$auctionId, this.$phase, this.$result, this.$attempt + 1);
            return Unit.a;
        }
    }

    static {
        Pattern pattern = cg6.e;
        jsonType = xz8.E(ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
    }

    private MetaS2sNoticeTracker() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleRetryOrLog(String payload, String auctionId, String phase, String result, int attempt, String reason) {
        if (attempt < 3) {
            Logger.Companion companion = Logger.INSTANCE;
            if (AdSdkCoreKt.getDebugLog()) {
                StringBuilder sb = new StringBuilder(" thread: ");
                sb.append(Thread.currentThread().getName());
                sb.append(' ');
                StringBuilder sb2 = new StringBuilder("notify retry #");
                sb2.append(attempt);
                sb2.append(" auction=");
                dv9.x(sb2, auctionId, " phase=", phase, " result=");
                sb2.append(result);
                sb2.append(' ');
                sb2.append(reason);
                sb.append(sb2.toString());
                Log.e("CmsAdSdk_MetaS2sNoticeTracker", sb.toString());
            }
            ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AnonymousClass2(attempt, payload, auctionId, phase, result, null), 3);
            return;
        }
        Logger.Companion companion2 = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            StringBuilder sb3 = new StringBuilder(" thread: ");
            sb3.append(Thread.currentThread().getName());
            sb3.append(' ');
            sb3.append("notify give up auction=" + auctionId + " phase=" + phase + " result=" + result + ' ' + reason);
            Log.e("CmsAdSdk_MetaS2sNoticeTracker", sb3.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void send(final String payload, final String auctionId, final String phase, final String result, final int attempt) {
        mu8 mu8Var = new mu8();
        StringBuilder sb = new StringBuilder();
        NetManager netManager = NetManager.INSTANCE;
        sb.append(netManager.getHost());
        sb.append("/fan/notify");
        mu8Var.h(sb.toString());
        su8 su8Var = tu8.Companion;
        cg6 cg6Var = jsonType;
        su8Var.getClass();
        mu8Var.f(su8.b(payload, cg6Var), "POST");
        ou8 ou8VarB = mu8Var.b();
        jd7 client = netManager.getClient();
        client.getClass();
        new RealCall(client, ou8VarB, false).enqueue(new iy0() { // from class: com.cms.ad.sdk.strategy.metas2s.MetaS2sNoticeTracker.send.1
            @Override // defpackage.iy0
            public void onFailure(fy0 call, IOException e) {
                call.getClass();
                e.getClass();
                MetaS2sNoticeTracker.INSTANCE.scheduleRetryOrLog(payload, auctionId, phase, result, attempt, "error=" + e.getMessage());
            }

            @Override // defpackage.iy0
            public void onResponse(fy0 call, fx8 response) {
                call.getClass();
                response.getClass();
                String str = payload;
                String str2 = auctionId;
                String str3 = phase;
                String str4 = result;
                int i2 = attempt;
                try {
                    boolean zS = response.s();
                    int i3 = response.d;
                    if (zS || i3 < 500) {
                        Logger.Companion companion = Logger.INSTANCE;
                        if (AdSdkCoreKt.getDebugLog()) {
                            StringBuilder sb2 = new StringBuilder(" thread: ");
                            sb2.append(Thread.currentThread().getName());
                            sb2.append(' ');
                            sb2.append("notify ok auction=" + str2 + " phase=" + str3 + " result=" + str4 + " code=" + i3);
                            Log.i("CmsAdSdk_MetaS2sNoticeTracker", sb2.toString());
                        }
                    } else {
                        MetaS2sNoticeTracker.INSTANCE.scheduleRetryOrLog(str, str2, str3, str4, i2, "code=" + i3);
                    }
                    Unit unit = Unit.a;
                    l8c.b(response, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(response, th);
                        throw th2;
                    }
                }
            }
        });
    }

    public final void report(@Nullable String auctionId, @NotNull String phase, @NotNull String result, double clearingPrice, int lossCode) {
        phase.getClass();
        result.getClass();
        if (auctionId == null || auctionId.length() == 0) {
            return;
        }
        AdSdkCore adSdkCore = AdSdkCore.INSTANCE;
        CmsSdkConfig cmsSdkConfig = adSdkCore.getCmsSdkConfig();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(MBridgeConstans.APP_ID, cmsSdkConfig != null ? cmsSdkConfig.getAppId() : null);
        AdServiceConfig adServiceConfig = adSdkCore.getAdServiceConfig();
        jSONObject.put("tid", adServiceConfig != null ? adServiceConfig.getTid() : null);
        jSONObject.put(CampaignEx.JSON_KEY_ST_TS, System.currentTimeMillis());
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("auction_id", auctionId);
        jSONObject2.put("phase", phase);
        jSONObject2.put("result", result);
        jSONObject2.put("clearing_price", clearingPrice);
        jSONObject2.put("loss_code", lossCode);
        Unit unit = Unit.a;
        jSONObject.put("notifications", jSONArray.put(jSONObject2));
        String string = jSONObject.toString();
        string.getClass();
        send(string, auctionId, phase, result, 1);
    }
}
