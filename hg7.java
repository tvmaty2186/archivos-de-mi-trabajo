package defpackage;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hg7 extends yg7 {
    public static final hg7 d;
    public static final hg7 e;
    public static final hg7 f;
    public static final hg7 g;
    public final /* synthetic */ int c;

    static {
        int i2 = 1;
        d = new hg7(i2, 2, 0);
        int i3 = 1;
        e = new hg7(i3, i3, 1);
        f = new hg7(i2, 2, 2);
        int i4 = 1;
        g = new hg7(i4, i4, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hg7(int i2, int i3, int i4) {
        super(i2, i3);
        this.c = i4;
    }

    @Override // defpackage.yg7
    public final void a(pc0 pc0Var, i0 i0Var, on9 on9Var, kfa kfaVar) {
        int iO;
        int iC = -1;
        switch (this.c) {
            case 0:
                Object objInvoke = ((Function0) pc0Var.e(0)).invoke();
                ek ekVar = (ek) pc0Var.e(1);
                int iD = pc0Var.d(0);
                ekVar.getClass();
                on9Var.J(on9Var.c(ekVar), objInvoke);
                i0Var.e(iD, objInvoke);
                i0Var.b(objInvoke);
                break;
            case 1:
                ek ekVar2 = (ek) pc0Var.e(0);
                int iD2 = pc0Var.d(0);
                i0Var.j();
                ekVar2.getClass();
                int iP = on9Var.p(on9Var.c(ekVar2));
                i0Var.d(iD2, qhc.f(iP, on9Var.b) ? on9Var.c[on9Var.g(on9Var.f(iP, on9Var.b))] : null);
                break;
            case 2:
                Object objE = pc0Var.e(0);
                ek ekVar3 = (ek) pc0Var.e(1);
                int iD3 = pc0Var.d(0);
                if (objE instanceof tr8) {
                    ((ArrayList) kfaVar.b).add(((tr8) objE).a);
                }
                int iC2 = on9Var.c(ekVar3);
                int iG = on9Var.g(on9Var.D(iC2, iD3));
                Object[] objArr = on9Var.c;
                Object obj = objArr[iG];
                objArr[iG] = objE;
                if (obj instanceof tr8) {
                    int iO2 = on9Var.o() - on9Var.D(iC2, iD3);
                    tr8 tr8Var = (tr8) obj;
                    ek ekVar4 = tr8Var.b;
                    if (ekVar4 == null || !ekVar4.a()) {
                        iO = -1;
                    } else {
                        iC = on9Var.c(ekVar4);
                        iO = on9Var.o() - on9Var.f(on9Var.p(on9Var.q(iC) + iC), on9Var.b);
                    }
                    kfaVar.v(tr8Var.a, iO2, iC, iO);
                } else if (obj instanceof to8) {
                    ((to8) obj).c();
                }
                break;
            default:
                Object objE2 = pc0Var.e(0);
                int iD4 = pc0Var.d(0);
                if (objE2 instanceof tr8) {
                    ((ArrayList) kfaVar.b).add(((tr8) objE2).a);
                }
                int iG2 = on9Var.g(on9Var.D(on9Var.s, iD4));
                Object[] objArr2 = on9Var.c;
                Object obj2 = objArr2[iG2];
                objArr2[iG2] = objE2;
                if (obj2 instanceof tr8) {
                    kfaVar.v(((tr8) obj2).a, on9Var.o() - on9Var.D(on9Var.s, iD4), -1, -1);
                } else if (obj2 instanceof to8) {
                    ((to8) obj2).c();
                }
                break;
        }
    }

    @Override // defpackage.yg7
    public final String b(int i2) {
        switch (this.c) {
            case 0:
                return i2 == 0 ? "insertIndex" : super.b(i2);
            case 1:
                return i2 == 0 ? "insertIndex" : super.b(i2);
            case 2:
                return i2 == 0 ? "groupSlotIndex" : super.b(i2);
            default:
                return i2 == 0 ? "groupSlotIndex" : super.b(i2);
        }
    }

    @Override // defpackage.yg7
    public final String c(int i2) {
        switch (this.c) {
            case 0:
                if (i2 == 0) {
                    return "factory";
                }
                return i2 == 1 ? "groupAnchor" : super.c(i2);
            case 1:
                return i2 == 0 ? "groupAnchor" : super.c(i2);
            case 2:
                if (i2 == 0) {
                    return "value";
                }
                return i2 == 1 ? "anchor" : super.c(i2);
            default:
                return i2 == 0 ? "value" : super.c(i2);
        }
    }
}
