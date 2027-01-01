package com.moloco.sdk.internal.publisher.nativead.parser;

import com.moloco.sdk.internal.n0;
import com.moloco.sdk.internal.publisher.nativead.model.e;
import defpackage.dd1;
import defpackage.hya;
import defpackage.j2b;
import defpackage.ki1;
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
@DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt$prepareNativeAssets$preparedOptionalAssets$1", f = "PrepareNativeAssets.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
public final class c$c extends SuspendLambda implements Function2<ws1, Continuation<? super List<? extends Pair<? extends e, ? extends n0>>>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ List<e> c;
    public final /* synthetic */ Lazy d;
    public final /* synthetic */ long e;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.internal.publisher.nativead.parser.PrepareNativeAssetsKt$prepareNativeAssets$preparedOptionalAssets$1$1$1", f = "PrepareNativeAssets.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<ws1, Continuation<? super Pair<? extends e, ? extends n0>>, Object> {
        public Object a;
        public int b;
        public final /* synthetic */ e c;
        public final /* synthetic */ Lazy d;
        public final /* synthetic */ long e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e eVar, Lazy lazy, long j, Continuation<? super a> continuation) {
            super(2, continuation);
            this.c = eVar;
            this.d = lazy;
            this.e = j;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Pair<? extends e, ? extends n0>> continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.c, this.d, this.e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            e eVar;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.b;
            if (i2 == 0) {
                kotlin.b.b(obj);
                e eVar2 = this.c;
                Lazy lazy = this.d;
                long j = this.e;
                this.a = eVar2;
                this.b = 1;
                Object objH = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.h(eVar2, lazy, j, this);
                if (objH == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objH;
                eVar = eVar2;
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                eVar = (e) this.a;
                kotlin.b.b(obj);
            }
            return new Pair(eVar, obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c$c(List<? extends e> list, Lazy lazy, long j, Continuation<? super c$c> continuation) {
        super(2, continuation);
        this.c = list;
        this.d = lazy;
        this.e = j;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super List<? extends Pair<? extends e, ? extends n0>>> continuation) {
        return ((c$c) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        c$c c_c = new c$c(this.c, this.d, this.e, continuation);
        c_c.b = obj;
        return c_c;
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
