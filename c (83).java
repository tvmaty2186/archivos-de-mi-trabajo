package androidx.compose.ui.focus;

import androidx.compose.ui.unit.LayoutDirection;
import defpackage.bm6;
import defpackage.bu3;
import defpackage.d12;
import defpackage.iu3;
import defpackage.j2b;
import defpackage.ju1;
import defpackage.l2c;
import defpackage.qb8;
import defpackage.rt3;
import defpackage.st3;
import defpackage.wt3;
import defpackage.zt3;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements rt3 {
    public final d a;
    public final bm6 b;
    public LayoutDirection c;

    public c() {
        d dVar = new d(FocusStateImpl.Inactive);
        this.a = dVar;
        qb8 qb8Var = e.a;
        this.b = dVar.w(e.b);
    }

    public final void a(boolean z) {
        FocusStateImpl focusStateImpl;
        d dVar = this.a;
        FocusStateImpl focusStateImpl2 = dVar.e;
        if (ju1.p(dVar, z)) {
            switch (st3.$EnumSwitchMapping$0[focusStateImpl2.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    focusStateImpl = FocusStateImpl.Active;
                    break;
                case 4:
                case 5:
                    focusStateImpl = FocusStateImpl.Deactivated;
                    break;
                case 6:
                    focusStateImpl = FocusStateImpl.Inactive;
                    break;
                default:
                    l2c.g();
                    return;
            }
            dVar.J(focusStateImpl);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0120  */
    /* JADX WARN: Code duplicated, block: B:111:0x0144  */
    /* JADX WARN: Code duplicated, block: B:115:0x014d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:118:0x0151  */
    /* JADX WARN: Code duplicated, block: B:120:0x0157  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:92:0x0104  */
    /* JADX WARN: Code duplicated, block: B:93:0x0109  */
    public final boolean b(int i2) {
        boolean z;
        bu3 bu3Var;
        bu3 bu3Var2;
        bu3 bu3Var3;
        LayoutDirection layoutDirection;
        Function1<d, Boolean> function1;
        boolean zA;
        boolean zB;
        d dVarU;
        d dVarV;
        int i3;
        d dVarU2;
        d dVar = this.a;
        final d dVarU3 = d12.u(dVar);
        if (dVarU3 == null) {
            return false;
        }
        zt3 zt3Var = dVarU3.j;
        LayoutDirection layoutDirection2 = this.c;
        if (layoutDirection2 == null) {
            Intrinsics.h("layoutDirection");
            throw null;
        }
        int i4 = 4;
        if (i2 == 1) {
            bu3Var = zt3Var.b;
        } else if (i2 == 2) {
            bu3Var = zt3Var.c;
        } else {
            if (i2 != 5) {
                if (i2 == 6) {
                    bu3Var = zt3Var.e;
                } else if (i2 == 3) {
                    int i5 = wt3.$EnumSwitchMapping$0[layoutDirection2.ordinal()];
                    if (i5 == 1) {
                        bu3Var3 = zt3Var.f4770h;
                    } else {
                        if (i5 != 2) {
                            l2c.g();
                            return false;
                        }
                        bu3Var3 = zt3Var.f4771i;
                    }
                    z = false;
                    if (Intrinsics.b(bu3Var3, bu3.b)) {
                        bu3Var3 = null;
                    }
                    bu3Var = bu3Var3 == null ? zt3Var.f : bu3Var3;
                } else {
                    z = false;
                    if (i2 == 4) {
                        int i6 = wt3.$EnumSwitchMapping$0[layoutDirection2.ordinal()];
                        if (i6 == 1) {
                            bu3Var2 = zt3Var.f4771i;
                        } else {
                            if (i6 != 2) {
                                l2c.g();
                                return false;
                            }
                            bu3Var2 = zt3Var.f4770h;
                        }
                        if (Intrinsics.b(bu3Var2, bu3.b)) {
                            bu3Var2 = null;
                        }
                        bu3Var = bu3Var2 == null ? zt3Var.g : bu3Var2;
                    } else {
                        if (i2 != 7 && i2 != 8) {
                            j2b.h("invalid FocusDirection");
                            return false;
                        }
                        bu3Var = bu3.b;
                    }
                }
                if (!Intrinsics.b(bu3Var, bu3.b)) {
                    bu3Var.a();
                    return true;
                }
                layoutDirection = this.c;
                if (layoutDirection != null) {
                    Intrinsics.h("layoutDirection");
                    throw null;
                }
                function1 = new Function1<d, Boolean>() { // from class: androidx.compose.ui.focus.FocusManagerImpl$moveFocus$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final Boolean invoke(@NotNull d dVar2) {
                        dVar2.getClass();
                        if (Intrinsics.b(dVar2, dVarU3)) {
                            return Boolean.FALSE;
                        }
                        if (dVar2.c != null) {
                            ju1.V(dVar2);
                            return Boolean.TRUE;
                        }
                        j2b.h("Move focus landed at the root.");
                        return null;
                    }
                };
                if (i2 == 1 && i2 != 2) {
                    if (i2 != 3 || i2 == 4 || i2 == 5 || i2 == 6) {
                        zA = a.n(dVar, i2, function1);
                    } else if (i2 == 7) {
                        i3 = iu3.$EnumSwitchMapping$0[layoutDirection.ordinal()];
                        if (i3 != 1) {
                            i4 = 3;
                        } else if (i3 != 2) {
                            l2c.g();
                            return z;
                        }
                        dVarU2 = d12.u(dVar);
                        if (dVarU2 != null) {
                            zA = a.n(dVarU2, i4, function1);
                        } else {
                            zA = z;
                        }
                    } else {
                        if (i2 == 8) {
                            j2b.h("Invalid FocusDirection");
                            return z;
                        }
                        dVarU = d12.u(dVar);
                        if (dVarU != null) {
                            dVarV = d12.v(dVarU);
                        } else {
                            dVarV = null;
                        }
                        if (!Intrinsics.b(dVarV, dVar) || dVarV == null) {
                            zA = z;
                        } else {
                            zA = ((Boolean) function1.invoke(dVarV)).booleanValue();
                        }
                    }
                } else if (i2 == 1) {
                    zA = a.e(dVar, function1);
                } else {
                    if (i2 == 2) {
                        j2b.h("This function should only be used for 1-D focus search");
                        return z;
                    }
                    zA = a.a(dVar, function1);
                }
                if (!zA) {
                    if (dVar.e.getHasFocus() || dVar.e.isFocused() || !(i2 == 1 || i2 == 2)) {
                        zB = false;
                    } else {
                        a(z);
                        if (dVar.e.isFocused()) {
                            zB = b(i2);
                        } else {
                            zB = false;
                        }
                    }
                    if (zB) {
                        return false;
                    }
                }
                return true;
            }
            bu3Var = zt3Var.d;
        }
        z = false;
        if (!Intrinsics.b(bu3Var, bu3.b)) {
            bu3Var.a();
            return true;
        }
        layoutDirection = this.c;
        if (layoutDirection != null) {
            Intrinsics.h("layoutDirection");
            throw null;
        }
        function1 = new Function1<d, Boolean>() { // from class: androidx.compose.ui.focus.FocusManagerImpl$moveFocus$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull d dVar2) {
                dVar2.getClass();
                if (Intrinsics.b(dVar2, dVarU3)) {
                    return Boolean.FALSE;
                }
                if (dVar2.c != null) {
                    ju1.V(dVar2);
                    return Boolean.TRUE;
                }
                j2b.h("Move focus landed at the root.");
                return null;
            }
        };
        if (i2 == 1) {
            if (i2 == 1) {
                zA = a.e(dVar, function1);
            } else {
                if (i2 == 2) {
                    j2b.h("This function should only be used for 1-D focus search");
                    return z;
                }
                zA = a.a(dVar, function1);
            }
        } else if (i2 != 3) {
            zA = a.n(dVar, i2, function1);
        } else if (i2 == 7) {
            i3 = iu3.$EnumSwitchMapping$0[layoutDirection.ordinal()];
            if (i3 != 1) {
                i4 = 3;
            } else if (i3 != 2) {
                l2c.g();
                return z;
            }
            dVarU2 = d12.u(dVar);
            if (dVarU2 != null) {
                zA = a.n(dVarU2, i4, function1);
            } else {
                zA = z;
            }
        } else {
            if (i2 == 8) {
                j2b.h("Invalid FocusDirection");
                return z;
            }
            dVarU = d12.u(dVar);
            if (dVarU != null) {
                dVarV = d12.v(dVarU);
            } else {
                dVarV = null;
            }
            if (Intrinsics.b(dVarV, dVar)) {
                zA = z;
            } else {
                zA = z;
            }
        }
        if (!zA) {
            if (dVar.e.getHasFocus()) {
                zB = false;
            } else {
                zB = false;
            }
            if (zB) {
                return false;
            }
        }
        return true;
    }
}
