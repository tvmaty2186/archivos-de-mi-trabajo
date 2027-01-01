package defpackage;

import java.io.File;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class mm3 extends a1 {
    public final ArrayDeque c;
    public final /* synthetic */ om3 d;

    public mm3(om3 om3Var) {
        this.d = om3Var;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.c = arrayDeque;
        File file = om3Var.a;
        if (file.isDirectory()) {
            arrayDeque.push(b(file));
        } else if (file.isFile()) {
            arrayDeque.push(new jm3(file));
        } else {
            this.a = 2;
        }
    }

    @Override // defpackage.a1
    public final void a() {
        File file;
        while (true) {
            ArrayDeque arrayDeque = this.c;
            nm3 nm3Var = (nm3) arrayDeque.peek();
            if (nm3Var == null) {
                file = null;
                break;
            }
            File fileA = nm3Var.a();
            if (fileA == null) {
                arrayDeque.pop();
            } else {
                if (fileA.equals(nm3Var.a) || !fileA.isDirectory() || arrayDeque.size() >= this.d.f) {
                    file = fileA;
                    break;
                }
                arrayDeque.push(b(fileA));
            }
        }
        if (file == null) {
            this.a = 2;
        } else {
            this.b = file;
            this.a = 1;
        }
    }

    public final hm3 b(File file) {
        int i2 = lm3.$EnumSwitchMapping$0[this.d.b.ordinal()];
        if (i2 == 1) {
            return new km3(this, file);
        }
        if (i2 == 2) {
            return new im3(this, file);
        }
        l2c.g();
        return null;
    }
}
