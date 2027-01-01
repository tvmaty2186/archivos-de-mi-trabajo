package defpackage;

import com.facebook.imageformat.b;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class y32 extends b42 {
    public final p98 k;
    public final ph6 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y32(c42 c42Var, jd0 jd0Var, og0 og0Var, p98 p98Var, ph6 ph6Var, int i2) {
        super(c42Var, jd0Var, og0Var, i2);
        jd0Var.getClass();
        ph6Var.getClass();
        this.k = p98Var;
        this.l = ph6Var;
        this.f313i = 0;
    }

    @Override // defpackage.b42
    public final int n(o83 o83Var) {
        o83Var.getClass();
        return this.k.f;
    }

    @Override // defpackage.b42
    public final qv4 o() {
        int i2 = this.k.e;
        Object obj = this.l.b;
        boolean z = i2 >= 0;
        qv4 qv4Var = new qv4();
        qv4Var.a = i2;
        qv4Var.b = z;
        qv4Var.c = false;
        return qv4Var;
    }

    @Override // defpackage.b42
    public final synchronized boolean r(o83 o83Var, int i2) {
        int iIntValue;
        if (o83Var == null) {
            return false;
        }
        try {
            boolean zE = this.f312h.e(o83Var, i2);
            if (jd0.b(i2) || jd0.l(i2, 8)) {
                if (!jd0.l(i2, 4) && o83.p(o83Var)) {
                    o83Var.s();
                    if (o83Var.b == b.a) {
                        if (!this.k.b(o83Var)) {
                            return false;
                        }
                        int i3 = this.k.e;
                        int i4 = this.f313i;
                        if (i3 <= i4) {
                            return false;
                        }
                        Object obj = this.l.b;
                        List list = Collections.EMPTY_LIST;
                        if (list != null && !list.isEmpty()) {
                            int i5 = 0;
                            while (true) {
                                if (i5 >= list.size()) {
                                    iIntValue = Integer.MAX_VALUE;
                                    break;
                                }
                                if (((Integer) list.get(i5)).intValue() > i4) {
                                    iIntValue = ((Integer) list.get(i5)).intValue();
                                    break;
                                }
                                i5++;
                            }
                        } else {
                            iIntValue = i4 + 1;
                        }
                        if (i3 < iIntValue && !this.k.g) {
                            return false;
                        }
                        this.f313i = i3;
                    }
                }
            }
            return zE;
        } catch (Throwable th) {
            throw th;
        }
    }
}
