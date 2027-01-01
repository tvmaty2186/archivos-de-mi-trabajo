package com.newleaf.app.android.victor.common;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.dialog.bean.PopConfig;
import com.newleaf.app.android.victor.dialog.bean.PopData;
import com.newleaf.app.android.victor.dialog.bean.PopScene;
import com.newleaf.app.android.victor.dialog.bean.PopType;
import com.newleaf.app.android.victor.hall.TabType;
import defpackage.gd7;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.m55;
import defpackage.nk2;
import defpackage.o38;
import defpackage.ob1;
import defpackage.qk2;
import defpackage.ws1;
import defpackage.yt9;
import defpackage.zy5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.common.PopConfigManager$getPopConfig$2", f = "PopConfigManager.kt", i = {1}, l = {260, 262}, m = "invokeSuspend", n = {"resp"}, nl = {261, 276}, s = {"L$0"}, v = 2)
final class PopConfigManager$getPopConfig$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.PopConfigManager$getPopConfig$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.PopConfigManager$getPopConfig$2$2", f = "PopConfigManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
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
            boolean z;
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
                int i2 = 0;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        PopData popData = (PopData) it.next();
                        if (popData.getType() == PopType.WEB_CHRISTMAS.getType() && popData.getCondition() == PopScene.PAYWALL.getCondition()) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                e.d = z;
                yt9 yt9Var2 = e.a;
                e.a(lists);
                ArrayList arrayListR0 = CollectionsKt.r0(lists);
                arrayListR0.removeIf(new ob1(2, new gd7(15)));
                zy5 zy5Var = zy5.a;
                zy5.a.f("reelshort", "getPopConfig, handle config==>" + arrayListR0);
                e.b = arrayListR0;
                TabType tabType = nk2.b;
                if (tabType != null) {
                    switch (o38.$EnumSwitchMapping$0[tabType.ordinal()]) {
                        case 1:
                            ArrayList arrayListB = e.b();
                            if (arrayListB != null) {
                                int size = arrayListB.size();
                                while (i2 < size) {
                                    Object obj2 = arrayListB.get(i2);
                                    i2++;
                                    HashMap map = nk2.a;
                                    nk2.a(TabType.HOME).a((qk2) obj2);
                                }
                            }
                            break;
                        case 2:
                            ArrayList arrayListC = e.c();
                            if (arrayListC != null) {
                                int size2 = arrayListC.size();
                                while (i2 < size2) {
                                    Object obj3 = arrayListC.get(i2);
                                    i2++;
                                    HashMap map2 = nk2.a;
                                    nk2.a(TabType.FOR_YOU).a((qk2) obj3);
                                }
                            }
                            break;
                        case 3:
                            ArrayList arrayListE = e.e();
                            if (arrayListE != null) {
                                int size3 = arrayListE.size();
                                while (i2 < size3) {
                                    Object obj4 = arrayListE.get(i2);
                                    i2++;
                                    HashMap map3 = nk2.a;
                                    nk2.a(TabType.LIBRARY).a((qk2) obj4);
                                }
                            }
                            break;
                        case 4:
                            ArrayList arrayListI = e.i();
                            if (arrayListI != null) {
                                int size4 = arrayListI.size();
                                while (i2 < size4) {
                                    Object obj5 = arrayListI.get(i2);
                                    i2++;
                                    HashMap map4 = nk2.a;
                                    nk2.a(TabType.PROFILE).a((qk2) obj5);
                                }
                            }
                            break;
                        case 5:
                            ArrayList arrayListM = e.m();
                            if (arrayListM != null) {
                                int size5 = arrayListM.size();
                                while (i2 < size5) {
                                    Object obj6 = arrayListM.get(i2);
                                    i2++;
                                    HashMap map5 = nk2.a;
                                    nk2.a(TabType.STORE).a((qk2) obj6);
                                }
                            }
                            break;
                        case 6:
                        case 7:
                            break;
                        case 8:
                            ArrayList arrayListG = e.g();
                            if (arrayListG != null) {
                                int size6 = arrayListG.size();
                                while (i2 < size6) {
                                    Object obj7 = arrayListG.get(i2);
                                    i2++;
                                    HashMap map6 = nk2.a;
                                    nk2.a(TabType.PAYWALL).a((qk2) obj7);
                                }
                            }
                            break;
                        default:
                            l2c.g();
                            return null;
                    }
                }
            } else {
                zy5 zy5Var2 = zy5.a;
                zy5.a.e("reelshort", "getPopConfig, fail==>" + this.$resp);
            }
            return Unit.a;
        }
    }

    public PopConfigManager$getPopConfig$2(Continuation<? super PopConfigManager$getPopConfig$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PopConfigManager$getPopConfig$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PopConfigManager$getPopConfig$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
    
        if (defpackage.ki1.S(r1, r4, r5) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r5 = r5.L$0
            com.newleaf.app.android.victor.base.BaseResp r5 = (com.newleaf.app.android.victor.base.BaseResp) r5
            kotlin.b.b(r6)
            goto L4b
        L17:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r5)
            return r2
        L1d:
            kotlin.b.b(r6)
            goto L31
        L21:
            kotlin.b.b(r6)
            n3b r6 = defpackage.qp.c()
            r5.label = r4
            java.lang.Object r6 = r6.V0(r5)
            if (r6 != r0) goto L31
            goto L4a
        L31:
            com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.common.PopConfigManager$getPopConfig$2$2 r4 = new com.newleaf.app.android.victor.common.PopConfigManager$getPopConfig$2$2
            r4.<init>(r6, r2)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r5.L$0 = r6
            r5.label = r3
            java.lang.Object r5 = defpackage.ki1.S(r1, r4, r5)
            if (r5 != r0) goto L4b
        L4a:
            return r0
        L4b:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.common.PopConfigManager$getPopConfig$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
