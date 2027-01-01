package com.moloco.sdk.internal.services.usertracker;

import defpackage.j2b;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.internal.services.usertracker.UserTrackerServiceImpl", f = "UserTrackerService.kt", i = {0, 0, 1}, l = {48, 29}, m = "clear", n = {"this", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
public final class g$a extends ContinuationImpl {
    public Object a;
    public Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ b d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g$a(b bVar, Continuation<? super g$a> continuation) {
        super(continuation);
        this.d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        b bVar;
        Mutex mutex;
        Mutex mutex2;
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        b bVar2 = this.d;
        bVar2.getClass();
        int i2 = this.e;
        if ((i2 & Integer.MIN_VALUE) != 0) {
            this.e = i2 - Integer.MIN_VALUE;
        } else {
            this = new g$a(bVar2, this);
        }
        Object obj2 = this.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.e;
        try {
            if (i3 == 0) {
                kotlin.b.b(obj2);
                kotlinx.coroutines.sync.a aVar = bVar2.c;
                this.a = bVar2;
                this.b = aVar;
                this.e = 1;
                if (aVar.a(this) != coroutine_suspended) {
                    bVar = bVar2;
                    mutex = aVar;
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = (Mutex) this.a;
                try {
                    kotlin.b.b(obj2);
                    Unit unit = Unit.a;
                    mutex2.b(null);
                    return unit;
                } catch (Throwable th) {
                    mutex = mutex2;
                    th = th;
                    mutex.b(null);
                    throw th;
                }
            }
            mutex = (Mutex) this.b;
            bVar = (b) this.a;
            kotlin.b.b(obj2);
            a aVar2 = bVar.b;
            this.a = mutex;
            this.b = null;
            this.e = 2;
            Object objB = aVar2.a.b("com.moloco.sdk.mref", this);
            if (objB != m55.getCOROUTINE_SUSPENDED()) {
                objB = Unit.a;
            }
            if (objB != coroutine_suspended) {
                mutex2 = mutex;
                Unit unit2 = Unit.a;
                mutex2.b(null);
                return unit2;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            mutex.b(null);
            throw th;
        }
    }
}
