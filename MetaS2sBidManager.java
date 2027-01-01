package com.cms.ad.sdk.strategy.metas2s;

import android.content.Context;
import android.util.Log;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.device.DeviceManager;
import com.cms.ad.sdk.net.NetManager;
import com.cms.ad.sdk.serviceconfig.UnitConfig;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.aj1;
import defpackage.cg6;
import defpackage.dd1;
import defpackage.fx8;
import defpackage.fy0;
import defpackage.iy0;
import defpackage.j2b;
import defpackage.jd7;
import defpackage.ki1;
import defpackage.kx8;
import defpackage.l8c;
import defpackage.m55;
import defpackage.mu8;
import defpackage.ou8;
import defpackage.ru8;
import defpackage.su8;
import defpackage.t76;
import defpackage.tu8;
import defpackage.ws1;
import defpackage.xz0;
import defpackage.xz8;
import defpackage.yz0;
import defpackage.zi1;
import defpackage.zz0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.premiumads.sdk.PremiumAdConstants;
import okhttp3.internal.connection.RealCall;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b\u000e\u0010\u000bJ'\u0010\u0010\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R(\u0010)\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sBidManager;", "", "<init>", "()V", "", "Lcom/cms/ad/sdk/serviceconfig/UnitConfig;", "chunk", "", BidResponsed.KEY_TOKEN, "", "requestChunk", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "units", "Lcom/cms/ad/sdk/strategy/metas2s/MetaBidResult;", "postBid", "Lorg/json/JSONObject;", "buildRequestJson", "(Ljava/lang/String;Ljava/util/List;)Lorg/json/JSONObject;", "Landroid/content/Context;", "context", "metaUnits", "startBatch", "(Landroid/content/Context;Ljava/util/List;)V", CampaignEx.JSON_KEY_CAMPAIGN_UNITID, "Lcom/cms/ad/sdk/strategy/metas2s/BatchBid;", "awaitBatch", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unitConfig", "Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;", "bidOne", "(Landroid/content/Context;Lcom/cms/ad/sdk/serviceconfig/UnitConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "TAG", "Ljava/lang/String;", "", "BATCH_SIZE", "I", "Lcg6;", "jsonType", "Lcg6;", "Ljava/util/concurrent/ConcurrentHashMap;", "Lzi1;", "pending", "Ljava/util/concurrent/ConcurrentHashMap;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MetaS2sBidManager {
    private static final int BATCH_SIZE = 50;

    @NotNull
    public static final MetaS2sBidManager INSTANCE = new MetaS2sBidManager();

    @NotNull
    private static final String TAG = "MetaS2sBidManager";

    @NotNull
    private static final cg6 jsonType;

    @NotNull
    private static final ConcurrentHashMap<String, zi1> pending;

    /* JADX INFO: renamed from: com.cms.ad.sdk.strategy.metas2s.MetaS2sBidManager$awaitBatch$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.strategy.metas2s.MetaS2sBidManager", f = "MetaS2sBidManager.kt", i = {0, 0}, l = {120}, m = "awaitBatch", n = {CampaignEx.JSON_KEY_CAMPAIGN_UNITID, "deferred"}, nl = {126}, s = {"L$0", "L$1"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MetaS2sBidManager.this.awaitBatch(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.strategy.metas2s.MetaS2sBidManager$bidOne$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.strategy.metas2s.MetaS2sBidManager", f = "MetaS2sBidManager.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {136, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE}, m = "bidOne", n = {"context", "unitConfig", "appContext", "context", "unitConfig", "appContext", BidResponsed.KEY_TOKEN}, nl = {Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 138}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    public static final class C06021 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C06021(Continuation<? super C06021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MetaS2sBidManager.this.bidOne(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.strategy.metas2s.MetaS2sBidManager$requestChunk$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.strategy.metas2s.MetaS2sBidManager", f = "MetaS2sBidManager.kt", i = {0, 0, 0}, l = {104}, m = "requestChunk", n = {"chunk", BidResponsed.KEY_TOKEN, "deferreds"}, nl = {105}, s = {"L$0", "L$1", "L$2"}, v = 2)
    public static final class C06031 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C06031(Continuation<? super C06031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MetaS2sBidManager.this.requestChunk(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.strategy.metas2s.MetaS2sBidManager$startBatch$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.strategy.metas2s.MetaS2sBidManager$startBatch$3", f = "MetaS2sBidManager.kt", i = {1, 1, 1, 1, 1, 1}, l = {PremiumAdConstants.ERROR_PREMIUMADS_NOT_INITIALIZED, 90}, m = "invokeSuspend", n = {BidResponsed.KEY_TOKEN, "$this$forEach$iv", "element$iv", "chunk", "$i$f$forEach", "$i$a$-forEach-MetaS2sBidManager$startBatch$3$1"}, nl = {TsExtractor.TS_STREAM_TYPE_DVBSUBS, 91}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "I$1"}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $appContext;
        final /* synthetic */ List<UnitConfig> $distinct;
        final /* synthetic */ List<String> $unitIds;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Context context, List<UnitConfig> list, List<String> list2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$appContext = context;
            this.$distinct = list;
            this.$unitIds = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$appContext, this.$distinct, this.$unitIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x005c A[Catch: all -> 0x00b2, TRY_LEAVE, TryCatch #0 {all -> 0x00b2, blocks: (B:7:0x0022, B:18:0x0056, B:20:0x005c, B:11:0x002c, B:17:0x0043, B:14:0x0033), top: B:37:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:26:0x0096  */
        /* JADX WARN: Code duplicated, block: B:40:0x0087 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:42:? A[LOOP:0: B:18:0x0056->B:42:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:44:0x00a8 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:46:0x0090 A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Iterator it;
            String str;
            Iterable iterable;
            int i2;
            Iterator<T> it2;
            zi1 zi1Var;
            List list;
            MetaS2sBidManager metaS2sBidManager;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            try {
                if (i3 == 0) {
                    b.b(obj);
                    MetaS2sLoader metaS2sLoader = MetaS2sLoader.INSTANCE;
                    Context context = this.$appContext;
                    context.getClass();
                    this.label = 1;
                    obj = metaS2sLoader.bidderToken$cms_ad_sdk_release(context, this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i3 == 1) {
                    b.b(obj);
                } else {
                    if (i3 != 2) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i2 = this.I$0;
                    it = (Iterator) this.L$2;
                    iterable = (Iterable) this.L$1;
                    str = (String) this.L$0;
                    b.b(obj);
                }
                while (it.hasNext()) {
                    Object next = it.next();
                    list = (List) next;
                    metaS2sBidManager = MetaS2sBidManager.INSTANCE;
                    this.L$0 = str;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(iterable);
                    this.L$2 = it;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(next);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(list);
                    this.I$0 = i2;
                    this.I$1 = 0;
                    this.label = 2;
                    if (metaS2sBidManager.requestChunk(list, str, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                it2 = this.$unitIds.iterator();
                while (it2.hasNext()) {
                    zi1Var = (zi1) MetaS2sBidManager.pending.get((String) it2.next());
                    if (zi1Var != null) {
                        Boxing.boxBoolean(((aj1) zi1Var).e0(null));
                    }
                }
                return Unit.a;
                ArrayList arrayListG = CollectionsKt.G(this.$distinct, 50);
                it = arrayListG.iterator();
                str = (String) obj;
                iterable = arrayListG;
                i2 = 0;
                while (it.hasNext()) {
                    Object next2 = it.next();
                    list = (List) next2;
                    metaS2sBidManager = MetaS2sBidManager.INSTANCE;
                    this.L$0 = str;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(iterable);
                    this.L$2 = it;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(next2);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(list);
                    this.I$0 = i2;
                    this.I$1 = 0;
                    this.label = 2;
                    if (metaS2sBidManager.requestChunk(list, str, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                it2 = this.$unitIds.iterator();
                while (it2.hasNext()) {
                    zi1Var = (zi1) MetaS2sBidManager.pending.get((String) it2.next());
                    if (zi1Var != null) {
                        Boxing.boxBoolean(((aj1) zi1Var).e0(null));
                    }
                }
            } catch (Throwable unused) {
                Iterator<T> it3 = this.$unitIds.iterator();
                while (it3.hasNext()) {
                    zi1 zi1Var2 = (zi1) MetaS2sBidManager.pending.get((String) it3.next());
                    if (zi1Var2 != null) {
                        Boxing.boxBoolean(((aj1) zi1Var2).e0(null));
                    }
                }
            }
            return Unit.a;
        }
    }

    static {
        Pattern pattern = cg6.e;
        jsonType = xz8.E(ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
        pending = new ConcurrentHashMap<>();
    }

    private MetaS2sBidManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject buildRequestJson(String token, List<UnitConfig> units) throws JSONException {
        CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(MBridgeConstans.APP_ID, cmsSdkConfig != null ? cmsSdkConfig.getAppId() : null);
        jSONObject.put("bidder_token", token);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ifa", cmsSdkConfig != null ? cmsSdkConfig.getAdId() : null);
        jSONObject2.put("ua", DeviceManager.INSTANCE.getUA());
        jSONObject2.put("platform", "android");
        jSONObject2.put("lmt", 0);
        jSONObject2.put("dnt", 0);
        jSONObject2.put("coppa", 0);
        Unit unit = Unit.a;
        jSONObject.put("device", jSONObject2);
        JSONArray jSONArray = new JSONArray();
        for (UnitConfig unitConfig : units) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("unit_id", unitConfig.getAdUnitId());
            Double s2sBidFloor = unitConfig.getS2sBidFloor();
            if (s2sBidFloor != null) {
                jSONObject3.put("bid_floor", s2sBidFloor.doubleValue());
            }
            jSONArray.put(jSONObject3);
        }
        Unit unit2 = Unit.a;
        jSONObject.put("units", jSONArray);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object postBid(List<UnitConfig> list, String str, Continuation<? super List<MetaBidResult>> continuation) {
        final zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "发起meta竞价请求 units=", sb);
            List<UnitConfig> list2 = list;
            ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((UnitConfig) it.next()).getAdUnitId());
            }
            sbK.append(arrayList);
            sb.append(sbK.toString());
            Log.i("CmsAdSdk_MetaS2sBidManager", sb.toString());
        }
        su8 su8Var = tu8.Companion;
        String string = INSTANCE.buildRequestJson(str, list).toString();
        string.getClass();
        cg6 cg6Var = jsonType;
        su8Var.getClass();
        ru8 ru8VarB = su8.b(string, cg6Var);
        mu8 mu8Var = new mu8();
        StringBuilder sb2 = new StringBuilder();
        NetManager netManager = NetManager.INSTANCE;
        sb2.append(netManager.getHost());
        sb2.append("/fan/bid");
        mu8Var.h(sb2.toString());
        mu8Var.f(ru8VarB, "POST");
        ou8 ou8VarB = mu8Var.b();
        jd7 client = netManager.getClient();
        client.getClass();
        final RealCall realCall = new RealCall(client, ou8VarB, false);
        zz0Var.y(new Function1<Throwable, Unit>() { // from class: com.cms.ad.sdk.strategy.metas2s.MetaS2sBidManager$postBid$2$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.a;
            }

            public final void invoke(Throwable th) {
                realCall.cancel();
            }
        });
        realCall.enqueue(new iy0() { // from class: com.cms.ad.sdk.strategy.metas2s.MetaS2sBidManager$postBid$2$3
            @Override // defpackage.iy0
            public void onFailure(fy0 call, IOException e) {
                call.getClass();
                e.getClass();
                Logger.Companion companion2 = Logger.INSTANCE;
                if (AdSdkCoreKt.getDebugLog()) {
                    StringBuilder sb3 = new StringBuilder(" thread: ");
                    StringBuilder sbK2 = yz0.k(' ', "fan/bid fail: ", sb3);
                    sbK2.append(e.getMessage());
                    sb3.append(sbK2.toString());
                    Log.e("CmsAdSdk_MetaS2sBidManager", sb3.toString());
                }
                MetaS2sBidManager.postBid$lambda$0$resumeOnce(atomicBoolean, zz0Var, EmptyList.INSTANCE);
            }

            @Override // defpackage.iy0
            public void onResponse(fy0 call, fx8 response) {
                call.getClass();
                response.getClass();
                try {
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    xz0 xz0Var = zz0Var;
                    try {
                        if (response.d == 204 || !response.s()) {
                            Logger.Companion companion2 = Logger.INSTANCE;
                            if (AdSdkCoreKt.getDebugLog()) {
                                StringBuilder sb3 = new StringBuilder(" thread: ");
                                sb3.append(Thread.currentThread().getName());
                                sb3.append(' ');
                                sb3.append("fan/bid parse fail: " + response.d);
                                Log.e("CmsAdSdk_MetaS2sBidManager", sb3.toString());
                            }
                            MetaS2sBidManager.postBid$lambda$0$resumeOnce(atomicBoolean2, xz0Var, EmptyList.INSTANCE);
                        } else {
                            kx8 kx8Var = response.g;
                            String strString = kx8Var != null ? kx8Var.string() : null;
                            Logger.Companion companion3 = Logger.INSTANCE;
                            if (AdSdkCoreKt.getDebugLog()) {
                                StringBuilder sb4 = new StringBuilder(" thread: ");
                                sb4.append(Thread.currentThread().getName());
                                sb4.append(' ');
                                sb4.append("meta竞价结果 text=" + strString);
                                Log.i("CmsAdSdk_MetaS2sBidManager", sb4.toString());
                            }
                            if (strString == null || strString.length() == 0) {
                                MetaS2sBidManager.postBid$lambda$0$resumeOnce(atomicBoolean2, xz0Var, EmptyList.INSTANCE);
                            } else {
                                MetaS2sBidManager.postBid$lambda$0$resumeOnce(atomicBoolean2, xz0Var, MetaBidResult.INSTANCE.listFromResponse(strString));
                            }
                            Unit unit = Unit.a;
                        }
                        l8c.b(response, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            l8c.b(response, th);
                            throw th2;
                        }
                    }
                } catch (Exception e) {
                    Logger.Companion companion4 = Logger.INSTANCE;
                    if (AdSdkCoreKt.getDebugLog()) {
                        StringBuilder sb5 = new StringBuilder(" thread: ");
                        StringBuilder sbK2 = yz0.k(' ', "fan/bid parse fail: ", sb5);
                        sbK2.append(e.getMessage());
                        sb5.append(sbK2.toString());
                        Log.e("CmsAdSdk_MetaS2sBidManager", sb5.toString());
                    }
                    MetaS2sBidManager.postBid$lambda$0$resumeOnce(atomicBoolean, zz0Var, EmptyList.INSTANCE);
                }
            }
        });
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postBid$lambda$0$resumeOnce(AtomicBoolean atomicBoolean, xz0 xz0Var, List<MetaBidResult> list) {
        if (atomicBoolean.compareAndSet(false, true) && xz0Var.isActive()) {
            xz0Var.resumeWith(Result.m806constructorimpl(list));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object requestChunk(List<UnitConfig> list, String str, Continuation<? super Unit> continuation) {
        C06031 c06031;
        Map map;
        MetaS2sCreative metaS2sCreativeFrom;
        if (continuation instanceof C06031) {
            c06031 = (C06031) continuation;
            int i2 = c06031.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c06031.label = i2 - Integer.MIN_VALUE;
            } else {
                c06031 = new C06031(continuation);
            }
        } else {
            c06031 = new C06031(continuation);
        }
        Object objPostBid = c06031.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c06031.label;
        if (i3 == 0) {
            b.b(objPostBid);
            List<UnitConfig> list2 = list;
            int iB = t76.b(dd1.o(list2, 10));
            if (iB < 16) {
                iB = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
            for (UnitConfig unitConfig : list2) {
                Pair pair = new Pair(unitConfig.getAdUnitId(), pending.get(unitConfig.getAdUnitId()));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            c06031.L$0 = list;
            c06031.L$1 = SpillingKt.nullOutSpilledVariable(str);
            c06031.L$2 = linkedHashMap;
            c06031.label = 1;
            objPostBid = postBid(list, str, c06031);
            if (objPostBid == coroutine_suspended) {
                return coroutine_suspended;
            }
            map = linkedHashMap;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            map = (Map) c06031.L$2;
            list = (List) c06031.L$0;
            b.b(objPostBid);
        }
        List list3 = (List) objPostBid;
        int iB2 = t76.b(dd1.o(list3, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iB2 >= 16 ? iB2 : 16);
        for (Object obj : list3) {
            linkedHashMap2.put(((MetaBidResult) obj).getUnitId(), obj);
        }
        for (UnitConfig unitConfig2 : list) {
            MetaBidResult metaBidResult = (MetaBidResult) linkedHashMap2.get(unitConfig2.getAdUnitId());
            if (metaBidResult == null) {
                metaS2sCreativeFrom = null;
            } else {
                if (!metaBidResult.getHasBid()) {
                    metaBidResult = null;
                }
                if (metaBidResult != null) {
                    metaS2sCreativeFrom = MetaS2sCreative.INSTANCE.from(metaBidResult);
                } else {
                    metaS2sCreativeFrom = null;
                }
            }
            zi1 zi1Var = (zi1) map.get(unitConfig2.getAdUnitId());
            if (zi1Var != null) {
                Boxing.boxBoolean(((aj1) zi1Var).e0(metaS2sCreativeFrom));
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object awaitBatch(@NotNull String str, @NotNull Continuation<? super BatchBid> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objM = anonymousClass1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        try {
            try {
                try {
                    if (i3 == 0) {
                        b.b(objM);
                        zi1 zi1Var = pending.get(str);
                        if (zi1Var == null) {
                            return null;
                        }
                        anonymousClass1.L$0 = str;
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(zi1Var);
                        anonymousClass1.label = 1;
                        objM = ((aj1) zi1Var).m(anonymousClass1);
                        if (objM == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i3 != 1) {
                            j2b.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        str = (String) anonymousClass1.L$0;
                        b.b(objM);
                    }
                    BatchBid batchBid = new BatchBid((MetaS2sCreative) objM);
                    pending.remove(str);
                    return batchBid;
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (Throwable unused) {
                BatchBid batchBid2 = new BatchBid(null);
                pending.remove(str);
                return batchBid2;
            }
        } catch (Throwable th) {
            pending.remove(str);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object bidOne(@NotNull Context context, @NotNull UnitConfig unitConfig, @NotNull Continuation<? super MetaS2sCreative> continuation) {
        C06021 c06021;
        Context applicationContext;
        Object objBidderToken$cms_ad_sdk_release;
        UnitConfig unitConfig2;
        Iterator it;
        Object next;
        MetaBidResult metaBidResult;
        MetaBidResult metaBidResult2;
        if (continuation instanceof C06021) {
            c06021 = (C06021) continuation;
            int i2 = c06021.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c06021.label = i2 - Integer.MIN_VALUE;
            } else {
                c06021 = new C06021(continuation);
            }
        } else {
            c06021 = new C06021(continuation);
        }
        Object objPostBid = c06021.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c06021.label;
        if (i3 == 0) {
            b.b(objPostBid);
            applicationContext = context.getApplicationContext();
            Logger.Companion companion = Logger.INSTANCE;
            if (AdSdkCoreKt.getDebugLog()) {
                StringBuilder sb = new StringBuilder(" thread: ");
                StringBuilder sbK = yz0.k(' ', "开始meta单次竞价 unitId=", sb);
                sbK.append(unitConfig.getAdUnitId());
                sb.append(sbK.toString());
                Log.i("CmsAdSdk_MetaS2sBidManager", sb.toString());
            }
            MetaS2sLoader metaS2sLoader = MetaS2sLoader.INSTANCE;
            applicationContext.getClass();
            c06021.L$0 = SpillingKt.nullOutSpilledVariable(context);
            c06021.L$1 = unitConfig;
            c06021.L$2 = SpillingKt.nullOutSpilledVariable(applicationContext);
            c06021.label = 1;
            objBidderToken$cms_ad_sdk_release = metaS2sLoader.bidderToken$cms_ad_sdk_release(applicationContext, c06021);
            if (objBidderToken$cms_ad_sdk_release != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            Context context2 = (Context) c06021.L$2;
            unitConfig = (UnitConfig) c06021.L$1;
            Context context3 = (Context) c06021.L$0;
            b.b(objPostBid);
            applicationContext = context2;
            context = context3;
            objBidderToken$cms_ad_sdk_release = objPostBid;
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            unitConfig2 = (UnitConfig) c06021.L$1;
            b.b(objPostBid);
        }
        it = ((Iterable) objPostBid).iterator();
        while (true) {
            if (it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            metaBidResult2 = (MetaBidResult) next;
            if (!Intrinsics.b(metaBidResult2.getUnitId(), unitConfig2.getAdUnitId()) && metaBidResult2.getHasBid()) {
                break;
            }
        }
        metaBidResult = (MetaBidResult) next;
        if (metaBidResult == null) {
            return null;
        }
        return MetaS2sCreative.INSTANCE.from(metaBidResult);
        String str = (String) objBidderToken$cms_ad_sdk_release;
        List<UnitConfig> listB = a.b(unitConfig);
        c06021.L$0 = SpillingKt.nullOutSpilledVariable(context);
        c06021.L$1 = unitConfig;
        c06021.L$2 = SpillingKt.nullOutSpilledVariable(applicationContext);
        c06021.L$3 = SpillingKt.nullOutSpilledVariable(str);
        c06021.label = 2;
        objPostBid = postBid(listB, str, c06021);
        if (objPostBid != coroutine_suspended) {
            unitConfig2 = unitConfig;
            it = ((Iterable) objPostBid).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                metaBidResult2 = (MetaBidResult) next;
                if (!Intrinsics.b(metaBidResult2.getUnitId(), unitConfig2.getAdUnitId())) {
                }
            }
            metaBidResult = (MetaBidResult) next;
            if (metaBidResult == null) {
                return null;
            }
            return MetaS2sCreative.INSTANCE.from(metaBidResult);
        }
        return coroutine_suspended;
    }

    public final void startBatch(@NotNull Context context, @NotNull List<UnitConfig> metaUnits) {
        context.getClass();
        metaUnits.getClass();
        if (metaUnits.isEmpty()) {
            return;
        }
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "开始meta批量竞价 metaUnits=", sb);
            List<UnitConfig> list = metaUnits;
            ArrayList arrayList = new ArrayList(dd1.o(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((UnitConfig) it.next()).getAdUnitId());
            }
            sbK.append(arrayList);
            sb.append(sbK.toString());
            Log.i("CmsAdSdk_MetaS2sBidManager", sb.toString());
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : metaUnits) {
            if (hashSet.add(((UnitConfig) obj).getAdUnitId())) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(dd1.o(arrayList2, 10));
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            arrayList3.add(((UnitConfig) obj2).getAdUnitId());
        }
        pending.keySet().retainAll(CollectionsKt.o0(arrayList3));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            pending.put(((UnitConfig) obj3).getAdUnitId(), new aj1());
        }
        ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AnonymousClass3(context.getApplicationContext(), arrayList2, arrayList3, null), 3);
    }
}
