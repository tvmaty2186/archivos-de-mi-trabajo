package defpackage;

import com.alibaba.netspeed.network.Log;
import com.alibaba.netspeed.network.Policy;
import java.util.ArrayList;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class l28 {
    public final int a;
    public final boolean b;
    public long c;
    public boolean d;
    public String e;
    public final ArrayList f;

    public l28(k28 k28Var) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        int i2 = k28Var.a;
        this.a = i2;
        boolean z = k28Var.b;
        this.b = z;
        if (z) {
            this.c = Policy.f(yk7.k + "_" + i2);
            StringBuilder sb = new StringBuilder("PolicyExecuteUnit init lastExecuteTime ");
            sb.append(this.c);
            Log.c("ns-policy", sb.toString());
        } else {
            this.c = 0L;
        }
        this.d = false;
        arrayList.addAll(k28Var.k);
        a();
    }

    public final void a() {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        Random random = new Random();
        for (int i2 = 0; i2 < size; i2++) {
            int iNextInt = random.nextInt(size);
            int iNextInt2 = random.nextInt(size);
            m28 m28Var = (m28) arrayList.get(iNextInt);
            arrayList.set(iNextInt, arrayList.get(iNextInt2));
            arrayList.set(iNextInt2, m28Var);
        }
    }
}
