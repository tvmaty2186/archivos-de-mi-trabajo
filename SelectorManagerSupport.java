package io.ktor.network.selector;

import defpackage.c01;
import defpackage.ho3;
import defpackage.m55;
import defpackage.px8;
import defpackage.xz0;
import defpackage.zz0;
import java.io.IOException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.SelectorProvider;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lio/ktor/network/selector/SelectorManagerSupport;", "Lio/ktor/network/selector/SelectorManager;", "<init>", "()V", "ClosedSelectorCancellationException", "ktor-network"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SelectorManagerSupport implements SelectorManager {
    public final SelectorProvider a;
    public int b;
    public int c;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/network/selector/SelectorManagerSupport$ClosedSelectorCancellationException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "<init>", "()V", "ktor-network"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ClosedSelectorCancellationException extends CancellationException {
        public ClosedSelectorCancellationException() {
            super("Closed selector");
        }
    }

    public SelectorManagerSupport() {
        SelectorProvider selectorProviderProvider = SelectorProvider.provider();
        selectorProviderProvider.getClass();
        this.a = selectorProviderProvider;
    }

    public static void b(Selectable selectable, Throwable th) {
        selectable.getClass();
        InterestSuspensionsMap b = selectable.getB();
        SelectInterest.INSTANCE.getClass();
        for (SelectInterest selectInterest : SelectInterest.AllInterests) {
            b.getClass();
            selectInterest.getClass();
            InterestSuspensionsMap.a.getClass();
            xz0 xz0Var = (xz0) InterestSuspensionsMap.b[selectInterest.ordinal()].getAndSet(b, null);
            if (xz0Var != null) {
                px8 px8Var = Result.Companion;
                xz0Var.resumeWith(Result.m806constructorimpl(new Result.Failure(th)));
            }
        }
    }

    @Override // io.ktor.network.selector.SelectorManager
    public final Object C(Selectable selectable, SelectInterest selectInterest, ContinuationImpl continuationImpl) throws IOException {
        int i2 = selectable.get_interestedOps();
        int flag = selectInterest.getFlag();
        if (selectable.isClosed()) {
            ho3.h("Selectable is already closed");
            return null;
        }
        if ((i2 & flag) == 0) {
            throw new IllegalStateException(("Selectable is invalid state: " + i2 + ", " + flag).toString());
        }
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
        zz0Var.v();
        zz0Var.y(new Function1<Throwable, Unit>() { // from class: io.ktor.network.selector.SelectorManagerSupport$select$2$1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return Unit.a;
            }
        });
        InterestSuspensionsMap b = selectable.getB();
        b.getClass();
        InterestSuspensionsMap.a.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = InterestSuspensionsMap.b[selectInterest.ordinal()];
        while (!atomicReferenceFieldUpdater.compareAndSet(b, null, zz0Var)) {
            if (atomicReferenceFieldUpdater.get(b) != null) {
                throw new IllegalStateException(("Handler for " + selectInterest.name() + " is already registered").toString());
            }
        }
        if (!(zz0Var.t() instanceof c01)) {
            i(selectable);
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    public final void a(Selector selector, Selectable selectable) {
        selector.getClass();
        try {
            SelectableChannel channel = selectable.getChannel();
            SelectionKey selectionKeyKeyFor = channel.keyFor(selector);
            int i2 = selectable.get_interestedOps();
            if (selectionKeyKeyFor == null) {
                if (i2 != 0) {
                    channel.register(selector, i2, selectable);
                }
            } else if (selectionKeyKeyFor.interestOps() != i2) {
                selectionKeyKeyFor.interestOps(i2);
            }
            if (i2 != 0) {
                this.b++;
            }
        } catch (Throwable th) {
            SelectionKey selectionKeyKeyFor2 = selectable.getChannel().keyFor(selector);
            if (selectionKeyKeyFor2 != null) {
                selectionKeyKeyFor2.cancel();
            }
            b(selectable, th);
        }
    }

    public final void h(Set set, Set set2) {
        set.getClass();
        set2.getClass();
        int size = set.size();
        this.b = set2.size() - size;
        this.c = 0;
        if (size <= 0) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            SelectionKey selectionKey = (SelectionKey) it.next();
            selectionKey.getClass();
            try {
                int i2 = selectionKey.readyOps();
                int iInterestOps = selectionKey.interestOps();
                Object objAttachment = selectionKey.attachment();
                Selectable selectable = objAttachment instanceof Selectable ? (Selectable) objAttachment : null;
                if (selectable == null) {
                    selectionKey.cancel();
                    this.c++;
                } else {
                    InterestSuspensionsMap b = selectable.getB();
                    SelectInterest.INSTANCE.getClass();
                    int[] iArr = SelectInterest.flags;
                    int length = iArr.length;
                    for (int i3 = 0; i3 < length; i3++) {
                        if ((iArr[i3] & i2) != 0) {
                            b.getClass();
                            xz0 xz0Var = (xz0) InterestSuspensionsMap.b[i3].getAndSet(b, null);
                            if (xz0Var != null) {
                                px8 px8Var = Result.Companion;
                                xz0Var.resumeWith(Result.m806constructorimpl(Unit.a));
                            }
                        }
                    }
                    int i4 = (~i2) & iInterestOps;
                    if (i4 != iInterestOps) {
                        selectionKey.interestOps(i4);
                    }
                    if (i4 != 0) {
                        this.b++;
                    }
                }
            } catch (Throwable th) {
                selectionKey.cancel();
                this.c++;
                Object objAttachment2 = selectionKey.attachment();
                Selectable selectable2 = objAttachment2 instanceof Selectable ? (Selectable) objAttachment2 : null;
                if (selectable2 != null) {
                    b(selectable2, th);
                    selectionKey.attach(null);
                }
            }
            it.remove();
        }
    }

    public abstract void i(Selectable selectable);
}
