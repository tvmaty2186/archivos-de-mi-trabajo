package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class rx7 implements Handler.Callback {
    public final e52 a;
    public final gz6 b;
    public a02 f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4082h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4083i;
    public final TreeMap e = new TreeMap();
    public final Handler d = jya.o(this);
    public final hw c = new hw(1);

    public rx7(a02 a02Var, gz6 gz6Var, e52 e52Var) {
        this.f = a02Var;
        this.b = gz6Var;
        this.a = e52Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (!this.f4083i) {
            if (message.what != 1) {
                return false;
            }
            px7 px7Var = (px7) message.obj;
            long j = px7Var.a;
            long j2 = px7Var.b;
            Long lValueOf = Long.valueOf(j2);
            TreeMap treeMap = this.e;
            Long l = (Long) treeMap.get(lValueOf);
            if (l == null) {
                treeMap.put(Long.valueOf(j2), Long.valueOf(j));
                return true;
            }
            if (l.longValue() > j) {
                treeMap.put(Long.valueOf(j2), Long.valueOf(j));
            }
        }
        return true;
    }
}
