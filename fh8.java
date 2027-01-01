package defpackage;

import android.view.Choreographer;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.modules.core.ReactChoreographer$CallbackType;
import java.util.ArrayDeque;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class fh8 {
    public static fh8 f;
    public h9c a;
    public final ArrayDeque[] b;
    public int c;
    public boolean d;
    public final q88 e;

    public fh8() {
        int size = ReactChoreographer$CallbackType.getEntries().size();
        ArrayDeque[] arrayDequeArr = new ArrayDeque[size];
        for (int i2 = 0; i2 < size; i2++) {
            arrayDequeArr[i2] = new ArrayDeque();
        }
        this.b = arrayDequeArr;
        this.e = new q88(this, 1);
        UiThreadUtil.runOnUiThread(new eh8(this, 0));
    }

    public final void a() {
        yzb.d(this.c >= 0);
        if (this.c == 0 && this.d) {
            h9c h9cVar = this.a;
            if (h9cVar != null) {
                q88 q88Var = this.e;
                q88Var.getClass();
                ((Choreographer) h9cVar.b).removeFrameCallback(q88Var);
            }
            this.d = false;
        }
    }

    public final void b(ReactChoreographer$CallbackType reactChoreographer$CallbackType, Choreographer.FrameCallback frameCallback) {
        reactChoreographer$CallbackType.getClass();
        frameCallback.getClass();
        synchronized (this.b) {
            this.b[reactChoreographer$CallbackType.getOrder()].addLast(frameCallback);
            boolean z = true;
            int i2 = this.c + 1;
            this.c = i2;
            if (i2 <= 0) {
                z = false;
            }
            yzb.d(z);
            c();
            Unit unit = Unit.a;
        }
    }

    public final void c() {
        if (this.d) {
            return;
        }
        h9c h9cVar = this.a;
        int i2 = 1;
        if (h9cVar == null) {
            UiThreadUtil.runOnUiThread(new eh8(this, i2));
            return;
        }
        q88 q88Var = this.e;
        q88Var.getClass();
        ((Choreographer) h9cVar.b).postFrameCallback(q88Var);
        this.d = true;
    }

    public final void d(ReactChoreographer$CallbackType reactChoreographer$CallbackType, Choreographer.FrameCallback frameCallback) {
        reactChoreographer$CallbackType.getClass();
        synchronized (this.b) {
            try {
                if (this.b[reactChoreographer$CallbackType.getOrder()].removeFirstOccurrence(frameCallback)) {
                    this.c--;
                    a();
                } else {
                    xi3.f("ReactNative", "Tried to remove non-existent frame callback");
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
