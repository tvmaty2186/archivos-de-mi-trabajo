package androidx.compose.runtime;

import defpackage.abc;
import defpackage.am1;
import defpackage.an6;
import defpackage.dp7;
import defpackage.j2b;
import defpackage.kv9;
import defpackage.ll4;
import defpackage.m55;
import defpackage.mp7;
import defpackage.nl4;
import defpackage.or1;
import defpackage.px8;
import defpackage.u44;
import defpackage.ur6;
import defpackage.vo9;
import defpackage.wo9;
import defpackage.ws1;
import defpackage.wt5;
import defpackage.xh5;
import defpackage.xz0;
import defpackage.zz0;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2", f = "Recomposer.kt", i = {0, 0}, l = {1054}, m = "invokeSuspend", n = {"callingJob", "unregisterApplyObserver"}, s = {"L$0", "L$1"})
final class Recomposer$recompositionRunner$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ u44 $block;
    final /* synthetic */ an6 $parentFrameClock;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ l this$0;

    /* JADX INFO: renamed from: androidx.compose.runtime.Recomposer$recompositionRunner$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2$3", f = "Recomposer.kt", i = {}, l = {1055}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ u44 $block;
        final /* synthetic */ an6 $parentFrameClock;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(u44 u44Var, an6 an6Var, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$block = u44Var;
            this.$parentFrameClock = an6Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$block, this.$parentFrameClock, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                ws1 ws1Var = (ws1) this.L$0;
                u44 u44Var = this.$block;
                an6 an6Var = this.$parentFrameClock;
                this.label = 1;
                if (u44Var.invoke(ws1Var, an6Var, this) == coroutine_suspended) {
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
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recomposer$recompositionRunner$2(l lVar, u44 u44Var, an6 an6Var, Continuation<? super Recomposer$recompositionRunner$2> continuation) {
        super(2, continuation);
        this.this$0 = lVar;
        this.$block = u44Var;
        this.$parentFrameClock = an6Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        Recomposer$recompositionRunner$2 recomposer$recompositionRunner$2 = new Recomposer$recompositionRunner$2(this.this$0, this.$block, this.$parentFrameClock, continuation);
        recomposer$recompositionRunner$2.L$0 = obj;
        return recomposer$recompositionRunner$2;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
        return ((Recomposer$recompositionRunner$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0114 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0118 A[Catch: all -> 0x011b, TryCatch #5 {all -> 0x011b, blocks: (B:53:0x0114, B:55:0x0118, B:58:0x011d), top: B:100:0x0114 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x013e A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:69:0x013a, B:71:0x013e, B:74:0x0143), top: B:92:0x013a }] */
    /* JADX WARN: Code duplicated, block: B:92:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        xh5 xh5VarF;
        f0 f0Var;
        mp7 mp7Var;
        mp7 mp7Var2;
        vo9 vo9Var;
        List listW;
        l lVar;
        l lVar2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vo9Var = (vo9) this.L$1;
            xh5VarF = (xh5) this.L$0;
            try {
                kotlin.b.b(obj);
                vo9Var.a();
                lVar2 = this.this$0;
                synchronized (lVar2.b) {
                    try {
                        if (lVar2.c == xh5VarF) {
                            lVar2.c = null;
                        }
                        lVar2.t();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                f0 f0Var2 = l.u;
                ll4.l(this.this$0.t);
                return Unit.a;
            } catch (Throwable th2) {
                th = th2;
                vo9Var.a();
                lVar = this.this$0;
                synchronized (lVar.b) {
                    try {
                        if (lVar.c == xh5VarF) {
                            lVar.c = null;
                        }
                        lVar.t();
                        f0 f0Var3 = l.u;
                        ll4.l(this.this$0.t);
                        throw th;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
        kotlin.b.b(obj);
        xh5VarF = kotlinx.coroutines.c.f(((ws1) this.L$0).getB());
        l lVar3 = this.this$0;
        synchronized (lVar3.b) {
            Throwable th4 = lVar3.d;
            if (th4 != null) {
                throw th4;
            }
            if (((Recomposer$State) lVar3.q.getValue()).compareTo(Recomposer$State.ShuttingDown) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (lVar3.c != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            lVar3.c = xh5VarF;
            lVar3.t();
        }
        final l lVar4 = this.this$0;
        Function2<Set<? extends Object>, wo9, Unit> function2 = new Function2<Set<? extends Object>, wo9, Unit>() { // from class: androidx.compose.runtime.Recomposer$recompositionRunner$2$unregisterApplyObserver$1
            {
                super(2);
            }

            /* JADX WARN: Code duplicated, block: B:27:0x0072 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:28:0x0074 A[Catch: all -> 0x0067, LOOP:0: B:11:0x002f->B:28:0x0074, LOOP_END, TryCatch #0 {all -> 0x0067, blocks: (B:4:0x0009, B:6:0x0019, B:8:0x0020, B:11:0x002f, B:13:0x003f, B:15:0x004b, B:17:0x0054, B:19:0x005d, B:24:0x0069, B:25:0x006c, B:28:0x0074, B:38:0x0099, B:29:0x0077, B:30:0x007d, B:32:0x0083, B:34:0x008b, B:37:0x0095), top: B:47:0x0009 }] */
            /* JADX WARN: Code duplicated, block: B:50:0x0099 A[EDGE_INSN: B:50:0x0099->B:38:0x0099 BREAK  A[LOOP:0: B:11:0x002f->B:28:0x0074], SYNTHETIC] */
            public final void invoke(@NotNull Set<? extends Object> set, @NotNull wo9 wo9Var) {
                xz0 xz0VarT;
                l lVar5 = lVar4;
                synchronized (lVar5.b) {
                    try {
                        if (((Recomposer$State) lVar5.q.getValue()).compareTo(Recomposer$State.Idle) >= 0) {
                            ur6 ur6Var = lVar5.g;
                            if (set instanceof androidx.compose.runtime.collection.a) {
                                androidx.collection.b bVar = ((androidx.compose.runtime.collection.a) set).a;
                                Object[] objArr = bVar.b;
                                long[] jArr = bVar.a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i3 = 0;
                                    while (true) {
                                        long j = jArr[i3];
                                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                            if (i3 != length) {
                                                break;
                                                break;
                                            }
                                            i3++;
                                        } else {
                                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                                            for (int i5 = 0; i5 < i4; i5++) {
                                                if ((255 & j) < 128) {
                                                    Object obj2 = objArr[(i3 << 3) + i5];
                                                    if (!(obj2 instanceof kv9) || ((kv9) obj2).m822isReadInh_f27i8$runtime_release(1)) {
                                                        ur6Var.d(obj2);
                                                    }
                                                }
                                                j >>= 8;
                                            }
                                            if (i4 != 8) {
                                                break;
                                            } else if (i3 != length) {
                                                break;
                                            } else {
                                                i3++;
                                            }
                                        }
                                    }
                                }
                            } else {
                                for (Object obj3 : set) {
                                    if (!(obj3 instanceof kv9) || ((kv9) obj3).m822isReadInh_f27i8$runtime_release(1)) {
                                        ur6Var.d(obj3);
                                    }
                                }
                            }
                            xz0VarT = lVar5.t();
                        } else {
                            xz0VarT = null;
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                if (xz0VarT != null) {
                    px8 px8Var = Result.Companion;
                    ((zz0) xz0VarT).resumeWith(Result.m806constructorimpl(Unit.a));
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                invoke((Set<? extends Object>) obj2, (wo9) obj3);
                return Unit.a;
            }
        };
        androidx.compose.runtime.snapshots.c.f(androidx.compose.runtime.snapshots.c.a);
        synchronized (androidx.compose.runtime.snapshots.c.c) {
            androidx.compose.runtime.snapshots.c.f122h = CollectionsKt.c0(androidx.compose.runtime.snapshots.c.f122h, function2);
            Unit unit = Unit.a;
        }
        vo9 vo9Var2 = new vo9(function2);
        f0 f0Var4 = l.u;
        nl4 nl4Var = this.this$0.t;
        do {
            f0Var = l.u;
            mp7Var = (mp7) f0Var.getValue();
            ll4 ll4Var = ll4.b;
            dp7 dp7Var = mp7Var.d;
            if (dp7Var.containsKey(nl4Var)) {
                mp7Var2 = mp7Var;
            } else if (mp7Var.isEmpty()) {
                mp7Var2 = new mp7(nl4Var, nl4Var, dp7Var.k(nl4Var, new wt5(ll4Var, ll4Var)));
            } else {
                Object obj2 = mp7Var.c;
                Object obj3 = dp7Var.get(obj2);
                obj3.getClass();
                mp7Var2 = new mp7(mp7Var.b, nl4Var, dp7Var.k(obj2, new wt5(((wt5) obj3).a, nl4Var)).k(nl4Var, new wt5(obj2, ll4Var)));
            }
            if (mp7Var == mp7Var2) {
                break;
            }
        } while (!f0Var.i(mp7Var, mp7Var2));
        try {
            l lVar5 = this.this$0;
            synchronized (lVar5.b) {
                listW = lVar5.w();
            }
            int size = listW.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((am1) ((or1) listW.get(i3))).p();
            }
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$block, this.$parentFrameClock, null);
            this.L$0 = xh5VarF;
            this.L$1 = vo9Var2;
            this.label = 1;
            if (abc.v(anonymousClass3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            vo9Var = vo9Var2;
            vo9Var.a();
            lVar2 = this.this$0;
            synchronized (lVar2.b) {
                if (lVar2.c == xh5VarF) {
                    lVar2.c = null;
                }
                lVar2.t();
                f0 f0Var5 = l.u;
                ll4.l(this.this$0.t);
                return Unit.a;
            }
        } catch (Throwable th5) {
            th = th5;
            vo9Var = vo9Var2;
            vo9Var.a();
            lVar = this.this$0;
            synchronized (lVar.b) {
                if (lVar.c == xh5VarF) {
                    lVar.c = null;
                }
                lVar.t();
            }
            f0 f0Var6 = l.u;
            ll4.l(this.this$0.t);
            throw th;
        }
    }
}
