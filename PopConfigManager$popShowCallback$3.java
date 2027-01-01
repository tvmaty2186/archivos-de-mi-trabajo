package com.newleaf.app.android.victor.common;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.dialog.bean.PopConfig;
import com.newleaf.app.android.victor.dialog.bean.PopData;
import com.newleaf.app.android.victor.dialog.bean.PopScene;
import com.newleaf.app.android.victor.dialog.bean.PopType;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.gd7;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ob1;
import defpackage.ws1;
import defpackage.yt9;
import defpackage.zy5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.PopConfigManager$popShowCallback$3", f = "PopConfigManager.kt", i = {1}, l = {289, 291}, m = "invokeSuspend", n = {"resp"}, nl = {290, Sdk.SDKError.Reason.AD_EXPIRED_VALUE}, s = {"L$0"}, v = 2)
final class PopConfigManager$popShowCallback$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $frequency;
    final /* synthetic */ int $popId;
    Object L$0;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.PopConfigManager$popShowCallback$3$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.PopConfigManager$popShowCallback$3$2", f = "PopConfigManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResp<PopConfig> $resp;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(BaseResp<PopConfig> baseResp, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$resp = baseResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$resp, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            if (this.$resp.isResponceOk()) {
                List<PopData> lists = this.$resp.data.getLists();
                if (lists == null) {
                    lists = EmptyList.INSTANCE;
                }
                yt9 yt9Var = e.a;
                List<PopData> list = lists;
                boolean z = false;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (PopData popData : list) {
                        if (popData.getType() == PopType.WEB_CHRISTMAS.getType() && popData.getCondition() == PopScene.PAYWALL.getCondition()) {
                            z = true;
                            break;
                        }
                    }
                }
                e.d = z;
                yt9 yt9Var2 = e.a;
                e.a(lists);
                ArrayList arrayListR0 = CollectionsKt.r0(lists);
                arrayListR0.removeIf(new ob1(3, new gd7(16)));
                zy5 zy5Var = zy5.a;
                zy5.a.f("reelshort", "popShowCallback, handle config==>" + arrayListR0);
                e.b = arrayListR0;
            } else {
                zy5 zy5Var2 = zy5.a;
                zy5.a.e("reelshort", "popShowCallback, fail==>" + this.$resp);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopConfigManager$popShowCallback$3(int i2, int i3, Continuation<? super PopConfigManager$popShowCallback$3> continuation) {
        super(2, continuation);
        this.$popId = i2;
        this.$frequency = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PopConfigManager$popShowCallback$3(this.$popId, this.$frequency, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PopConfigManager$popShowCallback$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
    
        if (defpackage.ki1.S(r1, r4, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r6 = r6.L$0
            com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
            kotlin.b.b(r7)
            goto L4f
        L17:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r2
        L1d:
            kotlin.b.b(r7)
            goto L35
        L21:
            kotlin.b.b(r7)
            n3b r7 = defpackage.qp.c()
            int r1 = r6.$popId
            int r5 = r6.$frequency
            r6.label = r4
            java.lang.Object r7 = r7.R0(r1, r5, r6)
            if (r7 != r0) goto L35
            goto L4e
        L35:
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.common.PopConfigManager$popShowCallback$3$2 r4 = new com.newleaf.app.android.victor.common.PopConfigManager$popShowCallback$3$2
            r4.<init>(r7, r2)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r6 = defpackage.ki1.S(r1, r4, r6)
            if (r6 != r0) goto L4f
        L4e:
            return r0
        L4f:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.common.PopConfigManager$popShowCallback$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
