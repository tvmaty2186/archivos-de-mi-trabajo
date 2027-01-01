package androidx.room;

import defpackage.ir3;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements ir3 {
    public final /* synthetic */ Ref$ObjectRef a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ir3 c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ int[] e;

    public i(Ref$ObjectRef ref$ObjectRef, boolean z, ir3 ir3Var, String[] strArr, int[] iArr) {
        this.a = ref$ObjectRef;
        this.b = z;
        this.c = ir3Var;
        this.d = strArr;
        this.e = iArr;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        if (r10.emit(r0, r3) == r4) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a1, code lost:
    
        if (r10.emit(r0, r3) == r4) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a3, code lost:
    
        return r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ir3
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(int[] r17, kotlin.coroutines.Continuation r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            boolean r3 = r2 instanceof androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1
            if (r3 == 0) goto L19
            r3 = r2
            androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1 r3 = (androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.label = r4
            goto L1e
        L19:
            androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1 r3 = new androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1
            r3.<init>(r0, r2)
        L1e:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r5 = r3.label
            r6 = 0
            kotlin.jvm.internal.Ref$ObjectRef r7 = r0.a
            r8 = 2
            r9 = 1
            if (r5 == 0) goto L40
            if (r5 == r9) goto L38
            if (r5 != r8) goto L32
            goto L38
        L32:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            return r6
        L38:
            java.lang.Object r0 = r3.L$0
            int[] r0 = (int[]) r0
            kotlin.b.b(r2)
            goto La5
        L40:
            kotlin.b.b(r2)
            T r2 = r7.element
            java.lang.String[] r5 = r0.d
            ir3 r10 = r0.c
            if (r2 != 0) goto L5e
            boolean r0 = r0.b
            if (r0 == 0) goto La4
            java.util.Set r0 = defpackage.oz.Q(r5)
            r3.L$0 = r1
            r3.label = r9
            java.lang.Object r0 = r10.emit(r0, r3)
            if (r0 != r4) goto La4
            goto La3
        L5e:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r9 = r5.length
            r11 = 0
            r12 = r11
        L66:
            if (r11 >= r9) goto L8f
            r13 = r5[r11]
            int r14 = r12 + 1
            T r15 = r7.element
            if (r15 == 0) goto L87
            int[] r15 = (int[]) r15
            r18 = r6
            int[] r6 = r0.e
            r6 = r6[r12]
            r12 = r15[r6]
            r6 = r1[r6]
            if (r12 == r6) goto L81
            r2.add(r13)
        L81:
            int r11 = r11 + 1
            r6 = r18
            r12 = r14
            goto L66
        L87:
            r18 = r6
            java.lang.String r0 = "Required value was null."
            defpackage.j2b.h(r0)
            return r18
        L8f:
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto La4
            java.util.Set r0 = kotlin.collections.CollectionsKt.t0(r2)
            r3.L$0 = r1
            r3.label = r8
            java.lang.Object r0 = r10.emit(r0, r3)
            if (r0 != r4) goto La4
        La3:
            return r4
        La4:
            r0 = r1
        La5:
            r7.element = r0
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.i.emit(int[], kotlin.coroutines.Continuation):java.lang.Object");
    }
}
