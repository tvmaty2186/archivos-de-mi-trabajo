package defpackage;

import com.facebook.drawee.components.DraweeEventTracker$Event;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class e13 {
    public static final e13 b = new e13();
    public static final boolean c = true;
    public final ArrayBlockingQueue a = new ArrayBlockingQueue(20);

    public final void a(DraweeEventTracker$Event draweeEventTracker$Event) {
        if (!c) {
            return;
        }
        int i2 = 5;
        while (true) {
            ArrayBlockingQueue arrayBlockingQueue = this.a;
            if (arrayBlockingQueue.offer(draweeEventTracker$Event) || i2 <= 0) {
                return;
            }
            arrayBlockingQueue.poll();
            i2--;
        }
    }

    public final String toString() {
        return this.a.toString();
    }
}
