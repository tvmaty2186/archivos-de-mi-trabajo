package kotlinx.serialization.json.internal;

import defpackage.b1;
import defpackage.in7;
import defpackage.iw6;
import defpackage.kj5;
import defpackage.m55;
import defpackage.px8;
import defpackage.t42;
import defpackage.u44;
import defpackage.v42;
import defpackage.xla;
import defpackage.zj5;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b {
    public final b1 a;
    public final boolean b;
    public int c;

    public b(kj5 kj5Var, b1 b1Var) {
        this.a = b1Var;
        this.b = kj5Var.c;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:22:0x006d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0095  */
    /* JADX WARN: Code duplicated, block: B:27:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x009b  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x009b -> B:29:0x00a1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(kotlinx.serialization.json.internal.b r12, defpackage.u42 r13, kotlin.coroutines.jvm.internal.BaseContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.b.a(kotlinx.serialization.json.internal.b, u42, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    public final kotlinx.serialization.json.b b() {
        kotlinx.serialization.json.b cVar;
        Object obj;
        Object objInvoke;
        b1 b1Var = this.a;
        byte bX = b1Var.x();
        if (bX == 1) {
            return d(true);
        }
        if (bX == 0) {
            return d(false);
        }
        if (bX != 6) {
            if (bX == 8) {
                return c();
            }
            b1.q(b1Var, "Cannot read Json element because of unexpected ".concat(iw6.Z(bX)), 0, null, 6);
            throw null;
        }
        int i2 = this.c + 1;
        this.c = i2;
        if (i2 == 200) {
            JsonTreeReader$readDeepRecursive$1 jsonTreeReader$readDeepRecursive$1 = new JsonTreeReader$readDeepRecursive$1(this, null);
            Unit unit = Unit.a;
            Object obj2 = t42.a;
            v42 v42Var = new v42(null);
            v42Var.a = jsonTreeReader$readDeepRecursive$1;
            v42Var.b = unit;
            v42Var.c = v42Var;
            Object obj3 = t42.a;
            v42Var.d = obj3;
            while (true) {
                obj = v42Var.d;
                Continuation continuation = v42Var.c;
                if (continuation == null) {
                    break;
                }
                if (Result.m808equalsimpl0(obj3, obj)) {
                    try {
                        u44 u44Var = v42Var.a;
                        Unit unit2 = v42Var.b;
                        if (u44Var == null) {
                            objInvoke = IntrinsicsKt__IntrinsicsJvmKt.wrapWithContinuationImpl(u44Var, v42Var, unit2, continuation);
                        } else {
                            xla.e(3, u44Var);
                            objInvoke = u44Var.invoke(v42Var, unit2, continuation);
                        }
                        if (objInvoke != m55.getCOROUTINE_SUSPENDED()) {
                            continuation.resumeWith(Result.m806constructorimpl(objInvoke));
                        }
                    } catch (Throwable th) {
                        px8 px8Var = Result.Companion;
                        continuation.resumeWith(Result.m806constructorimpl(new Result.Failure(th)));
                    }
                } else {
                    v42Var.d = obj3;
                    continuation.resumeWith(obj);
                }
            }
            kotlin.b.b(obj);
            cVar = (kotlinx.serialization.json.b) obj;
        } else {
            byte bG = b1Var.g((byte) 6);
            if (b1Var.x() == 4) {
                b1.q(b1Var, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (b1Var.c()) {
                String strL = this.b ? b1Var.l() : b1Var.j();
                b1Var.g((byte) 5);
                linkedHashMap.put(strL, b());
                bG = b1Var.f();
                if (bG != 4) {
                    if (bG == 7) {
                        break;
                    }
                    b1.q(b1Var, "Expected end of the object or comma", 0, null, 6);
                    throw null;
                }
            }
            if (bG == 6) {
                b1Var.g((byte) 7);
            } else if (bG == 4) {
                in7.u0(b1Var, "object");
                throw null;
            }
            cVar = new c(linkedHashMap);
        }
        this.c--;
        return cVar;
    }

    public final kotlinx.serialization.json.a c() {
        b1 b1Var = this.a;
        byte bF = b1Var.f();
        if (b1Var.x() == 4) {
            b1.q(b1Var, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (b1Var.c()) {
            arrayList.add(b());
            bF = b1Var.f();
            if (bF != 4) {
                boolean z = bF == 9;
                int i2 = b1Var.b;
                if (!z) {
                    b1.q(b1Var, "Expected end of the array or comma", i2, null, 4);
                    throw null;
                }
            }
        }
        if (bF == 8) {
            b1Var.g((byte) 9);
        } else if (bF == 4) {
            in7.u0(b1Var, "array");
            throw null;
        }
        return new kotlinx.serialization.json.a(arrayList);
    }

    public final d d(boolean z) {
        boolean z2 = this.b;
        b1 b1Var = this.a;
        String strL = (z2 || !z) ? b1Var.l() : b1Var.j();
        return (z || !Intrinsics.b(strL, "null")) ? new zj5(strL, z, null) : JsonNull.INSTANCE;
    }
}
