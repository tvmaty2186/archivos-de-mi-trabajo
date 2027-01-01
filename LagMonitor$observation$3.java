package com.crazymaple.apm.stability;

import android.os.Debug;
import android.os.Looper;
import android.os.SystemClock;
import defpackage.dn5;
import defpackage.gn5;
import defpackage.hn5;
import defpackage.in5;
import defpackage.kn5;
import defpackage.lq;
import defpackage.nq;
import defpackage.s46;
import defpackage.tv;
import defpackage.y62;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class LagMonitor$observation$3 extends FunctionReferenceImpl implements Function1<s46, Unit> {
    public LagMonitor$observation$3(Object obj) {
        super(1, obj, a.class, "measure", "measure(Lcom/crazymaple/apm/runtime/monitor/MainThreadMonitor$Heartbeat;)V", 0);
    }

    /* JADX WARN: Code duplicated, block: B:223:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:226:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:228:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:229:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:231:0x0501  */
    /* JADX WARN: Code duplicated, block: B:232:0x0504  */
    /* JADX WARN: Code duplicated, block: B:240:0x0528  */
    /* JADX WARN: Code duplicated, block: B:268:0x0590 A[Catch: all -> 0x056f, TryCatch #9 {all -> 0x056f, blocks: (B:234:0x0508, B:236:0x051e, B:243:0x052e, B:249:0x053c, B:252:0x0548, B:254:0x0554, B:256:0x055a, B:258:0x0560, B:260:0x0564, B:263:0x0571, B:267:0x058d, B:264:0x057e, B:266:0x0584, B:268:0x0590, B:270:0x0596), top: B:383:0x0508 }] */
    /* JADX WARN: Code duplicated, block: B:270:0x0596 A[Catch: all -> 0x056f, TRY_LEAVE, TryCatch #9 {all -> 0x056f, blocks: (B:234:0x0508, B:236:0x051e, B:243:0x052e, B:249:0x053c, B:252:0x0548, B:254:0x0554, B:256:0x055a, B:258:0x0560, B:260:0x0564, B:263:0x0571, B:267:0x058d, B:264:0x057e, B:266:0x0584, B:268:0x0590, B:270:0x0596), top: B:383:0x0508 }] */
    /* JADX WARN: Code duplicated, block: B:272:0x059f A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:279:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:282:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:284:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:285:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:287:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:288:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:292:0x05f4 A[Catch: all -> 0x063d, TryCatch #14 {all -> 0x063d, blocks: (B:290:0x05e0, B:292:0x05f4, B:319:0x065e, B:321:0x0664, B:294:0x05fa, B:300:0x060a, B:303:0x0616, B:305:0x0622, B:307:0x0628, B:309:0x062e, B:311:0x0632, B:314:0x063f, B:318:0x065b, B:315:0x064c, B:317:0x0652), top: B:386:0x05e0 }] */
    /* JADX WARN: Code duplicated, block: B:294:0x05fa A[Catch: all -> 0x063d, TryCatch #14 {all -> 0x063d, blocks: (B:290:0x05e0, B:292:0x05f4, B:319:0x065e, B:321:0x0664, B:294:0x05fa, B:300:0x060a, B:303:0x0616, B:305:0x0622, B:307:0x0628, B:309:0x062e, B:311:0x0632, B:314:0x063f, B:318:0x065b, B:315:0x064c, B:317:0x0652), top: B:386:0x05e0 }] */
    /* JADX WARN: Code duplicated, block: B:296:0x0602  */
    /* JADX WARN: Code duplicated, block: B:319:0x065e A[Catch: all -> 0x063d, TryCatch #14 {all -> 0x063d, blocks: (B:290:0x05e0, B:292:0x05f4, B:319:0x065e, B:321:0x0664, B:294:0x05fa, B:300:0x060a, B:303:0x0616, B:305:0x0622, B:307:0x0628, B:309:0x062e, B:311:0x0632, B:314:0x063f, B:318:0x065b, B:315:0x064c, B:317:0x0652), top: B:386:0x05e0 }] */
    /* JADX WARN: Code duplicated, block: B:321:0x0664 A[Catch: all -> 0x063d, TRY_LEAVE, TryCatch #14 {all -> 0x063d, blocks: (B:290:0x05e0, B:292:0x05f4, B:319:0x065e, B:321:0x0664, B:294:0x05fa, B:300:0x060a, B:303:0x0616, B:305:0x0622, B:307:0x0628, B:309:0x062e, B:311:0x0632, B:314:0x063f, B:318:0x065b, B:315:0x064c, B:317:0x0652), top: B:386:0x05e0 }] */
    /* JADX WARN: Code duplicated, block: B:323:0x066d A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:330:0x0683  */
    /* JADX WARN: Code duplicated, block: B:331:0x068c  */
    /* JADX WARN: Code duplicated, block: B:334:0x0695  */
    /* JADX WARN: Code duplicated, block: B:336:0x069b  */
    /* JADX WARN: Code duplicated, block: B:337:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:339:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:340:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:344:0x06c2 A[Catch: all -> 0x070b, TryCatch #25 {all -> 0x070b, blocks: (B:342:0x06b0, B:344:0x06c2, B:371:0x072c, B:373:0x0732, B:346:0x06c8, B:352:0x06d8, B:355:0x06e4, B:357:0x06f0, B:359:0x06f6, B:361:0x06fc, B:363:0x0700, B:366:0x070d, B:370:0x0729, B:367:0x071a, B:369:0x0720), top: B:394:0x06b0 }] */
    /* JADX WARN: Code duplicated, block: B:346:0x06c8 A[Catch: all -> 0x070b, TryCatch #25 {all -> 0x070b, blocks: (B:342:0x06b0, B:344:0x06c2, B:371:0x072c, B:373:0x0732, B:346:0x06c8, B:352:0x06d8, B:355:0x06e4, B:357:0x06f0, B:359:0x06f6, B:361:0x06fc, B:363:0x0700, B:366:0x070d, B:370:0x0729, B:367:0x071a, B:369:0x0720), top: B:394:0x06b0 }] */
    /* JADX WARN: Code duplicated, block: B:348:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:371:0x072c A[Catch: all -> 0x070b, TryCatch #25 {all -> 0x070b, blocks: (B:342:0x06b0, B:344:0x06c2, B:371:0x072c, B:373:0x0732, B:346:0x06c8, B:352:0x06d8, B:355:0x06e4, B:357:0x06f0, B:359:0x06f6, B:361:0x06fc, B:363:0x0700, B:366:0x070d, B:370:0x0729, B:367:0x071a, B:369:0x0720), top: B:394:0x06b0 }] */
    /* JADX WARN: Code duplicated, block: B:373:0x0732 A[Catch: all -> 0x070b, TRY_LEAVE, TryCatch #25 {all -> 0x070b, blocks: (B:342:0x06b0, B:344:0x06c2, B:371:0x072c, B:373:0x0732, B:346:0x06c8, B:352:0x06d8, B:355:0x06e4, B:357:0x06f0, B:359:0x06f6, B:361:0x06fc, B:363:0x0700, B:366:0x070d, B:370:0x0729, B:367:0x071a, B:369:0x0720), top: B:394:0x06b0 }] */
    /* JADX WARN: Code duplicated, block: B:375:0x073b A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:38:0x00fa A[Catch: all -> 0x010d, InterruptedException -> 0x0459, TryCatch #15 {InterruptedException -> 0x0459, blocks: (B:59:0x0154, B:29:0x00e2, B:38:0x00fa, B:40:0x0104, B:36:0x00f6), top: B:387:0x0154 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0104 A[Catch: all -> 0x010d, InterruptedException -> 0x0459, TRY_LEAVE, TryCatch #15 {InterruptedException -> 0x0459, blocks: (B:59:0x0154, B:29:0x00e2, B:38:0x00fa, B:40:0x0104, B:36:0x00f6), top: B:387:0x0154 }] */
    /* JADX WARN: Code duplicated, block: B:440:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:441:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:442:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0116  */
    /* JADX WARN: Code duplicated, block: B:47:0x0119  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v107, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v147, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v153, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v65, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v42, types: [T, dn5] */
    /* JADX WARN: Type inference failed for: r14v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13, types: [T] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21, types: [T] */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v43 */
    /* JADX WARN: Type inference failed for: r14v44 */
    /* JADX WARN: Type inference failed for: r14v51 */
    /* JADX WARN: Type inference failed for: r14v56 */
    /* JADX WARN: Type inference failed for: r14v57, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v60 */
    /* JADX WARN: Type inference failed for: r14v61 */
    /* JADX WARN: Type inference failed for: r14v68 */
    /* JADX WARN: Type inference failed for: r14v69 */
    /* JADX WARN: Type inference failed for: r14v7, types: [T] */
    /* JADX WARN: Type inference failed for: r14v70 */
    /* JADX WARN: Type inference failed for: r14v71 */
    /* JADX WARN: Type inference failed for: r14v72 */
    /* JADX WARN: Type inference failed for: r14v73 */
    /* JADX WARN: Type inference failed for: r14v74 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v55, types: [T, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r4v101 */
    /* JADX WARN: Type inference failed for: r4v102 */
    /* JADX WARN: Type inference failed for: r4v94, types: [java.util.ArrayDeque, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v97, types: [T, java.util.ArrayDeque] */
    /* JADX WARN: Type inference failed for: r6v1, types: [T] */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    public final void invoke(s46 s46Var) throws Throwable {
        long j;
        ?? r14;
        ?? r15;
        ?? r16;
        long j2;
        dn5 dn5Var;
        long j3;
        Throwable th;
        String str;
        dn5 dn5Var2;
        boolean zB;
        ?? r17;
        ?? r18;
        dn5 dn5Var3;
        boolean z;
        long j4;
        String str2;
        dn5 dn5Var4;
        boolean zB2;
        ?? r19;
        boolean z2;
        boolean z3;
        ?? r110;
        dn5 dn5Var5;
        boolean z4;
        String str3;
        dn5 dn5Var6;
        boolean zB3;
        ?? r111;
        boolean zB4;
        long jMin;
        boolean zB5;
        long j5;
        boolean z5;
        dn5 dn5Var7;
        boolean z6;
        boolean z7;
        int i2;
        s46 s46Var2 = s46Var;
        s46Var2.getClass();
        a aVar = (a) this.receiver;
        String str4 = "ended_before_capture";
        String str5 = "not_admitted";
        in5 in5VarF = ((in5) aVar.a.invoke()).f();
        y62 y62Var = s46Var2.a;
        long j6 = s46Var2.b;
        long j7 = s46Var2.e;
        long j8 = s46Var2.f;
        long j9 = s46Var2.g;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        long j10 = j9;
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        ref$ObjectRef3.element = kotlin.collections.b.d();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        Ref$ObjectRef ref$ObjectRef4 = ref$ObjectRef3;
        Ref$ObjectRef ref$ObjectRef5 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef6 = new Ref$ObjectRef();
        ref$ObjectRef6.element = "not_requested";
        long j11 = 0;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        int i3 = 0;
        int i4 = 0;
        ?? r6 = "awaiting_admission";
        while (true) {
            String str6 = str4;
            try {
                try {
                    if (s46Var2.c.a(s46Var2.d)) {
                        try {
                            if (((AtomicLong) y62Var.f).get() == 0) {
                                try {
                                    long jUptimeMillis = SystemClock.uptimeMillis() - j7;
                                    dn5 dn5Var8 = (dn5) ref$ObjectRef5.element;
                                    if (dn5Var8 != null) {
                                        z2 = true;
                                        zB4 = Intrinsics.b(dn5Var8.b(), Boolean.FALSE);
                                    } else {
                                        z2 = true;
                                        zB4 = false;
                                    }
                                    j = j6;
                                    try {
                                        long jMin2 = 1000;
                                        if (jUptimeMillis > in5VarF.d + 10000) {
                                            str5 = str5;
                                        } else {
                                            try {
                                                long j12 = in5VarF.b;
                                                if (jUptimeMillis < j12) {
                                                    try {
                                                        str5 = str5;
                                                        try {
                                                            jMin2 = Math.min(j12 / 2, j12 - jUptimeMillis);
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            y62Var = y62Var;
                                                            ref$ObjectRef2 = ref$ObjectRef2;
                                                            r6 = r6;
                                                            in5VarF = in5VarF;
                                                            ref$BooleanRef = ref$BooleanRef;
                                                            ref$ObjectRef6 = ref$ObjectRef6;
                                                            ref$ObjectRef = ref$ObjectRef;
                                                            j2 = j10;
                                                            ref$ObjectRef4 = ref$ObjectRef4;
                                                            s46Var2 = s46Var;
                                                            r16 = r6;
                                                            dn5Var = (dn5) ref$ObjectRef5.element;
                                                            if (dn5Var != null) {
                                                                dn5Var.b.set(false);
                                                                Unit unit = Unit.a;
                                                            }
                                                            if (Intrinsics.b(ref$ObjectRef6.element, r16)) {
                                                                dn5Var2 = (dn5) ref$ObjectRef5.element;
                                                                if (dn5Var2 != null) {
                                                                    zB = Intrinsics.b(dn5Var2.b(), Boolean.FALSE);
                                                                } else {
                                                                    zB = false;
                                                                }
                                                                if (zB) {
                                                                    r17 = str5;
                                                                } else {
                                                                    r17 = str6;
                                                                }
                                                                ref$ObjectRef6.element = r17;
                                                            }
                                                            try {
                                                                j3 = ((AtomicLong) y62Var.f).get();
                                                                th = th;
                                                                if (s46Var2.c.a(s46Var2.d)) {
                                                                    long j13 = j2;
                                                                    long j14 = y62Var.b;
                                                                    if (j3 >= j7) {
                                                                        str = (String) ref$ObjectRef.element;
                                                                        if (str != null) {
                                                                            aVar.e.invoke(str);
                                                                            Unit unit2 = Unit.a;
                                                                        }
                                                                    } else {
                                                                        str = (String) ref$ObjectRef.element;
                                                                        if (str != null) {
                                                                            aVar.e.invoke(str);
                                                                            Unit unit3 = Unit.a;
                                                                        }
                                                                    }
                                                                } else {
                                                                    long j15 = j2;
                                                                    long j16 = y62Var.b;
                                                                    if (j3 >= j7) {
                                                                        str = (String) ref$ObjectRef.element;
                                                                        if (str != null) {
                                                                            aVar.e.invoke(str);
                                                                            Unit unit4 = Unit.a;
                                                                        }
                                                                    } else {
                                                                        str = (String) ref$ObjectRef.element;
                                                                        if (str != null) {
                                                                            aVar.e.invoke(str);
                                                                            Unit unit5 = Unit.a;
                                                                        }
                                                                    }
                                                                }
                                                                if (z10) {
                                                                    throw th;
                                                                }
                                                                throw th;
                                                            } finally {
                                                                if (z10) {
                                                                    aVar.f.invoke(null);
                                                                }
                                                            }
                                                        }
                                                    } catch (InterruptedException unused) {
                                                        str5 = str5;
                                                        y62Var = y62Var;
                                                        ref$ObjectRef2 = ref$ObjectRef2;
                                                        r6 = r6;
                                                        in5VarF = in5VarF;
                                                        ref$BooleanRef = ref$BooleanRef;
                                                        ref$ObjectRef6 = ref$ObjectRef6;
                                                        ref$ObjectRef = ref$ObjectRef;
                                                        j2 = j10;
                                                        ref$ObjectRef4 = ref$ObjectRef4;
                                                        s46Var2 = s46Var;
                                                        r18 = r6;
                                                        dn5Var3 = (dn5) ref$ObjectRef5.element;
                                                        if (dn5Var3 != null) {
                                                            z = false;
                                                            dn5Var3.b.set(false);
                                                            Unit unit6 = Unit.a;
                                                        } else {
                                                            z = false;
                                                        }
                                                        if (Intrinsics.b(ref$ObjectRef6.element, r18)) {
                                                            dn5Var4 = (dn5) ref$ObjectRef5.element;
                                                            if (dn5Var4 != null) {
                                                                zB2 = Intrinsics.b(dn5Var4.b(), Boolean.FALSE);
                                                            } else {
                                                                zB2 = z;
                                                            }
                                                            if (zB2) {
                                                                r19 = str5;
                                                            } else {
                                                                r19 = str6;
                                                            }
                                                            ref$ObjectRef6.element = r19;
                                                        }
                                                        try {
                                                            j4 = ((AtomicLong) y62Var.f).get();
                                                            if (s46Var2.c.a(s46Var2.d)) {
                                                                long j17 = j2;
                                                                long j18 = y62Var.b;
                                                                if (j4 >= j7) {
                                                                    str2 = (String) ref$ObjectRef.element;
                                                                    if (str2 != null) {
                                                                        aVar.e.invoke(str2);
                                                                        Unit unit7 = Unit.a;
                                                                    }
                                                                } else {
                                                                    str2 = (String) ref$ObjectRef.element;
                                                                    if (str2 != null) {
                                                                        aVar.e.invoke(str2);
                                                                        Unit unit8 = Unit.a;
                                                                    }
                                                                }
                                                            } else {
                                                                long j19 = j2;
                                                                long j110 = y62Var.b;
                                                                if (j4 >= j7) {
                                                                    str2 = (String) ref$ObjectRef.element;
                                                                    if (str2 != null) {
                                                                        aVar.e.invoke(str2);
                                                                        Unit unit9 = Unit.a;
                                                                    }
                                                                } else {
                                                                    str2 = (String) ref$ObjectRef.element;
                                                                    if (str2 != null) {
                                                                        aVar.e.invoke(str2);
                                                                        Unit unit10 = Unit.a;
                                                                    }
                                                                }
                                                            }
                                                            if (z10) {
                                                                return;
                                                            } else {
                                                                return;
                                                            }
                                                        } finally {
                                                            if (z10) {
                                                                aVar.f.invoke(null);
                                                            }
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        str5 = str5;
                                                    }
                                                } else {
                                                    str5 = str5;
                                                    if (!zB4) {
                                                        jMin = in5VarF.e;
                                                    }
                                                    if (!z8) {
                                                        jMin = Math.min(jMin, in5VarF.c - jUptimeMillis);
                                                    }
                                                    if (!z9) {
                                                        jMin = Math.min(jMin, in5VarF.d - jUptimeMillis);
                                                    }
                                                    if (jMin < 1) {
                                                        jMin2 = 1;
                                                    } else {
                                                        jMin2 = jMin;
                                                    }
                                                }
                                                jMin = jMin2;
                                                if (!z8) {
                                                    jMin = Math.min(jMin, in5VarF.c - jUptimeMillis);
                                                }
                                                if (!z9) {
                                                    jMin = Math.min(jMin, in5VarF.d - jUptimeMillis);
                                                }
                                                if (jMin < 1) {
                                                    jMin2 = 1;
                                                } else {
                                                    jMin2 = jMin;
                                                }
                                            } catch (InterruptedException unused2) {
                                                str5 = str5;
                                                ref$ObjectRef2 = ref$ObjectRef2;
                                                r6 = r6;
                                                in5VarF = in5VarF;
                                                ref$BooleanRef = ref$BooleanRef;
                                                ref$ObjectRef6 = ref$ObjectRef6;
                                                j2 = j10;
                                                ref$ObjectRef4 = ref$ObjectRef4;
                                                y62Var = y62Var;
                                                ref$ObjectRef = ref$ObjectRef;
                                                s46Var2 = s46Var;
                                                r18 = r6;
                                                dn5Var3 = (dn5) ref$ObjectRef5.element;
                                                if (dn5Var3 != null) {
                                                    z = false;
                                                    dn5Var3.b.set(false);
                                                    Unit unit11 = Unit.a;
                                                } else {
                                                    z = false;
                                                }
                                                if (Intrinsics.b(ref$ObjectRef6.element, r18)) {
                                                    dn5Var4 = (dn5) ref$ObjectRef5.element;
                                                    if (dn5Var4 != null) {
                                                        zB2 = Intrinsics.b(dn5Var4.b(), Boolean.FALSE);
                                                    } else {
                                                        zB2 = z;
                                                    }
                                                    if (zB2) {
                                                        r19 = str5;
                                                    } else {
                                                        r19 = str6;
                                                    }
                                                    ref$ObjectRef6.element = r19;
                                                }
                                                j4 = ((AtomicLong) y62Var.f).get();
                                                if (s46Var2.c.a(s46Var2.d)) {
                                                    long j111 = j2;
                                                    long j112 = y62Var.b;
                                                    if (j4 >= j7) {
                                                        str2 = (String) ref$ObjectRef.element;
                                                        if (str2 != null) {
                                                            aVar.e.invoke(str2);
                                                            Unit unit12 = Unit.a;
                                                        }
                                                    } else {
                                                        str2 = (String) ref$ObjectRef.element;
                                                        if (str2 != null) {
                                                            aVar.e.invoke(str2);
                                                            Unit unit13 = Unit.a;
                                                        }
                                                    }
                                                } else {
                                                    long j113 = j2;
                                                    long j114 = y62Var.b;
                                                    if (j4 >= j7) {
                                                        str2 = (String) ref$ObjectRef.element;
                                                        if (str2 != null) {
                                                            aVar.e.invoke(str2);
                                                            Unit unit14 = Unit.a;
                                                        }
                                                    } else {
                                                        str2 = (String) ref$ObjectRef.element;
                                                        if (str2 != null) {
                                                            aVar.e.invoke(str2);
                                                            Unit unit15 = Unit.a;
                                                        }
                                                    }
                                                }
                                                if (z10) {
                                                    return;
                                                } else {
                                                    return;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                j2 = j10;
                                                ref$ObjectRef4 = ref$ObjectRef4;
                                                y62Var = y62Var;
                                                ref$ObjectRef = ref$ObjectRef;
                                                s46Var2 = s46Var;
                                                r16 = r6;
                                                dn5Var = (dn5) ref$ObjectRef5.element;
                                                if (dn5Var != null) {
                                                    dn5Var.b.set(false);
                                                    Unit unit16 = Unit.a;
                                                }
                                                if (Intrinsics.b(ref$ObjectRef6.element, r16)) {
                                                    dn5Var2 = (dn5) ref$ObjectRef5.element;
                                                    if (dn5Var2 != null) {
                                                        zB = Intrinsics.b(dn5Var2.b(), Boolean.FALSE);
                                                    } else {
                                                        zB = false;
                                                    }
                                                    if (zB) {
                                                        r17 = str5;
                                                    } else {
                                                        r17 = str6;
                                                    }
                                                    ref$ObjectRef6.element = r17;
                                                }
                                                j3 = ((AtomicLong) y62Var.f).get();
                                                th = th;
                                                if (s46Var2.c.a(s46Var2.d)) {
                                                    long j115 = j2;
                                                    long j116 = y62Var.b;
                                                    if (j3 >= j7) {
                                                        str = (String) ref$ObjectRef.element;
                                                        if (str != null) {
                                                            aVar.e.invoke(str);
                                                            Unit unit17 = Unit.a;
                                                        }
                                                    } else {
                                                        str = (String) ref$ObjectRef.element;
                                                        if (str != null) {
                                                            aVar.e.invoke(str);
                                                            Unit unit18 = Unit.a;
                                                        }
                                                    }
                                                } else {
                                                    long j117 = j2;
                                                    long j118 = y62Var.b;
                                                    if (j3 >= j7) {
                                                        str = (String) ref$ObjectRef.element;
                                                        if (str != null) {
                                                            aVar.e.invoke(str);
                                                            Unit unit19 = Unit.a;
                                                        }
                                                    } else {
                                                        str = (String) ref$ObjectRef.element;
                                                        if (str != null) {
                                                            aVar.e.invoke(str);
                                                            Unit unit110 = Unit.a;
                                                        }
                                                    }
                                                }
                                                if (z10) {
                                                    throw th;
                                                }
                                                throw th;
                                            }
                                        }
                                        try {
                                            try {
                                                long jUptimeMillis2 = SystemClock.uptimeMillis();
                                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                                Thread.sleep(jMin2);
                                                long jUptimeMillis3 = SystemClock.uptimeMillis() - jUptimeMillis2;
                                                long jElapsedRealtime2 = (SystemClock.elapsedRealtime() - jElapsedRealtime) - jUptimeMillis3;
                                                boolean z11 = jUptimeMillis3 > jMin2 + Math.max(250L, in5VarF.b) ? z2 : false;
                                                ref$BooleanRef.element = (ref$BooleanRef.element || z11) ? z2 : false;
                                                try {
                                                    if (((AtomicLong) y62Var.f).get() <= 0) {
                                                        if (jElapsedRealtime2 <= 100 && ((Number) aVar.g.invoke()).longValue() == j && ((in5) aVar.a.invoke()).a && ((Boolean) aVar.b.invoke()).booleanValue() && !Debug.isDebuggerConnected()) {
                                                            long jUptimeMillis4 = SystemClock.uptimeMillis();
                                                            long j20 = jUptimeMillis4 - j7;
                                                            dn5 dn5Var9 = (dn5) ref$ObjectRef5.element;
                                                            if (dn5Var9 != null) {
                                                                try {
                                                                    zB5 = Intrinsics.b(dn5Var9.b(), Boolean.FALSE);
                                                                } catch (InterruptedException unused3) {
                                                                    r15 = r6;
                                                                    j2 = j10;
                                                                    r18 = r15;
                                                                    dn5Var3 = (dn5) ref$ObjectRef5.element;
                                                                    if (dn5Var3 != null) {
                                                                        z = false;
                                                                        dn5Var3.b.set(false);
                                                                        Unit unit111 = Unit.a;
                                                                    } else {
                                                                        z = false;
                                                                    }
                                                                    if (Intrinsics.b(ref$ObjectRef6.element, r18)) {
                                                                        dn5Var4 = (dn5) ref$ObjectRef5.element;
                                                                        if (dn5Var4 != null) {
                                                                            zB2 = Intrinsics.b(dn5Var4.b(), Boolean.FALSE);
                                                                        } else {
                                                                            zB2 = z;
                                                                        }
                                                                        if (zB2) {
                                                                            r19 = str5;
                                                                        } else {
                                                                            r19 = str6;
                                                                        }
                                                                        ref$ObjectRef6.element = r19;
                                                                    }
                                                                    j4 = ((AtomicLong) y62Var.f).get();
                                                                    if (s46Var2.c.a(s46Var2.d)) {
                                                                        long j119 = j2;
                                                                        long j1110 = y62Var.b;
                                                                        if (j4 >= j7) {
                                                                            str2 = (String) ref$ObjectRef.element;
                                                                            if (str2 != null) {
                                                                                aVar.e.invoke(str2);
                                                                                Unit unit112 = Unit.a;
                                                                            }
                                                                        } else {
                                                                            str2 = (String) ref$ObjectRef.element;
                                                                            if (str2 != null) {
                                                                                aVar.e.invoke(str2);
                                                                                Unit unit113 = Unit.a;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        long j1111 = j2;
                                                                        long j1112 = y62Var.b;
                                                                        if (j4 >= j7) {
                                                                            str2 = (String) ref$ObjectRef.element;
                                                                            if (str2 != null) {
                                                                                aVar.e.invoke(str2);
                                                                                Unit unit114 = Unit.a;
                                                                            }
                                                                        } else {
                                                                            str2 = (String) ref$ObjectRef.element;
                                                                            if (str2 != null) {
                                                                                aVar.e.invoke(str2);
                                                                                Unit unit115 = Unit.a;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (z10) {
                                                                        return;
                                                                    } else {
                                                                        return;
                                                                    }
                                                                }
                                                            } else {
                                                                zB5 = false;
                                                            }
                                                            if (zB5 && z10) {
                                                                try {
                                                                    aVar.f.invoke(null);
                                                                    z10 = false;
                                                                } catch (InterruptedException unused4) {
                                                                    z10 = false;
                                                                    r15 = r6;
                                                                    j2 = j10;
                                                                    r18 = r15;
                                                                    dn5Var3 = (dn5) ref$ObjectRef5.element;
                                                                    if (dn5Var3 != null) {
                                                                        z = false;
                                                                        dn5Var3.b.set(false);
                                                                        Unit unit116 = Unit.a;
                                                                    } else {
                                                                        z = false;
                                                                    }
                                                                    if (Intrinsics.b(ref$ObjectRef6.element, r18)) {
                                                                        dn5Var4 = (dn5) ref$ObjectRef5.element;
                                                                        if (dn5Var4 != null) {
                                                                            zB2 = Intrinsics.b(dn5Var4.b(), Boolean.FALSE);
                                                                        } else {
                                                                            zB2 = z;
                                                                        }
                                                                        if (zB2) {
                                                                            r19 = str5;
                                                                        } else {
                                                                            r19 = str6;
                                                                        }
                                                                        ref$ObjectRef6.element = r19;
                                                                    }
                                                                    j4 = ((AtomicLong) y62Var.f).get();
                                                                    if (s46Var2.c.a(s46Var2.d)) {
                                                                        long j1113 = j2;
                                                                        long j1114 = y62Var.b;
                                                                        if (j4 >= j7) {
                                                                            str2 = (String) ref$ObjectRef.element;
                                                                            if (str2 != null) {
                                                                                aVar.e.invoke(str2);
                                                                                Unit unit117 = Unit.a;
                                                                            }
                                                                        } else {
                                                                            str2 = (String) ref$ObjectRef.element;
                                                                            if (str2 != null) {
                                                                                aVar.e.invoke(str2);
                                                                                Unit unit118 = Unit.a;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        long j1115 = j2;
                                                                        long j1116 = y62Var.b;
                                                                        if (j4 >= j7) {
                                                                            str2 = (String) ref$ObjectRef.element;
                                                                            if (str2 != null) {
                                                                                aVar.e.invoke(str2);
                                                                                Unit unit119 = Unit.a;
                                                                            }
                                                                        } else {
                                                                            str2 = (String) ref$ObjectRef.element;
                                                                            if (str2 != null) {
                                                                                aVar.e.invoke(str2);
                                                                                Unit unit1110 = Unit.a;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (z10) {
                                                                        return;
                                                                    } else {
                                                                        return;
                                                                    }
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    z10 = false;
                                                                    r14 = r6;
                                                                    j2 = j10;
                                                                    r16 = r14;
                                                                    dn5Var = (dn5) ref$ObjectRef5.element;
                                                                    if (dn5Var != null) {
                                                                        dn5Var.b.set(false);
                                                                        Unit unit120 = Unit.a;
                                                                    }
                                                                    if (Intrinsics.b(ref$ObjectRef6.element, r16)) {
                                                                        dn5Var2 = (dn5) ref$ObjectRef5.element;
                                                                        if (dn5Var2 != null) {
                                                                            zB = Intrinsics.b(dn5Var2.b(), Boolean.FALSE);
                                                                        } else {
                                                                            zB = false;
                                                                        }
                                                                        if (zB) {
                                                                            r17 = str5;
                                                                        } else {
                                                                            r17 = str6;
                                                                        }
                                                                        ref$ObjectRef6.element = r17;
                                                                    }
                                                                    j3 = ((AtomicLong) y62Var.f).get();
                                                                    th = th;
                                                                    if (s46Var2.c.a(s46Var2.d)) {
                                                                        long j1117 = j2;
                                                                        long j1118 = y62Var.b;
                                                                        if (j3 >= j7) {
                                                                            str = (String) ref$ObjectRef.element;
                                                                            if (str != null) {
                                                                                aVar.e.invoke(str);
                                                                                Unit unit1111 = Unit.a;
                                                                            }
                                                                        } else {
                                                                            str = (String) ref$ObjectRef.element;
                                                                            if (str != null) {
                                                                                aVar.e.invoke(str);
                                                                                Unit unit1112 = Unit.a;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        long j1119 = j2;
                                                                        long j11110 = y62Var.b;
                                                                        if (j3 >= j7) {
                                                                            str = (String) ref$ObjectRef.element;
                                                                            if (str != null) {
                                                                                aVar.e.invoke(str);
                                                                                Unit unit1113 = Unit.a;
                                                                            }
                                                                        } else {
                                                                            str = (String) ref$ObjectRef.element;
                                                                            if (str != null) {
                                                                                aVar.e.invoke(str);
                                                                                Unit unit1114 = Unit.a;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (z10) {
                                                                        throw th;
                                                                    }
                                                                    throw th;
                                                                }
                                                            }
                                                            dn5 dn5Var10 = (dn5) ref$ObjectRef5.element;
                                                            if (!(dn5Var10 != null ? Intrinsics.b(dn5Var10.b(), Boolean.FALSE) : false) && j20 >= in5VarF.b && jUptimeMillis4 - j11 >= in5VarF.e) {
                                                                if (!z10) {
                                                                    try {
                                                                        aVar.f.invoke(Long.valueOf(j10));
                                                                        z10 = z2;
                                                                    } catch (InterruptedException unused5) {
                                                                        z10 = z2;
                                                                        r15 = r6;
                                                                        j2 = j10;
                                                                        r18 = r15;
                                                                        dn5Var3 = (dn5) ref$ObjectRef5.element;
                                                                        if (dn5Var3 != null) {
                                                                            z = false;
                                                                            dn5Var3.b.set(false);
                                                                            Unit unit1115 = Unit.a;
                                                                        } else {
                                                                            z = false;
                                                                        }
                                                                        if (Intrinsics.b(ref$ObjectRef6.element, r18)) {
                                                                            dn5Var4 = (dn5) ref$ObjectRef5.element;
                                                                            if (dn5Var4 != null) {
                                                                                zB2 = Intrinsics.b(dn5Var4.b(), Boolean.FALSE);
                                                                            } else {
                                                                                zB2 = z;
                                                                            }
                                                                            if (zB2) {
                                                                                r19 = str5;
                                                                            } else {
                                                                                r19 = str6;
                                                                            }
                                                                            ref$ObjectRef6.element = r19;
                                                                        }
                                                                        j4 = ((AtomicLong) y62Var.f).get();
                                                                        if (s46Var2.c.a(s46Var2.d)) {
                                                                            long j11111 = j2;
                                                                            long j11112 = y62Var.b;
                                                                            if (j4 >= j7) {
                                                                                str2 = (String) ref$ObjectRef.element;
                                                                                if (str2 != null) {
                                                                                    aVar.e.invoke(str2);
                                                                                    Unit unit1116 = Unit.a;
                                                                                }
                                                                            } else {
                                                                                str2 = (String) ref$ObjectRef.element;
                                                                                if (str2 != null) {
                                                                                    aVar.e.invoke(str2);
                                                                                    Unit unit1117 = Unit.a;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            long j11113 = j2;
                                                                            long j11114 = y62Var.b;
                                                                            if (j4 >= j7) {
                                                                                str2 = (String) ref$ObjectRef.element;
                                                                                if (str2 != null) {
                                                                                    aVar.e.invoke(str2);
                                                                                    Unit unit1118 = Unit.a;
                                                                                }
                                                                            } else {
                                                                                str2 = (String) ref$ObjectRef.element;
                                                                                if (str2 != null) {
                                                                                    aVar.e.invoke(str2);
                                                                                    Unit unit1119 = Unit.a;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (z10) {
                                                                            return;
                                                                        } else {
                                                                            return;
                                                                        }
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        z10 = z2;
                                                                        r14 = r6;
                                                                        j2 = j10;
                                                                        r16 = r14;
                                                                        dn5Var = (dn5) ref$ObjectRef5.element;
                                                                        if (dn5Var != null) {
                                                                            dn5Var.b.set(false);
                                                                            Unit unit121 = Unit.a;
                                                                        }
                                                                        if (Intrinsics.b(ref$ObjectRef6.element, r16)) {
                                                                            dn5Var2 = (dn5) ref$ObjectRef5.element;
                                                                            if (dn5Var2 != null) {
                                                                                zB = Intrinsics.b(dn5Var2.b(), Boolean.FALSE);
                                                                            } else {
                                                                                zB = false;
                                                                            }
                                                                            if (zB) {
                                                                                r17 = str5;
                                                                            } else {
                                                                                r17 = str6;
                                                                            }
                                                                            ref$ObjectRef6.element = r17;
                                                                        }
                                                                        j3 = ((AtomicLong) y62Var.f).get();
                                                                        th = th;
                                                                        if (s46Var2.c.a(s46Var2.d)) {
                                                                            long j11115 = j2;
                                                                            long j11116 = y62Var.b;
                                                                            if (j3 >= j7) {
                                                                                str = (String) ref$ObjectRef.element;
                                                                                if (str != null) {
                                                                                    aVar.e.invoke(str);
                                                                                    Unit unit11110 = Unit.a;
                                                                                }
                                                                            } else {
                                                                                str = (String) ref$ObjectRef.element;
                                                                                if (str != null) {
                                                                                    aVar.e.invoke(str);
                                                                                    Unit unit11111 = Unit.a;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            long j11117 = j2;
                                                                            long j11118 = y62Var.b;
                                                                            if (j3 >= j7) {
                                                                                str = (String) ref$ObjectRef.element;
                                                                                if (str != null) {
                                                                                    aVar.e.invoke(str);
                                                                                    Unit unit11112 = Unit.a;
                                                                                }
                                                                            } else {
                                                                                str = (String) ref$ObjectRef.element;
                                                                                if (str != null) {
                                                                                    aVar.e.invoke(str);
                                                                                    Unit unit11113 = Unit.a;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (z10) {
                                                                            throw th;
                                                                        }
                                                                        throw th;
                                                                    }
                                                                }
                                                                ArrayDeque arrayDeque = (ArrayDeque) ref$ObjectRef2.element;
                                                                ?? r4 = arrayDeque;
                                                                if (arrayDeque == null) {
                                                                    ?? arrayDeque2 = new ArrayDeque(128);
                                                                    ref$ObjectRef2.element = arrayDeque2;
                                                                    r4 = arrayDeque2;
                                                                }
                                                                StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                                                                if (((AtomicLong) y62Var.f).get() == 0) {
                                                                    if (((Number) aVar.g.invoke()).longValue() == j) {
                                                                        stackTrace.getClass();
                                                                        ArrayList arrayListH = tv.h(stackTrace);
                                                                        int size = arrayListH.size();
                                                                        int i5 = 0;
                                                                        int length = 0;
                                                                        while (i5 < size) {
                                                                            Object obj = arrayListH.get(i5);
                                                                            i5++;
                                                                            length = (((String) obj).length() * 3) + length;
                                                                        }
                                                                        int i6 = i4;
                                                                        while (true) {
                                                                            if (r4.isEmpty()) {
                                                                                i2 = i6;
                                                                                break;
                                                                            }
                                                                            if (i6 < 128) {
                                                                                i2 = i6;
                                                                                if (i3 + length <= 614400) {
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                i2 = i6;
                                                                            }
                                                                            hn5 hn5Var = (hn5) r4.getFirst();
                                                                            int i7 = hn5Var.c - 1;
                                                                            hn5Var.c = i7;
                                                                            i6 = i2 - 1;
                                                                            if (i7 == 0) {
                                                                                i3 -= ((hn5) r4.removeFirst()).b;
                                                                            }
                                                                        }
                                                                        hn5 hn5Var2 = (hn5) r4.peekLast();
                                                                        if (Intrinsics.b(hn5Var2 != null ? hn5Var2.a : null, arrayListH)) {
                                                                            ((hn5) r4.getLast()).c++;
                                                                        } else {
                                                                            r4.addLast(new hn5(arrayListH, length));
                                                                            i3 += length;
                                                                            Unit unit20 = Unit.a;
                                                                        }
                                                                        i4 = i2 + 1;
                                                                        j11 = jUptimeMillis4;
                                                                    }
                                                                }
                                                            }
                                                            if (z8 || j20 < in5VarF.c) {
                                                                y62Var = y62Var;
                                                                ref$ObjectRef2 = ref$ObjectRef2;
                                                                in5VarF = in5VarF;
                                                                ref$BooleanRef = ref$BooleanRef;
                                                                ref$ObjectRef6 = ref$ObjectRef6;
                                                                ref$ObjectRef = ref$ObjectRef;
                                                                j2 = j10;
                                                                j5 = j20;
                                                                r6 = r6;
                                                                ref$ObjectRef4 = ref$ObjectRef4;
                                                                z5 = z8;
                                                            } else {
                                                                ref$ObjectRef.element = UUID.randomUUID().toString();
                                                                a aVar2 = aVar;
                                                                Ref$ObjectRef ref$ObjectRef7 = ref$ObjectRef2;
                                                                try {
                                                                    gn5 gn5Var = new gn5(y62Var, s46Var2, aVar2, j);
                                                                    j = j;
                                                                    try {
                                                                        ref$ObjectRef5.element = new dn5(gn5Var);
                                                                        ref$ObjectRef6.element = r6;
                                                                        lq lqVar = aVar2.d;
                                                                        y62 y62Var2 = y62Var;
                                                                        ref$ObjectRef = ref$ObjectRef;
                                                                        y62Var = y62Var2;
                                                                        in5VarF = in5VarF;
                                                                        ref$BooleanRef = ref$BooleanRef;
                                                                        ref$ObjectRef2 = ref$ObjectRef7;
                                                                        ref$ObjectRef6 = ref$ObjectRef6;
                                                                        j5 = j20;
                                                                        aVar = aVar2;
                                                                        r6 = r6;
                                                                        j2 = j10;
                                                                        ref$ObjectRef4 = ref$ObjectRef4;
                                                                        try {
                                                                            lqVar.invoke(a.a(ref$ObjectRef, j2, in5VarF, ref$ObjectRef2, ref$ObjectRef4, ref$BooleanRef, ref$ObjectRef5, ref$ObjectRef6, aVar, j5, false));
                                                                            z5 = z2;
                                                                            r6 = r6;
                                                                        } catch (InterruptedException unused6) {
                                                                            s46Var2 = s46Var;
                                                                            r18 = r6;
                                                                            dn5Var3 = (dn5) ref$ObjectRef5.element;
                                                                            if (dn5Var3 != null) {
                                                                                z = false;
                                                                                dn5Var3.b.set(false);
                                                                                Unit unit11114 = Unit.a;
                                                                            } else {
                                                                                z = false;
                                                                            }
                                                                            if (Intrinsics.b(ref$ObjectRef6.element, r18)) {
                                                                                dn5Var4 = (dn5) ref$ObjectRef5.element;
                                                                                if (dn5Var4 != null) {
                                                                                    zB2 = Intrinsics.b(dn5Var4.b(), Boolean.FALSE);
                                                                                } else {
                                                                                    zB2 = z;
                                                                                }
                                                                                if (zB2) {
                                                                                    r19 = str5;
                                                                                } else {
                                                                                    r19 = str6;
                                                                                }
                                                                                ref$ObjectRef6.element = r19;
                                                                            }
                                                                            j4 = ((AtomicLong) y62Var.f).get();
                                                                            if (s46Var2.c.a(s46Var2.d)) {
                                                                                long j11119 = j2;
                                                                                long j111110 = y62Var.b;
                                                                                if (j4 >= j7) {
                                                                                    str2 = (String) ref$ObjectRef.element;
                                                                                    if (str2 != null) {
                                                                                        aVar.e.invoke(str2);
                                                                                        Unit unit11115 = Unit.a;
                                                                                    }
                                                                                } else {
                                                                                    str2 = (String) ref$ObjectRef.element;
                                                                                    if (str2 != null) {
                                                                                        aVar.e.invoke(str2);
                                                                                        Unit unit11116 = Unit.a;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                long j111111 = j2;
                                                                                long j111112 = y62Var.b;
                                                                                if (j4 >= j7) {
                                                                                    str2 = (String) ref$ObjectRef.element;
                                                                                    if (str2 != null) {
                                                                                        aVar.e.invoke(str2);
                                                                                        Unit unit11117 = Unit.a;
                                                                                    }
                                                                                } else {
                                                                                    str2 = (String) ref$ObjectRef.element;
                                                                                    if (str2 != null) {
                                                                                        aVar.e.invoke(str2);
                                                                                        Unit unit11118 = Unit.a;
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (z10) {
                                                                                return;
                                                                            } else {
                                                                                return;
                                                                            }
                                                                        } catch (Throwable th7) {
                                                                            th = th7;
                                                                            s46Var2 = s46Var;
                                                                            r16 = r6;
                                                                            dn5Var = (dn5) ref$ObjectRef5.element;
                                                                            if (dn5Var != null) {
                                                                                dn5Var.b.set(false);
                                                                                Unit unit122 = Unit.a;
                                                                            }
                                                                            if (Intrinsics.b(ref$ObjectRef6.element, r16)) {
                                                                                dn5Var2 = (dn5) ref$ObjectRef5.element;
                                                                                if (dn5Var2 != null) {
                                                                                    zB = Intrinsics.b(dn5Var2.b(), Boolean.FALSE);
                                                                                } else {
                                                                                    zB = false;
                                                                                }
                                                                                if (zB) {
                                                                                    r17 = str5;
                                                                                } else {
                                                                                    r17 = str6;
                                                                                }
                                                                                ref$ObjectRef6.element = r17;
                                                                            }
                                                                            j3 = ((AtomicLong) y62Var.f).get();
                                                                            th = th;
                                                                            if (s46Var2.c.a(s46Var2.d)) {
                                                                                long j111113 = j2;
                                                                                long j111114 = y62Var.b;
                                                                                if (j3 >= j7) {
                                                                                    str = (String) ref$ObjectRef.element;
                                                                                    if (str != null) {
                                                                                        aVar.e.invoke(str);
                                                                                        Unit unit11119 = Unit.a;
                                                                                    }
                                                                                } else {
                                                                                    str = (String) ref$ObjectRef.element;
                                                                                    if (str != null) {
                                                                                        aVar.e.invoke(str);
                                                                                        Unit unit111110 = Unit.a;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                long j111115 = j2;
                                                                                long j111116 = y62Var.b;
                                                                                if (j3 >= j7) {
                                                                                    str = (String) ref$ObjectRef.element;
                                                                                    if (str != null) {
                                                                                        aVar.e.invoke(str);
                                                                                        Unit unit111111 = Unit.a;
                                                                                    }
                                                                                } else {
                                                                                    str = (String) ref$ObjectRef.element;
                                                                                    if (str != null) {
                                                                                        aVar.e.invoke(str);
                                                                                        Unit unit111112 = Unit.a;
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (z10) {
                                                                                throw th;
                                                                            }
                                                                            throw th;
                                                                        }
                                                                    } catch (InterruptedException unused7) {
                                                                        r6 = r6;
                                                                        in5VarF = in5VarF;
                                                                        ref$BooleanRef = ref$BooleanRef;
                                                                        ref$ObjectRef2 = ref$ObjectRef7;
                                                                        aVar = aVar2;
                                                                        ref$ObjectRef6 = ref$ObjectRef6;
                                                                        ref$ObjectRef = ref$ObjectRef;
                                                                        j2 = j10;
                                                                        ref$ObjectRef4 = ref$ObjectRef4;
                                                                        s46Var2 = s46Var;
                                                                        r18 = r6;
                                                                        dn5Var3 = (dn5) ref$ObjectRef5.element;
                                                                        if (dn5Var3 != null) {
                                                                            z = false;
                                                                            dn5Var3.b.set(false);
                                                                            Unit unit111113 = Unit.a;
                                                                        } else {
                                                                            z = false;
                                                                        }
                                                                        if (Intrinsics.b(ref$ObjectRef6.element, r18)) {
                                                                            dn5Var4 = (dn5) ref$ObjectRef5.element;
                                                                            if (dn5Var4 != null) {
                                                                                zB2 = Intrinsics.b(dn5Var4.b(), Boolean.FALSE);
                                                                            } else {
                                                                                zB2 = z;
                                                                            }
                                                                            if (zB2) {
                                                                                r19 = str5;
                                                                            } else {
                                                                                r19 = str6;
                                                                            }
                                                                            ref$ObjectRef6.element = r19;
                                                                        }
                                                                        j4 = ((AtomicLong) y62Var.f).get();
                                                                        if (s46Var2.c.a(s46Var2.d)) {
                                                                            long j111117 = j2;
                                                                            long j111118 = y62Var.b;
                                                                            if (j4 >= j7) {
                                                                                str2 = (String) ref$ObjectRef.element;
                                                                                if (str2 != null) {
                                                                                    aVar.e.invoke(str2);
                                                                                    Unit unit111114 = Unit.a;
                                                                                }
                                                                            } else {
                                                                                str2 = (String) ref$ObjectRef.element;
                                                                                if (str2 != null) {
                                                                                    aVar.e.invoke(str2);
                                                                                    Unit unit111115 = Unit.a;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            long j111119 = j2;
                                                                            long j1111110 = y62Var.b;
                                                                            if (j4 >= j7) {
                                                                                str2 = (String) ref$ObjectRef.element;
                                                                                if (str2 != null) {
                                                                                    aVar.e.invoke(str2);
                                                                                    Unit unit111116 = Unit.a;
                                                                                }
                                                                            } else {
                                                                                str2 = (String) ref$ObjectRef.element;
                                                                                if (str2 != null) {
                                                                                    aVar.e.invoke(str2);
                                                                                    Unit unit111117 = Unit.a;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (z10) {
                                                                            return;
                                                                        } else {
                                                                            return;
                                                                        }
                                                                    } catch (Throwable th8) {
                                                                        th = th8;
                                                                        ref$ObjectRef2 = ref$ObjectRef7;
                                                                        aVar = aVar2;
                                                                        j2 = j10;
                                                                        s46Var2 = s46Var;
                                                                        r16 = r6;
                                                                        dn5Var = (dn5) ref$ObjectRef5.element;
                                                                        if (dn5Var != null) {
                                                                            dn5Var.b.set(false);
                                                                            Unit unit123 = Unit.a;
                                                                        }
                                                                        if (Intrinsics.b(ref$ObjectRef6.element, r16)) {
                                                                            dn5Var2 = (dn5) ref$ObjectRef5.element;
                                                                            if (dn5Var2 != null) {
                                                                                zB = Intrinsics.b(dn5Var2.b(), Boolean.FALSE);
                                                                            } else {
                                                                                zB = false;
                                                                            }
                                                                            if (zB) {
                                                                                r17 = str5;
                                                                            } else {
                                                                                r17 = str6;
                                                                            }
                                                                            ref$ObjectRef6.element = r17;
                                                                        }
                                                                        j3 = ((AtomicLong) y62Var.f).get();
                                                                        th = th;
                                                                        if (s46Var2.c.a(s46Var2.d)) {
                                                                            long j1111111 = j2;
                                                                            long j1111112 = y62Var.b;
                                                                            if (j3 >= j7) {
                                                                                str = (String) ref$ObjectRef.element;
                                                                                if (str != null) {
                                                                                    aVar.e.invoke(str);
                                                                                    Unit unit111118 = Unit.a;
                                                                                }
                                                                            } else {
                                                                                str = (String) ref$ObjectRef.element;
                                                                                if (str != null) {
                                                                                    aVar.e.invoke(str);
                                                                                    Unit unit111119 = Unit.a;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            long j1111113 = j2;
                                                                            long j1111114 = y62Var.b;
                                                                            if (j3 >= j7) {
                                                                                str = (String) ref$ObjectRef.element;
                                                                                if (str != null) {
                                                                                    aVar.e.invoke(str);
                                                                                    Unit unit1111110 = Unit.a;
                                                                                }
                                                                            } else {
                                                                                str = (String) ref$ObjectRef.element;
                                                                                if (str != null) {
                                                                                    aVar.e.invoke(str);
                                                                                    Unit unit1111111 = Unit.a;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (z10) {
                                                                            throw th;
                                                                        }
                                                                        throw th;
                                                                    }
                                                                } catch (InterruptedException unused8) {
                                                                    j = j;
                                                                } catch (Throwable th9) {
                                                                    th = th9;
                                                                    j = j;
                                                                }
                                                            }
                                                            if (!Intrinsics.b(ref$ObjectRef6.element, r6) || (dn5Var7 = (dn5) ref$ObjectRef5.element) == null) {
                                                                z8 = z5;
                                                            } else {
                                                                z8 = z5;
                                                                Ref$ObjectRef ref$ObjectRef8 = ref$ObjectRef;
                                                                try {
                                                                    try {
                                                                        if (Intrinsics.b(dn5Var7.b(), Boolean.TRUE) && dn5Var7.c()) {
                                                                            z7 = z2;
                                                                            z6 = z7;
                                                                        } else {
                                                                            z6 = z2;
                                                                            z7 = false;
                                                                        }
                                                                        if (z7 == z6) {
                                                                            try {
                                                                                Thread thread = Looper.getMainLooper().getThread();
                                                                                thread.getClass();
                                                                                kn5 kn5VarD = b.d(thread, new nq(2, ref$ObjectRef5));
                                                                                ref$ObjectRef4.element = kn5VarD.a;
                                                                                ref$ObjectRef6.element = kn5VarD.b;
                                                                                ref$ObjectRef = ref$ObjectRef8;
                                                                                z2 = true;
                                                                                aVar.d.invoke(a.a(ref$ObjectRef, j2, in5VarF, ref$ObjectRef2, ref$ObjectRef4, ref$BooleanRef, ref$ObjectRef5, ref$ObjectRef6, aVar, j5, false));
                                                                            } catch (InterruptedException unused9) {
                                                                                s46Var2 = s46Var;
                                                                                ref$ObjectRef = ref$ObjectRef8;
                                                                                r18 = r6;
                                                                                dn5Var3 = (dn5) ref$ObjectRef5.element;
                                                                                if (dn5Var3 != null) {
                                                                                    z = false;
                                                                                    dn5Var3.b.set(false);
                                                                                    Unit unit1111112 = Unit.a;
                                                                                } else {
                                                                                    z = false;
                                                                                }
                                                                                if (Intrinsics.b(ref$ObjectRef6.element, r18)) {
                                                                                    dn5Var4 = (dn5) ref$ObjectRef5.element;
                                                                                    if (dn5Var4 != null) {
                                                                                        zB2 = Intrinsics.b(dn5Var4.b(), Boolean.FALSE);
                                                                                    } else {
                                                                                        zB2 = z;
                                                                                    }
                                                                                    if (zB2) {
                                                                                        r19 = str5;
                                                                                    } else {
                                                                                        r19 = str6;
                                                                                    }
                                                                                    ref$ObjectRef6.element = r19;
                                                                                }
                                                                                j4 = ((AtomicLong) y62Var.f).get();
                                                                                if (s46Var2.c.a(s46Var2.d) || s46Var2.d.a) {
                                                                                    long j1111115 = j2;
                                                                                    long j1111116 = y62Var.b;
                                                                                    if (j4 >= j7 || j4 <= 0 || j != j1111116) {
                                                                                        str2 = (String) ref$ObjectRef.element;
                                                                                        if (str2 != null) {
                                                                                            aVar.e.invoke(str2);
                                                                                            Unit unit1111113 = Unit.a;
                                                                                        }
                                                                                    } else {
                                                                                        long j21 = y62Var.c - j8;
                                                                                        long j22 = j4 - j7;
                                                                                        if (j21 - j22 <= 100 && ((in5) aVar.a.invoke()).a && !Debug.isDebuggerConnected()) {
                                                                                            if (j22 >= in5VarF.c) {
                                                                                                if (ref$ObjectRef.element == null) {
                                                                                                    ref$ObjectRef.element = UUID.randomUUID().toString();
                                                                                                }
                                                                                                aVar.d.invoke(a.a(ref$ObjectRef, j1111115, in5VarF, ref$ObjectRef2, ref$ObjectRef4, ref$BooleanRef, ref$ObjectRef5, ref$ObjectRef6, aVar, j22, true));
                                                                                            } else if (j22 >= in5VarF.b) {
                                                                                                aVar.c.invoke(Long.valueOf(j22));
                                                                                            }
                                                                                            Unit unit21 = Unit.a;
                                                                                        } else {
                                                                                            str2 = (String) ref$ObjectRef.element;
                                                                                            if (str2 != null) {
                                                                                                aVar.e.invoke(str2);
                                                                                                Unit unit1111114 = Unit.a;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    str2 = (String) ref$ObjectRef.element;
                                                                                    if (str2 != null) {
                                                                                        aVar.e.invoke(str2);
                                                                                        Unit unit1111115 = Unit.a;
                                                                                    }
                                                                                }
                                                                                if (z10) {
                                                                                    return;
                                                                                } else {
                                                                                    return;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            z2 = z6;
                                                                            ref$ObjectRef = ref$ObjectRef8;
                                                                        }
                                                                    } catch (InterruptedException unused10) {
                                                                        ref$ObjectRef = ref$ObjectRef8;
                                                                        s46Var2 = s46Var;
                                                                        r18 = r6;
                                                                        dn5Var3 = (dn5) ref$ObjectRef5.element;
                                                                        if (dn5Var3 != null) {
                                                                            z = false;
                                                                            dn5Var3.b.set(false);
                                                                            Unit unit1111116 = Unit.a;
                                                                        } else {
                                                                            z = false;
                                                                        }
                                                                        if (Intrinsics.b(ref$ObjectRef6.element, r18)) {
                                                                            dn5Var4 = (dn5) ref$ObjectRef5.element;
                                                                            if (dn5Var4 != null) {
                                                                                zB2 = Intrinsics.b(dn5Var4.b(), Boolean.FALSE);
                                                                            } else {
                                                                                zB2 = z;
                                                                            }
                                                                            if (zB2) {
                                                                                r19 = str5;
                                                                            } else {
                                                                                r19 = str6;
                                                                            }
                                                                            ref$ObjectRef6.element = r19;
                                                                        }
                                                                        j4 = ((AtomicLong) y62Var.f).get();
                                                                        if (s46Var2.c.a(s46Var2.d)) {
                                                                            long j1111117 = j2;
                                                                            long j1111118 = y62Var.b;
                                                                            if (j4 >= j7) {
                                                                                str2 = (String) ref$ObjectRef.element;
                                                                                if (str2 != null) {
                                                                                    aVar.e.invoke(str2);
                                                                                    Unit unit1111117 = Unit.a;
                                                                                }
                                                                            } else {
                                                                                str2 = (String) ref$ObjectRef.element;
                                                                                if (str2 != null) {
                                                                                    aVar.e.invoke(str2);
                                                                                    Unit unit1111118 = Unit.a;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            long j1111119 = j2;
                                                                            long j11111110 = y62Var.b;
                                                                            if (j4 >= j7) {
                                                                                str2 = (String) ref$ObjectRef.element;
                                                                                if (str2 != null) {
                                                                                    aVar.e.invoke(str2);
                                                                                    Unit unit1111119 = Unit.a;
                                                                                }
                                                                            } else {
                                                                                str2 = (String) ref$ObjectRef.element;
                                                                                if (str2 != null) {
                                                                                    aVar.e.invoke(str2);
                                                                                    Unit unit11111110 = Unit.a;
                                                                                }
                                                                            }
                                                                        }
                                                                        if (z10) {
                                                                            return;
                                                                        } else {
                                                                            return;
                                                                        }
                                                                    }
                                                                } catch (Throwable th10) {
                                                                    th = th10;
                                                                    ref$ObjectRef = ref$ObjectRef8;
                                                                    s46Var2 = s46Var;
                                                                    r16 = r6;
                                                                    dn5Var = (dn5) ref$ObjectRef5.element;
                                                                    if (dn5Var != null) {
                                                                        dn5Var.b.set(false);
                                                                        Unit unit124 = Unit.a;
                                                                    }
                                                                    if (Intrinsics.b(ref$ObjectRef6.element, r16)) {
                                                                        dn5Var2 = (dn5) ref$ObjectRef5.element;
                                                                        if (dn5Var2 != null) {
                                                                            zB = Intrinsics.b(dn5Var2.b(), Boolean.FALSE);
                                                                        } else {
                                                                            zB = false;
                                                                        }
                                                                        if (zB) {
                                                                            r17 = str5;
                                                                        } else {
                                                                            r17 = str6;
                                                                        }
                                                                        ref$ObjectRef6.element = r17;
                                                                    }
                                                                    j3 = ((AtomicLong) y62Var.f).get();
                                                                    th = th;
                                                                    if (s46Var2.c.a(s46Var2.d) || s46Var2.d.a) {
                                                                        long j11111111 = j2;
                                                                        long j11111112 = y62Var.b;
                                                                        if (j3 >= j7 || j3 <= 0 || j != j11111112) {
                                                                            str = (String) ref$ObjectRef.element;
                                                                            if (str != null) {
                                                                                aVar.e.invoke(str);
                                                                                Unit unit11111111 = Unit.a;
                                                                            }
                                                                        } else {
                                                                            long j23 = y62Var.c - j8;
                                                                            long j24 = j3 - j7;
                                                                            if (j23 - j24 <= 100 && ((in5) aVar.a.invoke()).a && !Debug.isDebuggerConnected()) {
                                                                                if (j24 >= in5VarF.c) {
                                                                                    if (ref$ObjectRef.element == null) {
                                                                                        ref$ObjectRef.element = UUID.randomUUID().toString();
                                                                                    }
                                                                                    aVar.d.invoke(a.a(ref$ObjectRef, j11111111, in5VarF, ref$ObjectRef2, ref$ObjectRef4, ref$BooleanRef, ref$ObjectRef5, ref$ObjectRef6, aVar, j24, true));
                                                                                } else if (j24 >= in5VarF.b) {
                                                                                    aVar.c.invoke(Long.valueOf(j24));
                                                                                }
                                                                                Unit unit22 = Unit.a;
                                                                            } else {
                                                                                str = (String) ref$ObjectRef.element;
                                                                                if (str != null) {
                                                                                    aVar.e.invoke(str);
                                                                                    Unit unit11111112 = Unit.a;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        str = (String) ref$ObjectRef.element;
                                                                        if (str != null) {
                                                                            aVar.e.invoke(str);
                                                                            Unit unit11111113 = Unit.a;
                                                                        }
                                                                    }
                                                                    if (z10) {
                                                                        throw th;
                                                                    }
                                                                    throw th;
                                                                }
                                                            }
                                                            if (z11 || z9) {
                                                                ref$ObjectRef = ref$ObjectRef;
                                                            } else {
                                                                Ref$ObjectRef ref$ObjectRef9 = ref$ObjectRef;
                                                                if (j5 >= in5VarF.d) {
                                                                    aVar.d.invoke(a.a(ref$ObjectRef9, j2, in5VarF, ref$ObjectRef2, ref$ObjectRef4, ref$BooleanRef, ref$ObjectRef5, ref$ObjectRef6, aVar, j5, false));
                                                                    ref$ObjectRef = ref$ObjectRef9;
                                                                    z9 = z2;
                                                                } else {
                                                                    ref$ObjectRef = ref$ObjectRef9;
                                                                    ref$ObjectRef = ref$ObjectRef;
                                                                }
                                                            }
                                                            str5 = str5;
                                                            str4 = str6;
                                                            j10 = j2;
                                                            ref$ObjectRef2 = ref$ObjectRef2;
                                                            ref$BooleanRef = ref$BooleanRef;
                                                            s46Var2 = s46Var;
                                                            in5VarF = in5VarF;
                                                            j6 = j;
                                                            r6 = r6;
                                                        }
                                                        y62Var = y62Var;
                                                        ref$ObjectRef2 = ref$ObjectRef2;
                                                        r110 = r6;
                                                        in5VarF = in5VarF;
                                                        ref$BooleanRef = ref$BooleanRef;
                                                        ref$ObjectRef6 = ref$ObjectRef6;
                                                        ref$ObjectRef = ref$ObjectRef;
                                                        j10 = j10;
                                                        ref$ObjectRef4 = ref$ObjectRef4;
                                                        z3 = false;
                                                    }
                                                    z3 = z2;
                                                    r110 = r6;
                                                } catch (InterruptedException unused11) {
                                                    y62Var = y62Var;
                                                    ref$ObjectRef2 = ref$ObjectRef2;
                                                    r6 = r6;
                                                    in5VarF = in5VarF;
                                                    ref$BooleanRef = ref$BooleanRef;
                                                    ref$ObjectRef6 = ref$ObjectRef6;
                                                    ref$ObjectRef = ref$ObjectRef;
                                                    j2 = j10;
                                                    ref$ObjectRef4 = ref$ObjectRef4;
                                                    s46Var2 = s46Var;
                                                    r18 = r6;
                                                    dn5Var3 = (dn5) ref$ObjectRef5.element;
                                                    if (dn5Var3 != null) {
                                                        z = false;
                                                        dn5Var3.b.set(false);
                                                        Unit unit11111114 = Unit.a;
                                                    } else {
                                                        z = false;
                                                    }
                                                    if (Intrinsics.b(ref$ObjectRef6.element, r18)) {
                                                        dn5Var4 = (dn5) ref$ObjectRef5.element;
                                                        if (dn5Var4 != null) {
                                                            zB2 = Intrinsics.b(dn5Var4.b(), Boolean.FALSE);
                                                        } else {
                                                            zB2 = z;
                                                        }
                                                        if (zB2) {
                                                            r19 = str5;
                                                        } else {
                                                            r19 = str6;
                                                        }
                                                        ref$ObjectRef6.element = r19;
                                                    }
                                                    j4 = ((AtomicLong) y62Var.f).get();
                                                    if (s46Var2.c.a(s46Var2.d)) {
                                                        long j11111113 = j2;
                                                        long j11111114 = y62Var.b;
                                                        if (j4 >= j7) {
                                                            str2 = (String) ref$ObjectRef.element;
                                                            if (str2 != null) {
                                                                aVar.e.invoke(str2);
                                                                Unit unit11111115 = Unit.a;
                                                            }
                                                        } else {
                                                            str2 = (String) ref$ObjectRef.element;
                                                            if (str2 != null) {
                                                                aVar.e.invoke(str2);
                                                                Unit unit11111116 = Unit.a;
                                                            }
                                                        }
                                                    } else {
                                                        long j11111115 = j2;
                                                        long j11111116 = y62Var.b;
                                                        if (j4 >= j7) {
                                                            str2 = (String) ref$ObjectRef.element;
                                                            if (str2 != null) {
                                                                aVar.e.invoke(str2);
                                                                Unit unit11111117 = Unit.a;
                                                            }
                                                        } else {
                                                            str2 = (String) ref$ObjectRef.element;
                                                            if (str2 != null) {
                                                                aVar.e.invoke(str2);
                                                                Unit unit11111118 = Unit.a;
                                                            }
                                                        }
                                                    }
                                                    if (z10) {
                                                        return;
                                                    } else {
                                                        return;
                                                    }
                                                }
                                            } catch (InterruptedException unused12) {
                                                ref$ObjectRef2 = ref$ObjectRef2;
                                                r6 = r6;
                                                ref$ObjectRef6 = ref$ObjectRef6;
                                                ref$ObjectRef = ref$ObjectRef;
                                                j2 = j10;
                                                ref$ObjectRef4 = ref$ObjectRef4;
                                                s46Var2 = s46Var;
                                                r18 = r6;
                                                dn5Var3 = (dn5) ref$ObjectRef5.element;
                                                if (dn5Var3 != null) {
                                                    z = false;
                                                    dn5Var3.b.set(false);
                                                    Unit unit11111119 = Unit.a;
                                                } else {
                                                    z = false;
                                                }
                                                if (Intrinsics.b(ref$ObjectRef6.element, r18)) {
                                                    dn5Var4 = (dn5) ref$ObjectRef5.element;
                                                    if (dn5Var4 != null) {
                                                        zB2 = Intrinsics.b(dn5Var4.b(), Boolean.FALSE);
                                                    } else {
                                                        zB2 = z;
                                                    }
                                                    if (zB2) {
                                                        r19 = str5;
                                                    } else {
                                                        r19 = str6;
                                                    }
                                                    ref$ObjectRef6.element = r19;
                                                }
                                                j4 = ((AtomicLong) y62Var.f).get();
                                                if (s46Var2.c.a(s46Var2.d)) {
                                                    long j11111117 = j2;
                                                    long j11111118 = y62Var.b;
                                                    if (j4 >= j7) {
                                                        str2 = (String) ref$ObjectRef.element;
                                                        if (str2 != null) {
                                                            aVar.e.invoke(str2);
                                                            Unit unit111111110 = Unit.a;
                                                        }
                                                    } else {
                                                        str2 = (String) ref$ObjectRef.element;
                                                        if (str2 != null) {
                                                            aVar.e.invoke(str2);
                                                            Unit unit111111111 = Unit.a;
                                                        }
                                                    }
                                                } else {
                                                    long j11111119 = j2;
                                                    long j111111110 = y62Var.b;
                                                    if (j4 >= j7) {
                                                        str2 = (String) ref$ObjectRef.element;
                                                        if (str2 != null) {
                                                            aVar.e.invoke(str2);
                                                            Unit unit111111112 = Unit.a;
                                                        }
                                                    } else {
                                                        str2 = (String) ref$ObjectRef.element;
                                                        if (str2 != null) {
                                                            aVar.e.invoke(str2);
                                                            Unit unit111111113 = Unit.a;
                                                        }
                                                    }
                                                }
                                                if (z10) {
                                                    return;
                                                } else {
                                                    return;
                                                }
                                            }
                                        } catch (Throwable th11) {
                                            th = th11;
                                            y62Var = y62Var;
                                            ref$ObjectRef2 = ref$ObjectRef2;
                                            r6 = r6;
                                            in5VarF = in5VarF;
                                            ref$BooleanRef = ref$BooleanRef;
                                            ref$ObjectRef6 = ref$ObjectRef6;
                                            ref$ObjectRef = ref$ObjectRef;
                                            j2 = j10;
                                            ref$ObjectRef4 = ref$ObjectRef4;
                                            s46Var2 = s46Var;
                                            r16 = r6;
                                            dn5Var = (dn5) ref$ObjectRef5.element;
                                            if (dn5Var != null) {
                                                dn5Var.b.set(false);
                                                Unit unit125 = Unit.a;
                                            }
                                            if (Intrinsics.b(ref$ObjectRef6.element, r16)) {
                                                dn5Var2 = (dn5) ref$ObjectRef5.element;
                                                if (dn5Var2 != null) {
                                                    zB = Intrinsics.b(dn5Var2.b(), Boolean.FALSE);
                                                } else {
                                                    zB = false;
                                                }
                                                if (zB) {
                                                    r17 = str5;
                                                } else {
                                                    r17 = str6;
                                                }
                                                ref$ObjectRef6.element = r17;
                                            }
                                            j3 = ((AtomicLong) y62Var.f).get();
                                            th = th;
                                            if (s46Var2.c.a(s46Var2.d)) {
                                                long j111111111 = j2;
                                                long j111111112 = y62Var.b;
                                                if (j3 >= j7) {
                                                    str = (String) ref$ObjectRef.element;
                                                    if (str != null) {
                                                        aVar.e.invoke(str);
                                                        Unit unit111111114 = Unit.a;
                                                    }
                                                } else {
                                                    str = (String) ref$ObjectRef.element;
                                                    if (str != null) {
                                                        aVar.e.invoke(str);
                                                        Unit unit111111115 = Unit.a;
                                                    }
                                                }
                                            } else {
                                                long j111111113 = j2;
                                                long j111111114 = y62Var.b;
                                                if (j3 >= j7) {
                                                    str = (String) ref$ObjectRef.element;
                                                    if (str != null) {
                                                        aVar.e.invoke(str);
                                                        Unit unit111111116 = Unit.a;
                                                    }
                                                } else {
                                                    str = (String) ref$ObjectRef.element;
                                                    if (str != null) {
                                                        aVar.e.invoke(str);
                                                        Unit unit111111117 = Unit.a;
                                                    }
                                                }
                                            }
                                            if (z10) {
                                                throw th;
                                            }
                                            throw th;
                                        }
                                    } catch (InterruptedException unused13) {
                                        str5 = str5;
                                        ref$ObjectRef2 = ref$ObjectRef2;
                                        r6 = r6;
                                        ref$ObjectRef6 = ref$ObjectRef6;
                                        ref$ObjectRef = ref$ObjectRef;
                                        j2 = j10;
                                        ref$ObjectRef4 = ref$ObjectRef4;
                                        s46Var2 = s46Var;
                                        r18 = r6;
                                        dn5Var3 = (dn5) ref$ObjectRef5.element;
                                        if (dn5Var3 != null) {
                                            z = false;
                                            dn5Var3.b.set(false);
                                            Unit unit111111118 = Unit.a;
                                        } else {
                                            z = false;
                                        }
                                        if (Intrinsics.b(ref$ObjectRef6.element, r18)) {
                                            dn5Var4 = (dn5) ref$ObjectRef5.element;
                                            if (dn5Var4 != null) {
                                                zB2 = Intrinsics.b(dn5Var4.b(), Boolean.FALSE);
                                            } else {
                                                zB2 = z;
                                            }
                                            if (zB2) {
                                                r19 = str5;
                                            } else {
                                                r19 = str6;
                                            }
                                            ref$ObjectRef6.element = r19;
                                        }
                                        j4 = ((AtomicLong) y62Var.f).get();
                                        if (s46Var2.c.a(s46Var2.d)) {
                                            long j111111115 = j2;
                                            long j111111116 = y62Var.b;
                                            if (j4 >= j7) {
                                                str2 = (String) ref$ObjectRef.element;
                                                if (str2 != null) {
                                                    aVar.e.invoke(str2);
                                                    Unit unit111111119 = Unit.a;
                                                }
                                            } else {
                                                str2 = (String) ref$ObjectRef.element;
                                                if (str2 != null) {
                                                    aVar.e.invoke(str2);
                                                    Unit unit1111111110 = Unit.a;
                                                }
                                            }
                                        } else {
                                            long j111111117 = j2;
                                            long j111111118 = y62Var.b;
                                            if (j4 >= j7) {
                                                str2 = (String) ref$ObjectRef.element;
                                                if (str2 != null) {
                                                    aVar.e.invoke(str2);
                                                    Unit unit1111111111 = Unit.a;
                                                }
                                            } else {
                                                str2 = (String) ref$ObjectRef.element;
                                                if (str2 != null) {
                                                    aVar.e.invoke(str2);
                                                    Unit unit1111111112 = Unit.a;
                                                }
                                            }
                                        }
                                        if (z10) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    } catch (Throwable th12) {
                                        th = th12;
                                    }
                                } catch (InterruptedException unused14) {
                                    j = j6;
                                } catch (Throwable th13) {
                                    th = th13;
                                    j = j6;
                                    str5 = str5;
                                    y62Var = y62Var;
                                    ref$ObjectRef2 = ref$ObjectRef2;
                                }
                            }
                            dn5Var5 = (dn5) ref$ObjectRef5.element;
                            if (dn5Var5 != null) {
                                dn5Var5.b.set(false);
                                Unit unit23 = Unit.a;
                            }
                            if (Intrinsics.b(ref$ObjectRef6.element, r110)) {
                                dn5Var6 = (dn5) ref$ObjectRef5.element;
                                if (dn5Var6 != null) {
                                    zB3 = Intrinsics.b(dn5Var6.b(), Boolean.FALSE);
                                } else {
                                    zB3 = false;
                                }
                                if (zB3) {
                                    r111 = str5;
                                } else {
                                    r111 = str6;
                                }
                                ref$ObjectRef6.element = r111;
                            }
                            long j25 = ((AtomicLong) y62Var.f).get();
                            long j26 = j10;
                            if (!s46Var.c.a(s46Var.d) || s46Var.d.a) {
                                z4 = z2;
                            } else {
                                z4 = false;
                            }
                            if (z3 || !z4) {
                                str3 = (String) ref$ObjectRef.element;
                                if (str3 != null) {
                                    aVar.e.invoke(str3);
                                    Unit unit24 = Unit.a;
                                }
                            } else {
                                long j27 = y62Var.b;
                                if (j25 < j7 || j25 <= 0 || j != j27) {
                                    str3 = (String) ref$ObjectRef.element;
                                    if (str3 != null) {
                                        aVar.e.invoke(str3);
                                        Unit unit25 = Unit.a;
                                    }
                                } else {
                                    long j28 = y62Var.c - j8;
                                    long j29 = j25 - j7;
                                    if (j28 - j29 <= 100 && ((in5) aVar.a.invoke()).a && !Debug.isDebuggerConnected()) {
                                        if (j29 >= in5VarF.c) {
                                            if (ref$ObjectRef.element == null) {
                                                ref$ObjectRef.element = UUID.randomUUID().toString();
                                            }
                                            aVar.d.invoke(a.a(ref$ObjectRef, j26, in5VarF, ref$ObjectRef2, ref$ObjectRef4, ref$BooleanRef, ref$ObjectRef5, ref$ObjectRef6, aVar, j29, true));
                                        } else if (j29 >= in5VarF.b) {
                                            aVar.c.invoke(Long.valueOf(j29));
                                        }
                                        Unit unit26 = Unit.a;
                                    } else {
                                        str3 = (String) ref$ObjectRef.element;
                                        if (str3 != null) {
                                            aVar.e.invoke(str3);
                                            Unit unit27 = Unit.a;
                                        }
                                    }
                                }
                            }
                            if (z10) {
                                return;
                            } else {
                                return;
                            }
                        } catch (InterruptedException unused15) {
                            j = j6;
                            r6 = r6;
                            in5VarF = in5VarF;
                            ref$BooleanRef = ref$BooleanRef;
                            ref$ObjectRef6 = ref$ObjectRef6;
                            str5 = str5;
                            ref$ObjectRef4 = ref$ObjectRef4;
                            y62Var = y62Var;
                            ref$ObjectRef2 = ref$ObjectRef2;
                            ref$ObjectRef = ref$ObjectRef;
                            j2 = j10;
                        } catch (Throwable th14) {
                            th = th14;
                            j = j6;
                            str5 = str5;
                            y62Var = y62Var;
                            ref$ObjectRef2 = ref$ObjectRef2;
                        }
                    }
                    long j210 = ((AtomicLong) y62Var.f).get();
                    long j211 = j10;
                    if (s46Var.c.a(s46Var.d)) {
                        z4 = z2;
                    } else {
                        z4 = z2;
                    }
                    if (z3) {
                        str3 = (String) ref$ObjectRef.element;
                        if (str3 != null) {
                            aVar.e.invoke(str3);
                            Unit unit28 = Unit.a;
                        }
                    } else {
                        str3 = (String) ref$ObjectRef.element;
                        if (str3 != null) {
                            aVar.e.invoke(str3);
                            Unit unit29 = Unit.a;
                        }
                    }
                    if (z10) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (z10) {
                        aVar.f.invoke(null);
                    }
                }
                j = j6;
                str5 = str5;
                z2 = true;
                z3 = z2;
                r110 = r6;
                dn5Var5 = (dn5) ref$ObjectRef5.element;
                if (dn5Var5 != null) {
                    dn5Var5.b.set(false);
                    Unit unit210 = Unit.a;
                }
                if (Intrinsics.b(ref$ObjectRef6.element, r110)) {
                    dn5Var6 = (dn5) ref$ObjectRef5.element;
                    if (dn5Var6 != null) {
                        zB3 = Intrinsics.b(dn5Var6.b(), Boolean.FALSE);
                    } else {
                        zB3 = false;
                    }
                    if (zB3) {
                        r111 = str5;
                    } else {
                        r111 = str6;
                    }
                    ref$ObjectRef6.element = r111;
                }
            } catch (InterruptedException unused16) {
                j = j6;
                r15 = r6;
                in5VarF = in5VarF;
                ref$BooleanRef = ref$BooleanRef;
                ref$ObjectRef6 = ref$ObjectRef6;
                str5 = str5;
                ref$ObjectRef4 = ref$ObjectRef4;
                y62Var = y62Var;
                ref$ObjectRef2 = ref$ObjectRef2;
                ref$ObjectRef = ref$ObjectRef;
            } catch (Throwable th15) {
                th = th15;
                j = j6;
                r14 = r6;
                in5VarF = in5VarF;
                ref$BooleanRef = ref$BooleanRef;
                ref$ObjectRef6 = ref$ObjectRef6;
                str5 = str5;
                ref$ObjectRef4 = ref$ObjectRef4;
                y62Var = y62Var;
                ref$ObjectRef2 = ref$ObjectRef2;
                ref$ObjectRef = ref$ObjectRef;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        invoke((s46) obj);
        return Unit.a;
    }
}
