package defpackage;

import androidx.compose.ui.semantics.c;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a4 extends x3 {
    public static a4 e;
    public static final ResolvedTextDirection f = ResolvedTextDirection.Rtl;
    public static final ResolvedTextDirection g = ResolvedTextDirection.Ltr;
    public raa c;
    public c d;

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
        int iC;
        if (q().length() > 0 && i2 < q().length()) {
            try {
                c cVar = this.d;
                if (cVar == null) {
                    Intrinsics.h("node");
                    throw null;
                }
                int iC2 = m96.c(cVar.d().c());
                if (i2 <= 0) {
                    i2 = 0;
                }
                raa raaVar = this.c;
                if (raaVar == null) {
                    Intrinsics.h("layoutResult");
                    throw null;
                }
                int iB = raaVar.b(i2);
                raa raaVar2 = this.c;
                if (raaVar2 == null) {
                    Intrinsics.h("layoutResult");
                    throw null;
                }
                float fE = raaVar2.e(iB) + iC2;
                raa raaVar3 = this.c;
                if (raaVar3 == null) {
                    Intrinsics.h("layoutResult");
                    throw null;
                }
                float fE2 = raaVar3.e(raaVar3.b.f - 1);
                raa raaVar4 = this.c;
                if (fE < fE2) {
                    if (raaVar4 == null) {
                        Intrinsics.h("layoutResult");
                        throw null;
                    }
                    iC = raaVar4.c(fE);
                } else {
                    if (raaVar4 == null) {
                        Intrinsics.h("layoutResult");
                        throw null;
                    }
                    iC = raaVar4.b.f;
                }
                return l(i2, A(iC - 1, g) + 1);
            } catch (IllegalStateException unused) {
            }
        }
        return null;
    }

    @Override // defpackage.x3
    public final int[] u(int i2) {
        int iC;
        if (q().length() <= 0 || i2 <= 0) {
            return null;
        }
        try {
            c cVar = this.d;
            if (cVar == null) {
                Intrinsics.h("node");
                throw null;
            }
            int iC2 = m96.c(cVar.d().c());
            int length = q().length();
            if (length <= i2) {
                i2 = length;
            }
            raa raaVar = this.c;
            if (raaVar == null) {
                Intrinsics.h("layoutResult");
                throw null;
            }
            int iB = raaVar.b(i2);
            raa raaVar2 = this.c;
            if (raaVar2 == null) {
                Intrinsics.h("layoutResult");
                throw null;
            }
            float fE = raaVar2.e(iB) - iC2;
            if (fE > 0.0f) {
                raa raaVar3 = this.c;
                if (raaVar3 == null) {
                    Intrinsics.h("layoutResult");
                    throw null;
                }
                iC = raaVar3.c(fE);
            } else {
                iC = 0;
            }
            if (i2 == q().length() && iC < iB) {
                iC++;
            }
            return l(A(iC, f), i2);
        } catch (IllegalStateException unused) {
            return null;
        }
    }
}
