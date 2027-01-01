package defpackage;

import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.UIManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class va8 extends hn {
    public final wv6 e;
    public int f;
    public final LinkedHashMap g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final JavaOnlyMap f4365h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public UIManager f4366i;

    public va8(ReadableMap readableMap, wv6 wv6Var) {
        readableMap.getClass();
        this.e = wv6Var;
        this.f = -1;
        this.f4365h = new JavaOnlyMap();
        ReadableMap map = readableMap.getMap("props");
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map != null ? map.keySetIterator() : null;
        this.g = new LinkedHashMap();
        while (readableMapKeySetIteratorKeySetIterator != null && readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            this.g.put(strNextKey, Integer.valueOf(map.getInt(strNextKey)));
        }
    }

    @Override // defpackage.hn
    public final String c() {
        StringBuilder sbM = jl5.m(this.d, this.f, "PropsAnimatedNode[", "] connectedViewTag: ", " propNodeMapping: ");
        sbM.append(this.g);
        sbM.append(" propMap: ");
        sbM.append(this.f4365h);
        return sbM.toString();
    }

    public final void e() {
        double dF;
        if (this.f == -1) {
            return;
        }
        Iterator it = this.g.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            JavaOnlyMap javaOnlyMap = this.f4365h;
            if (!zHasNext) {
                UIManager uIManager = this.f4366i;
                if (uIManager != null) {
                    uIManager.synchronouslyUpdateViewOnUIThread(this.f, javaOnlyMap);
                    return;
                }
                return;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            hn hnVarI = this.e.i(((Number) entry.getValue()).intValue());
            if (hnVarI == null) {
                zg0.p("Mapped property node does not exist");
                return;
            }
            if (hnVarI instanceof qz9) {
                qz9 qz9Var = (qz9) hnVarI;
                javaOnlyMap.getClass();
                for (Map.Entry entry2 : qz9Var.f.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    hn hnVarI2 = qz9Var.e.i(((Number) entry2.getValue()).intValue());
                    if (hnVarI2 == null) {
                        zg0.p("Mapped style node does not exist");
                        return;
                    }
                    if (hnVarI2 instanceof nia) {
                        nia niaVar = (nia) hnVarI2;
                        List list = niaVar.f;
                        int size = list.size();
                        ArrayList arrayList = new ArrayList(size);
                        for (int i2 = 0; i2 < size; i2++) {
                            mia miaVar = (mia) list.get(i2);
                            if (miaVar instanceof kia) {
                                hn hnVarI3 = niaVar.e.i(((kia) miaVar).b);
                                if (hnVarI3 == null) {
                                    zg0.p("Mapped style node does not exist");
                                    return;
                                } else {
                                    if (!(hnVarI3 instanceof eza)) {
                                        zg0.p(ij6.m(hnVarI3.getClass(), "Unsupported type of node used as a transform child node "));
                                        return;
                                    }
                                    dF = ((eza) hnVarI3).f();
                                }
                            } else {
                                miaVar.getClass();
                                dF = ((lia) miaVar).b;
                            }
                            arrayList.add(JavaOnlyMap.INSTANCE.of(miaVar.a, Double.valueOf(dF)));
                        }
                        javaOnlyMap.putArray("transform", JavaOnlyArray.INSTANCE.from(arrayList));
                    } else if (hnVarI2 instanceof eza) {
                        eza ezaVar = (eza) hnVarI2;
                        Object objE = ezaVar.e();
                        if (objE instanceof Integer) {
                            javaOnlyMap.putInt(str2, ((Number) objE).intValue());
                        } else if (objE instanceof String) {
                            javaOnlyMap.putString(str2, (String) objE);
                        } else {
                            javaOnlyMap.putDouble(str2, ezaVar.f());
                        }
                    } else if (hnVarI2 instanceof ld1) {
                        javaOnlyMap.putInt(str2, ((ld1) hnVarI2).e());
                    } else {
                        if (!(hnVarI2 instanceof lb7)) {
                            zg0.p(ij6.m(hnVarI2.getClass(), "Unsupported type of node used in property node "));
                            return;
                        }
                        ((lb7) hnVarI2).e(str2, javaOnlyMap);
                    }
                }
            } else if (hnVarI instanceof eza) {
                eza ezaVar2 = (eza) hnVarI;
                Object objE2 = ezaVar2.e();
                if (objE2 instanceof Integer) {
                    javaOnlyMap.putInt(str, ((Number) objE2).intValue());
                } else if (objE2 instanceof String) {
                    javaOnlyMap.putString(str, (String) objE2);
                } else {
                    javaOnlyMap.putDouble(str, ezaVar2.f());
                }
            } else if (hnVarI instanceof ld1) {
                javaOnlyMap.putInt(str, ((ld1) hnVarI).e());
            } else {
                if (!(hnVarI instanceof lb7)) {
                    zg0.p(ij6.m(hnVarI.getClass(), "Unsupported type of node used in property node "));
                    return;
                }
                ((lb7) hnVarI).e(str, javaOnlyMap);
            }
        }
    }
}
