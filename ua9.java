package defpackage;

import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ua9 extends fp5 {
    @Override // defpackage.fp5
    public final void a() {
        this.d = true;
        mi7 mi7Var = this.a.e.g;
        if (mi7Var != null) {
            ((AndroidComposeView) mi7Var).o();
        }
    }

    @Override // defpackage.fp5
    public final void b() {
        this.d = false;
        mi7 mi7Var = this.a.e.g;
        if (mi7Var != null) {
            ((AndroidComposeView) mi7Var).o();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f A[EDGE_INSN: B:21:0x003f->B:30:0x0057 BREAK  A[LOOP:1: B:14:0x002b->B:69:0x002b]] */
    public final ta9 c() {
        ua9 ua9Var = (ua9) this.c;
        if (ua9Var == null) {
            f fVarU = this.a.U();
            if (fVarU == null) {
                ua9Var = null;
                break;
            }
            while (fVarU != null && !lu0.I(fVarU.s, 2)) {
                fVarU = fVarU.U();
            }
            if (fVarU == null || (ua9Var = (ua9) fVarU.s[2]) == null) {
                ua9Var = null;
                break;
            }
            f fVarU2 = ua9Var.a;
            while (true) {
                if (fVarU2 == null) {
                    ua9Var = null;
                    break;
                }
                if (ua9Var != null) {
                    break;
                }
                fVarU2 = fVarU2.U();
                ua9Var = fVarU2 != null ? (ua9) fVarU2.s[2] : null;
            }
        } else {
            f fVarU3 = ua9Var.a;
            while (true) {
                if (fVarU3 == null) {
                    ua9Var = null;
                    break;
                }
                if (ua9Var != null) {
                    break;
                }
                fVarU3 = fVarU3.U();
                ua9Var = fVarU3 != null ? (ua9) fVarU3.s[2] : null;
            }
        }
        bm6 bm6Var = this.b;
        if (ua9Var != null) {
            ta9 ta9Var = ((va9) bm6Var).b;
            if (!ta9Var.c) {
                ta9Var.getClass();
                ta9 ta9Var2 = new ta9();
                ta9Var2.b = ta9Var.b;
                ta9Var2.c = ta9Var.c;
                LinkedHashMap linkedHashMap = ta9Var.a;
                LinkedHashMap linkedHashMap2 = ta9Var2.a;
                linkedHashMap2.putAll(linkedHashMap);
                ta9 ta9VarC = ua9Var.c();
                ta9VarC.getClass();
                if (ta9VarC.b) {
                    ta9Var2.b = true;
                }
                if (ta9VarC.c) {
                    ta9Var2.c = true;
                }
                for (Map.Entry entry : ta9VarC.a.entrySet()) {
                    androidx.compose.ui.semantics.f fVar = (androidx.compose.ui.semantics.f) entry.getKey();
                    Object value = entry.getValue();
                    if (!linkedHashMap2.containsKey(fVar)) {
                        linkedHashMap2.put(fVar, value);
                    } else if (value instanceof o3) {
                        Object obj = linkedHashMap2.get(fVar);
                        if (obj == null) {
                            j2b.o("null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                            return null;
                        }
                        o3 o3Var = (o3) obj;
                        String str = o3Var.a;
                        if (str == null) {
                            str = ((o3) value).a;
                        }
                        x44 x44Var = o3Var.b;
                        if (x44Var == null) {
                            x44Var = ((o3) value).b;
                        }
                        linkedHashMap2.put(fVar, new o3(str, x44Var));
                    } else {
                        continue;
                    }
                }
                return ta9Var2;
            }
        }
        return ((va9) bm6Var).b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" id: ");
        bm6 bm6Var = this.b;
        sb.append(((va9) bm6Var).a);
        sb.append(" config: ");
        sb.append(((va9) bm6Var).b);
        return sb.toString();
    }
}
