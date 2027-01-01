package androidx.compose.material.ripple;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import defpackage.aj1;
import defpackage.ck6;
import defpackage.lu0;
import defpackage.vc7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public vc7 a;
    public final float b;
    public final boolean c;
    public Float d;
    public Float e;
    public vc7 f;
    public final androidx.compose.animation.core.a g = lu0.a(0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.animation.core.a f115h = lu0.a(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.animation.core.a f116i = lu0.a(0.0f);
    public final aj1 j = new aj1();
    public final ParcelableSnapshotMutableState k;
    public final ParcelableSnapshotMutableState l;

    public e(vc7 vc7Var, float f, boolean z) {
        this.a = vc7Var;
        this.b = f;
        this.c = z;
        Boolean bool = Boolean.FALSE;
        ck6 ck6Var = ck6.e;
        this.k = androidx.compose.runtime.e.f(bool, ck6Var);
        this.l = androidx.compose.runtime.e.f(bool, ck6Var);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008f, code lost:
    
        if (r7 == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof androidx.compose.material.ripple.RippleAnimation$animate$1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.material.ripple.RippleAnimation$animate$1 r0 = (androidx.compose.material.ripple.RippleAnimation$animate$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.material.ripple.RippleAnimation$animate$1 r0 = new androidx.compose.material.ripple.RippleAnimation$animate$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L46
            if (r2 == r5) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L30
            kotlin.b.b(r8)
            goto L92
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r6
        L36:
            java.lang.Object r7 = r0.L$0
            androidx.compose.material.ripple.e r7 = (androidx.compose.material.ripple.e) r7
            kotlin.b.b(r8)
            goto L76
        L3e:
            java.lang.Object r7 = r0.L$0
            androidx.compose.material.ripple.e r7 = (androidx.compose.material.ripple.e) r7
            kotlin.b.b(r8)
            goto L62
        L46:
            kotlin.b.b(r8)
            r0.L$0 = r7
            r0.label = r5
            androidx.compose.material.ripple.RippleAnimation$fadeIn$2 r8 = new androidx.compose.material.ripple.RippleAnimation$fadeIn$2
            r8.<init>(r7, r6)
            java.lang.Object r8 = defpackage.abc.v(r8, r0)
            java.lang.Object r2 = defpackage.m55.getCOROUTINE_SUSPENDED()
            if (r8 != r2) goto L5d
            goto L5f
        L5d:
            kotlin.Unit r8 = kotlin.Unit.a
        L5f:
            if (r8 != r1) goto L62
            goto L91
        L62:
            androidx.compose.runtime.ParcelableSnapshotMutableState r8 = r7.k
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r8.setValue(r2)
            aj1 r8 = r7.j
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r8 = r8.m(r0)
            if (r8 != r1) goto L76
            goto L91
        L76:
            r0.L$0 = r6
            r0.label = r3
            r7.getClass()
            androidx.compose.material.ripple.RippleAnimation$fadeOut$2 r8 = new androidx.compose.material.ripple.RippleAnimation$fadeOut$2
            r8.<init>(r7, r6)
            java.lang.Object r7 = defpackage.abc.v(r8, r0)
            java.lang.Object r8 = defpackage.m55.getCOROUTINE_SUSPENDED()
            if (r7 != r8) goto L8d
            goto L8f
        L8d:
            kotlin.Unit r7 = kotlin.Unit.a
        L8f:
            if (r7 != r1) goto L92
        L91:
            return r1
        L92:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ripple.e.a(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
