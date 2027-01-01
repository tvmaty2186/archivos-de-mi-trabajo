package androidx.compose.animation.core;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.h;
import defpackage.al1;
import defpackage.ck6;
import defpackage.ee6;
import defpackage.hp9;
import defpackage.hya;
import defpackage.jj4;
import defpackage.jja;
import defpackage.kja;
import defpackage.lja;
import defpackage.rl7;
import defpackage.to8;
import defpackage.zk1;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public final ee6 a;
    public final String b;
    public final ParcelableSnapshotMutableState c;
    public final ParcelableSnapshotMutableState d;
    public final ParcelableSnapshotMutableState e;
    public final ParcelableSnapshotMutableState f;
    public final ParcelableSnapshotMutableState g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.runtime.snapshots.d f109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.runtime.snapshots.d f110i;
    public final ParcelableSnapshotMutableState j;
    public final h k;

    public e(ee6 ee6Var, String str) {
        this.a = ee6Var;
        this.b = str;
        Object objB = b();
        ck6 ck6Var = ck6.e;
        this.c = androidx.compose.runtime.e.f(objB, ck6Var);
        this.d = androidx.compose.runtime.e.f(new kja(b(), b()), ck6Var);
        this.e = androidx.compose.runtime.e.f(0L, ck6Var);
        this.f = androidx.compose.runtime.e.f(Long.MIN_VALUE, ck6Var);
        this.g = androidx.compose.runtime.e.f(Boolean.TRUE, ck6Var);
        this.f109h = androidx.compose.runtime.e.e();
        this.f110i = androidx.compose.runtime.e.e();
        this.j = androidx.compose.runtime.e.f(Boolean.FALSE, ck6Var);
        Function0<Long> function0 = new Function0<Long>() { // from class: androidx.compose.animation.core.Transition$totalDurationNanos$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Long invoke() {
                ListIterator listIterator = this.this$0.f109h.listIterator();
                long jMax = 0;
                while (true) {
                    jj4 jj4Var = (jj4) listIterator;
                    if (!jj4Var.hasNext()) {
                        break;
                    }
                    jMax = Math.max(jMax, ((lja) jj4Var.next()).a().f4098h);
                }
                ListIterator listIterator2 = this.this$0.f110i.listIterator();
                while (true) {
                    jj4 jj4Var2 = (jj4) listIterator2;
                    if (!jj4Var2.hasNext()) {
                        return Long.valueOf(jMax);
                    }
                    jMax = Math.max(jMax, ((Number) ((e) jj4Var2.next()).k.getValue()).longValue());
                }
            }
        };
        rl7 rl7Var = hp9.a;
        this.k = new h(function0);
    }

    public final void a(final Object obj, al1 al1Var, final int i2) {
        int i3;
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-1493585151);
        if ((i2 & 14) == 0) {
            i3 = (dVar.e(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= dVar.e(this) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && dVar.x()) {
            dVar.J();
        } else if (!d()) {
            g(obj, dVar, i3 & 126);
            if (!Intrinsics.b(obj, b()) || ((Number) this.f.getValue()).longValue() != Long.MIN_VALUE || ((Boolean) this.g.getValue()).booleanValue()) {
                dVar.O(1157296644);
                boolean zE = dVar.e(this);
                Object objF = dVar.F();
                if (zE || objF == zk1.a) {
                    objF = new Transition$animateTo$1$1(this, null);
                    dVar.V(objF);
                }
                dVar.p(false);
                hya.c(dVar, this, (Function2) objF);
            }
        }
        to8 to8VarR = dVar.r();
        if (to8VarR == null) {
            return;
        }
        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.core.Transition$animateTo$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                invoke((al1) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }

            public final void invoke(@Nullable al1 al1Var2, int i4) {
                this.$tmp0_rcvr.a(obj, al1Var2, i2 | 1);
            }
        };
    }

    public final Object b() {
        return ((ParcelableSnapshotMutableState) this.a.b).getValue();
    }

    public final jja c() {
        return (jja) this.d.getValue();
    }

    public final boolean d() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    public final void e(long j, float f) {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.f;
        long jLongValue = ((Number) parcelableSnapshotMutableState.getValue()).longValue();
        long j2 = Long.MIN_VALUE;
        ee6 ee6Var = this.a;
        if (jLongValue == Long.MIN_VALUE) {
            parcelableSnapshotMutableState.setValue(Long.valueOf(j));
            ((ParcelableSnapshotMutableState) ee6Var.c).setValue(Boolean.TRUE);
        }
        this.g.setValue(Boolean.FALSE);
        Long lValueOf = Long.valueOf(j - ((Number) parcelableSnapshotMutableState.getValue()).longValue());
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = this.e;
        parcelableSnapshotMutableState2.setValue(lValueOf);
        ListIterator listIterator = this.f109h.listIterator();
        boolean z = true;
        while (true) {
            jj4 jj4Var = (jj4) listIterator;
            if (!jj4Var.hasNext()) {
                break;
            }
            lja ljaVar = (lja) jj4Var.next();
            ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = ljaVar.e;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState4 = ljaVar.e;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState5 = ljaVar.f;
            if (((Boolean) parcelableSnapshotMutableState3.getValue()).booleanValue()) {
                j2 = j2;
            } else {
                long jLongValue2 = f == 0.0f ? ljaVar.a().f4098h : (long) ((((Number) parcelableSnapshotMutableState2.getValue()).longValue() - ((Number) parcelableSnapshotMutableState5.getValue()).longValue()) / f);
                ljaVar.f3568h.setValue(ljaVar.a().b(jLongValue2));
                ljaVar.f3569i = ljaVar.a().c(jLongValue2);
                if (ljaVar.a().a(jLongValue2)) {
                    parcelableSnapshotMutableState4.setValue(Boolean.TRUE);
                    parcelableSnapshotMutableState5.setValue(0L);
                }
            }
            if (!((Boolean) parcelableSnapshotMutableState4.getValue()).booleanValue()) {
                z = false;
            }
            j2 = j2;
        }
        long j3 = j2;
        ListIterator listIterator2 = this.f110i.listIterator();
        while (true) {
            jj4 jj4Var2 = (jj4) listIterator2;
            if (!jj4Var2.hasNext()) {
                break;
            }
            e eVar = (e) jj4Var2.next();
            if (!Intrinsics.b(eVar.c.getValue(), eVar.b())) {
                eVar.e(((Number) parcelableSnapshotMutableState2.getValue()).longValue(), f);
            }
            if (!Intrinsics.b(eVar.c.getValue(), eVar.b())) {
                z = false;
            }
        }
        if (z) {
            parcelableSnapshotMutableState.setValue(Long.valueOf(j3));
            ((ParcelableSnapshotMutableState) ee6Var.b).setValue(this.c.getValue());
            parcelableSnapshotMutableState2.setValue(0L);
            ((ParcelableSnapshotMutableState) ee6Var.c).setValue(Boolean.FALSE);
        }
    }

    public final void f(Object obj, Object obj2) {
        this.f.setValue(Long.MIN_VALUE);
        ee6 ee6Var = this.a;
        ((ParcelableSnapshotMutableState) ee6Var.c).setValue(Boolean.FALSE);
        boolean zD = d();
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.c;
        if (!zD || !Intrinsics.b(b(), obj) || !Intrinsics.b(parcelableSnapshotMutableState.getValue(), obj2)) {
            ((ParcelableSnapshotMutableState) ee6Var.b).setValue(obj);
            parcelableSnapshotMutableState.setValue(obj2);
            this.j.setValue(Boolean.TRUE);
            this.d.setValue(new kja(obj, obj2));
        }
        ListIterator listIterator = this.f110i.listIterator();
        while (true) {
            jj4 jj4Var = (jj4) listIterator;
            if (!jj4Var.hasNext()) {
                break;
            }
            e eVar = (e) jj4Var.next();
            if (eVar.d()) {
                eVar.f(eVar.b(), eVar.c.getValue());
            }
        }
        ListIterator listIterator2 = this.f109h.listIterator();
        while (true) {
            jj4 jj4Var2 = (jj4) listIterator2;
            if (!jj4Var2.hasNext()) {
                return;
            }
            lja ljaVar = (lja) jj4Var2.next();
            ljaVar.f3568h.setValue(ljaVar.a().b(0L));
            ljaVar.f3569i = ljaVar.a().c(0L);
        }
    }

    public final void g(final Object obj, al1 al1Var, final int i2) {
        int i3;
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-583974681);
        if ((i2 & 14) == 0) {
            i3 = (dVar.e(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= dVar.e(this) ? 32 : 16;
        }
        if ((i3 & 91) != 18 || !dVar.x()) {
            if (!d()) {
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.c;
                if (!Intrinsics.b(parcelableSnapshotMutableState.getValue(), obj)) {
                    this.d.setValue(new kja(parcelableSnapshotMutableState.getValue(), obj));
                    ((ParcelableSnapshotMutableState) this.a.b).setValue(parcelableSnapshotMutableState.getValue());
                    parcelableSnapshotMutableState.setValue(obj);
                    if (((Number) this.f.getValue()).longValue() == Long.MIN_VALUE) {
                        this.g.setValue(Boolean.TRUE);
                    }
                    ListIterator listIterator = this.f109h.listIterator();
                    while (true) {
                        jj4 jj4Var = (jj4) listIterator;
                        if (!jj4Var.hasNext()) {
                            break;
                        } else {
                            ((lja) jj4Var.next()).g.setValue(Boolean.TRUE);
                        }
                    }
                }
            }
        } else {
            dVar.J();
        }
        to8 to8VarR = dVar.r();
        if (to8VarR == null) {
            return;
        }
        to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.compose.animation.core.Transition$updateTarget$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                invoke((al1) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }

            public final void invoke(@Nullable al1 al1Var2, int i4) {
                this.$tmp0_rcvr.g(obj, al1Var2, i2 | 1);
            }
        };
    }
}
