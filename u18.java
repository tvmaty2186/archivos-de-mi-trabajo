package defpackage;

import android.view.MotionEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class u18 extends wb3 {
    public static final n38 n = new n38(6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MotionEvent f4249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f4250i;
    public List k;
    public mh5 l;
    public short j = -1;
    public final Lazy m = a.a(LazyThreadSafetyMode.NONE, new l25(this, 27));

    public static final u18 m(String str, int i2, mh5 mh5Var, MotionEvent motionEvent) {
        u18 u18Var = (u18) n.e();
        if (u18Var == null) {
            u18Var = new u18();
        }
        yzb.f(motionEvent);
        int i3 = mh5Var.d;
        long eventTime = motionEvent.getEventTime();
        u18Var.b = i3;
        u18Var.c = i2;
        u18Var.d = eventTime;
        u18Var.a = true;
        u18Var.f4250i = str;
        u18Var.f4249h = MotionEvent.obtain(motionEvent);
        u18Var.j = (short) 0;
        u18Var.l = mh5Var;
        return u18Var;
    }

    @Override // defpackage.wb3
    public final void b(RCTModernEventEmitter rCTModernEventEmitter) {
        rCTModernEventEmitter.getClass();
        if (this.f4249h == null) {
            ReactSoftExceptionLogger.logSoftException("u18", new IllegalStateException("Cannot dispatch a Pointer that has no MotionEvent; the PointerEvent has been recycled"));
            return;
        }
        if (this.k == null) {
            this.k = k();
        }
        List<WritableMap> list = this.k;
        if (list == null) {
            return;
        }
        boolean z = list.size() > 1;
        for (WritableMap writableMapCopy : list) {
            if (z) {
                writableMapCopy = writableMapCopy.copy();
            }
            int i2 = this.c;
            String str = this.f4250i;
            if (str == null) {
                Intrinsics.h("_eventName");
                throw null;
            }
            rCTModernEventEmitter.receiveEvent(i2, str, writableMapCopy);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:51:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b2  */
    @Override // defpackage.wb3
    public final void c(RCTModernEventEmitter rCTModernEventEmitter) {
        int i2;
        rCTModernEventEmitter.getClass();
        if (this.f4249h == null) {
            ReactSoftExceptionLogger.logSoftException("u18", new IllegalStateException("Cannot dispatch a Pointer that has no MotionEvent; the PointerEvent has been recycled"));
            return;
        }
        if (this.k == null) {
            this.k = k();
        }
        List<WritableMap> list = this.k;
        if (list == null) {
            return;
        }
        if (list == null) {
            j2b.h("Required value was null.");
            return;
        }
        boolean z = list.size() > 1;
        for (WritableMap writableMapCopy : list) {
            if (z) {
                writableMapCopy = writableMapCopy.copy();
            }
            WritableMap writableMap = writableMapCopy;
            int i3 = this.b;
            int i4 = this.c;
            String str = this.f4250i;
            if (str == null) {
                Intrinsics.h("_eventName");
                throw null;
            }
            short s = this.j;
            boolean z2 = s != -1;
            if (str == null) {
                Intrinsics.h("_eventName");
                throw null;
            }
            switch (str) {
                case "topPointerEnter":
                case "topPointerLeave":
                    i2 = 4;
                    break;
                case "topPointerDown":
                    i2 = 3;
                    break;
                case "topPointerMove":
                case "topPointerOver":
                    i2 = 4;
                    break;
                case "topPointerUp":
                case "topPointerCancel":
                    i2 = 3;
                    break;
                case "topPointerOut":
                    i2 = 4;
                    break;
                default:
                    i2 = 2;
                    break;
            }
            RCTModernEventEmitter rCTModernEventEmitter2 = rCTModernEventEmitter;
            rCTModernEventEmitter2.receiveEvent(i3, i4, str, z2, s, writableMap, i2);
            rCTModernEventEmitter = rCTModernEventEmitter2;
        }
    }

    @Override // defpackage.wb3
    public final short e() {
        return this.j;
    }

    @Override // defpackage.wb3
    public final tb3 f() {
        return (tb3) this.m.getValue();
    }

    @Override // defpackage.wb3
    public final String i() {
        String str = this.f4250i;
        if (str != null) {
            return str;
        }
        Intrinsics.h("_eventName");
        throw null;
    }

    @Override // defpackage.wb3
    public final void j() {
        this.k = null;
        MotionEvent motionEvent = this.f4249h;
        this.f4249h = null;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        try {
            n.d(this);
        } catch (IllegalStateException e) {
            ReactSoftExceptionLogger.logSoftException("u18", e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        if (r3.equals("topPointerOut") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (r3.equals("topPointerCancel") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        if (r3.equals("topClick") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        if (r3.equals("topPointerUp") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0043, code lost:
    
        if (r3.equals("topPointerOver") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004c, code lost:
    
        if (r3.equals("topPointerMove") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004f, code lost:
    
        r0 = new java.util.ArrayList();
        r3 = r5.f4249h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0056, code lost:
    
        if (r3 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0058, code lost:
    
        r1 = r3.getPointerCount();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005d, code lost:
    
        if (r2 >= r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005f, code lost:
    
        r0.add(l(r2));
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0069, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006a, code lost:
    
        defpackage.j2b.h("Required value was null.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006d, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0074, code lost:
    
        if (r3.equals("topPointerDown") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007d, code lost:
    
        if (r3.equals("topPointerLeave") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0086, code lost:
    
        if (r3.equals("topPointerEnter") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0091, code lost:
    
        return kotlin.collections.a.b(l(r0));
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List k() {
        /*
            r5 = this;
            android.view.MotionEvent r0 = r5.f4249h
            r1 = 0
            java.lang.String r2 = "Required value was null."
            if (r0 == 0) goto L98
            int r0 = r0.getActionIndex()
            java.lang.String r3 = r5.f4250i
            if (r3 == 0) goto L92
            int r4 = r3.hashCode()
            switch(r4) {
                case -1786514288: goto L80;
                case -1780335505: goto L77;
                case -1304584214: goto L6e;
                case -1304316135: goto L46;
                case -1304250340: goto L3d;
                case -1065042973: goto L34;
                case -992108237: goto L2b;
                case 383186882: goto L22;
                case 1343400710: goto L18;
                default: goto L16;
            }
        L16:
            goto L88
        L18:
            java.lang.String r2 = "topPointerOut"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
            goto L88
        L22:
            java.lang.String r0 = "topPointerCancel"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4f
            goto L88
        L2b:
            java.lang.String r2 = "topClick"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
            goto L88
        L34:
            java.lang.String r2 = "topPointerUp"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
            goto L88
        L3d:
            java.lang.String r2 = "topPointerOver"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
            goto L88
        L46:
            java.lang.String r0 = "topPointerMove"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4f
            goto L88
        L4f:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.view.MotionEvent r3 = r5.f4249h
            if (r3 == 0) goto L6a
            int r1 = r3.getPointerCount()
            r2 = 0
        L5d:
            if (r2 >= r1) goto L69
            com.facebook.react.bridge.WritableMap r3 = r5.l(r2)
            r0.add(r3)
            int r2 = r2 + 1
            goto L5d
        L69:
            return r0
        L6a:
            defpackage.j2b.h(r2)
            return r1
        L6e:
            java.lang.String r2 = "topPointerDown"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
            goto L88
        L77:
            java.lang.String r2 = "topPointerLeave"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
            goto L88
        L80:
            java.lang.String r2 = "topPointerEnter"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
        L88:
            return r1
        L89:
            com.facebook.react.bridge.WritableMap r5 = r5.l(r0)
            java.util.List r5 = kotlin.collections.a.b(r5)
            return r5
        L92:
            java.lang.String r5 = "_eventName"
            kotlin.jvm.internal.Intrinsics.h(r5)
            throw r1
        L98:
            defpackage.j2b.h(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u18.k():java.util.List");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:101:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:104:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:105:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:108:0x0207  */
    /* JADX WARN: Code duplicated, block: B:109:0x0209  */
    /* JADX WARN: Code duplicated, block: B:112:0x0214  */
    /* JADX WARN: Code duplicated, block: B:113:0x0216  */
    /* JADX WARN: Code duplicated, block: B:116:0x021d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0221  */
    /* JADX WARN: Code duplicated, block: B:120:0x0225  */
    /* JADX WARN: Code duplicated, block: B:30:0x006d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0164  */
    /* JADX WARN: Code duplicated, block: B:74:0x019a A[PHI: r12
      0x019a: PHI (r12v2 int) = (r12v1 int), (r12v3 int) binds: [B:66:0x018c, B:72:0x0197] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:80:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d2  */
    public final WritableMap l(int i2) {
        String str;
        boolean z;
        int i3;
        int i4;
        String str2;
        String str3;
        String str4;
        double d;
        int metaState;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        WritableMap writableMapCreateMap = Arguments.createMap();
        MotionEvent motionEvent = this.f4249h;
        if (motionEvent == null) {
            j2b.h("Required value was null.");
            return null;
        }
        int pointerId = motionEvent.getPointerId(i2);
        writableMapCreateMap.putDouble("pointerId", pointerId);
        int toolType = motionEvent.getToolType(i2);
        if (toolType == 1) {
            str = "touch";
        } else if (toolType != 2) {
            str = toolType != 3 ? "" : "mouse";
        } else {
            str = "pen";
        }
        writableMapCreateMap.putString("pointerType", str);
        String str5 = this.f4250i;
        if (str5 == null) {
            Intrinsics.h("_eventName");
            throw null;
        }
        if (Intrinsics.b(str5, "topClick")) {
            z = false;
        } else {
            mh5 mh5Var = this.l;
            if (mh5Var == null) {
                Intrinsics.h("eventState");
                throw null;
            }
            if (!mh5Var.f3637h.contains(Integer.valueOf(pointerId))) {
                mh5 mh5Var2 = this.l;
                if (mh5Var2 == null) {
                    Intrinsics.h("eventState");
                    throw null;
                }
                if (pointerId != mh5Var2.a) {
                    z = false;
                }
            }
            z = true;
        }
        writableMapCreateMap.putBoolean("isPrimary", z);
        mh5 mh5Var3 = this.l;
        if (mh5Var3 == null) {
            Intrinsics.h("eventState");
            throw null;
        }
        Object obj = mh5Var3.g.get(Integer.valueOf(pointerId));
        if (obj == null) {
            j2b.h("Required value was null.");
            return null;
        }
        float[] fArr = (float[]) obj;
        double dS = jr0.S(fArr[0]);
        double dS2 = jr0.S(fArr[1]);
        writableMapCreateMap.putDouble("clientX", dS);
        writableMapCreateMap.putDouble("clientY", dS2);
        mh5 mh5Var4 = this.l;
        if (mh5Var4 == null) {
            Intrinsics.h("eventState");
            throw null;
        }
        Object obj2 = ((HashMap) mh5Var4.f3638i).get(Integer.valueOf(pointerId));
        if (obj2 == null) {
            j2b.h("Required value was null.");
            return null;
        }
        float[] fArr2 = (float[]) obj2;
        double dS3 = jr0.S(fArr2[0]);
        double dS4 = jr0.S(fArr2[1]);
        writableMapCreateMap.putDouble("screenX", dS3);
        writableMapCreateMap.putDouble("screenY", dS4);
        writableMapCreateMap.putDouble("x", dS);
        writableMapCreateMap.putDouble("y", dS2);
        writableMapCreateMap.putDouble("pageX", dS);
        writableMapCreateMap.putDouble("pageY", dS2);
        mh5 mh5Var5 = this.l;
        if (mh5Var5 == null) {
            Intrinsics.h("eventState");
            throw null;
        }
        Object obj3 = mh5Var5.e.get(Integer.valueOf(pointerId));
        if (obj3 == null) {
            j2b.h("Required value was null.");
            return null;
        }
        float[] fArr3 = (float[]) obj3;
        writableMapCreateMap.putDouble("offsetX", jr0.S(fArr3[0]));
        writableMapCreateMap.putDouble("offsetY", jr0.S(fArr3[1]));
        writableMapCreateMap.putInt("target", this.c);
        writableMapCreateMap.putDouble("timestamp", this.d);
        writableMapCreateMap.putInt("detail", 0);
        writableMapCreateMap.putDouble("tiltX", 0.0d);
        writableMapCreateMap.putDouble("tiltY", 0.0d);
        writableMapCreateMap.putInt("twist", 0);
        if (str.equals("mouse")) {
            writableMapCreateMap.putDouble(TJAdUnitConstants.String.WIDTH, 1.0d);
            writableMapCreateMap.putDouble(TJAdUnitConstants.String.HEIGHT, 1.0d);
        } else {
            String str6 = this.f4250i;
            if (str6 == null) {
                Intrinsics.h("_eventName");
                throw null;
            }
            if (Intrinsics.b(str6, "topClick")) {
                writableMapCreateMap.putDouble(TJAdUnitConstants.String.WIDTH, 1.0d);
                writableMapCreateMap.putDouble(TJAdUnitConstants.String.HEIGHT, 1.0d);
            } else {
                double dS5 = jr0.S(motionEvent.getTouchMajor(i2));
                writableMapCreateMap.putDouble(TJAdUnitConstants.String.WIDTH, dS5);
                writableMapCreateMap.putDouble(TJAdUnitConstants.String.HEIGHT, dS5);
            }
        }
        int buttonState = motionEvent.getButtonState();
        mh5 mh5Var6 = this.l;
        if (mh5Var6 == null) {
            Intrinsics.h("eventState");
            throw null;
        }
        int i5 = mh5Var6.c;
        if (!"touch".equals(str)) {
            int i6 = i5 ^ buttonState;
            i3 = -1;
            if (i6 != 0) {
                i4 = 1;
                if (i6 != 1) {
                    int i7 = 2;
                    if (i6 != 2) {
                        i7 = 4;
                        if (i6 == 4) {
                            i3 = 1;
                        } else if (i6 == 8) {
                            i3 = 3;
                        } else if (i6 == 16) {
                            i3 = i7;
                        }
                    } else {
                        i3 = i7;
                    }
                } else {
                    i3 = 0;
                }
            }
            writableMapCreateMap.putInt("button", i3);
            str2 = this.f4250i;
            if (str2 != null) {
                Intrinsics.h("_eventName");
                throw null;
            }
            if (f94.x(str2)) {
                buttonState = 0;
            } else if ("touch".equals(str)) {
                buttonState = i4;
            }
            writableMapCreateMap.putInt(TJAdUnitConstants.String.BUTTONS, buttonState);
            str3 = this.f4250i;
            if (str3 != null) {
                Intrinsics.h("_eventName");
                throw null;
            }
            if (Intrinsics.b(str3, "topClick")) {
                d = 0.0d;
            } else {
                int i8 = writableMapCreateMap.getInt(TJAdUnitConstants.String.BUTTONS);
                str4 = this.f4250i;
                if (str4 != null) {
                    Intrinsics.h("_eventName");
                    throw null;
                }
                if (f94.x(str4) && i8 != 0) {
                    d = 0.5d;
                } else {
                    d = 0.0d;
                }
            }
            writableMapCreateMap.putDouble("pressure", d);
            writableMapCreateMap.putDouble("tangentialPressure", 0.0d);
            metaState = motionEvent.getMetaState();
            if ((metaState & 4096) != 0) {
                z2 = i4;
            } else {
                z2 = false;
            }
            writableMapCreateMap.putBoolean("ctrlKey", z2);
            if ((metaState & 1) != 0) {
                z3 = i4;
            } else {
                z3 = false;
            }
            writableMapCreateMap.putBoolean("shiftKey", z3);
            if ((metaState & 2) != 0) {
                z4 = i4;
            } else {
                z4 = false;
            }
            writableMapCreateMap.putBoolean("altKey", z4);
            if ((metaState & 65536) != 0) {
                z5 = i4;
            } else {
                z5 = false;
            }
            writableMapCreateMap.putBoolean("metaKey", z5);
            return writableMapCreateMap;
        }
        i3 = 0;
        i4 = 1;
        writableMapCreateMap.putInt("button", i3);
        str2 = this.f4250i;
        if (str2 != null) {
            Intrinsics.h("_eventName");
            throw null;
        }
        if (f94.x(str2)) {
            buttonState = 0;
        } else if ("touch".equals(str)) {
            buttonState = i4;
        }
        writableMapCreateMap.putInt(TJAdUnitConstants.String.BUTTONS, buttonState);
        str3 = this.f4250i;
        if (str3 != null) {
            Intrinsics.h("_eventName");
            throw null;
        }
        if (Intrinsics.b(str3, "topClick")) {
            d = 0.0d;
        } else {
            int i9 = writableMapCreateMap.getInt(TJAdUnitConstants.String.BUTTONS);
            str4 = this.f4250i;
            if (str4 != null) {
                Intrinsics.h("_eventName");
                throw null;
            }
            if (f94.x(str4)) {
                d = 0.0d;
            } else {
                d = 0.5d;
            }
        }
        writableMapCreateMap.putDouble("pressure", d);
        writableMapCreateMap.putDouble("tangentialPressure", 0.0d);
        metaState = motionEvent.getMetaState();
        if ((metaState & 4096) != 0) {
            z2 = i4;
        } else {
            z2 = false;
        }
        writableMapCreateMap.putBoolean("ctrlKey", z2);
        if ((metaState & 1) != 0) {
            z3 = i4;
        } else {
            z3 = false;
        }
        writableMapCreateMap.putBoolean("shiftKey", z3);
        if ((metaState & 2) != 0) {
            z4 = i4;
        } else {
            z4 = false;
        }
        writableMapCreateMap.putBoolean("altKey", z4);
        if ((metaState & 65536) != 0) {
            z5 = i4;
        } else {
            z5 = false;
        }
        writableMapCreateMap.putBoolean("metaKey", z5);
        return writableMapCreateMap;
    }
}
