package com.newleaf.app.android.victor.marketing;

import android.app.Activity;
import android.os.SystemClock;
import com.newleaf.app.android.victor.marketing.bean.DiscountBundle;
import com.newleaf.app.android.victor.marketing.bean.DiscountSceneEntry;
import com.newleaf.app.android.victor.marketing.bean.LotteryBundle;
import com.newleaf.app.android.victor.marketing.bean.LotteryFloatingInfo;
import com.newleaf.app.android.victor.marketing.bean.LotterySceneEntry;
import com.newleaf.app.android.victor.marketing.bean.PopupBundle;
import com.newleaf.app.android.victor.marketing.bean.RetainBundle;
import com.newleaf.app.android.victor.marketing.bean.RetainSceneEntry;
import defpackage.a86;
import defpackage.e16;
import defpackage.eu0;
import defpackage.fu0;
import defpackage.j2b;
import defpackage.m55;
import defpackage.os6;
import defpackage.qhc;
import defpackage.ws1;
import defpackage.xxa;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.marketing.MarketingPopupBundleManager$request$3", f = "MarketingPopupBundleManager.kt", i = {1, 2, 2, 2}, l = {208, 209, 224}, m = "invokeSuspend", n = {"floatRevision", "resp", "data", "floatRevision"}, nl = {209, 210, 259}, s = {"J$0", "L$0", "L$1", "J$0"}, v = 2)
final class MarketingPopupBundleManager$request$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $clearsSubscribeBlock;
    final /* synthetic */ String $reason;
    final /* synthetic */ long $requestGeneration;
    final /* synthetic */ String $requestUid;
    long J$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.marketing.MarketingPopupBundleManager$request$3$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.marketing.MarketingPopupBundleManager$request$3$2", f = "MarketingPopupBundleManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $clearsSubscribeBlock;
        final /* synthetic */ PopupBundle $data;
        final /* synthetic */ long $floatRevision;
        final /* synthetic */ String $reason;
        final /* synthetic */ long $requestGeneration;
        final /* synthetic */ String $requestUid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(long j, String str, PopupBundle popupBundle, long j2, boolean z, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$requestGeneration = j;
            this.$requestUid = str;
            this.$data = popupBundle;
            this.$floatRevision = j2;
            this.$clearsSubscribeBlock = z;
            this.$reason = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$requestGeneration, this.$requestUid, this.$data, this.$floatRevision, this.$clearsSubscribeBlock, this.$reason, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<RetainSceneEntry> scene_list;
            List<DiscountSceneEntry> scene_list2;
            List<LotterySceneEntry> scene_list3;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            if (this.$requestGeneration != a.e || !Intrinsics.b(this.$requestUid, xxa.a.A())) {
                return Unit.a;
            }
            a.f = false;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            e16 e16Var = e16.a;
            LotteryFloatingInfo lotteryFloat = this.$data.getLotteryFloat();
            long j = this.$floatRevision;
            String str = this.$requestUid;
            str.getClass();
            e16.i();
            if (str.equals(e16.c) && j == e16.j) {
                Activity activity = os6.a.c;
                if (activity != null && !e16.b) {
                    e16Var.b(activity);
                }
                String floatUrl = lotteryFloat != null ? lotteryFloat.getFloatUrl() : null;
                if (floatUrl == null || StringsKt.V(floatUrl)) {
                    e16.d(false);
                } else {
                    e16Var.a(floatUrl, lotteryFloat != null ? lotteryFloat.getDrawId() : null, lotteryFloat != null ? lotteryFloat.getFloatWidth() : null, lotteryFloat != null ? lotteryFloat.getFloatHeight() : null);
                }
            }
            fu0 fu0Var = fu0.a;
            PopupBundle popupBundle = this.$data;
            popupBundle.getClass();
            HashSet hashSet = new HashSet();
            LotteryBundle lottery = popupBundle.getLottery();
            if (lottery != null && (scene_list3 = lottery.getScene_list()) != null) {
                Iterator<T> it = scene_list3.iterator();
                while (it.hasNext()) {
                    String config_id = ((LotterySceneEntry) it.next()).getConfig_id();
                    if (config_id != null) {
                        hashSet.add(config_id);
                    }
                }
            }
            DiscountBundle vip_discount = popupBundle.getVip_discount();
            if (vip_discount != null && (scene_list2 = vip_discount.getScene_list()) != null) {
                Iterator<T> it2 = scene_list2.iterator();
                while (it2.hasNext()) {
                    String config_id2 = ((DiscountSceneEntry) it2.next()).getConfig_id();
                    if (config_id2 != null) {
                        hashSet.add(config_id2);
                    }
                }
            }
            RetainBundle retain = popupBundle.getRetain();
            if (retain != null && (scene_list = retain.getScene_list()) != null) {
                Iterator<T> it3 = scene_list.iterator();
                while (it3.hasNext()) {
                    String config_id3 = ((RetainSceneEntry) it3.next()).getConfig_id();
                    if (config_id3 != null) {
                        hashSet.add(config_id3);
                    }
                }
            }
            synchronized (fu0Var) {
                try {
                    HashMap mapB = fu0.b();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : mapB.entrySet()) {
                        String str2 = (String) entry.getKey();
                        eu0 eu0Var = (eu0) entry.getValue();
                        if (!hashSet.contains(str2) && jCurrentTimeMillis - eu0Var.f > 2592000000L) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Set setKeySet = linkedHashMap.keySet();
                    if (!setKeySet.isEmpty()) {
                        Iterator it4 = setKeySet.iterator();
                        while (it4.hasNext()) {
                            mapB.remove((String) it4.next());
                        }
                        fu0.h();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            a.b = this.$data;
            a.c = this.$requestUid;
            a.d = Boxing.boxInt(this.$data.getPopup_bundle_switch());
            a.g = jElapsedRealtime;
            if (this.$clearsSubscribeBlock) {
                a.m = false;
            }
            a aVar = a.a;
            if (a.c()) {
                aVar.g(a.e());
            } else {
                aVar.i();
            }
            a.a();
            if (this.$data.getPopup_bundle_switch() == 0) {
                com.newleaf.app.android.victor.lottery.a.a.e();
            } else {
                HashMap map = a86.a;
                if (!map.isEmpty()) {
                    HashMap map2 = new HashMap(map);
                    map.clear();
                    for (Map.Entry entry2 : map2.entrySet()) {
                        Integer num = (Integer) entry2.getKey();
                        Integer num2 = (Integer) entry2.getValue();
                        num2.getClass();
                        int iIntValue = num2.intValue();
                        for (int i2 = 0; i2 < iIntValue; i2++) {
                            HashMap map3 = a86.a;
                            num.getClass();
                            a86.a(num.intValue());
                        }
                    }
                }
                qhc.a0();
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarketingPopupBundleManager$request$3(long j, String str, boolean z, String str2, Continuation<? super MarketingPopupBundleManager$request$3> continuation) {
        super(2, continuation);
        this.$requestGeneration = j;
        this.$requestUid = str;
        this.$clearsSubscribeBlock = z;
        this.$reason = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MarketingPopupBundleManager$request$3(this.$requestGeneration, this.$requestUid, this.$clearsSubscribeBlock, this.$reason, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MarketingPopupBundleManager$request$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a7, code lost:
    
        if (defpackage.ki1.S(r1, r4, r14) == r0) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.marketing.MarketingPopupBundleManager$request$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
