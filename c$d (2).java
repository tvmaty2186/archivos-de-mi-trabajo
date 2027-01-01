package com.moloco.sdk.internal.publisher.nativead.parser;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.internal.publisher.nativead.model.e;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c;
import defpackage.dd1;
import defpackage.hya;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt$prepareNativeAssets$preparedRequiredAssets$1", f = "PrepareNativeAssets.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
public final class c$d extends SuspendLambda implements Function2<ws1, Continuation<? super List<? extends Pair<? extends e, ? extends m0>>>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ List<e> c;
    public final /* synthetic */ Lazy d;
    public final /* synthetic */ long e;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt$prepareNativeAssets$preparedRequiredAssets$1$1$1", f = "PrepareNativeAssets.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<ws1, Continuation<? super Pair<? extends e, ? extends m0>>, Object> {
        public int a;
        public final /* synthetic */ e b;
        public final /* synthetic */ Lazy c;
        public final /* synthetic */ long d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e eVar, Lazy lazy, long j, Continuation<? super a> continuation) {
            super(2, continuation);
            this.b = eVar;
            this.c = lazy;
            this.d = j;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Pair<? extends e, m0>> continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.b, this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws b {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                e eVar = this.b;
                Lazy lazy = this.c;
                long j = this.d;
                this.a = 1;
                obj = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.h(eVar, lazy, j, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            n0 n0Var = (n0) obj;
            if (n0Var instanceof m0) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "PrepareNativeAssets", "Successfully prepared native asset: " + this.b.a, null, false, 12, null);
                return new Pair(this.b, n0Var);
            }
            if (!(n0Var instanceof l0)) {
                l2c.g();
                return null;
            }
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "PrepareNativeAssets", "Failed to prepare required native asset: " + this.b.a, null, false, 12, null);
            throw new b(this.b.a, (c) ((l0) n0Var).a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c$d(List<? extends e> list, Lazy lazy, long j, Continuation<? super c$d> continuation) {
        super(2, continuation);
        this.c = list;
        this.d = lazy;
        this.e = j;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super List<? extends Pair<? extends e, m0>>> continuation) {
        return ((c$d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        c$d c_d = new c$d(this.c, this.d, this.e, continuation);
        c_d.b = obj;
        return c_d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        ws1 ws1Var = (ws1) this.b;
        List<e> list = this.c;
        Lazy lazy = this.d;
        long j = this.e;
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ki1.g(ws1Var, null, null, new a((e) it.next(), lazy, j, null), 3));
        }
        this.a = 1;
        Object objL = hya.l(arrayList, this);
        return objL == coroutine_suspended ? coroutine_suspended : objL;
    }
}
