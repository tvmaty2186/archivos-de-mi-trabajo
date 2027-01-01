package kotlinx.coroutines.flow.internal;

import defpackage.abc;
import defpackage.b88;
import defpackage.e88;
import defpackage.g54;
import defpackage.gr3;
import defpackage.ij6;
import defpackage.ir3;
import defpackage.ks1;
import defpackage.m55;
import defpackage.r32;
import defpackage.ws1;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements g54 {
    public final CoroutineContext a;
    public final int b;
    public final BufferOverflow c;

    public a(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        this.a = coroutineContext;
        this.b = i2;
        this.c = bufferOverflow;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // defpackage.g54
    public final gr3 a(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        CoroutineContext coroutineContext2 = this.a;
        CoroutineContext coroutineContextPlus = coroutineContext.plus(coroutineContext2);
        BufferOverflow bufferOverflow2 = BufferOverflow.SUSPEND;
        BufferOverflow bufferOverflow3 = this.c;
        int i3 = this.b;
        if (bufferOverflow == bufferOverflow2) {
            if (i3 != -3) {
                if (i2 == -3) {
                    i2 = i3;
                } else if (i3 != -2) {
                    if (i2 == -2) {
                        i2 = i3;
                    } else {
                        i2 += i3;
                        if (i2 < 0) {
                            i2 = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            bufferOverflow = bufferOverflow3;
        }
        return (Intrinsics.b(coroutineContextPlus, coroutineContext2) && i2 == i3 && bufferOverflow == bufferOverflow3) ? this : c(coroutineContextPlus, i2, bufferOverflow);
    }

    public abstract Object b(e88 e88Var, Continuation continuation);

    public abstract a c(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow);

    @Override // defpackage.gr3
    public Object collect(ir3 ir3Var, Continuation continuation) {
        Object objV = abc.v(new ChannelFlow$collect$2(ir3Var, this, null), continuation);
        return objV == m55.getCOROUTINE_SUSPENDED() ? objV : Unit.a;
    }

    public gr3 f() {
        return null;
    }

    public b88 g(ws1 ws1Var) {
        int i2 = this.b;
        if (i2 == -3) {
            i2 = -2;
        }
        CoroutineStart coroutineStart = CoroutineStart.ATOMIC;
        ChannelFlow$collectToFun$1 channelFlow$collectToFun$1 = new ChannelFlow$collectToFun$1(this, null);
        b88 b88Var = new b88(ks1.b(ws1Var, this.a), r32.a(i2, 4, this.c));
        coroutineStart.invoke(channelFlow$collectToFun$1, b88Var, b88Var);
        return b88Var;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        CoroutineContext coroutineContext = this.a;
        if (coroutineContext != emptyCoroutineContext) {
            arrayList.add("context=" + coroutineContext);
        }
        int i2 = this.b;
        if (i2 != -3) {
            arrayList.add("capacity=" + i2);
        }
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        BufferOverflow bufferOverflow2 = this.c;
        if (bufferOverflow2 != bufferOverflow) {
            arrayList.add("onBufferOverflow=" + bufferOverflow2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        return ij6.i(']', CollectionsKt.U(arrayList, ", ", null, null, null, 62), sb);
    }
}
