package defpackage;

import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.uimanager.NativeKind;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaEdge;
import com.facebook.yoga.YogaErrata;
import com.facebook.yoga.YogaFlexDirection;
import com.facebook.yoga.YogaJustify;
import com.facebook.yoga.YogaNative;
import com.facebook.yoga.YogaNodeJNIBase;
import com.facebook.yoga.YogaOverflow;
import com.facebook.yoga.YogaWrap;
import com.facebook.yoga.c;
import com.facebook.yoga.e;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class zk8 implements yk8 {
    public static final sp3 x;
    public int a;
    public String b;
    public int c;
    public qba d;
    public boolean e;
    public ArrayList g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public zk8 f4744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ch8 f4745i;
    public boolean j;
    public zk8 l;
    public ArrayList m;
    public int n;
    public int o;
    public int p;
    public int q;
    public final float[] s;
    public final e u;
    public Integer v;
    public Integer w;
    public boolean f = true;
    public int k = 0;
    public final boolean[] t = new boolean[9];
    public final rq9 r = new rq9();

    static {
        long jJni_YGConfigNewJNI = YogaNative.jni_YGConfigNewJNI();
        sp3 sp3Var = new sp3(5);
        if (jJni_YGConfigNewJNI == 0) {
            j2b.h("Failed to allocate native memory");
            return;
        }
        sp3Var.b = jJni_YGConfigNewJNI;
        x = sp3Var;
        YogaNative.jni_YGConfigSetPointScaleFactorJNI(jJni_YGConfigNewJNI, 0.0f);
        YogaNative.jni_YGConfigSetErrataJNI(sp3Var.b, YogaErrata.ALL.intValue());
        LegacyArchitectureLogLevel.ERROR.getClass();
    }

    public zk8() {
        float[] fArr = new float[9];
        this.s = fArr;
        if (this instanceof s34) {
            this.u = null;
            return;
        }
        sp3 sp3Var = x;
        sp3Var.getClass();
        e eVar = new e(YogaNative.jni_YGNodeNewWithConfigJNI(sp3Var.b));
        eVar.b = sp3Var;
        this.u = eVar;
        Arrays.fill(fArr, Float.NaN);
    }

    public final void A(YogaJustify yogaJustify) {
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(this.u.f, yogaJustify.intValue());
    }

    public final void B(float f, int i2) {
        YogaNative.jni_YGNodeStyleSetMarginJNI(this.u.f, YogaEdge.fromInt(i2).intValue(), f);
    }

    public final void C(c cVar) {
        e eVar = this.u;
        eVar.d = cVar;
        YogaNative.jni_YGNodeSetHasMeasureFuncJNI(eVar.f, true);
    }

    public final void D(YogaOverflow yogaOverflow) {
        YogaNative.jni_YGNodeStyleSetOverflowJNI(this.u.f, yogaOverflow.intValue());
    }

    public final void E(int i2) {
        if (l() != NativeKind.PARENT) {
            for (zk8 zk8Var = this.f4744h; zk8Var != null; zk8Var = zk8Var.f4744h) {
                zk8Var.k += i2;
                if (zk8Var.l() == NativeKind.PARENT) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0093  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
    public final void F() {
        float[] fArr = (float[]) this.r.c;
        for (int i2 = 0; i2 <= 8; i2++) {
            e eVar = this.u;
            float[] fArr2 = this.s;
            if (i2 == 0 || i2 == 2 || i2 == 4 || i2 == 5) {
                if (c0.t(fArr2[i2]) && c0.t(fArr2[6]) && c0.t(fArr2[8])) {
                    YogaEdge yogaEdgeFromInt = YogaEdge.fromInt(i2);
                    YogaNative.jni_YGNodeStyleSetPaddingJNI(eVar.f, yogaEdgeFromInt.intValue(), fArr[i2]);
                } else if (this.t[i2]) {
                    YogaEdge yogaEdgeFromInt2 = YogaEdge.fromInt(i2);
                    YogaNative.jni_YGNodeStyleSetPaddingPercentJNI(eVar.f, yogaEdgeFromInt2.intValue(), fArr2[i2]);
                } else {
                    YogaEdge yogaEdgeFromInt3 = YogaEdge.fromInt(i2);
                    YogaNative.jni_YGNodeStyleSetPaddingJNI(eVar.f, yogaEdgeFromInt3.intValue(), fArr2[i2]);
                }
            } else if (i2 == 1 || i2 == 3) {
                if (c0.t(fArr2[i2]) && c0.t(fArr2[7]) && c0.t(fArr2[8])) {
                    YogaEdge yogaEdgeFromInt4 = YogaEdge.fromInt(i2);
                    YogaNative.jni_YGNodeStyleSetPaddingJNI(eVar.f, yogaEdgeFromInt4.intValue(), fArr[i2]);
                } else if (this.t[i2]) {
                    YogaEdge yogaEdgeFromInt5 = YogaEdge.fromInt(i2);
                    YogaNative.jni_YGNodeStyleSetPaddingPercentJNI(eVar.f, yogaEdgeFromInt5.intValue(), fArr2[i2]);
                } else {
                    YogaEdge yogaEdgeFromInt6 = YogaEdge.fromInt(i2);
                    YogaNative.jni_YGNodeStyleSetPaddingJNI(eVar.f, yogaEdgeFromInt6.intValue(), fArr2[i2]);
                }
            } else if (c0.t(fArr2[i2])) {
                YogaEdge yogaEdgeFromInt7 = YogaEdge.fromInt(i2);
                YogaNative.jni_YGNodeStyleSetPaddingJNI(eVar.f, yogaEdgeFromInt7.intValue(), fArr[i2]);
            } else if (this.t[i2]) {
                YogaEdge yogaEdgeFromInt8 = YogaEdge.fromInt(i2);
                YogaNative.jni_YGNodeStyleSetPaddingPercentJNI(eVar.f, yogaEdgeFromInt8.intValue(), fArr2[i2]);
            } else {
                YogaEdge yogaEdgeFromInt9 = YogaEdge.fromInt(i2);
                YogaNative.jni_YGNodeStyleSetPaddingJNI(eVar.f, yogaEdgeFromInt9.intValue(), fArr2[i2]);
            }
        }
    }

    public final void G(bl8 bl8Var) {
        Object[] objArr;
        HashMap map = lab.a;
        jab jabVarD = lab.d(getClass());
        Iterator<Map.Entry<String, Object>> entryIterator = bl8Var.a.getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            String key = next.getKey();
            Object value = next.getValue();
            key.getClass();
            vab vabVar = (vab) jabVarD.a.get(key);
            if (vabVar != null) {
                String str = vabVar.a;
                Integer num = vabVar.d;
                if (num == null) {
                    try {
                        objArr = (Object[]) vab.g.get();
                        qba qbaVar = this.d;
                        yzb.f(qbaVar);
                        objArr[0] = vabVar.a(qbaVar, value);
                    } catch (Throwable th) {
                        xi3.e(ViewManager.class, "Error while updating prop " + str, th);
                        StringBuilder sbO = js1.o("Error while updating property '", str, "' in shadow node of type: ");
                        String str2 = this.b;
                        yzb.f(str2);
                        sbO.append(str2);
                        throw new JSApplicationIllegalArgumentException(sbO.toString(), th);
                    }
                } else {
                    Object[] objArr2 = (Object[]) vab.f4367h.get();
                    objArr2[0] = num;
                    qba qbaVar2 = this.d;
                    yzb.f(qbaVar2);
                    objArr2[1] = vabVar.a(qbaVar2, value);
                    objArr = objArr2;
                }
                vabVar.c.invoke(this, objArr);
                Arrays.fill(objArr, (Object) null);
            }
        }
    }

    @Override // defpackage.yk8
    public void b(qba qbaVar) {
        this.d = qbaVar;
    }

    @Override // defpackage.yk8
    public void c(float f, int i2) {
        this.s[i2] = f;
        this.t[i2] = false;
        F();
    }

    @Override // defpackage.yk8
    public ArrayList d() {
        if (this instanceof nl8) {
            return null;
        }
        return this.g;
    }

    public final void g(yk8 yk8Var, int i2) {
        zk8 zk8Var = (zk8) yk8Var;
        if (this.g == null) {
            this.g = new ArrayList(4);
        }
        this.g.add(i2, zk8Var);
        zk8Var.f4744h = this;
        e eVar = this.u;
        if (eVar != null && !q()) {
            e eVar2 = zk8Var.u;
            if (eVar2 == null) {
                throw new RuntimeException("Cannot add a child that doesn't have a YogaNode to a parent without a measure function! (Trying to add a '" + zk8Var.toString() + "' to a '" + toString() + "')");
            }
            if (eVar2.a != null) {
                j2b.h("Child already has a parent, it must be removed first.");
                return;
            }
            if (eVar.c == null) {
                eVar.c = new ArrayList(4);
            }
            eVar.c.add(i2, eVar2);
            eVar2.a = eVar;
            YogaNative.jni_YGNodeInsertChildJNI(eVar.f, eVar2.f, i2);
        }
        r();
        int iO = zk8Var.o();
        this.k += iO;
        E(iO);
    }

    public final void h(float f, float f2) {
        e eVar = this.u;
        eVar.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(eVar);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ArrayList arrayList2 = ((YogaNodeJNIBase) arrayList.get(i2)).c;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) obj;
                    yogaNodeJNIBase.getClass();
                    arrayList.add(yogaNodeJNIBase);
                }
            }
        }
        YogaNodeJNIBase[] yogaNodeJNIBaseArr = (YogaNodeJNIBase[]) arrayList.toArray(new YogaNodeJNIBase[arrayList.size()]);
        long[] jArr = new long[yogaNodeJNIBaseArr.length];
        for (int i4 = 0; i4 < yogaNodeJNIBaseArr.length; i4++) {
            jArr[i4] = yogaNodeJNIBaseArr[i4].f;
        }
        YogaNative.jni_YGNodeCalculateLayoutJNI(eVar.f, f, f2, jArr, yogaNodeJNIBaseArr);
    }

    public final void i() {
        if (!(this instanceof s34)) {
            YogaNative.jni_YGNodeMarkDirtyJNI(this.u.f);
            return;
        }
        zk8 zk8Var = this.f4744h;
        if (zk8Var != null) {
            zk8Var.i();
        }
    }

    public final zk8 j(int i2) {
        ArrayList arrayList = this.g;
        if (arrayList != null) {
            return (zk8) arrayList.get(i2);
        }
        a23.h(ij6.k(i2, "Index ", " out of bounds: node has no children"));
        return null;
    }

    public final int k() {
        ArrayList arrayList = this.g;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final NativeKind l() {
        if ((this instanceof s34) || this.j) {
            return NativeKind.NONE;
        }
        return this instanceof rl8 ? NativeKind.LEAF : NativeKind.PARENT;
    }

    public final int m(zk8 zk8Var) {
        int iO = 0;
        for (int i2 = 0; i2 < k(); i2++) {
            zk8 zk8VarJ = j(i2);
            if (zk8Var == zk8VarJ) {
                return iO;
            }
            iO += zk8VarJ.o();
        }
        throw new RuntimeException("Child " + zk8Var.a + " was not a child of " + this.a);
    }

    public final float n(int i2) {
        return this.u.c(YogaEdge.fromInt(i2));
    }

    public final int o() {
        NativeKind nativeKindL = l();
        if (nativeKindL == NativeKind.NONE) {
            return this.k;
        }
        if (nativeKindL == NativeKind.LEAF) {
            return this.k + 1;
        }
        return 1;
    }

    public final boolean p() {
        e eVar = this.u;
        return eVar != null && eVar.i();
    }

    public boolean q() {
        return this.u.d != null;
    }

    public void r() {
        if (this.f) {
            return;
        }
        this.f = true;
        zk8 zk8Var = this.f4744h;
        if (zk8Var != null) {
            zk8Var.r();
        }
    }

    public final zk8 t(int i2) {
        ArrayList arrayList = this.g;
        if (arrayList == null) {
            a23.h(ij6.k(i2, "Index ", " out of bounds: node has no children"));
            return null;
        }
        zk8 zk8Var = (zk8) arrayList.remove(i2);
        zk8Var.f4744h = null;
        e eVar = this.u;
        if (eVar != null && !q()) {
            eVar.k(i2);
        }
        r();
        int iO = zk8Var.o();
        this.k -= iO;
        E(-iO);
        return zk8Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.b);
        sb.append(" ");
        return js1.k(sb, "]", this.a);
    }

    public final void u(YogaAlign yogaAlign) {
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(this.u.f, yogaAlign.intValue());
    }

    public final void v(YogaAlign yogaAlign) {
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(this.u.f, yogaAlign.intValue());
    }

    public final void w(YogaAlign yogaAlign) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(this.u.f, yogaAlign.intValue());
    }

    public final void x(YogaFlexDirection yogaFlexDirection) {
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(this.u.f, yogaFlexDirection.intValue());
    }

    public final void y(YogaWrap yogaWrap) {
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(this.u.f, yogaWrap.intValue());
    }

    public final void z(boolean z) {
        yzb.e(this.f4744h == null, "Must remove from no opt parent first");
        yzb.e(this.l == null, "Must remove from native parent first");
        ArrayList arrayList = this.m;
        yzb.e((arrayList == null ? 0 : arrayList.size()) == 0, "Must remove all native children first");
        this.j = z;
    }

    @Override // defpackage.yk8
    public void e(nx6 nx6Var) {
    }

    @Override // defpackage.yk8
    public void f(Object obj) {
    }

    public void s(zoa zoaVar) {
    }
}
