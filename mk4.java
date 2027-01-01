package defpackage;

import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.b;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class mk4 extends u49 {
    public final Map H;
    public DrmInitData I;

    public mk4(e52 e52Var, b23 b23Var, u13 u13Var, Map map) {
        super(e52Var, b23Var, u13Var);
        this.H = map;
    }

    @Override // defpackage.u49
    public final b m(b bVar) {
        DrmInitData drmInitData;
        DrmInitData drmInitData2 = this.I;
        if (drmInitData2 == null) {
            drmInitData2 = bVar.r;
        }
        if (drmInitData2 != null && (drmInitData = (DrmInitData) this.H.get(drmInitData2.schemeType)) != null) {
            drmInitData2 = drmInitData;
        }
        uj6 uj6Var = bVar.l;
        uj6 uj6Var2 = null;
        if (uj6Var == null) {
            uj6Var = uj6Var2;
        } else {
            tj6[] tj6VarArr = uj6Var.a;
            int length = tj6VarArr.length;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                }
                tj6 tj6Var = tj6VarArr[i3];
                if ((tj6Var instanceof b78) && "com.apple.streaming.transportStreamTimestamp".equals(((b78) tj6Var).b)) {
                    break;
                }
                i3++;
            }
            if (i3 != -1) {
                if (length != 1) {
                    tj6[] tj6VarArr2 = new tj6[length - 1];
                    while (i2 < length) {
                        if (i2 != i3) {
                            tj6VarArr2[i2 < i3 ? i2 : i2 - 1] = tj6VarArr[i2];
                        }
                        i2++;
                    }
                    uj6Var2 = new uj6(tj6VarArr2);
                }
                uj6Var = uj6Var2;
            }
        }
        if (drmInitData2 != bVar.r || uj6Var != bVar.l) {
            mx3 mx3VarA = bVar.a();
            mx3VarA.q = drmInitData2;
            mx3VarA.k = uj6Var;
            bVar = new b(mx3VarA);
        }
        return super.m(bVar);
    }
}
