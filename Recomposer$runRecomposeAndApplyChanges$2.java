package androidx.compose.runtime;

import defpackage.am1;
import defpackage.an6;
import defpackage.co6;
import defpackage.or1;
import defpackage.u44;
import defpackage.ur6;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lws1;", "Lan6;", "parentFrameClock", "", "<anonymous>", "(Lws1;Lan6;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2", f = "Recomposer.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {574, 585}, m = "invokeSuspend", n = {"parentFrameClock", "toRecompose", "toInsert", "toApply", "toLateApply", "toComplete", "modifiedValues", "modifiedValuesSet", "alreadyComposed", "parentFrameClock", "toRecompose", "toInsert", "toApply", "toLateApply", "toComplete", "modifiedValues", "modifiedValuesSet", "alreadyComposed"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"})
final class Recomposer$runRecomposeAndApplyChanges$2 extends SuspendLambda implements u44 {
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ l this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recomposer$runRecomposeAndApplyChanges$2(l lVar, Continuation<? super Recomposer$runRecomposeAndApplyChanges$2> continuation) {
        super(3, continuation);
        this.this$0 = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x007b A[Catch: all -> 0x002b, LOOP:1: B:12:0x0043->B:22:0x007b, LOOP_END, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x000b, B:6:0x0018, B:9:0x002e, B:12:0x0043, B:14:0x0054, B:16:0x005e, B:18:0x0064, B:19:0x0073, B:24:0x0086, B:27:0x0093, B:29:0x009e, B:31:0x00a8, B:33:0x00ae, B:34:0x00ba, B:37:0x00c2, B:38:0x00c5, B:41:0x00d5, B:43:0x00e0, B:45:0x00ea, B:47:0x00f0, B:48:0x00ff, B:51:0x0107, B:52:0x010a, B:22:0x007b), top: B:57:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c2 A[Catch: all -> 0x002b, LOOP:3: B:27:0x0093->B:37:0x00c2, LOOP_END, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x000b, B:6:0x0018, B:9:0x002e, B:12:0x0043, B:14:0x0054, B:16:0x005e, B:18:0x0064, B:19:0x0073, B:24:0x0086, B:27:0x0093, B:29:0x009e, B:31:0x00a8, B:33:0x00ae, B:34:0x00ba, B:37:0x00c2, B:38:0x00c5, B:41:0x00d5, B:43:0x00e0, B:45:0x00ea, B:47:0x00f0, B:48:0x00ff, B:51:0x0107, B:52:0x010a, B:22:0x007b), top: B:57:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0107 A[Catch: all -> 0x002b, LOOP:5: B:41:0x00d5->B:51:0x0107, LOOP_END, TryCatch #0 {all -> 0x002b, blocks: (B:4:0x000b, B:6:0x0018, B:9:0x002e, B:12:0x0043, B:14:0x0054, B:16:0x005e, B:18:0x0064, B:19:0x0073, B:24:0x0086, B:27:0x0093, B:29:0x009e, B:31:0x00a8, B:33:0x00ae, B:34:0x00ba, B:37:0x00c2, B:38:0x00c5, B:41:0x00d5, B:43:0x00e0, B:45:0x00ea, B:47:0x00f0, B:48:0x00ff, B:51:0x0107, B:52:0x010a, B:22:0x007b), top: B:57:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0086 A[EDGE_INSN: B:61:0x0086->B:24:0x0086 BREAK  A[LOOP:1: B:12:0x0043->B:22:0x007b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c5 A[EDGE_INSN: B:66:0x00c5->B:38:0x00c5 BREAK  A[LOOP:3: B:27:0x0093->B:37:0x00c2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x010a A[EDGE_INSN: B:71:0x010a->B:52:0x010a BREAK  A[LOOP:5: B:41:0x00d5->B:51:0x0107], SYNTHETIC] */
    public static final void access$invokeSuspend$clearRecompositionState(l lVar, List list, List list2, List list3, ur6 ur6Var, ur6 ur6Var2, ur6 ur6Var3, ur6 ur6Var4) {
        char c;
        long j;
        long j2;
        synchronized (lVar.b) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i2 = 0; i2 < size; i2++) {
                    am1 am1Var = (am1) ((or1) list3.get(i2));
                    am1Var.c();
                    lVar.B(am1Var);
                }
                list3.clear();
                Object[] objArr = ur6Var.b;
                long[] jArr = ur6Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    j = 255;
                    while (true) {
                        long j3 = jArr[i3];
                        c = 7;
                        j2 = -9187201950435737472L;
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((j3 & 255) < 128) {
                                    am1 am1Var2 = (am1) ((or1) objArr[(i3 << 3) + i5]);
                                    am1Var2.c();
                                    lVar.B(am1Var2);
                                }
                                j3 >>= 8;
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
                } else {
                    c = 7;
                    j = 255;
                    j2 = -9187201950435737472L;
                }
                ur6Var.e();
                Object[] objArr2 = ur6Var2.b;
                long[] jArr2 = ur6Var2.a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j4 = jArr2[i6];
                        if ((((~j4) << c) & j4 & j2) == j2) {
                            if (i6 != length2) {
                                break;
                                break;
                            }
                            i6++;
                        } else {
                            int i7 = 8 - ((~(i6 - length2)) >>> 31);
                            for (int i8 = 0; i8 < i7; i8++) {
                                if ((j4 & j) < 128) {
                                    ((am1) ((or1) objArr2[(i6 << 3) + i8])).i();
                                }
                                j4 >>= 8;
                            }
                            if (i7 != 8) {
                                break;
                            } else if (i6 != length2) {
                                break;
                            } else {
                                i6++;
                            }
                        }
                    }
                }
                ur6Var2.e();
                ur6Var3.e();
                Object[] objArr3 = ur6Var4.b;
                long[] jArr3 = ur6Var4.a;
                int length3 = jArr3.length - 2;
                if (length3 >= 0) {
                    int i9 = 0;
                    while (true) {
                        long j5 = jArr3[i9];
                        if ((((~j5) << c) & j5 & j2) == j2) {
                            if (i9 != length3) {
                                break;
                                break;
                            }
                            i9++;
                        } else {
                            int i10 = 8 - ((~(i9 - length3)) >>> 31);
                            for (int i11 = 0; i11 < i10; i11++) {
                                if ((j5 & j) < 128) {
                                    am1 am1Var3 = (am1) ((or1) objArr3[(i9 << 3) + i11]);
                                    am1Var3.c();
                                    lVar.B(am1Var3);
                                }
                                j5 >>= 8;
                            }
                            if (i10 != 8) {
                                break;
                            } else if (i9 != length3) {
                                break;
                            } else {
                                i9++;
                            }
                        }
                    }
                }
                ur6Var4.e();
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void access$invokeSuspend$fillToInsert(List list, l lVar) {
        list.clear();
        synchronized (lVar.b) {
            try {
                ArrayList arrayList = lVar.j;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    list.add((co6) arrayList.get(i2));
                }
                lVar.j.clear();
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.u44
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @NotNull an6 an6Var, @Nullable Continuation<? super Unit> continuation) {
        Recomposer$runRecomposeAndApplyChanges$2 recomposer$runRecomposeAndApplyChanges$2 = new Recomposer$runRecomposeAndApplyChanges$2(this.this$0, continuation);
        recomposer$runRecomposeAndApplyChanges$2.L$0 = an6Var;
        return recomposer$runRecomposeAndApplyChanges$2.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x00bc A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:17:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:21:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:22:0x00f0 A[Catch: all -> 0x0118, TRY_LEAVE, TryCatch #0 {, blocks: (B:19:0x00e8, B:22:0x00f0), top: B:66:0x00e8 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:29:0x010b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0115  */
    /* JADX WARN: Code duplicated, block: B:37:0x011b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0120  */
    /* JADX WARN: Code duplicated, block: B:43:0x012f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0151  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0151 -> B:47:0x0159). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01ea -> B:12:0x00b7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 503
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
