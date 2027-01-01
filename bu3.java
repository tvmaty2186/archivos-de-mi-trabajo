package defpackage;

import androidx.compose.ui.focus.d;
import androidx.compose.ui.node.e;
import androidx.compose.ui.node.f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bu3 {
    public static final bu3 b = new bu3();
    public final es6 a = new es6(new du3[16]);

    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    public final void a() {
        f fVar;
        e eVarJ;
        e eVarJ2;
        es6 es6Var = this.a;
        if (!es6Var.j()) {
            j2b.h("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return;
        }
        int i2 = es6Var.c;
        if (i2 > 0) {
            Object[] objArr = es6Var.a;
            int i3 = 0;
            do {
                es6 es6Var2 = ((du3) objArr[i3]).b;
                int i4 = es6Var2.c;
                d dVar = null;
                if (i4 > 0) {
                    Object[] objArr2 = es6Var2.a;
                    int i5 = 0;
                    do {
                        d dVar2 = (d) objArr2[i5];
                        if (dVar == null || (fVar = dVar.l) == null || (eVarJ = fVar.e) == null) {
                            dVar = dVar2;
                        } else {
                            f fVar2 = dVar2.l;
                            if (fVar2 != null && (eVarJ2 = fVar2.e) != null) {
                                while (eVarJ.f145h > eVarJ2.f145h) {
                                    eVarJ = eVarJ.j();
                                    eVarJ.getClass();
                                }
                                while (eVarJ2.f145h > eVarJ.f145h) {
                                    eVarJ2 = eVarJ2.j();
                                    eVarJ2.getClass();
                                }
                                while (!Intrinsics.b(eVarJ.j(), eVarJ2.j())) {
                                    eVarJ = eVarJ.j();
                                    eVarJ.getClass();
                                    eVarJ2 = eVarJ2.j();
                                    eVarJ2.getClass();
                                }
                                e eVarJ3 = eVarJ.j();
                                eVarJ3.getClass();
                                es6 es6VarL = eVarJ3.l();
                                if (es6VarL.h(eVarJ) >= es6VarL.h(eVarJ2)) {
                                    dVar = dVar2;
                                }
                            }
                        }
                        i5++;
                    } while (i5 < i4);
                }
                if (dVar != null) {
                    ju1.V(dVar);
                }
                i3++;
            } while (i3 < i2);
        }
    }
}
