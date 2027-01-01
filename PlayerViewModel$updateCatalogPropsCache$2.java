package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.player.bean.CatalogPropItem;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import defpackage.hya;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ws1;
import defpackage.yt9;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$updateCatalogPropsCache$2", f = "PlayerViewModel.kt", i = {1, 1}, l = {1504, 1517}, m = "invokeSuspend", n = {"response", "props"}, nl = {1505, 1522}, s = {"L$0", "L$1"}, v = 2)
final class PlayerViewModel$updateCatalogPropsCache$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ h this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.view.PlayerViewModel$updateCatalogPropsCache$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$updateCatalogPropsCache$2$1", f = "PlayerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bookId;
        final /* synthetic */ List<CatalogPropItem> $props;
        int label;
        final /* synthetic */ h this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(h hVar, String str, List<CatalogPropItem> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = hVar;
            this.$bookId = str;
            this.$props = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$bookId, this.$props, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            PlayletEntity playletEntity = this.this$0.E;
            if (Intrinsics.b(playletEntity != null ? playletEntity.getBook_id() : null, this.$bookId)) {
                h hVar = this.this$0;
                List<CatalogPropItem> list = this.$props;
                yt9 yt9Var = hVar.y0;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                hVar.o0 = list;
                hVar.i0.setValue(list);
                List<CatalogPropItem> list2 = hVar.o0;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (CatalogPropItem catalogPropItem : list2) {
                        if (catalogPropItem.getType() == 1 && catalogPropItem.getStatus() == 2 && catalogPropItem.getRemaining_seconds() > 0) {
                            hVar.y0 = ki1.C(hya.L(hVar), null, null, new PlayerViewModel$startCatalogPropsCountDown$3(hVar, null), 3);
                            break;
                        }
                    }
                }
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerViewModel$updateCatalogPropsCache$2(h hVar, String str, Continuation<? super PlayerViewModel$updateCatalogPropsCache$2> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$bookId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$updateCatalogPropsCache$2(this.this$0, this.$bookId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$updateCatalogPropsCache$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ab, code lost:
    
        if (defpackage.ki1.S(r3, r5, r8) == r0) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L26
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1c
            java.lang.Object r0 = r8.L$1
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r8 = r8.L$0
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            kotlin.b.b(r9)
            goto Lae
        L1c:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            return r4
        L22:
            kotlin.b.b(r9)
            goto L3b
        L26:
            kotlin.b.b(r9)
            com.newleaf.app.android.victor.player.view.h r9 = r8.this$0
            n3b r9 = com.newleaf.app.android.victor.player.view.h.n(r9)
            java.lang.String r1 = r8.$bookId
            r8.label = r3
            java.lang.Object r9 = r9.c2(r1, r8)
            if (r9 != r0) goto L3b
            goto Lad
        L3b:
            com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9
            com.newleaf.app.android.victor.player.view.h r1 = r8.this$0
            com.newleaf.app.android.victor.player.bean.PlayletEntity r1 = r1.E
            if (r1 == 0) goto L48
            java.lang.String r1 = r1.getBook_id()
            goto L49
        L48:
            r1 = r4
        L49:
            java.lang.String r3 = r8.$bookId
            boolean r1 = kotlin.jvm.internal.Intrinsics.b(r1, r3)
            if (r1 != 0) goto L54
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L54:
            boolean r1 = r9.isResponceOk()
            if (r1 != 0) goto L7c
            int r9 = r9.code
            java.lang.String r8 = r8.$bookId
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "lottery-incentive/props fail,code="
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r9 = ",bookId="
            r0.append(r9)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            java.lang.String r9 = "PlayDate"
            defpackage.rv.C(r9, r8)
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L7c:
            T r1 = r9.data
            com.newleaf.app.android.victor.player.bean.CatalogPropsResponse r1 = (com.newleaf.app.android.victor.player.bean.CatalogPropsResponse) r1
            if (r1 == 0) goto L87
            java.util.List r1 = r1.getItems()
            goto L88
        L87:
            r1 = r4
        L88:
            if (r1 != 0) goto L8c
            kotlin.collections.EmptyList r1 = kotlin.collections.EmptyList.INSTANCE
        L8c:
            pa2 r3 = defpackage.ow2.a
            yg4 r3 = defpackage.b46.a
            com.newleaf.app.android.victor.player.view.PlayerViewModel$updateCatalogPropsCache$2$1 r5 = new com.newleaf.app.android.victor.player.view.PlayerViewModel$updateCatalogPropsCache$2$1
            com.newleaf.app.android.victor.player.view.h r6 = r8.this$0
            java.lang.String r7 = r8.$bookId
            r5.<init>(r6, r7, r1, r4)
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$0 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r8.L$1 = r9
            r8.label = r2
            java.lang.Object r8 = defpackage.ki1.S(r3, r5, r8)
            if (r8 != r0) goto Lae
        Lad:
            return r0
        Lae:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.view.PlayerViewModel$updateCatalogPropsCache$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
