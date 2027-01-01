package defpackage;

import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class z3 extends x3 {
    public static z3 d;
    public static final ResolvedTextDirection e = ResolvedTextDirection.Rtl;
    public static final ResolvedTextDirection f = ResolvedTextDirection.Ltr;
    public raa c;

    public final int A(int i2, ResolvedTextDirection resolvedTextDirection) {
        raa raaVar = this.c;
        if (raaVar == null) {
            Intrinsics.h("layoutResult");
            throw null;
        }
        int iD = raaVar.d(i2);
        raa raaVar2 = this.c;
        if (raaVar2 == null) {
            Intrinsics.h("layoutResult");
            throw null;
        }
        ResolvedTextDirection resolvedTextDirectionF = raaVar2.f(iD);
        raa raaVar3 = this.c;
        if (resolvedTextDirection != resolvedTextDirectionF) {
            if (raaVar3 != null) {
                return raaVar3.d(i2);
            }
            Intrinsics.h("layoutResult");
            throw null;
        }
        if (raaVar3 != null) {
            return raa.a(raaVar3, i2) - 1;
        }
        Intrinsics.h("layoutResult");
        throw null;
    }

    @Override // defpackage.x3
    public final int[] f(int i2) {
        int iB;
        if (q().length() > 0 && i2 < q().length()) {
            raa raaVar = this.c;
            ResolvedTextDirection resolvedTextDirection = e;
            if (i2 < 0) {
                if (raaVar == null) {
                    Intrinsics.h("layoutResult");
                    throw null;
                }
                iB = raaVar.b(0);
            } else {
                if (raaVar == null) {
                    Intrinsics.h("layoutResult");
                    throw null;
                }
                int iB2 = raaVar.b(i2);
                iB = A(iB2, resolvedTextDirection) == i2 ? iB2 : iB2 + 1;
            }
            raa raaVar2 = this.c;
            if (raaVar2 == null) {
                Intrinsics.h("layoutResult");
                throw null;
            }
            if (iB < raaVar2.b.f) {
                return l(A(iB, resolvedTextDirection), A(iB, f) + 1);
            }
        }
        return null;
    }

    @Override // defpackage.x3
    public final int[] u(int i2) {
        int iB;
        if (q().length() <= 0 || i2 <= 0) {
            return null;
        }
        int length = q().length();
        raa raaVar = this.c;
        ResolvedTextDirection resolvedTextDirection = f;
        if (i2 > length) {
            if (raaVar == null) {
                Intrinsics.h("layoutResult");
                throw null;
            }
            iB = raaVar.b(q().length());
        } else {
            if (raaVar == null) {
                Intrinsics.h("layoutResult");
                throw null;
            }
            int iB2 = raaVar.b(i2);
            iB = A(iB2, resolvedTextDirection) + 1 == i2 ? iB2 : iB2 - 1;
        }
        if (iB < 0) {
            return null;
        }
        return l(A(iB, e), A(iB, resolvedTextDirection) + 1);
    }
}
