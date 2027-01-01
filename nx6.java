package defpackage;

import android.util.SparseBooleanArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.uimanager.NativeKind;
import com.facebook.yoga.YogaDirection;
import com.facebook.yoga.e;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.util.TTConst;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class nx6 {
    public static final /* synthetic */ int d = 0;
    public final zoa a;
    public final vg9 b;
    public final SparseBooleanArray c = new SparseBooleanArray();

    static {
        LegacyArchitectureLogLevel.ERROR.getClass();
    }

    public nx6(zoa zoaVar, vg9 vg9Var) {
        this.a = zoaVar;
        this.b = vg9Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static boolean f(bl8 bl8Var) {
        ReadableType type;
        if (bl8Var == null) {
            return true;
        }
        ReadableMap readableMap = bl8Var.a;
        if (readableMap.hasKey("collapsable")) {
            if (!(readableMap.isNull("collapsable") ? true : readableMap.getBoolean("collapsable"))) {
                return false;
            }
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            int[] iArr = kdb.a;
            readableMap.getClass();
            strNextKey.getClass();
            if (!kdb.c.contains(strNextKey)) {
                if ("pointerEvents".equals(strNextKey)) {
                    String string = readableMap.getString(strNextKey);
                    if (!TTConst.TRACK_TYPE_AUTO.equals(string) && !"box-none".equals(string)) {
                        return false;
                    }
                } else {
                    switch (strNextKey.hashCode()) {
                        case -1989576717:
                            if (!strNextKey.equals("borderRightColor") || readableMap.getType("borderRightColor") != ReadableType.Number || readableMap.getInt("borderRightColor") != 0) {
                                return false;
                            }
                            break;
                            break;
                        case -1971292586:
                            if (!strNextKey.equals("borderRightWidth") || (!readableMap.isNull("borderRightWidth") && readableMap.getDouble("borderRightWidth") != 0.0d)) {
                                return false;
                            }
                            break;
                            break;
                        case -1470826662:
                            if (!strNextKey.equals("borderTopColor") || readableMap.getType("borderTopColor") != ReadableType.Number || readableMap.getInt("borderTopColor") != 0) {
                                return false;
                            }
                            break;
                            break;
                        case -1452542531:
                            if (!strNextKey.equals("borderTopWidth") || (!readableMap.isNull("borderTopWidth") && readableMap.getDouble("borderTopWidth") != 0.0d)) {
                                return false;
                            }
                            break;
                            break;
                        case -1308858324:
                            if (!strNextKey.equals("borderBottomColor") || readableMap.getType("borderBottomColor") != ReadableType.Number || readableMap.getInt("borderBottomColor") != 0) {
                                return false;
                            }
                            break;
                            break;
                        case -1290574193:
                            if (!strNextKey.equals("borderBottomWidth") || (!readableMap.isNull("borderBottomWidth") && readableMap.getDouble("borderBottomWidth") != 0.0d)) {
                                return false;
                            }
                            break;
                            break;
                        case -1267206133:
                            if (!strNextKey.equals("opacity") || (!readableMap.isNull("opacity") && readableMap.getDouble("opacity") != 1.0d)) {
                                return false;
                            }
                            break;
                            break;
                        case -242276144:
                            if (!strNextKey.equals("borderLeftColor") || readableMap.getType("borderLeftColor") != ReadableType.Number || readableMap.getInt("borderLeftColor") != 0) {
                                return false;
                            }
                            break;
                            break;
                        case -223992013:
                            if (!strNextKey.equals("borderLeftWidth") || (!readableMap.isNull("borderLeftWidth") && readableMap.getDouble("borderLeftWidth") != 0.0d)) {
                                return false;
                            }
                            break;
                            break;
                        case 306963138:
                            if (!strNextKey.equals("borderBlockStartColor") || readableMap.getType("borderBlockStartColor") != ReadableType.Number || readableMap.getInt("borderBlockStartColor") != 0) {
                                return false;
                            }
                            break;
                            break;
                        case 529642498:
                            if (!strNextKey.equals("overflow") || (!readableMap.isNull("overflow") && !TJAdUnitConstants.String.VISIBLE.equals(readableMap.getString("overflow")))) {
                                return false;
                            }
                            break;
                            break;
                        case 684610594:
                            if (!strNextKey.equals("borderBlockColor") || readableMap.getType("borderBlockColor") != ReadableType.Number || readableMap.getInt("borderBlockColor") != 0) {
                                return false;
                            }
                            break;
                            break;
                        case 741115130:
                            if (!strNextKey.equals("borderWidth") || (!readableMap.isNull("borderWidth") && readableMap.getDouble("borderWidth") != 0.0d)) {
                                return false;
                            }
                            break;
                            break;
                        case 762983977:
                            if (!strNextKey.equals("borderBlockEndColor") || readableMap.getType("borderBlockEndColor") != ReadableType.Number || readableMap.getInt("borderBlockEndColor") != 0) {
                                return false;
                            }
                            break;
                            break;
                        case 1349188574:
                            if (!strNextKey.equals("borderRadius") || ((readableMap.hasKey("backgroundColor") && (((type = readableMap.getType("backgroundColor")) == ReadableType.Number && readableMap.getInt("backgroundColor") != 0) || type != ReadableType.Null)) || (readableMap.hasKey("borderWidth") && !readableMap.isNull("borderWidth") && readableMap.getDouble("borderWidth") != 0.0d))) {
                                return false;
                            }
                            break;
                            break;
                        default:
                            return false;
                    }
                }
            }
        }
        return true;
    }

    public final void a(yk8 yk8Var, yk8 yk8Var2, int i2) {
        zk8 zk8Var = (zk8) yk8Var2;
        yzb.d(zk8Var.l() != NativeKind.PARENT);
        for (int i3 = 0; i3 < zk8Var.k(); i3++) {
            zk8 zk8VarJ = zk8Var.j(i3);
            yzb.d(zk8VarJ.l == null);
            zk8 zk8Var2 = (zk8) yk8Var;
            ArrayList arrayList = zk8Var2.m;
            int size = arrayList == null ? 0 : arrayList.size();
            if (zk8VarJ.l() == NativeKind.NONE) {
                a(zk8Var2, zk8VarJ, i2);
            } else {
                b(zk8Var2, zk8VarJ, i2);
            }
            ArrayList arrayList2 = zk8Var2.m;
            i2 += (arrayList2 == null ? 0 : arrayList2.size()) - size;
        }
    }

    public final void b(yk8 yk8Var, yk8 yk8Var2, int i2) {
        zk8 zk8Var = (zk8) yk8Var;
        zk8Var.getClass();
        zk8 zk8Var2 = (zk8) yk8Var2;
        NativeKind nativeKindL = zk8Var.l();
        NativeKind nativeKind = NativeKind.PARENT;
        yzb.d(nativeKindL == nativeKind);
        yzb.d(zk8Var2.l() != NativeKind.NONE);
        if (zk8Var.m == null) {
            zk8Var.m = new ArrayList(4);
        }
        zk8Var.m.add(i2, zk8Var2);
        zk8Var2.l = zk8Var;
        int i3 = ((zk8) yk8Var).a;
        y5b[] y5bVarArr = {new y5b(((zk8) yk8Var2).a, i2)};
        zoa zoaVar = this.a;
        zoaVar.f4751h.add(new koa(zoaVar, i3, (int[]) null, y5bVarArr, (int[]) null));
        if (((zk8) yk8Var2).l() != nativeKind) {
            a(yk8Var, yk8Var2, i2 + 1);
        }
    }

    public final void c(yk8 yk8Var, yk8 yk8Var2, int i2) {
        m10 m10Var;
        zk8 zk8Var = (zk8) yk8Var;
        int iM = zk8Var.m(((zk8) yk8Var).j(i2));
        if (zk8Var.l() != NativeKind.PARENT) {
            while (true) {
                zk8 zk8Var2 = (zk8) yk8Var;
                if (zk8Var2.l() == NativeKind.PARENT) {
                    m10Var = new m10(zk8Var2, iM, 11);
                    break;
                }
                zk8 zk8Var3 = zk8Var2.f4744h;
                if (zk8Var3 == null) {
                    m10Var = null;
                    break;
                } else {
                    iM = iM + (zk8Var2.l() == NativeKind.LEAF ? 1 : 0) + zk8Var3.m(zk8Var2);
                    yk8Var = zk8Var3;
                }
            }
            if (m10Var == null) {
                return;
            }
            yk8 yk8Var3 = (zk8) m10Var.c;
            iM = m10Var.b;
            yk8Var = yk8Var3;
        }
        zk8 zk8Var4 = (zk8) yk8Var2;
        if (zk8Var4.l() != NativeKind.NONE) {
            b(yk8Var, zk8Var4, iM);
        } else {
            a(yk8Var, zk8Var4, iM);
        }
    }

    public final void d(yk8 yk8Var) {
        int i2 = ((zk8) yk8Var).a;
        SparseBooleanArray sparseBooleanArray = this.c;
        if (sparseBooleanArray.get(i2)) {
            return;
        }
        sparseBooleanArray.put(i2, true);
        zk8 zk8Var = (zk8) yk8Var;
        int i3 = zk8Var.n;
        int iRound = zk8Var.o;
        for (zk8 zk8Var2 = zk8Var.f4744h; zk8Var2 != null; zk8Var2 = zk8Var2.f4744h) {
            e eVar = zk8Var2.u;
            if (zk8Var2.l() == NativeKind.PARENT) {
                break;
            }
            if (!(zk8Var2 instanceof s34)) {
                int iRound2 = Math.round(eVar.f()) + i3;
                iRound = Math.round(eVar.g()) + iRound;
                i3 = iRound2;
            }
        }
        e(yk8Var, i3, iRound);
    }

    public final void e(yk8 yk8Var, int i2, int i3) {
        zk8 zk8Var;
        zk8 zk8Var2 = (zk8) yk8Var;
        if (zk8Var2.l() == NativeKind.NONE || (zk8Var = zk8Var2.l) == null) {
            for (int i4 = 0; i4 < zk8Var2.k(); i4++) {
                zk8 zk8VarJ = zk8Var2.j(i4);
                int i5 = zk8VarJ.a;
                SparseBooleanArray sparseBooleanArray = this.c;
                if (!sparseBooleanArray.get(i5)) {
                    sparseBooleanArray.put(i5, true);
                    e(zk8VarJ, zk8VarJ.n + i2, zk8VarJ.o + i3);
                }
            }
            return;
        }
        int i6 = zk8Var2.a;
        ch8 ch8Var = zk8Var2.f4745i;
        if (ch8Var != null) {
            zk8Var = ch8Var;
        }
        int i7 = zk8Var.a;
        int i8 = zk8Var2.p;
        int i9 = zk8Var2.q;
        YogaDirection yogaDirectionA = zk8Var2.u.a();
        zoa zoaVar = this.a;
        zoaVar.f4751h.add(new woa(zoaVar, i7, i6, i2, i3, i8, i9, yogaDirectionA));
    }

    public final void g(yk8 yk8Var, boolean z) {
        zk8 zk8Var = (zk8) yk8Var;
        if (zk8Var.l() != NativeKind.PARENT) {
            for (int iK = zk8Var.k() - 1; iK >= 0; iK--) {
                g(zk8Var.j(iK), z);
            }
        }
        zk8 zk8Var2 = zk8Var.l;
        if (zk8Var2 != null) {
            yzb.f(zk8Var2.m);
            int iIndexOf = zk8Var2.m.indexOf(zk8Var);
            yzb.f(zk8Var2.m);
            ((zk8) zk8Var2.m.remove(iIndexOf)).l = null;
            int i2 = zk8Var2.a;
            int[] iArr = {iIndexOf};
            int[] iArr2 = z ? new int[]{zk8Var.a} : null;
            zoa zoaVar = this.a;
            zoaVar.f4751h.add(new koa(zoaVar, i2, iArr, (y5b[]) null, iArr2));
        }
    }

    public final void h(yk8 yk8Var, bl8 bl8Var) {
        zk8 zk8Var = (zk8) yk8Var;
        zk8 zk8Var2 = zk8Var.f4744h;
        if (zk8Var2 == null) {
            zk8Var.z(false);
            return;
        }
        zk8 zk8Var3 = (zk8) yk8Var;
        ArrayList arrayList = zk8Var2.g;
        int iIndexOf = arrayList == null ? -1 : arrayList.indexOf(zk8Var3);
        zk8Var2.t(iIndexOf);
        g(yk8Var, false);
        zk8Var.z(false);
        qba qbaVar = zk8Var.d;
        yzb.f(qbaVar);
        int i2 = zk8Var.a;
        String str = zk8Var.b;
        yzb.f(str);
        this.a.b(qbaVar, i2, str, bl8Var);
        zk8Var2.g(yk8Var, iIndexOf);
        c(zk8Var2, yk8Var, iIndexOf);
        for (int i3 = 0; i3 < zk8Var.k(); i3++) {
            c(yk8Var, zk8Var.j(i3), i3);
        }
        StringBuilder sb = new StringBuilder("Transitioning LayoutOnlyView - tag: ");
        sb.append(zk8Var.a);
        sb.append(" - rootTag: ");
        yzb.d(zk8Var.c != 0);
        sb.append(zk8Var.c);
        sb.append(" - hasProps: ");
        sb.append(bl8Var != null);
        sb.append(" - tagsWithLayout.size: ");
        SparseBooleanArray sparseBooleanArray = this.c;
        sb.append(sparseBooleanArray.size());
        String string = sb.toString();
        xi3.a.getClass();
        if (nl4.z(4)) {
            nl4.C(4, "NativeViewHierarchyOptimizer", string);
        }
        yzb.d(sparseBooleanArray.size() == 0);
        d(yk8Var);
        for (int i4 = 0; i4 < zk8Var.k(); i4++) {
            d(zk8Var.j(i4));
        }
        sparseBooleanArray.clear();
    }
}
