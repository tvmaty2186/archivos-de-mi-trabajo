package com.cms.ad.sdk.interceptor;

import android.content.Context;
import android.util.Log;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.core.SubDisplayPointLifecycle;
import com.cms.ad.sdk.request.AdLinkInfo;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.request.SubSlotState;
import com.cms.ad.sdk.strategy.CoroutineResult;
import defpackage.fe;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.m55;
import defpackage.rv;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u001b2\u0006\u0010\u0018\u001a\u00020\u0019J.\u0010\f\u001a\u00020\u00102\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010\u001fJ\u001e\u0010\u000e\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010 R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/cms/ad/sdk/interceptor/AdRequestBaseInterceptor;", "Lcom/cms/ad/sdk/interceptor/AdInterceptor;", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "notifySuccess", "", "notifyFail", "startLoad", "", "context", "Landroid/content/Context;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "logRequestAdUnit", "subSlotState", "Lcom/cms/ad/sdk/request/SubSlotState;", "getNeedRequestAdUnit", "", "reslut", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "", "(Lcom/cms/ad/sdk/strategy/CoroutineResult;Lcom/cms/ad/sdk/request/AdLinkInfo;Lcom/cms/ad/sdk/request/AdUnitState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lcom/cms/ad/sdk/request/AdLinkInfo;Lcom/cms/ad/sdk/request/AdUnitState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AdRequestBaseInterceptor extends AdInterceptor {

    @NotNull
    private String TAG = "";

    @NotNull
    private final Mutex mutex = rv.a();
    private boolean notifyFail;
    private boolean notifySuccess;

    /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptor$notifyFail$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.interceptor.AdRequestBaseInterceptor", f = "AdRequestBaseInterceptor.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {454, 441}, m = "notifyFail", n = {"adLinkInfo", "adUnitState", "$this$withLock_u24default$iv", "$i$f$withLock", "adLinkInfo", "adUnitState", "$this$withLock_u24default$iv", "subDisplayPoint", "error", "$i$f$withLock", "$i$a$-withLock$default-AdRequestBaseInterceptor$notifyFail$2", "$i$a$-let-AdRequestBaseInterceptor$notifyFail$2$1"}, nl = {455, 442}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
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
            return AdRequestBaseInterceptor.this.notifyFail(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptor$notifySuccess$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.interceptor.AdRequestBaseInterceptor", f = "AdRequestBaseInterceptor.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5}, l = {454, 377, 391, 397, 399, TTAdConstant.IMAGE_LIST_SIZE_CODE}, m = "notifySuccess", n = {"reslut", "adLinkInfo", "adUnitState", "$this$withLock_u24default$iv", "$i$f$withLock", "reslut", "adLinkInfo", "adUnitState", "$this$withLock_u24default$iv", "data", "$i$f$withLock", "$i$a$-withLock$default-AdRequestBaseInterceptor$notifySuccess$2", "reslut", "adLinkInfo", "adUnitState", "$this$withLock_u24default$iv", "data", "response", "subDisplayPoint", "$i$f$withLock", "$i$a$-withLock$default-AdRequestBaseInterceptor$notifySuccess$2", "$i$a$-let-AdRequestBaseInterceptor$notifySuccess$2$1", "reslut", "adLinkInfo", "adUnitState", "$this$withLock_u24default$iv", "data", "response", "subDisplayPoint", "$i$f$withLock", "$i$a$-withLock$default-AdRequestBaseInterceptor$notifySuccess$2", "$i$a$-let-AdRequestBaseInterceptor$notifySuccess$2$1", "reslut", "adLinkInfo", "adUnitState", "$this$withLock_u24default$iv", "data", "response", "subDisplayPoint", "$i$f$withLock", "$i$a$-withLock$default-AdRequestBaseInterceptor$notifySuccess$2", "$i$a$-let-AdRequestBaseInterceptor$notifySuccess$2$1", "reslut", "adLinkInfo", "adUnitState", "$this$withLock_u24default$iv", "data", "response", "$i$f$withLock", "$i$a$-withLock$default-AdRequestBaseInterceptor$notifySuccess$2"}, nl = {455, 378, 392, 399, TTAdConstant.AD_ID_IS_NULL_CODE, TTAdConstant.IMAGE_URL_CODE}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1"}, v = 2)
    public static final class C05811 extends ContinuationImpl {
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
        int label;
        /* synthetic */ Object result;

        public C05811(Continuation<? super C05811> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdRequestBaseInterceptor.this.notifySuccess(null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logRequestAdUnit(SubSlotState subSlotState) {
        String string = "endRequestAdUnit ----------- state start ---------\nsubDisplayPointId=" + subSlotState.getSubSlot().getSubSlotId() + "  subDisplaySate=" + subSlotState.getLoadState() + " \n";
        for (AdUnitState adUnitState : subSlotState.getAdUnitList()) {
            StringBuilder sbS = ij6.s(string, "adUnitId=");
            sbS.append(adUnitState.getAdUnitId());
            sbS.append(" adUnitState=");
            sbS.append(adUnitState.getLoadState());
            sbS.append(" \n");
            string = sbS.toString();
        }
        String strConcat = string.concat("----------- state end ---------");
        Logger.Companion companion = Logger.INSTANCE;
        String str = this.TAG;
        if (AdSdkCoreKt.getDebugLog()) {
            Log.i(jl5.h("CmsAdSdk_", str), " thread: " + Thread.currentThread().getName() + ' ' + strConcat);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object notifyFail(AdLinkInfo adLinkInfo, AdUnitState adUnitState, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Mutex mutex;
        AdLinkInfo adLinkInfo2;
        AdUnitState adUnitState2;
        int i2;
        Mutex mutex2;
        int i3;
        AdLinkInfo adLinkInfo3;
        AdUnitState adUnitState3;
        SubDisplayPointLifecycle subDisplayPointLifecycle;
        SubDisplayPointLifecycle subDisplayPointLifecycle2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i5 = anonymousClass1.label;
        try {
            if (i5 == 0) {
                b.b(obj);
                mutex = this.mutex;
                adLinkInfo2 = adLinkInfo;
                anonymousClass1.L$0 = adLinkInfo2;
                anonymousClass1.L$1 = adUnitState;
                anonymousClass1.L$2 = mutex;
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                if (mutex.a(anonymousClass1) != coroutine_suspended) {
                    adUnitState2 = adUnitState;
                    i2 = 0;
                }
                return coroutine_suspended;
            }
            if (i5 != 1) {
                if (i5 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = (Mutex) anonymousClass1.L$2;
                adUnitState3 = (AdUnitState) anonymousClass1.L$1;
                adLinkInfo3 = (AdLinkInfo) anonymousClass1.L$0;
                try {
                    b.b(obj);
                    adUnitState2 = adUnitState3;
                    adLinkInfo2 = adLinkInfo3;
                    AdSdkCore.INSTANCE.getAdRequestManager().scheduleAdUnitRetry(adLinkInfo2, adUnitState2.getUnitConfig());
                    Unit unit = Unit.a;
                    mutex2.b(null);
                    return Unit.a;
                } catch (Throwable th) {
                    th = th;
                    mutex2.b(null);
                    throw th;
                }
            }
            int i6 = anonymousClass1.I$0;
            Mutex mutex3 = (Mutex) anonymousClass1.L$2;
            AdUnitState adUnitState4 = (AdUnitState) anonymousClass1.L$1;
            AdLinkInfo adLinkInfo4 = (AdLinkInfo) anonymousClass1.L$0;
            b.b(obj);
            mutex = mutex3;
            adUnitState2 = adUnitState4;
            i2 = i6;
            adLinkInfo2 = adLinkInfo4;
            SubSlotState subSlotState = adLinkInfo2.getSubSlotState();
            if (subSlotState != null) {
                Const.LoadType loadType = Const.LoadType.FAIL;
                adUnitState2.setLoadState(loadType);
                AdError adErrorCreate = AdError.INSTANCE.create(Const.ErrorType.LOAD_TOTAL_FAIL);
                if (subSlotState.isAdUnitAllLoadFail()) {
                    subSlotState.setLoadState(loadType);
                    if (!this.notifySuccess && !this.notifyFail) {
                        this.notifyFail = true;
                        SubSlotState subSlotState2 = adLinkInfo2.getSubSlotState();
                        if (subSlotState2 != null && (subDisplayPointLifecycle2 = subSlotState2.getSubDisplayPointLifecycle()) != null) {
                            SubDisplayPointLifecycle.endRequestSubDisplayPoint$default(subDisplayPointLifecycle2, System.currentTimeMillis(), false, adErrorCreate, null, null, null, 56, null);
                        }
                    }
                }
                SubSlotState subSlotState3 = adLinkInfo2.getSubSlotState();
                if (subSlotState3 == null || (subDisplayPointLifecycle = subSlotState3.getSubDisplayPointLifecycle()) == null) {
                    i3 = i2;
                } else {
                    i3 = i2;
                    SubDisplayPointLifecycle.endRequestSubDisplayPointForEndPoint$default(subDisplayPointLifecycle, System.currentTimeMillis(), false, adErrorCreate, null, adUnitState2, null, false, 104, null);
                }
                SubSlotAdStatusManager subSlotAdStatusManager = SubSlotAdStatusManager.INSTANCE;
                String subSlotId = adLinkInfo2.getSubSlotId();
                anonymousClass1.L$0 = adLinkInfo2;
                anonymousClass1.L$1 = adUnitState2;
                anonymousClass1.L$2 = mutex;
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(subSlotState);
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(adErrorCreate);
                anonymousClass1.I$0 = i3;
                anonymousClass1.I$1 = 0;
                anonymousClass1.I$2 = 0;
                anonymousClass1.label = 2;
                if (subSlotAdStatusManager.removeSubSlotIdStatus(subSlotId, anonymousClass1) != coroutine_suspended) {
                    mutex2 = mutex;
                    adLinkInfo3 = adLinkInfo2;
                    adUnitState3 = adUnitState2;
                    adUnitState2 = adUnitState3;
                    adLinkInfo2 = adLinkInfo3;
                }
                return coroutine_suspended;
            }
            mutex2 = mutex;
            AdSdkCore.INSTANCE.getAdRequestManager().scheduleAdUnitRetry(adLinkInfo2, adUnitState2.getUnitConfig());
            Unit unit2 = Unit.a;
            mutex2.b(null);
            return Unit.a;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.b(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x032c A[Catch: all -> 0x0076, TryCatch #3 {all -> 0x0076, blocks: (B:18:0x0071, B:84:0x02aa, B:86:0x02b0, B:88:0x02b6, B:91:0x02d5, B:93:0x02df, B:95:0x030b, B:97:0x0315, B:98:0x0326, B:100:0x032c, B:103:0x0334), top: B:119:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:101:0x0331  */
    /* JADX WARN: Code duplicated, block: B:103:0x0334 A[Catch: all -> 0x0076, TRY_LEAVE, TryCatch #3 {all -> 0x0076, blocks: (B:18:0x0071, B:84:0x02aa, B:86:0x02b0, B:88:0x02b6, B:91:0x02d5, B:93:0x02df, B:95:0x030b, B:97:0x0315, B:98:0x0326, B:100:0x032c, B:103:0x0334), top: B:119:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0152 A[Catch: all -> 0x0157, TryCatch #4 {all -> 0x0157, blocks: (B:42:0x0147, B:44:0x0152, B:48:0x015c), top: B:121:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x015b  */
    /* JADX WARN: Code duplicated, block: B:51:0x017a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0185 A[Catch: all -> 0x00e1, TryCatch #0 {all -> 0x00e1, blocks: (B:29:0x00d8, B:66:0x01ef, B:68:0x01f5, B:70:0x01fb, B:35:0x00fc, B:52:0x0181, B:54:0x0185, B:56:0x018e, B:58:0x01aa, B:60:0x01b0, B:62:0x01bc, B:72:0x0213, B:57:0x01a0), top: B:114:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:57:0x01a0 A[Catch: all -> 0x00e1, TryCatch #0 {all -> 0x00e1, blocks: (B:29:0x00d8, B:66:0x01ef, B:68:0x01f5, B:70:0x01fb, B:35:0x00fc, B:52:0x0181, B:54:0x0185, B:56:0x018e, B:58:0x01aa, B:60:0x01b0, B:62:0x01bc, B:72:0x0213, B:57:0x01a0), top: B:114:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01b0 A[Catch: all -> 0x00e1, TryCatch #0 {all -> 0x00e1, blocks: (B:29:0x00d8, B:66:0x01ef, B:68:0x01f5, B:70:0x01fb, B:35:0x00fc, B:52:0x0181, B:54:0x0185, B:56:0x018e, B:58:0x01aa, B:60:0x01b0, B:62:0x01bc, B:72:0x0213, B:57:0x01a0), top: B:114:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01bc A[Catch: all -> 0x00e1, TryCatch #0 {all -> 0x00e1, blocks: (B:29:0x00d8, B:66:0x01ef, B:68:0x01f5, B:70:0x01fb, B:35:0x00fc, B:52:0x0181, B:54:0x0185, B:56:0x018e, B:58:0x01aa, B:60:0x01b0, B:62:0x01bc, B:72:0x0213, B:57:0x01a0), top: B:114:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:65:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f5 A[Catch: all -> 0x00e1, TryCatch #0 {all -> 0x00e1, blocks: (B:29:0x00d8, B:66:0x01ef, B:68:0x01f5, B:70:0x01fb, B:35:0x00fc, B:52:0x0181, B:54:0x0185, B:56:0x018e, B:58:0x01aa, B:60:0x01b0, B:62:0x01bc, B:72:0x0213, B:57:0x01a0), top: B:114:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0213 A[Catch: all -> 0x00e1, TRY_LEAVE, TryCatch #0 {all -> 0x00e1, blocks: (B:29:0x00d8, B:66:0x01ef, B:68:0x01f5, B:70:0x01fb, B:35:0x00fc, B:52:0x0181, B:54:0x0185, B:56:0x018e, B:58:0x01aa, B:60:0x01b0, B:62:0x01bc, B:72:0x0213, B:57:0x01a0), top: B:114:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0249  */
    /* JADX WARN: Code duplicated, block: B:78:0x0260 A[Catch: all -> 0x00b5, TRY_LEAVE, TryCatch #1 {all -> 0x00b5, blocks: (B:24:0x009d, B:76:0x0256, B:78:0x0260), top: B:115:0x009d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:81:0x028d  */
    /* JADX WARN: Code duplicated, block: B:83:0x029d  */
    /* JADX WARN: Code duplicated, block: B:86:0x02b0 A[Catch: all -> 0x0076, TryCatch #3 {all -> 0x0076, blocks: (B:18:0x0071, B:84:0x02aa, B:86:0x02b0, B:88:0x02b6, B:91:0x02d5, B:93:0x02df, B:95:0x030b, B:97:0x0315, B:98:0x0326, B:100:0x032c, B:103:0x0334), top: B:119:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:93:0x02df A[Catch: all -> 0x0076, TryCatch #3 {all -> 0x0076, blocks: (B:18:0x0071, B:84:0x02aa, B:86:0x02b0, B:88:0x02b6, B:91:0x02d5, B:93:0x02df, B:95:0x030b, B:97:0x0315, B:98:0x0326, B:100:0x032c, B:103:0x0334), top: B:119:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x030b A[Catch: all -> 0x0076, TryCatch #3 {all -> 0x0076, blocks: (B:18:0x0071, B:84:0x02aa, B:86:0x02b0, B:88:0x02b6, B:91:0x02d5, B:93:0x02df, B:95:0x030b, B:97:0x0315, B:98:0x0326, B:100:0x032c, B:103:0x0334), top: B:119:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0314  */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0368, code lost:
    
        if (r0.removeSubSlotIdStatus(r2, r5) == r6) goto L105;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x02df, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object notifySuccess(com.cms.ad.sdk.strategy.CoroutineResult<? extends java.lang.Object> r29, com.cms.ad.sdk.request.AdLinkInfo r30, com.cms.ad.sdk.request.AdUnitState r31, kotlin.coroutines.Continuation<? super kotlin.Unit> r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 910
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.interceptor.AdRequestBaseInterceptor.notifySuccess(com.cms.ad.sdk.strategy.CoroutineResult, com.cms.ad.sdk.request.AdLinkInfo, com.cms.ad.sdk.request.AdUnitState, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startLoad$lambda$0(AdRequestBaseInterceptor adRequestBaseInterceptor, CoroutineResult coroutineResult, AdLinkInfo adLinkInfo, AdUnitState adUnitState) {
        coroutineResult.getClass();
        adLinkInfo.getClass();
        adUnitState.getClass();
        if (coroutineResult.isSuccess()) {
            ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AdRequestBaseInterceptor$startLoad$1$1(adRequestBaseInterceptor, coroutineResult, adLinkInfo, adUnitState, null), 3);
        } else {
            ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AdRequestBaseInterceptor$startLoad$1$2(adRequestBaseInterceptor, adLinkInfo, adUnitState, null), 3);
        }
        return Unit.a;
    }

    @NotNull
    public final List<AdUnitState> getNeedRequestAdUnit(@NotNull SubSlotState subSlotState) {
        subSlotState.getClass();
        List<AdUnitState> adUnitList = subSlotState.getAdUnitList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : adUnitList) {
            if (((AdUnitState) obj).getLoadState() != Const.LoadType.SUCCESS) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    public final void setTAG(@NotNull String str) {
        str.getClass();
        this.TAG = str;
    }

    public final void startLoad(@NotNull Context context, @NotNull AdLinkInfo adLinkInfo, @NotNull AdUnitState adUnitState) {
        context.getClass();
        adLinkInfo.getClass();
        adUnitState.getClass();
        AdRequestBaseInterceptorKt.startLoadAdUnit(context, adLinkInfo, adUnitState, new fe(this, 0));
    }
}
