package androidx.compose.ui.input.nestedscroll;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.e;
import defpackage.ck6;
import defpackage.cm6;
import defpackage.dm6;
import defpackage.f1b;
import defpackage.fm6;
import defpackage.j2b;
import defpackage.jna;
import defpackage.m55;
import defpackage.qb8;
import defpackage.uq1;
import defpackage.uy6;
import defpackage.vc7;
import defpackage.ws1;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements cm6, dm6, uy6 {
    public static final /* synthetic */ int d = 0;
    public final a a;
    public final uy6 b;
    public final ParcelableSnapshotMutableState c;

    public c(a aVar, uy6 uy6Var) {
        uy6Var.getClass();
        this.a = aVar;
        this.b = uy6Var;
        aVar.a = new Function0<ws1>() { // from class: androidx.compose.ui.input.nestedscroll.NestedScrollModifierLocal$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ws1 invoke() {
                return this.this$0.i();
            }
        };
        this.c = e.f(null, ck6.e);
    }

    @Override // defpackage.uy6
    public final long c(int i2, long j) {
        long jC;
        c cVarK = k();
        if (cVarK != null) {
            jC = cVarK.c(i2, j);
        } else {
            int i3 = vc7.e;
            jC = vc7.b;
        }
        return vc7.e(jC, this.b.c(i2, vc7.d(j, jC)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // defpackage.uy6
    public final Object e(long j, long j2, ContinuationImpl continuationImpl) {
        NestedScrollModifierLocal$onPostFling$1 nestedScrollModifierLocal$onPostFling$1;
        long j3;
        long j4;
        long j5;
        long j6;
        if (continuationImpl instanceof NestedScrollModifierLocal$onPostFling$1) {
            nestedScrollModifierLocal$onPostFling$1 = (NestedScrollModifierLocal$onPostFling$1) continuationImpl;
            int i2 = nestedScrollModifierLocal$onPostFling$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nestedScrollModifierLocal$onPostFling$1.label = i2 - Integer.MIN_VALUE;
            } else {
                nestedScrollModifierLocal$onPostFling$1 = new NestedScrollModifierLocal$onPostFling$1(this, continuationImpl);
            }
        } else {
            nestedScrollModifierLocal$onPostFling$1 = new NestedScrollModifierLocal$onPostFling$1(this, continuationImpl);
        }
        NestedScrollModifierLocal$onPostFling$1 nestedScrollModifierLocal$onPostFling$2 = nestedScrollModifierLocal$onPostFling$1;
        Object objE = nestedScrollModifierLocal$onPostFling$2.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = nestedScrollModifierLocal$onPostFling$2.label;
        if (i3 == 0) {
            kotlin.b.b(objE);
            nestedScrollModifierLocal$onPostFling$2.L$0 = this;
            nestedScrollModifierLocal$onPostFling$2.J$0 = j;
            nestedScrollModifierLocal$onPostFling$2.J$1 = j2;
            nestedScrollModifierLocal$onPostFling$2.label = 1;
            objE = this.b.e(j, j2, nestedScrollModifierLocal$onPostFling$2);
            if (objE != coroutine_suspended) {
                j3 = j2;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            long j7 = nestedScrollModifierLocal$onPostFling$2.J$1;
            long j8 = nestedScrollModifierLocal$onPostFling$2.J$0;
            c cVar = (c) nestedScrollModifierLocal$onPostFling$2.L$0;
            kotlin.b.b(objE);
            this = cVar;
            j = j8;
            j3 = j7;
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j6 = nestedScrollModifierLocal$onPostFling$2.J$0;
            kotlin.b.b(objE);
        }
        j5 = ((f1b) objE).a;
        j4 = j6;
        return new f1b(f1b.c(j4, j5));
        j4 = ((f1b) objE).a;
        c cVarK = this.k();
        if (cVarK != null) {
            long jC = f1b.c(j, j4);
            long jA = jna.a(f1b.a(j3) - f1b.a(j4), f1b.b(j3) - f1b.b(j4));
            nestedScrollModifierLocal$onPostFling$2.L$0 = null;
            nestedScrollModifierLocal$onPostFling$2.J$0 = j4;
            nestedScrollModifierLocal$onPostFling$2.label = 2;
            objE = cVarK.e(jC, jA, nestedScrollModifierLocal$onPostFling$2);
            if (objE != coroutine_suspended) {
                j6 = j4;
                j5 = ((f1b) objE).a;
                j4 = j6;
            }
            return coroutine_suspended;
        }
        j5 = f1b.b;
        return new f1b(f1b.c(j4, j5));
    }

    @Override // defpackage.uy6
    public final long f(int i2, long j, long j2) {
        long jF;
        long jF2 = this.b.f(i2, j, j2);
        c cVarK = k();
        if (cVarK != null) {
            jF = cVarK.f(i2, vc7.e(j, jF2), vc7.d(j2, jF2));
        } else {
            int i3 = vc7.e;
            jF = vc7.b;
        }
        return vc7.e(jF2, jF);
    }

    @Override // defpackage.dm6
    public final qb8 getKey() {
        return d.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if (r12 == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0083, code lost:
    
        if (r12 == r1) goto L26;
     */
    @Override // defpackage.uy6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(long r10, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollModifierLocal$onPreFling$1
            if (r0 == 0) goto L13
            r0 = r12
            androidx.compose.ui.input.nestedscroll.NestedScrollModifierLocal$onPreFling$1 r0 = (androidx.compose.ui.input.nestedscroll.NestedScrollModifierLocal$onPreFling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.ui.input.nestedscroll.NestedScrollModifierLocal$onPreFling$1 r0 = new androidx.compose.ui.input.nestedscroll.NestedScrollModifierLocal$onPreFling$1
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2f
            long r9 = r0.J$0
            kotlin.b.b(r12)
            goto L86
        L2f:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r9)
            return r3
        L35:
            long r10 = r0.J$0
            java.lang.Object r9 = r0.L$0
            androidx.compose.ui.input.nestedscroll.c r9 = (androidx.compose.ui.input.nestedscroll.c) r9
            kotlin.b.b(r12)
            goto L55
        L3f:
            kotlin.b.b(r12)
            androidx.compose.ui.input.nestedscroll.c r12 = r9.k()
            if (r12 == 0) goto L5e
            r0.L$0 = r9
            r0.J$0 = r10
            r0.label = r5
            java.lang.Object r12 = r12.h(r10, r0)
            if (r12 != r1) goto L55
            goto L85
        L55:
            f1b r12 = (defpackage.f1b) r12
            long r5 = r12.a
        L59:
            r7 = r10
            r11 = r9
            r9 = r5
            r5 = r7
            goto L61
        L5e:
            long r5 = defpackage.f1b.b
            goto L59
        L61:
            uy6 r11 = r11.b
            float r12 = defpackage.f1b.a(r5)
            float r2 = defpackage.f1b.a(r9)
            float r12 = r12 - r2
            float r2 = defpackage.f1b.b(r5)
            float r5 = defpackage.f1b.b(r9)
            float r2 = r2 - r5
            long r5 = defpackage.jna.a(r12, r2)
            r0.L$0 = r3
            r0.J$0 = r9
            r0.label = r4
            java.lang.Object r12 = r11.h(r5, r0)
            if (r12 != r1) goto L86
        L85:
            return r1
        L86:
            f1b r12 = (defpackage.f1b) r12
            long r11 = r12.a
            long r9 = defpackage.f1b.c(r9, r11)
            f1b r11 = new f1b
            r11.<init>(r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.nestedscroll.c.h(long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final ws1 i() {
        c cVarK = k();
        if (cVarK != null) {
            return cVarK.i();
        }
        uq1 uq1Var = this.a.b;
        if (uq1Var != null) {
            return uq1Var;
        }
        j2b.h("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        return null;
    }

    public final c k() {
        return (c) this.c.getValue();
    }

    @Override // defpackage.cm6
    public final void u(fm6 fm6Var) {
        fm6Var.getClass();
        this.c.setValue((c) fm6Var.b(d.a));
        this.a.c = k();
    }

    @Override // defpackage.dm6
    public final Object getValue() {
        return this;
    }
}
