package com.moloco.sdk.internal.publisher;

import android.net.Uri;
import com.moloco.sdk.internal.MolocoLogger;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.internal.publisher.InternalAdShowListenerImpl$onAdShowSuccess$2$1", f = "InternalAdShowListener.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
public final class B$b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ s d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B$b(b bVar, long j, s sVar, Continuation<? super B$b> continuation) {
        super(2, continuation);
        this.b = bVar;
        this.c = j;
        this.d = sVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((B$b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new B$b(this.b, this.c, this.d, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        B$b b$b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.a;
        if (i2 == 0) {
            kotlin.b.b(obj);
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar = this.b.c;
            long j = this.c;
            String str = this.d.a;
            this.a = 1;
            b$b = this;
            obj = ((com.moloco.sdk.internal.services.events.a) iVar).a(j, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.e.a, str, b$b);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            b$b = this;
        }
        String str2 = (String) obj;
        com.moloco.sdk.internal.t tVar = b$b.b.g;
        str2.getClass();
        try {
            Uri uri = Uri.parse(str2);
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f fVar = tVar.a;
            String string = uri.toString();
            string.getClass();
            fVar.a(string);
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "BUrlTrackerImpl", e.toString(), null, false, 12, null);
        }
        return Unit.a;
    }
}
