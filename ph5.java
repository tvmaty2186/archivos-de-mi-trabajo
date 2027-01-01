package defpackage;

import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.a;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.TouchEventType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ph5 {
    public final ViewGroup a;
    public boolean d;
    public int b = -1;
    public final float[] c = new float[2];
    public long e = Long.MIN_VALUE;
    public final si5 f = new si5(25);

    public ph5(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    public final void a(MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        if (this.b == -1) {
            xi3.o("ReactNative", "Can't cancel already finished gesture. Is a child View trying to start a gesture from an UP/CANCEL event?");
            return;
        }
        yzb.e(!this.d, "Expected to not have already sent a cancel for this gesture");
        yzb.f(eventDispatcher);
        n38 n38Var = zfa.m;
        int iY = jr0.y(this.a);
        int i2 = this.b;
        TouchEventType touchEventType = TouchEventType.CANCEL;
        long j = this.e;
        float[] fArr = this.c;
        eventDispatcher.d(te6.p0(iY, i2, touchEventType, motionEvent, j, fArr[0], fArr[1], this.f));
    }

    public final void b(MotionEvent motionEvent, EventDispatcher eventDispatcher, ReactContext reactContext) {
        UIManager uIManagerZ;
        UIManager uIManagerZ2;
        UIManager uIManagerZ3;
        motionEvent.getClass();
        eventDispatcher.getClass();
        int action = motionEvent.getAction() & 255;
        float[] fArr = this.c;
        ViewGroup viewGroup = this.a;
        if (action == 0) {
            if (this.b != -1) {
                xi3.f("ReactNative", "Got DOWN touch before receiving UP or CANCEL from last gesture");
            }
            this.d = false;
            this.e = motionEvent.getEventTime();
            this.b = a.a(motionEvent.getX(), motionEvent.getY(), viewGroup, fArr);
            int iY = jr0.y(viewGroup);
            int i2 = this.b;
            if (reactContext != null && (uIManagerZ3 = jr0.z(reactContext, 2, true)) != null) {
                uIManagerZ3.markActiveTouchForTag(iY, i2);
            }
            n38 n38Var = zfa.m;
            eventDispatcher.d(te6.p0(jr0.y(viewGroup), this.b, TouchEventType.START, motionEvent, this.e, fArr[0], fArr[1], this.f));
            return;
        }
        if (this.d) {
            return;
        }
        int i3 = this.b;
        if (i3 == -1) {
            xi3.f("ReactNative", "Unexpected state: received touch event but didn't get starting ACTION_DOWN for this gesture before");
            return;
        }
        if (action == 1) {
            a.a(motionEvent.getX(), motionEvent.getY(), viewGroup, fArr);
            int iY2 = jr0.y(viewGroup);
            n38 n38Var2 = zfa.m;
            eventDispatcher.d(te6.p0(iY2, this.b, TouchEventType.END, motionEvent, this.e, fArr[0], fArr[1], this.f));
            int i4 = this.b;
            if (reactContext != null && (uIManagerZ2 = jr0.z(reactContext, 2, true)) != null) {
                uIManagerZ2.sweepActiveTouchForTag(iY2, i4);
            }
            this.b = -1;
            this.e = Long.MIN_VALUE;
            return;
        }
        if (action == 2) {
            a.a(motionEvent.getX(), motionEvent.getY(), viewGroup, fArr);
            n38 n38Var3 = zfa.m;
            eventDispatcher.d(te6.p0(jr0.y(viewGroup), this.b, TouchEventType.MOVE, motionEvent, this.e, fArr[0], fArr[1], this.f));
            return;
        }
        if (action == 5) {
            n38 n38Var4 = zfa.m;
            eventDispatcher.d(te6.p0(jr0.y(viewGroup), this.b, TouchEventType.START, motionEvent, this.e, fArr[0], fArr[1], this.f));
            return;
        }
        if (action == 6) {
            n38 n38Var5 = zfa.m;
            eventDispatcher.d(te6.p0(jr0.y(viewGroup), this.b, TouchEventType.END, motionEvent, this.e, fArr[0], fArr[1], this.f));
            return;
        }
        if (action != 3) {
            xi3.o("ReactNative", "Warning : touch event was ignored. Action=" + action + " Target=" + i3);
            return;
        }
        if (((SparseIntArray) this.f.b).get((int) motionEvent.getDownTime(), -1) != -1) {
            a(motionEvent, eventDispatcher);
        } else {
            xi3.f("ReactNative", "Received an ACTION_CANCEL touch event for which we have no corresponding ACTION_DOWN");
        }
        int iY3 = jr0.y(viewGroup);
        int i5 = this.b;
        if (reactContext != null && (uIManagerZ = jr0.z(reactContext, 2, true)) != null) {
            uIManagerZ.sweepActiveTouchForTag(iY3, i5);
        }
        this.b = -1;
        this.e = Long.MIN_VALUE;
    }

    public final void c(MotionEvent motionEvent, EventDispatcher eventDispatcher, ReactContext reactContext) {
        UIManager uIManagerZ;
        motionEvent.getClass();
        eventDispatcher.getClass();
        if (this.d) {
            return;
        }
        a(motionEvent, eventDispatcher);
        this.d = true;
        if (this.b != -1 && d12.c.sweepActiveTouchOnChildNativeGesturesAndroid()) {
            int iY = jr0.y(this.a);
            int i2 = this.b;
            if (reactContext != null && (uIManagerZ = jr0.z(reactContext, 2, true)) != null) {
                uIManagerZ.sweepActiveTouchForTag(iY, i2);
            }
        }
        this.b = -1;
    }
}
