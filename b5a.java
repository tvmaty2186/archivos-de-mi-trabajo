package defpackage;

import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b5a implements Runnable {
    public final /* synthetic */ int a;
    public final c5a b;

    public /* synthetic */ b5a(c5a c5aVar, int i2) {
        this.a = i2;
        this.b = c5aVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007d A[Catch: all -> 0x0039, TryCatch #2 {all -> 0x0039, blocks: (B:6:0x0015, B:8:0x0019, B:10:0x0035, B:13:0x003b, B:14:0x0042, B:15:0x0043, B:16:0x004d, B:20:0x0057, B:22:0x005f, B:23:0x0061, B:27:0x006b, B:29:0x0076, B:37:0x0088, B:33:0x007c, B:34:0x007d, B:36:0x0085, B:41:0x008c, B:24:0x0062, B:25:0x0068, B:17:0x004e, B:18:0x0054), top: B:68:0x0015, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0085 A[Catch: all -> 0x0039, TryCatch #2 {all -> 0x0039, blocks: (B:6:0x0015, B:8:0x0019, B:10:0x0035, B:13:0x003b, B:14:0x0042, B:15:0x0043, B:16:0x004d, B:20:0x0057, B:22:0x005f, B:23:0x0061, B:27:0x006b, B:29:0x0076, B:37:0x0088, B:33:0x007c, B:34:0x007d, B:36:0x0085, B:41:0x008c, B:24:0x0062, B:25:0x0068, B:17:0x004e, B:18:0x0054), top: B:68:0x0015, inners: #3, #4 }] */
    @Override // java.lang.Runnable
    public final void run() {
        f49 f49Var;
        b5a b5aVar;
        boolean zIsEmpty;
        boolean zIsEmpty2;
        switch (this.a) {
            case 0:
                synchronized (this.b.g) {
                    c5a c5aVar = this.b;
                    c5aVar.f408h = (Intent) c5aVar.g.get(0);
                    break;
                }
                Intent intent = this.b.f408h;
                if (intent != null) {
                    String action = intent.getAction();
                    int intExtra = this.b.f408h.getIntExtra("KEY_START_ID", 0);
                    vy5 vy5VarC = vy5.c();
                    String str = c5a.k;
                    Objects.toString(this.b.f408h);
                    vy5VarC.getClass();
                    PowerManager.WakeLock wakeLockA = hlb.a(this.b.a, action + " (" + intExtra + ")");
                    int i2 = 1;
                    try {
                        vy5 vy5VarC2 = vy5.c();
                        Objects.toString(wakeLockA);
                        vy5VarC2.getClass();
                        wakeLockA.acquire();
                        c5a c5aVar2 = this.b;
                        c5aVar2.f.a(c5aVar2.f408h, intExtra, c5aVar2);
                        vy5 vy5VarC3 = vy5.c();
                        wakeLockA.toString();
                        vy5VarC3.getClass();
                        wakeLockA.release();
                        c5a c5aVar3 = this.b;
                        f49Var = ((vub) c5aVar3.b).d;
                        b5aVar = new b5a(c5aVar3, i2);
                    } catch (Throwable th) {
                        try {
                            vy5.c().b(c5a.k, "Unexpected error in onHandleIntent", th);
                            vy5 vy5VarC4 = vy5.c();
                            Objects.toString(wakeLockA);
                            vy5VarC4.getClass();
                            wakeLockA.release();
                            c5a c5aVar4 = this.b;
                            f49Var = ((vub) c5aVar4.b).d;
                            b5aVar = new b5a(c5aVar4, i2);
                        } catch (Throwable th2) {
                            vy5 vy5VarC5 = vy5.c();
                            String str2 = c5a.k;
                            Objects.toString(wakeLockA);
                            vy5VarC5.getClass();
                            wakeLockA.release();
                            c5a c5aVar5 = this.b;
                            ((vub) c5aVar5.b).d.execute(new b5a(c5aVar5, i2));
                            throw th2;
                        }
                    }
                    f49Var.execute(b5aVar);
                    return;
                }
                return;
            default:
                c5a c5aVar6 = this.b;
                vy5.c().getClass();
                c5a.b();
                synchronized (c5aVar6.g) {
                    try {
                        if (c5aVar6.f408h != null) {
                            vy5 vy5VarC6 = vy5.c();
                            Objects.toString(c5aVar6.f408h);
                            vy5VarC6.getClass();
                            if (!((Intent) c5aVar6.g.remove(0)).equals(c5aVar6.f408h)) {
                                throw new IllegalStateException("Dequeue-d command is not the first.");
                            }
                            c5aVar6.f408h = null;
                        }
                        zb9 zb9Var = ((vub) c5aVar6.b).a;
                        oh1 oh1Var = c5aVar6.f;
                        synchronized (oh1Var.c) {
                            zIsEmpty = oh1Var.b.isEmpty();
                            break;
                        }
                        if (zIsEmpty && c5aVar6.g.isEmpty()) {
                            synchronized (zb9Var.e) {
                                zIsEmpty2 = zb9Var.c.isEmpty();
                                break;
                            }
                            if (zIsEmpty2) {
                                vy5.c().getClass();
                                SystemAlarmService systemAlarmService = c5aVar6.f409i;
                                if (systemAlarmService != null) {
                                    systemAlarmService.a();
                                }
                            } else if (!c5aVar6.g.isEmpty()) {
                                c5aVar6.d();
                            }
                        } else if (!c5aVar6.g.isEmpty()) {
                            c5aVar6.d();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
        }
    }
}
