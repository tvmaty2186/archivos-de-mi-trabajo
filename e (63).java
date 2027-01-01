package h;

import defpackage.dx;
import defpackage.ou9;
import defpackage.py5;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends ContinuationImpl {
    public dx a;
    public Class b;
    public Set c;
    public Ref$BooleanRef d;
    public ConcurrentMap e;
    public ou9 f;
    public Iterator g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2898h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f2899i;
    public final /* synthetic */ dx j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(dx dxVar, Continuation continuation) {
        super(continuation);
        this.j = dxVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f2899i = obj;
        this.k |= Integer.MIN_VALUE;
        dx dxVar = this.j;
        py5 py5Var = dx.p;
        return dxVar.b(null, null, this);
    }
}
