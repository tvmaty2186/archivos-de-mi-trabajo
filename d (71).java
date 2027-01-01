package androidx.compose.foundation.gestures;

import defpackage.i28;
import defpackage.m55;
import defpackage.u44;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static final u44 a = new TapGestureDetectorKt$NoPressGesture$1(null);

    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:24:0x006e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0081 A[LOOP:0: B:19:0x005b->B:33:0x0081, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004e -> B:18:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:20:0x005d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(defpackage.za0 r10, androidx.compose.ui.input.pointer.PointerEventPass r11, boolean r12, kotlin.coroutines.jvm.internal.BaseContinuationImpl r13) {
        /*
            boolean r0 = r13 instanceof androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDownOnPass$1
            if (r0 == 0) goto L13
            r0 = r13
            androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDownOnPass$1 r0 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDownOnPass$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDownOnPass$1 r0 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDownOnPass$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L36
            boolean r10 = r0.Z$0
            java.lang.Object r11 = r0.L$1
            androidx.compose.ui.input.pointer.PointerEventPass r11 = (androidx.compose.ui.input.pointer.PointerEventPass) r11
            java.lang.Object r12 = r0.L$0
            za0 r12 = (defpackage.za0) r12
            kotlin.b.b(r13)
            r9 = r12
            r12 = r10
            r10 = r9
            goto L51
        L36:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r10)
            r10 = 0
            return r10
        L3d:
            kotlin.b.b(r13)
        L40:
            r0.L$0 = r10
            r0.L$1 = r11
            r0.Z$0 = r12
            r0.label = r3
            i3a r10 = (defpackage.i3a) r10
            java.lang.Object r13 = r10.b(r11, r0)
            if (r13 != r1) goto L51
            return r1
        L51:
            v18 r13 = (defpackage.v18) r13
            java.util.List r2 = r13.a
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L5b:
            if (r6 >= r4) goto L84
            java.lang.Object r7 = r2.get(r6)
            c28 r7 = (defpackage.c28) r7
            if (r12 == 0) goto L7a
            r7.getClass()
            boolean r8 = r7.b()
            if (r8 != 0) goto L78
            boolean r8 = r7.g
            if (r8 != 0) goto L78
            boolean r7 = r7.d
            if (r7 == 0) goto L78
            r7 = r3
            goto L7e
        L78:
            r7 = r5
            goto L7e
        L7a:
            boolean r7 = defpackage.l55.s(r7)
        L7e:
            if (r7 != 0) goto L81
            goto L40
        L81:
            int r6 = r6 + 1
            goto L5b
        L84:
            java.util.List r10 = r13.a
            java.lang.Object r10 = r10.get(r5)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.d.a(za0, androidx.compose.ui.input.pointer.PointerEventPass, boolean, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    public static final Object b(i28 i28Var, u44 u44Var, Function1 function1, Continuation continuation) {
        Object objB = a.b(i28Var, new TapGestureDetectorKt$detectTapAndPress$2(new b(i28Var), u44Var, function1, null), (ContinuationImpl) continuation);
        return objB == m55.getCOROUTINE_SUSPENDED() ? objB : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x007d  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf A[LOOP:1: B:21:0x005c->B:41:0x00bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x006a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bb A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00a1 -> B:35:0x00a4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(defpackage.za0 r13, kotlin.coroutines.jvm.internal.BaseContinuationImpl r14) {
        /*
            boolean r0 = r14 instanceof androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForUpOrCancellation$1
            if (r0 == 0) goto L13
            r0 = r14
            androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForUpOrCancellation$1 r0 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForUpOrCancellation$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForUpOrCancellation$1 r0 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForUpOrCancellation$1
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L41
            if (r2 == r6) goto L39
            if (r2 != r4) goto L33
            java.lang.Object r13 = r0.L$0
            za0 r13 = (defpackage.za0) r13
            kotlin.b.b(r14)
            goto La4
        L33:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r13)
            return r3
        L39:
            java.lang.Object r13 = r0.L$0
            za0 r13 = (defpackage.za0) r13
            kotlin.b.b(r14)
            goto L53
        L41:
            kotlin.b.b(r14)
        L44:
            androidx.compose.ui.input.pointer.PointerEventPass r14 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            r0.L$0 = r13
            r0.label = r6
            i3a r13 = (defpackage.i3a) r13
            java.lang.Object r14 = r13.b(r14, r0)
            if (r14 != r1) goto L53
            goto La3
        L53:
            v18 r14 = (defpackage.v18) r14
            java.util.List r14 = r14.a
            int r2 = r14.size()
            r7 = r5
        L5c:
            if (r7 >= r2) goto Lc2
            java.lang.Object r8 = r14.get(r7)
            c28 r8 = (defpackage.c28) r8
            boolean r8 = defpackage.l55.t(r8)
            if (r8 != 0) goto Lbf
            int r2 = r14.size()
            r7 = r5
        L6f:
            if (r7 >= r2) goto L95
            java.lang.Object r8 = r14.get(r7)
            c28 r8 = (defpackage.c28) r8
            boolean r9 = r8.b()
            if (r9 != 0) goto Lbb
            r9 = r13
            i3a r9 = (defpackage.i3a) r9
            androidx.compose.ui.input.pointer.c r9 = r9.f
            long r9 = r9.f142i
            r11 = r13
            i3a r11 = (defpackage.i3a) r11
            long r11 = r11.d()
            boolean r8 = defpackage.l55.Q(r8, r9, r11)
            if (r8 == 0) goto L92
            goto Lbb
        L92:
            int r7 = r7 + 1
            goto L6f
        L95:
            androidx.compose.ui.input.pointer.PointerEventPass r14 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r0.L$0 = r13
            r0.label = r4
            i3a r13 = (defpackage.i3a) r13
            java.lang.Object r14 = r13.b(r14, r0)
            if (r14 != r1) goto La4
        La3:
            return r1
        La4:
            v18 r14 = (defpackage.v18) r14
            java.util.List r14 = r14.a
            int r2 = r14.size()
            r7 = r5
        Lad:
            if (r7 >= r2) goto L44
            java.lang.Object r8 = r14.get(r7)
            c28 r8 = (defpackage.c28) r8
            boolean r8 = r8.b()
            if (r8 == 0) goto Lbc
        Lbb:
            return r3
        Lbc:
            int r7 = r7 + 1
            goto Lad
        Lbf:
            int r7 = r7 + 1
            goto L5c
        Lc2:
            java.lang.Object r13 = r14.get(r5)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.d.c(za0, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }
}
