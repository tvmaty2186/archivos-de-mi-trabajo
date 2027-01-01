package androidx.compose.ui.input.pointer;

import defpackage.c28;
import defpackage.er1;
import defpackage.es6;
import defpackage.g28;
import defpackage.h28;
import defpackage.i28;
import defpackage.i3a;
import defpackage.j3a;
import defpackage.j7b;
import defpackage.l55;
import defpackage.m55;
import defpackage.px8;
import defpackage.v18;
import defpackage.vc7;
import defpackage.ws1;
import defpackage.xe2;
import defpackage.zz0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DispatchException;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends g28 implements h28, i28, xe2 {
    public final j7b c;
    public final /* synthetic */ xe2 d;
    public v18 e;
    public final es6 f;
    public final es6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public v18 f141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f142i;
    public ws1 j;

    public c(j7b j7bVar, xe2 xe2Var) {
        j7bVar.getClass();
        xe2Var.getClass();
        this.c = j7bVar;
        this.d = xe2Var;
        this.e = d.a;
        this.f = new es6(new i3a[16]);
        this.g = new es6(new i3a[16]);
        this.f142i = 0L;
    }

    @Override // defpackage.xe2
    public final int B(float f) {
        return this.d.B(f);
    }

    @Override // defpackage.xe2
    public final float C(long j) {
        return this.d.C(j);
    }

    @Override // defpackage.xe2
    public final float G(float f) {
        return this.d.G(f);
    }

    @Override // defpackage.g28
    public final void H() {
        v18 v18Var = this.f141h;
        if (v18Var == null) {
            return;
        }
        List list = v18Var.a;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((c28) list.get(i2)).d) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    c28 c28Var = (c28) list.get(i3);
                    long j = c28Var.a;
                    long j2 = c28Var.c;
                    long j3 = c28Var.b;
                    boolean z = c28Var.d;
                    arrayList.add(new c28(j, j3, j2, false, j3, j2, z, z, 1, vc7.b));
                }
                v18 v18Var2 = new v18(arrayList, null);
                this.e = v18Var2;
                K(v18Var2, PointerEventPass.Initial);
                K(v18Var2, PointerEventPass.Main);
                K(v18Var2, PointerEventPass.Final);
                this.f141h = null;
                return;
            }
        }
    }

    @Override // defpackage.g28
    public final void I(v18 v18Var, PointerEventPass pointerEventPass, long j) {
        v18Var.getClass();
        pointerEventPass.getClass();
        this.f142i = j;
        if (pointerEventPass == PointerEventPass.Initial) {
            this.e = v18Var;
        }
        K(v18Var, pointerEventPass);
        List list = v18Var.a;
        int size = list.size();
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                z = true;
                break;
            } else if (!l55.u((c28) list.get(i2))) {
                break;
            } else {
                i2++;
            }
        }
        if (z) {
            v18Var = null;
        }
        this.f141h = v18Var;
    }

    public final Object J(Function2 function2, ContinuationImpl continuationImpl) {
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
        zz0Var.v();
        final i3a i3aVar = new i3a(this, zz0Var);
        synchronized (this.f) {
            this.f.b(i3aVar);
            Continuation<Unit> continuationCreateCoroutine = er1.createCoroutine(function2, i3aVar, i3aVar);
            px8 px8Var = Result.Companion;
            continuationCreateCoroutine.resumeWith(Result.m806constructorimpl(Unit.a));
        }
        zz0Var.y(new Function1<Throwable, Unit>() { // from class: androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$awaitPointerEventScope$2$2
            {
                super(1);
            }

            public final void invoke(@Nullable Throwable th) throws DispatchException {
                i3a i3aVar2 = i3aVar;
                zz0 zz0Var2 = i3aVar2.c;
                if (zz0Var2 != null) {
                    zz0Var2.a(th);
                }
                i3aVar2.c = null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws DispatchException {
                invoke((Throwable) obj);
                return Unit.a;
            }
        });
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return objS;
    }

    public final void K(v18 v18Var, PointerEventPass pointerEventPass) {
        zz0 zz0Var;
        es6 es6Var;
        int i2;
        zz0 zz0Var2;
        synchronized (this.f) {
            es6 es6Var2 = this.g;
            es6Var2.c(es6Var2.c, this.f);
        }
        try {
            int i3 = j3a.$EnumSwitchMapping$0[pointerEventPass.ordinal()];
            if (i3 == 1 || i3 == 2) {
                es6 es6Var3 = this.g;
                int i4 = es6Var3.c;
                if (i4 > 0) {
                    Object[] objArr = es6Var3.a;
                    int i5 = 0;
                    do {
                        i3a i3aVar = (i3a) objArr[i5];
                        i3aVar.getClass();
                        v18Var.getClass();
                        if (pointerEventPass == i3aVar.d && (zz0Var = i3aVar.c) != null) {
                            i3aVar.c = null;
                            zz0Var.resumeWith(Result.m806constructorimpl(v18Var));
                        }
                        i5++;
                    } while (i5 < i4);
                }
            } else if (i3 == 3 && (i2 = (es6Var = this.g).c) > 0) {
                int i6 = i2 - 1;
                Object[] objArr2 = es6Var.a;
                do {
                    i3a i3aVar2 = (i3a) objArr2[i6];
                    i3aVar2.getClass();
                    v18Var.getClass();
                    if (pointerEventPass == i3aVar2.d && (zz0Var2 = i3aVar2.c) != null) {
                        i3aVar2.c = null;
                        zz0Var2.resumeWith(Result.m806constructorimpl(v18Var));
                    }
                    i6--;
                } while (i6 >= 0);
            }
        } finally {
            this.g.e();
        }
    }

    @Override // defpackage.xe2
    public final float getDensity() {
        return this.d.getDensity();
    }

    @Override // defpackage.xe2
    public final float getFontScale() {
        return this.d.getFontScale();
    }

    @Override // defpackage.xe2
    public final long t(long j) {
        return this.d.t(j);
    }

    @Override // defpackage.h28
    public final g28 E() {
        return this;
    }
}
