package defpackage;

import android.os.Trace;
import android.view.MotionEvent;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import com.facebook.react.uimanager.events.TouchEventType;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zfa extends wb3 {
    public static final n38 m = new n38(3);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MotionEvent f4730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TouchEventType f4731i;
    public short j;
    public float k;
    public float l;

    @Override // defpackage.wb3
    public final boolean a() {
        TouchEventType touchEventType = this.f4731i;
        yzb.f(touchEventType);
        int i2 = yfa.$EnumSwitchMapping$0[touchEventType.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            if (i2 == 4) {
                return true;
            }
            l2c.p(this.f4731i, "Unknown touch event type: ");
        }
        return false;
    }

    @Override // defpackage.wb3
    public final void b(RCTModernEventEmitter rCTModernEventEmitter) {
        rCTModernEventEmitter.getClass();
        if (this.f4730h == null) {
            ReactSoftExceptionLogger.logSoftException("zfa", new IllegalStateException("Cannot dispatch a TouchEvent that has no MotionEvent; the TouchEvent has been recycled"));
        } else {
            hw6.m0(rCTModernEventEmitter, this);
        }
    }

    @Override // defpackage.wb3
    public final void c(RCTModernEventEmitter rCTModernEventEmitter) {
        WritableMap[] writableMapArr;
        WritableMap writableMap;
        WritableMap[] writableMapArr2;
        rCTModernEventEmitter.getClass();
        if (this.f4730h == null) {
            ReactSoftExceptionLogger.logSoftException("zfa", new IllegalStateException("Cannot dispatch a TouchEvent that has no MotionEvent; the TouchEvent has been recycled"));
            return;
        }
        int i2 = this.c;
        char c = this.b == -1 ? (char) 1 : (char) 2;
        if (c == 1 && i2 % 10 != 1 && i2 % 2 == 0) {
            c = 2;
        }
        if (c == 1) {
            hw6.m0(rCTModernEventEmitter, this);
            return;
        }
        if (c != 2) {
            return;
        }
        Trace.beginSection(rv.r0("TouchesHelper.sentTouchEventModern(" + i() + ")"));
        try {
            TouchEventType touchEventType = this.f4731i;
            yzb.f(touchEventType);
            MotionEvent motionEvent = this.f4730h;
            yzb.f(motionEvent);
            WritableMap[] writableMapArrU = hw6.U(this);
            int i3 = fga.$EnumSwitchMapping$0[touchEventType.ordinal()];
            int i4 = 0;
            if (i3 != 1) {
                if (i3 == 2) {
                    int actionIndex = motionEvent.getActionIndex();
                    WritableMap writableMap2 = writableMapArrU[actionIndex];
                    writableMapArrU[actionIndex] = null;
                    writableMapArr2 = new WritableMap[]{writableMap2};
                } else if (i3 == 3) {
                    writableMapArr2 = new WritableMap[writableMapArrU.length];
                    for (int i5 = 0; i5 < writableMapArrU.length; i5++) {
                        WritableMap writableMap3 = writableMapArrU[i5];
                        writableMapArr2[i5] = writableMap3 != null ? writableMap3.copy() : null;
                    }
                } else {
                    if (i3 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    writableMapArr = new WritableMap[0];
                }
                writableMapArrU = writableMapArr2;
                writableMapArr = writableMapArrU;
            } else {
                WritableMap writableMap4 = writableMapArrU[motionEvent.getActionIndex()];
                WritableMap[] writableMapArr3 = {writableMap4 != null ? writableMap4.copy() : null};
                writableMapArr = writableMapArrU;
                writableMapArrU = writableMapArr3;
            }
            while (i4 < writableMapArrU.length) {
                int i6 = i4 + 1;
                try {
                    WritableMap writableMap5 = writableMapArrU[i4];
                    if (writableMap5 != null) {
                        WritableMap writableMapCopy = writableMap5.copy();
                        WritableArray writableArrayG0 = hw6.g0(true, writableMapArrU);
                        WritableArray writableArrayG1 = hw6.g0(true, writableMapArr);
                        writableMapCopy.putArray("changedTouches", writableArrayG0);
                        writableMapCopy.putArray("touches", writableArrayG1);
                        writableMap = writableMapCopy;
                    } else {
                        writableMap = null;
                    }
                    rCTModernEventEmitter.receiveEvent(this.b, this.c, i(), a(), 0, writableMap, g());
                    i4 = i6;
                } catch (ArrayIndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // defpackage.wb3
    public final short e() {
        return this.j;
    }

    @Override // defpackage.wb3
    public final int g() {
        TouchEventType touchEventType = this.f4731i;
        if (touchEventType == null) {
            return 2;
        }
        int i2 = yfa.$EnumSwitchMapping$0[touchEventType.ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2 || i2 == 3) {
            return 1;
        }
        if (i2 == 4) {
            return 4;
        }
        l2c.g();
        return 0;
    }

    @Override // defpackage.wb3
    public final String i() {
        aga agaVar = TouchEventType.Companion;
        TouchEventType touchEventType = this.f4731i;
        yzb.f(touchEventType);
        agaVar.getClass();
        return touchEventType.getJsName();
    }

    @Override // defpackage.wb3
    public final void j() {
        MotionEvent motionEvent = this.f4730h;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.f4730h = null;
        try {
            m.d(this);
        } catch (IllegalStateException e) {
            ReactSoftExceptionLogger.logSoftException("zfa", e);
        }
    }
}
