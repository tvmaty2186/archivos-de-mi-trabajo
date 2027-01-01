package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import defpackage.av9;
import defpackage.dpa;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.x39;
import defpackage.zg9;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class w extends x {
    public final String a;
    public final androidx.compose.ui.graphics.painter.a b;
    public final String c;
    public final long d;
    public final zg9 e;
    public final long f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1780h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f1781i;
    public final long j;

    public w(String str, androidx.compose.ui.graphics.painter.a aVar, String str2, long j, zg9 zg9Var, long j2, boolean z, boolean z2, long j3, long j4) {
        zg9Var.getClass();
        this.a = str;
        this.b = aVar;
        this.c = str2;
        this.d = j;
        this.e = zg9Var;
        this.f = j2;
        this.g = z;
        this.f1780h = z2;
        this.f1781i = j3;
        this.j = j4;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.LifecycleAwareAdCountdownButtonKt$LifecycleAwareAdCountdownButton$1$1", f = "LifecycleAwareAdCountdownButton.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
    public final class a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ av9 b;
        public final /* synthetic */ av9 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(av9 av9Var, av9 av9Var2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.b = av9Var;
            this.c = av9Var2;
        }

        public static final dpa a(av9 av9Var) {
            return new dpa(((dpa) av9Var.getValue()).a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                x39 x39VarI = androidx.compose.runtime.e.i(new n(this.b, 1));
                com.moloco.sdk.internal.publisher.a0 a0Var = new com.moloco.sdk.internal.publisher.a0(this.c, 6);
                this.a = 1;
                Object objCollect = x39VarI.collect(new d0(a0Var), this);
                if (objCollect != m55.getCOROUTINE_SUSPENDED()) {
                    objCollect = Unit.a;
                }
                if (objCollect == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }
    }
}
