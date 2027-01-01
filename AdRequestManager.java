package com.cms.ad.sdk.core;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.cache.AdUnitRetryManager;
import com.cms.ad.sdk.core.ad.AdConfig;
import com.cms.ad.sdk.interceptor.AdRequestInterceptor;
import com.cms.ad.sdk.interceptor.InputInterceptor;
import com.cms.ad.sdk.interceptor.ServiceConfigInterceptor;
import com.cms.ad.sdk.interceptor.SubSlotStateInterceptor;
import com.cms.ad.sdk.interceptor.unit.UnitLinkInfoInterceptor;
import com.cms.ad.sdk.interceptor.unit.UnitRequestInterceptor;
import com.cms.ad.sdk.request.AdLinkInfo;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.request.SubSlotState;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.cms.ad.sdk.serviceconfig.SubSlot;
import com.cms.ad.sdk.serviceconfig.UnitConfig;
import com.cms.ad.sdk.strategy.metas2s.MetaS2sBidManager;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.hd1;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.m55;
import defpackage.rv;
import defpackage.ws1;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u001e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0013J\u001c\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013J\u000e\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0018J\u001e\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0082@¢\u0006\u0002\u0010\u001cJ(\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#H\u0086@¢\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\"\u0010&\u001a\u00020\u000e2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(H\u0086@¢\u0006\u0002\u0010*R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/cms/ad/sdk/core/AdRequestManager;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "mutexSubDisplayRequest", "Lkotlinx/coroutines/sync/Mutex;", "getAutoLoadAdTypes", "", "Lcom/cms/ad/sdk/api/Const$AdType;", "loadAd", "", "context", "Landroid/content/Context;", "loadAdsByTypes", "types", "", "loadAdsBySubSlotIds", "subSlotIds", "loadAdInSubSlotPointId", "subSlot", "Lcom/cms/ad/sdk/serviceconfig/SubSlot;", "realLoadAd", "config", "Lcom/cms/ad/sdk/core/ad/AdConfig;", "(Landroid/content/Context;Lcom/cms/ad/sdk/core/ad/AdConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unitRequestAd", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "unitConfig", "Lcom/cms/ad/sdk/serviceconfig/UnitConfig;", "needRetry", "", "(Lcom/cms/ad/sdk/request/AdLinkInfo;Lcom/cms/ad/sdk/serviceconfig/UnitConfig;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scheduleAdUnitRetry", "compareConfigAndRequestAdUnit", "oldServiceConfig", "Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;", "newServiceConfig", "(Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdRequestManager {

    @NotNull
    private final String TAG = "AdRequestManager";

    @NotNull
    private final Mutex mutexSubDisplayRequest = rv.a();

    /* JADX INFO: renamed from: com.cms.ad.sdk.core.AdRequestManager$compareConfigAndRequestAdUnit$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.core.AdRequestManager", f = "AdRequestManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {151, 158}, m = "compareConfigAndRequestAdUnit", n = {"oldServiceConfig", "newServiceConfig", "autoLoadTypes", "$this$forEach$iv", "element$iv", "subDisplayPoint", "newAdUnitList", "oldSubDisplay", "adUnitList", "$this$forEach$iv", "element$iv", "adUnitConfig", "oldRequestableIds", "$i$f$forEach", "$i$a$-forEach-AdRequestManager$compareConfigAndRequestAdUnit$3", "$i$f$forEach", "$i$a$-forEach-AdRequestManager$compareConfigAndRequestAdUnit$3$1", "oldServiceConfig", "newServiceConfig", "autoLoadTypes", "$this$forEach$iv", "element$iv", "subDisplayPoint", "newAdUnitList", "oldSubDisplay", "adUnitList", "$this$forEach$iv", "element$iv", "adUnitConfig", "linkId", "oldRequestableIds", "it", "adLinkInfo", "$i$f$forEach", "$i$a$-forEach-AdRequestManager$compareConfigAndRequestAdUnit$3", "$i$f$forEach", "$i$a$-forEach-AdRequestManager$compareConfigAndRequestAdUnit$3$1", "$i$a$-let-AdRequestManager$compareConfigAndRequestAdUnit$3$1$1"}, nl = {152, 159}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$12", "L$13", "L$14", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$17;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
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
            return AdRequestManager.this.compareConfigAndRequestAdUnit(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.core.AdRequestManager$loadAdInSubSlotPointId$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.core.AdRequestManager$loadAdInSubSlotPointId$1", f = "AdRequestManager.kt", i = {0}, l = {90}, m = "invokeSuspend", n = {"adConfig"}, nl = {91}, s = {"L$0"}, v = 2)
    public static final class C05391 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ SubSlot $subSlot;
        Object L$0;
        int label;
        final /* synthetic */ AdRequestManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05391(SubSlot subSlot, AdRequestManager adRequestManager, Continuation<? super C05391> continuation) {
            super(2, continuation);
            this.$subSlot = subSlot;
            this.this$0 = adRequestManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05391(this.$subSlot, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05391) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                AdConfig adConfig = new AdConfig(this.$subSlot.getSubSlotId(), this.$subSlot.getAdType());
                adConfig.setRequestType(Const.RequestType.SUPPLEMENT);
                AdRequestManager adRequestManager = this.this$0;
                Application applicationContext = AdSdkCoreKt.getApplicationContext();
                applicationContext.getClass();
                this.L$0 = SpillingKt.nullOutSpilledVariable(adConfig);
                this.label = 1;
                if (adRequestManager.realLoadAd(applicationContext, adConfig, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.core.AdRequestManager$loadAdsBySubSlotIds$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.core.AdRequestManager$loadAdsBySubSlotIds$1", f = "AdRequestManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {78}, m = "invokeSuspend", n = {"config", "targetIds", "targetSubSlots", "metaUnits", "$this$forEach$iv", "element$iv", "subSlot", "adConfig", "$i$f$forEach", "$i$a$-forEach-AdRequestManager$loadAdsBySubSlotIds$1$1"}, nl = {79}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$8", "L$9", "L$10", "I$0", "I$1"}, v = 2)
    public static final class C05401 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Collection<String> $subSlotIds;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        final /* synthetic */ AdRequestManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05401(Collection<String> collection, Context context, AdRequestManager adRequestManager, Continuation<? super C05401> continuation) {
            super(2, continuation);
            this.$subSlotIds = collection;
            this.$context = context;
            this.this$0 = adRequestManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05401(this.$subSlotIds, this.$context, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05401) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AdServiceConfig adServiceConfig;
            Set set;
            Iterator it;
            int i2;
            List list;
            AdRequestManager adRequestManager;
            Context context;
            List list2;
            Iterable iterable;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            if (i3 == 0) {
                b.b(obj);
                AdServiceConfig adServiceConfig2 = AdSdkCore.INSTANCE.getAdServiceConfig();
                if (adServiceConfig2 == null) {
                    return Unit.a;
                }
                Collection<String> collection = this.$subSlotIds;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : collection) {
                    if (!StringsKt.V((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                Set setT0 = CollectionsKt.t0(arrayList);
                List<SubSlot> subSlots = adServiceConfig2.getSubSlots();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : subSlots) {
                    if (setT0.contains(((SubSlot) obj3).getSubSlotId())) {
                        arrayList2.add(obj3);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj4 = arrayList2.get(i4);
                    i4++;
                    hd1.s(adServiceConfig2.getRequestableUnits$cms_ad_sdk_release((SubSlot) obj4), arrayList3);
                }
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj5 = arrayList3.get(i5);
                    i5++;
                    if (((UnitConfig) obj5).isMetaS2s()) {
                        arrayList4.add(obj5);
                    }
                }
                MetaS2sBidManager.INSTANCE.startBatch(this.$context, arrayList4);
                AdRequestManager adRequestManager2 = this.this$0;
                Context context2 = this.$context;
                adServiceConfig = adServiceConfig2;
                set = setT0;
                it = arrayList2.iterator();
                i2 = 0;
                list = arrayList2;
                adRequestManager = adRequestManager2;
                context = context2;
                list2 = arrayList4;
                iterable = list;
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = this.I$0;
                it = (Iterator) this.L$7;
                context = (Context) this.L$6;
                adRequestManager = (AdRequestManager) this.L$5;
                iterable = (Iterable) this.L$4;
                list2 = (List) this.L$3;
                list = (List) this.L$2;
                set = (Set) this.L$1;
                adServiceConfig = (AdServiceConfig) this.L$0;
                b.b(obj);
            }
            while (it.hasNext()) {
                Object next = it.next();
                SubSlot subSlot = (SubSlot) next;
                AdConfig adConfig = new AdConfig(subSlot.getSubSlotId(), subSlot.getAdType());
                adConfig.setRequestType(Const.RequestType.SUPPLEMENT);
                this.L$0 = SpillingKt.nullOutSpilledVariable(adServiceConfig);
                this.L$1 = SpillingKt.nullOutSpilledVariable(set);
                this.L$2 = SpillingKt.nullOutSpilledVariable(list);
                this.L$3 = SpillingKt.nullOutSpilledVariable(list2);
                this.L$4 = SpillingKt.nullOutSpilledVariable(iterable);
                this.L$5 = adRequestManager;
                this.L$6 = context;
                this.L$7 = it;
                this.L$8 = SpillingKt.nullOutSpilledVariable(next);
                this.L$9 = SpillingKt.nullOutSpilledVariable(subSlot);
                this.L$10 = SpillingKt.nullOutSpilledVariable(adConfig);
                this.I$0 = i2;
                this.I$1 = 0;
                this.label = 1;
                if (adRequestManager.realLoadAd(context, adConfig, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.core.AdRequestManager$loadAdsByTypes$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.core.AdRequestManager$loadAdsByTypes$1", f = "AdRequestManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {60}, m = "invokeSuspend", n = {"config", "metaUnits", "$this$forEach$iv", "element$iv", "subSlot", "adConfig", "targetSubSlots", "$i$a$-let-AdRequestManager$loadAdsByTypes$1$1", "$i$f$forEach", "$i$a$-forEach-AdRequestManager$loadAdsByTypes$1$1$1"}, nl = {61}, s = {"L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2"}, v = 2)
    public static final class C05411 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Collection<Const.AdType> $types;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        final /* synthetic */ AdRequestManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C05411(Context context, Collection<? extends Const.AdType> collection, AdRequestManager adRequestManager, Continuation<? super C05411> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$types = collection;
            this.this$0 = adRequestManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05411(this.$context, this.$types, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05411) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:31:0x012e A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x012c -> B:32:0x012f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 308
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.core.AdRequestManager.C05411.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.core.AdRequestManager$realLoadAd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.core.AdRequestManager", f = "AdRequestManager.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {171, 106}, m = "realLoadAd", n = {"context", "config", "$this$withLock_u24default$iv", "$i$f$withLock", "context", "config", "$this$withLock_u24default$iv", "subSlotStateInterceptor", "inputInterceptor", "requestInterceptor", "serviceConfigInterceptor", "adLinkInfo", "$i$f$withLock", "$i$a$-withLock$default-AdRequestManager$realLoadAd$2"}, nl = {172, TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1"}, v = 2)
    public static final class C05421 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public C05421(Continuation<? super C05421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdRequestManager.this.realLoadAd(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.core.AdRequestManager$scheduleAdUnitRetry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.core.AdRequestManager$scheduleAdUnitRetry$1", f = "AdRequestManager.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, nl = {Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE}, s = {}, v = 2)
    public static final class C05431 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ AdLinkInfo $adLinkInfo;
        final /* synthetic */ UnitConfig $unitConfig;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05431(AdLinkInfo adLinkInfo, UnitConfig unitConfig, Continuation<? super C05431> continuation) {
            super(1, continuation);
            this.$adLinkInfo = adLinkInfo;
            this.$unitConfig = unitConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AdRequestManager.this.new C05431(this.$adLinkInfo, this.$unitConfig, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C05431) create(continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                AdRequestManager adRequestManager = AdRequestManager.this;
                AdLinkInfo adLinkInfo = this.$adLinkInfo;
                UnitConfig unitConfig = this.$unitConfig;
                this.label = 1;
                if (adRequestManager.unitRequestAd(adLinkInfo, unitConfig, true, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.core.AdRequestManager$unitRequestAd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.core.AdRequestManager", f = "AdRequestManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE}, m = "unitRequestAd", n = {"adLinkInfo", "unitConfig", "it", "adUnitState", "unitLinkInfoInterceptor", "unitRequestInterceptor", "needRetry", "$i$a$-let-AdRequestManager$unitRequestAd$3"}, nl = {Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "I$0"}, v = 2)
    public static final class C05441 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C05441(Continuation<? super C05441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdRequestManager.this.unitRequestAd(null, null, false, this);
        }
    }

    private final Set<Const.AdType> getAutoLoadAdTypes() {
        Set<Const.AdType> autoLoadAdTypes;
        CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
        Set<Const.AdType> setT0 = (cmsSdkConfig == null || (autoLoadAdTypes = cmsSdkConfig.getAutoLoadAdTypes()) == null) ? null : CollectionsKt.t0(autoLoadAdTypes);
        return setT0 == null ? EmptySet.INSTANCE : setT0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object realLoadAd(Context context, AdConfig adConfig, Continuation<? super Unit> continuation) throws Throwable {
        C05421 c05421;
        AdConfig adConfig2;
        Mutex mutex;
        int i2;
        Mutex mutex2;
        if (continuation instanceof C05421) {
            c05421 = (C05421) continuation;
            int i3 = c05421.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c05421.label = i3 - Integer.MIN_VALUE;
            } else {
                c05421 = new C05421(continuation);
            }
        } else {
            c05421 = new C05421(continuation);
        }
        Object objProcess = c05421.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = c05421.label;
        try {
            if (i4 == 0) {
                b.b(objProcess);
                Mutex mutex3 = this.mutexSubDisplayRequest;
                c05421.L$0 = context;
                c05421.L$1 = adConfig;
                c05421.L$2 = mutex3;
                c05421.I$0 = 0;
                c05421.label = 1;
                if (mutex3.a(c05421) != coroutine_suspended) {
                    adConfig2 = adConfig;
                    mutex = mutex3;
                    i2 = 0;
                }
                return coroutine_suspended;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = (Mutex) c05421.L$2;
                try {
                    b.b(objProcess);
                    ((Boolean) objProcess).getClass();
                    mutex2.b(null);
                    return Unit.a;
                } catch (Throwable th) {
                    th = th;
                    mutex2.b(null);
                    throw th;
                }
            }
            int i5 = c05421.I$0;
            mutex = (Mutex) c05421.L$2;
            adConfig2 = (AdConfig) c05421.L$1;
            Context context2 = (Context) c05421.L$0;
            b.b(objProcess);
            i2 = i5;
            context = context2;
            Logger.Companion companion = Logger.INSTANCE;
            String str = this.TAG;
            if (AdSdkCoreKt.getDebugLog()) {
                StringBuilder sb = new StringBuilder(" thread: ");
                sb.append(Thread.currentThread().getName());
                sb.append(' ');
                sb.append("loadAd start " + adConfig2.getSubSlotId());
                Log.i("CmsAdSdk_" + str, sb.toString());
            }
            SubSlotStateInterceptor subSlotStateInterceptor = new SubSlotStateInterceptor();
            InputInterceptor inputInterceptor = new InputInterceptor();
            AdRequestInterceptor adRequestInterceptor = new AdRequestInterceptor();
            ServiceConfigInterceptor serviceConfigInterceptor = new ServiceConfigInterceptor();
            subSlotStateInterceptor.setAdInterceptor(inputInterceptor);
            inputInterceptor.setAdInterceptor(serviceConfigInterceptor);
            serviceConfigInterceptor.setAdInterceptor(adRequestInterceptor);
            AdLinkInfo adLinkInfo = new AdLinkInfo(adConfig2);
            c05421.L$0 = SpillingKt.nullOutSpilledVariable(context);
            c05421.L$1 = SpillingKt.nullOutSpilledVariable(adConfig2);
            c05421.L$2 = mutex;
            c05421.L$3 = SpillingKt.nullOutSpilledVariable(subSlotStateInterceptor);
            c05421.L$4 = SpillingKt.nullOutSpilledVariable(inputInterceptor);
            c05421.L$5 = SpillingKt.nullOutSpilledVariable(adRequestInterceptor);
            c05421.L$6 = SpillingKt.nullOutSpilledVariable(serviceConfigInterceptor);
            c05421.L$7 = SpillingKt.nullOutSpilledVariable(adLinkInfo);
            c05421.I$0 = i2;
            c05421.I$1 = 0;
            c05421.label = 2;
            objProcess = subSlotStateInterceptor.process(context, adLinkInfo, c05421);
            if (objProcess != coroutine_suspended) {
                mutex2 = mutex;
                ((Boolean) objProcess).getClass();
                mutex2.b(null);
                return Unit.a;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.b(null);
            throw th;
        }
    }

    public static /* synthetic */ Object unitRequestAd$default(AdRequestManager adRequestManager, AdLinkInfo adLinkInfo, UnitConfig unitConfig, boolean z, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return adRequestManager.unitRequestAd(adLinkInfo, unitConfig, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:57:0x0270  */
    /* JADX WARN: Code duplicated, block: B:58:0x0273  */
    /* JADX WARN: Code duplicated, block: B:61:0x0291  */
    /* JADX WARN: Code duplicated, block: B:63:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x036c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0391  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x01dd -> B:53:0x01f8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x036c -> B:68:0x0381). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0391 -> B:70:0x03ae). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x03cb -> B:72:0x03c5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object compareConfigAndRequestAdUnit(@org.jetbrains.annotations.Nullable com.cms.ad.sdk.serviceconfig.AdServiceConfig r29, @org.jetbrains.annotations.Nullable com.cms.ad.sdk.serviceconfig.AdServiceConfig r30, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r31) {
        /*
            Method dump skipped, instruction units count: 984
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.core.AdRequestManager.compareConfigAndRequestAdUnit(com.cms.ad.sdk.serviceconfig.AdServiceConfig, com.cms.ad.sdk.serviceconfig.AdServiceConfig, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    public final void loadAd(@NotNull Context context) {
        context.getClass();
        AdServiceConfig adServiceConfig = AdSdkCore.INSTANCE.getAdServiceConfig();
        loadAdsByTypes(context, (adServiceConfig == null || !adServiceConfig.getPreloadSwitch()) ? null : getAutoLoadAdTypes());
    }

    public final void loadAdInSubSlotPointId(@NotNull SubSlot subSlot) {
        subSlot.getClass();
        ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C05391(subSlot, this, null), 3);
    }

    public final void loadAdsBySubSlotIds(@NotNull Context context, @NotNull Collection<String> subSlotIds) {
        context.getClass();
        subSlotIds.getClass();
        ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C05401(subSlotIds, context, this, null), 3);
    }

    public final void loadAdsByTypes(@NotNull Context context, @Nullable Collection<? extends Const.AdType> types) {
        context.getClass();
        ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C05411(context, types, this, null), 3);
    }

    public final void scheduleAdUnitRetry(@NotNull AdLinkInfo adLinkInfo, @NotNull UnitConfig unitConfig) {
        adLinkInfo.getClass();
        unitConfig.getClass();
        AdServiceConfig adServiceConfig = AdSdkCore.INSTANCE.getAdServiceConfig();
        AdUnitRetryManager.INSTANCE.scheduleRetry(unitConfig.getAdUnitId(), adServiceConfig != null ? adServiceConfig.getFailRetry() : 3, new C05431(adLinkInfo, unitConfig, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object unitRequestAd(@NotNull AdLinkInfo adLinkInfo, @NotNull UnitConfig unitConfig, boolean z, @NotNull Continuation<? super Unit> continuation) {
        C05441 c05441;
        if (continuation instanceof C05441) {
            c05441 = (C05441) continuation;
            int i2 = c05441.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05441.label = i2 - Integer.MIN_VALUE;
            } else {
                c05441 = new C05441(continuation);
            }
        } else {
            c05441 = new C05441(continuation);
        }
        Object objProcess = c05441.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05441.label;
        if (i3 == 0) {
            b.b(objProcess);
            Logger.Companion companion = Logger.INSTANCE;
            String str = this.TAG;
            if (AdSdkCoreKt.getDebugLog()) {
                String strH = jl5.h("CmsAdSdk_", str);
                StringBuilder sb = new StringBuilder(" thread: ");
                StringBuilder sbK = yz0.k(' ', "loadAd 请求广告单元adUnit unitRequestAd adUnitState: ", sb);
                sbK.append(unitConfig.getAdUnitId());
                sbK.append(" subSlotId: ");
                sbK.append(adLinkInfo.getSubSlotId());
                sbK.append(" ad_channel: ");
                sbK.append(unitConfig.getChannelName());
                sb.append(sbK.toString());
                Log.i(strH, sb.toString());
            }
            SubSlotState subSlotState = adLinkInfo.getSubSlotState();
            if (subSlotState != null) {
                AdUnitState adUnitState = new AdUnitState(subSlotState, unitConfig);
                adUnitState.setRetry(z);
                UnitLinkInfoInterceptor unitLinkInfoInterceptor = new UnitLinkInfoInterceptor();
                UnitRequestInterceptor unitRequestInterceptor = new UnitRequestInterceptor();
                unitLinkInfoInterceptor.setAdInterceptor(unitRequestInterceptor);
                Application applicationContext = AdSdkCoreKt.getApplicationContext();
                applicationContext.getClass();
                c05441.L$0 = SpillingKt.nullOutSpilledVariable(adLinkInfo);
                c05441.L$1 = SpillingKt.nullOutSpilledVariable(unitConfig);
                c05441.L$2 = SpillingKt.nullOutSpilledVariable(subSlotState);
                c05441.L$3 = SpillingKt.nullOutSpilledVariable(adUnitState);
                c05441.L$4 = SpillingKt.nullOutSpilledVariable(unitLinkInfoInterceptor);
                c05441.L$5 = SpillingKt.nullOutSpilledVariable(unitRequestInterceptor);
                c05441.Z$0 = z;
                c05441.I$0 = 0;
                c05441.label = 1;
                objProcess = unitLinkInfoInterceptor.process(applicationContext, adLinkInfo, adUnitState, c05441);
                if (objProcess == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.a;
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(objProcess);
        Boxing.boxBoolean(((Boolean) objProcess).booleanValue());
        return Unit.a;
    }
}
