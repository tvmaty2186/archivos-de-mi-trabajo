package defpackage;

import android.content.Context;
import com.facebook.soloader.t;
import com.facebook.soloader.u;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ia2 implements yo8 {
    public final Context a;
    public final m10 b;
    public final int c;

    public ia2(Context context, int i2) {
        this.a = context;
        this.c = i2;
        m10 m10Var = new m10(1);
        this.b = m10Var;
        m10Var.v(context.getApplicationInfo().sourceDir);
    }

    public m10 a() {
        Context context = this.a;
        m10 m10Var = this.b;
        ia2 ia2Var = new ia2(context, m10Var);
        boolean z = false;
        j8c j8cVar = new j8c(context, m10Var, z);
        int i2 = 18;
        mk3 mk3Var = new mk3(i2);
        z51 z51Var = new z51(context, z);
        a0b a0bVar = new a0b(7);
        a0bVar.b = this.c;
        return new m10(new yo8[]{ia2Var, j8cVar, mk3Var, z51Var, a0bVar, new t57(5), new u57(15), new mk3(i2)});
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yo8
    public boolean c(UnsatisfiedLinkError unsatisfiedLinkError, u[] uVarArr) {
        int i2;
        m10 m10Var = this.b;
        Context context = this.a;
        String str = context.getApplicationInfo().sourceDir;
        if (!new File(str).exists() || !m10Var.v(str)) {
            int i3 = this.c;
            synchronized (m10Var) {
                i2 = m10Var.b;
            }
            return i3 != i2;
        }
        for (int i4 = 0; i4 < uVarArr.length; i4++) {
            Object[] objArr = uVarArr[i4];
            if (objArr instanceof t) {
                uVarArr[i4] = ((t) objArr).a(context);
            }
        }
        return true;
    }

    public ia2(Context context, m10 m10Var) {
        int i2;
        this.a = context;
        this.b = m10Var;
        synchronized (m10Var) {
            i2 = m10Var.b;
        }
        this.c = i2;
    }
}
