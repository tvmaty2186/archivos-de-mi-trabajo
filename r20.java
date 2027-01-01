package defpackage;

import android.content.Context;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class r20 implements k2a {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;

    public /* synthetic */ r20(Context context, int i2) {
        this.a = i2;
        this.b = context;
    }

    @Override // defpackage.k2a
    public final Object get() {
        m62 m62Var;
        n62 n62Var;
        int i2 = this.a;
        int i3 = 7;
        Context context = this.b;
        switch (i2) {
            case 0:
                return x20.p(context);
            case 1:
                return new b72(context, 2);
            case 2:
                return new j72(context);
            case 3:
                a82 a82Var = new a82();
                a82Var.c = new nl4(i3);
                a82Var.b = true;
                return new s92(context, a82Var);
            case 4:
                return new t92(new b72(context, 0), new b82());
            case 5:
                return new cc2(context);
            case 6:
                return new dc2(context);
            case 7:
                ImmutableList immutableList = m62.p;
                synchronized (m62.class) {
                    try {
                        if (m62.v == null) {
                            Long lValueOf = Long.valueOf(C.TIME_UNSET);
                            Context applicationContext = context == null ? null : context.getApplicationContext();
                            HashMap map = new HashMap(8);
                            map.put(0, 1000000L);
                            map.put(2, lValueOf);
                            map.put(3, lValueOf);
                            map.put(4, lValueOf);
                            map.put(5, lValueOf);
                            map.put(10, lValueOf);
                            map.put(9, lValueOf);
                            map.put(7, lValueOf);
                            m62.v = new m62(applicationContext, map);
                        }
                        m62Var = m62.v;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return m62Var;
            default:
                ImmutableList immutableList2 = n62.n;
                synchronized (n62.class) {
                    try {
                        if (n62.t == null) {
                            a17 a17Var = new a17(context, 2);
                            n62.t = new n62((Context) a17Var.c, (HashMap) a17Var.d, a17Var.b, (g5a) a17Var.e, a17Var.a);
                        }
                        n62Var = n62.t;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return n62Var;
        }
    }
}
