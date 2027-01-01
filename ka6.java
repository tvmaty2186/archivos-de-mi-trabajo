package defpackage;

import androidx.compose.ui.node.LayoutNode$UsageByParent;
import androidx.compose.ui.node.TreeSet;
import androidx.compose.ui.node.b;
import androidx.compose.ui.node.d;
import androidx.compose.ui.node.e;
import androidx.compose.ui.node.i;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ka6 {
    public final e a;
    public final b b;
    public boolean c;
    public final ph6 d;
    public final es6 e;
    public final long f;
    public final ArrayList g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public po1 f3467h;

    public ka6(e eVar) {
        eVar.getClass();
        this.a = eVar;
        this.b = new b();
        this.d = new ph6(7);
        this.e = new es6(new e[16]);
        this.f = 1L;
        this.g = new ArrayList();
    }

    public final void a(boolean z) {
        ph6 ph6Var = this.d;
        if (z) {
            ph6Var.getClass();
            e eVar = this.a;
            eVar.getClass();
            es6 es6Var = (es6) ph6Var.b;
            es6Var.e();
            es6Var.b(eVar);
            eVar.M = true;
        }
        es6 es6Var2 = (es6) ph6Var.b;
        Arrays.sort(es6Var2.a, 0, es6Var2.c, se7.b);
        int i2 = es6Var2.c;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = es6Var2.a;
            do {
                e eVar2 = (e) objArr[i3];
                if (eVar2.M) {
                    ph6.g(eVar2);
                }
                i3--;
            } while (i3 >= 0);
        }
        es6Var2.e();
    }

    public final void b(e eVar) {
        eVar.getClass();
        b bVar = this.b;
        if (bVar.b.isEmpty()) {
            return;
        }
        if (!this.c) {
            j2b.h("Check failed.");
            return;
        }
        if (eVar.O) {
            zg0.p("Failed requirement.");
            return;
        }
        es6 es6VarL = eVar.l();
        int i2 = es6VarL.c;
        if (i2 > 0) {
            Object[] objArr = es6VarL.a;
            int i3 = 0;
            do {
                e eVar2 = (e) objArr[i3];
                if (eVar2.O && bVar.b(eVar2)) {
                    d(eVar2);
                }
                if (!eVar2.O) {
                    b(eVar2);
                }
                i3++;
            } while (i3 < i2);
        }
        if (eVar.O && bVar.b(eVar)) {
            d(eVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c(Function0 function0) {
        boolean z;
        b bVar = this.b;
        e eVar = this.a;
        int i2 = 0;
        if (!eVar.q()) {
            zg0.p("Failed requirement.");
            return false;
        }
        if (!eVar.t) {
            zg0.p("Failed requirement.");
            return false;
        }
        if (this.c) {
            zg0.p("Failed requirement.");
            return false;
        }
        if (this.f3467h != null) {
            this.c = true;
            try {
                TreeSet treeSet = bVar.b;
                TreeSet treeSet2 = bVar.b;
                if (treeSet.isEmpty()) {
                    z = false;
                } else {
                    z = false;
                    while (!treeSet2.isEmpty()) {
                        e eVar2 = (e) treeSet2.first();
                        eVar2.getClass();
                        bVar.b(eVar2);
                        boolean zD = d(eVar2);
                        if (eVar2 == eVar && zD) {
                            z = true;
                        }
                    }
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
                this.c = false;
            } catch (Throwable th) {
                this.c = false;
                throw th;
            }
        } else {
            z = false;
        }
        es6 es6Var = this.e;
        int i3 = es6Var.c;
        if (i3 > 0) {
            Object[] objArr = es6Var.a;
            do {
                d dVar = ((e) objArr[i2]).B;
                for (fp5 fp5Var = dVar.s[4]; fp5Var != null; fp5Var = fp5Var.c) {
                    ((re7) ((ml9) fp5Var).b).j(dVar);
                }
                i2++;
            } while (i2 < i3);
        }
        es6Var.e();
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0023 A[RETURN] */
    public final boolean d(e eVar) {
        boolean zU;
        po1 po1Var;
        boolean z = eVar.t;
        dp5 dp5Var = eVar.s;
        i iVar = eVar.C;
        if (!z) {
            if (!eVar.O) {
                dp5Var.c();
                if (dp5Var.f == null) {
                    return false;
                }
            } else if (eVar.x != LayoutNode$UsageByParent.InMeasureBlock) {
                dp5Var.c();
                if (dp5Var.f == null) {
                    dp5Var.c();
                    if (dp5Var.f == null) {
                        return false;
                    }
                }
            }
        }
        boolean z2 = eVar.O;
        e eVar2 = this.a;
        if (z2) {
            if (eVar == eVar2) {
                po1Var = this.f3467h;
                po1Var.getClass();
            } else {
                po1Var = null;
            }
            if (po1Var != null) {
                if (eVar.y == LayoutNode$UsageByParent.NotUsed) {
                    eVar.d();
                }
                zU = iVar.u(po1Var.a);
            } else {
                i iVar2 = eVar.C;
                po1 po1Var2 = iVar2.g ? new po1(iVar2.d) : null;
                if (po1Var2 != null) {
                    if (eVar.y == LayoutNode$UsageByParent.NotUsed) {
                        eVar.d();
                    }
                    zU = eVar.C.u(po1Var2.a);
                } else {
                    eVar.getClass();
                    zU = false;
                }
            }
            e eVarJ = eVar.j();
            if (zU && eVarJ != null) {
                LayoutNode$UsageByParent layoutNode$UsageByParent = eVar.x;
                if (layoutNode$UsageByParent == LayoutNode$UsageByParent.InMeasureBlock) {
                    f(eVarJ, false);
                } else if (layoutNode$UsageByParent == LayoutNode$UsageByParent.InLayoutBlock) {
                    e(eVarJ, false);
                }
            }
        } else {
            zU = false;
        }
        if (eVar.P && eVar.t) {
            LayoutNode$UsageByParent layoutNode$UsageByParent2 = eVar.y;
            if (eVar == eVar2) {
                if (layoutNode$UsageByParent2 == LayoutNode$UsageByParent.NotUsed) {
                    eVar.e();
                }
                tq7 tq7Var = uq7.a;
                int iG = iVar.f.g();
                LayoutDirection layoutDirection = eVar.q;
                int i2 = uq7.c;
                LayoutDirection layoutDirection2 = uq7.b;
                uq7.c = iG;
                uq7.b = layoutDirection;
                uq7.e(tq7Var, iVar, 0, 0);
                uq7.c = i2;
                uq7.b = layoutDirection2;
            } else {
                if (layoutNode$UsageByParent2 == LayoutNode$UsageByParent.NotUsed) {
                    eVar.e();
                }
                try {
                    eVar.N = true;
                    if (!iVar.f149h) {
                        throw new IllegalStateException("Check failed.");
                    }
                    iVar.j(iVar.f150i, iVar.k, iVar.j);
                    eVar.N = false;
                } catch (Throwable th) {
                    eVar.N = false;
                    throw th;
                }
            }
            ph6 ph6Var = this.d;
            ph6Var.getClass();
            ((es6) ph6Var.b).b(eVar);
            eVar.M = true;
        }
        ArrayList arrayList = this.g;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                e eVar3 = (e) arrayList.get(i3);
                if (eVar3.q()) {
                    f(eVar3, false);
                }
            }
            arrayList.clear();
        }
        return zU;
    }

    public final boolean e(e eVar, boolean z) {
        e eVarJ;
        int i2 = ja6.$EnumSwitchMapping$0[eVar.f146i.ordinal()];
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                l2c.g();
            } else if ((!eVar.O && !eVar.P) || z) {
                eVar.P = true;
                if (eVar.t && (((eVarJ = eVar.j()) == null || !eVarJ.P) && (eVarJ == null || !eVarJ.O))) {
                    this.b.a(eVar);
                }
                if (!this.c) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0033  */
    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    public final boolean f(e eVar, boolean z) {
        e eVarJ;
        eVar.getClass();
        int i2 = ja6.$EnumSwitchMapping$0[eVar.f146i.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                this.g.add(eVar);
            } else {
                if (i2 != 3) {
                    l2c.g();
                    return false;
                }
                if (!eVar.O || z) {
                    eVar.O = true;
                    if (eVar.t || eVar.x == LayoutNode$UsageByParent.InMeasureBlock) {
                        eVarJ = eVar.j();
                        if (eVarJ != null || !eVarJ.O) {
                            this.b.a(eVar);
                        }
                    } else {
                        dp5 dp5Var = eVar.s;
                        dp5Var.c();
                        if (dp5Var.f != null) {
                            eVarJ = eVar.j();
                            if (eVarJ != null) {
                                this.b.a(eVar);
                            } else {
                                this.b.a(eVar);
                            }
                        }
                    }
                    if (!this.c) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
