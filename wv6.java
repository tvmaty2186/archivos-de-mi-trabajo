package defpackage;

import android.util.SparseArray;
import com.facebook.react.animated.EventAnimationDriver;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.animated.b;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class wv6 {
    public final ReactApplicationContext a;
    public int f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4520h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4521i;
    public boolean j;
    public final SparseArray b = new SparseArray();
    public final SparseArray c = new SparseArray();
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final LinkedList g = new LinkedList();

    public wv6(ReactApplicationContext reactApplicationContext) {
        this.a = reactApplicationContext;
    }

    public final void a(int i2, String str, ReadableMap readableMap) {
        str.getClass();
        readableMap.getClass();
        int i3 = readableMap.getInt("animatedValueTag");
        hn hnVar = (hn) this.b.get(i3);
        if (hnVar == null) {
            l57.y(ij6.k(i3, "addAnimatedEventToView: Animated node with tag [", "] does not exist"));
            return;
        }
        if (!(hnVar instanceof eza)) {
            String name = eza.class.getName();
            StringBuilder sbN = dv9.n(i2, "addAnimatedEventToView: Animated node on view [", "] connected to event handler (", str, ") should be of type ");
            sbN.append(name);
            throw new JSApplicationIllegalArgumentException(sbN.toString());
        }
        ReadableArray array = readableMap.getArray("nativeEventPath");
        if (array == null) {
            j2b.h("Required value was null.");
            return;
        }
        ArrayList arrayList = new ArrayList(array.size());
        int size = array.size();
        for (int i4 = 0; i4 < size; i4++) {
            String string = array.getString(i4);
            if (string == null) {
                j2b.h("Required value was null.");
                return;
            }
            arrayList.add(string);
        }
        if (d.y(str, TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_ON, false)) {
            str = "top".concat(str.substring(2));
        }
        this.e.add(new EventAnimationDriver(str, i2, arrayList, (eza) hnVar));
        if (str.equals("topScroll")) {
            a(i2, "topScrollEnded", readableMap);
        }
    }

    public final void b(int i2, int i3) {
        hn hnVar = (hn) this.b.get(i2);
        if (hnVar == null) {
            l57.y(ij6.k(i2, "connectAnimatedNodeToView: Animated node with tag [", "] does not exist"));
            return;
        }
        if (!(hnVar instanceof va8)) {
            l57.y(jl5.f(i3, "connectAnimatedNodeToView: Animated node connected to view [", "] should be of type ", va8.class.getName()));
            return;
        }
        UIManager uIManagerZ = jr0.z(this.a, e94.x(i3), true);
        if (uIManagerZ == null) {
            ReactSoftExceptionLogger.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException(dv9.h("connectAnimatedNodeToView: Animated node could not be connected to UIManager - uiManager disappeared for tag: ", i3)));
            return;
        }
        va8 va8Var = (va8) hnVar;
        int i4 = va8Var.f;
        if (i4 != -1) {
            l57.y(jl5.e(va8Var.d, i4, "Animated node ", " is already attached to a view: "));
            return;
        }
        va8Var.f = i3;
        va8Var.f4366i = uIManagerZ;
        this.d.put(i2, hnVar);
    }

    public final void c(int i2, int i3) {
        SparseArray sparseArray = this.b;
        hn hnVar = (hn) sparseArray.get(i2);
        if (hnVar == null) {
            l57.y(ij6.k(i2, "connectAnimatedNodes: Animated node with tag (parent) [", "] does not exist"));
            return;
        }
        hn hnVar2 = (hn) sparseArray.get(i3);
        if (hnVar2 == null) {
            l57.y(ij6.k(i3, "connectAnimatedNodes: Animated node with tag (child) [", "] does not exist"));
            return;
        }
        ArrayList arrayList = hnVar.a;
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            hnVar.a = arrayList;
        }
        arrayList.add(hnVar2);
        hnVar2.a(hnVar);
        this.d.put(i3, hnVar2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void d(int i2, ReadableMap readableMap) {
        hn fgVar;
        readableMap.getClass();
        SparseArray sparseArray = this.b;
        if (sparseArray.get(i2) != null) {
            l57.y(ij6.k(i2, "createAnimatedNode: Animated node [", "] already exists"));
            return;
        }
        String string = readableMap.getString("type");
        if (string != null) {
            switch (string.hashCode()) {
                case -1774341004:
                    if (string.equals("subtraction")) {
                        fgVar = new fg(readableMap, this, 3);
                        fgVar.d = i2;
                        sparseArray.put(i2, fgVar);
                        this.d.put(i2, fgVar);
                        return;
                    }
                    break;
                case -1226589444:
                    if (string.equals("addition")) {
                        fgVar = new fg(readableMap, this, 0);
                        fgVar.d = i2;
                        sparseArray.put(i2, fgVar);
                        this.d.put(i2, fgVar);
                        return;
                    }
                    break;
                case -1023368385:
                    if (string.equals("object")) {
                        fgVar = new lb7(readableMap, this);
                        fgVar.d = i2;
                        sparseArray.put(i2, fgVar);
                        this.d.put(i2, fgVar);
                        return;
                    }
                    break;
                case 94842723:
                    if (string.equals(TtmlNode.ATTR_TTS_COLOR)) {
                        fgVar = new ld1(readableMap, this, this.a);
                        fgVar.d = i2;
                        sparseArray.put(i2, fgVar);
                        this.d.put(i2, fgVar);
                        return;
                    }
                    break;
                case 106940784:
                    if (string.equals("props")) {
                        fgVar = new va8(readableMap, this);
                        fgVar.d = i2;
                        sparseArray.put(i2, fgVar);
                        this.d.put(i2, fgVar);
                        return;
                    }
                    break;
                case 109780401:
                    if (string.equals("style")) {
                        fgVar = new qz9(readableMap, this);
                        fgVar.d = i2;
                        sparseArray.put(i2, fgVar);
                        this.d.put(i2, fgVar);
                        return;
                    }
                    break;
                case 111972721:
                    if (string.equals("value")) {
                        fgVar = new eza(readableMap);
                        fgVar.d = i2;
                        sparseArray.put(i2, fgVar);
                        this.d.put(i2, fgVar);
                        return;
                    }
                    break;
                case 364720301:
                    if (string.equals("division")) {
                        fgVar = new fg(readableMap, this, 1);
                        fgVar.d = i2;
                        sparseArray.put(i2, fgVar);
                        this.d.put(i2, fgVar);
                        return;
                    }
                    break;
                case 559331748:
                    if (string.equals("interpolation")) {
                        fgVar = new b(readableMap);
                        fgVar.d = i2;
                        sparseArray.put(i2, fgVar);
                        this.d.put(i2, fgVar);
                        return;
                    }
                    break;
                case 668845958:
                    if (string.equals("multiplication")) {
                        fgVar = new fg(readableMap, this, 2);
                        fgVar.d = i2;
                        sparseArray.put(i2, fgVar);
                        this.d.put(i2, fgVar);
                        return;
                    }
                    break;
                case 1052666732:
                    if (string.equals("transform")) {
                        fgVar = new nia(readableMap, this);
                        fgVar.d = i2;
                        sparseArray.put(i2, fgVar);
                        this.d.put(i2, fgVar);
                        return;
                    }
                    break;
                case 1227434359:
                    if (string.equals("modulus")) {
                        fgVar = new im6(readableMap, this);
                        fgVar.d = i2;
                        sparseArray.put(i2, fgVar);
                        this.d.put(i2, fgVar);
                        return;
                    }
                    break;
                case 1270488759:
                    if (string.equals("tracking")) {
                        fgVar = new tha(readableMap, this);
                        fgVar.d = i2;
                        sparseArray.put(i2, fgVar);
                        this.d.put(i2, fgVar);
                        return;
                    }
                    break;
                case 1300649942:
                    if (string.equals("diffclamp")) {
                        fgVar = new mn2(readableMap, this);
                        fgVar.d = i2;
                        sparseArray.put(i2, fgVar);
                        this.d.put(i2, fgVar);
                        return;
                    }
                    break;
            }
        }
        l57.y(jl5.h("Unsupported node type: ", string));
    }

    public final void e(int i2, int i3) {
        hn hnVar = (hn) this.b.get(i2);
        if (hnVar == null) {
            l57.y(ij6.k(i2, "disconnectAnimatedNodeFromView: Animated node with tag [", "] does not exist"));
            return;
        }
        if (!(hnVar instanceof va8)) {
            l57.y(jl5.f(i3, "disconnectAnimatedNodeFromView: Animated node connected to view [", "] should be of type ", va8.class.getName()));
            return;
        }
        va8 va8Var = (va8) hnVar;
        int i4 = va8Var.f;
        if (i4 == i3 || i4 == -1) {
            va8Var.f = -1;
        } else {
            l57.y(jl5.e(i3, i4, "Attempting to disconnect view that has not been connected with the given animated node: ", " but is connected to view "));
        }
    }

    public final void f(int i2, int i3) {
        SparseArray sparseArray = this.b;
        hn hnVar = (hn) sparseArray.get(i2);
        if (hnVar == null) {
            l57.y(ij6.k(i2, "disconnectAnimatedNodes: Animated node with tag (parent) [", "] does not exist"));
            return;
        }
        hn hnVar2 = (hn) sparseArray.get(i3);
        if (hnVar2 == null) {
            l57.y(ij6.k(i3, "disconnectAnimatedNodes: Animated node with tag (child) [", "] does not exist"));
            return;
        }
        ArrayList arrayList = hnVar.a;
        if (arrayList != null) {
            hnVar2.b(hnVar);
            arrayList.remove(hnVar2);
        }
        this.d.put(i3, hnVar2);
    }

    public final void g(int i2) {
        hn hnVar = (hn) this.b.get(i2);
        if (hnVar == null || !(hnVar instanceof eza)) {
            l57.y(ij6.k(i2, "extractAnimatedNodeOffset: Animated node [", "] does not exist, or is not a 'value' node"));
            return;
        }
        eza ezaVar = (eza) hnVar;
        ezaVar.f += ezaVar.e;
        ezaVar.e = 0.0d;
    }

    public final void h(int i2) {
        hn hnVar = (hn) this.b.get(i2);
        if (hnVar == null || !(hnVar instanceof eza)) {
            l57.y(ij6.k(i2, "flattenAnimatedNodeOffset: Animated node [", "] does not exist, or is not a 'value' node"));
            return;
        }
        eza ezaVar = (eza) hnVar;
        ezaVar.e += ezaVar.f;
        ezaVar.f = 0.0d;
    }

    public final hn i(int i2) {
        return (hn) this.b.get(i2);
    }

    public final void j(int i2, Callback callback) {
        hn hnVar = (hn) this.b.get(i2);
        if (hnVar == null || !(hnVar instanceof eza)) {
            l57.y(ij6.k(i2, "getValue: Animated node with tag [", "] does not exist or is not a 'value' node"));
            return;
        }
        double dF = ((eza) hnVar).f();
        if (callback != null) {
            callback.invoke(Double.valueOf(dF));
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("tag", i2);
        readableMapBuilder.put("value", dF);
        this.a.emitDeviceEvent("onNativeAnimatedModuleGetValue", writableMapCreateMap);
    }

    public final void k(wb3 wb3Var) {
        LinkedList linkedList;
        ArrayList arrayList = this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        tb3 tb3VarF = wb3Var.f();
        int size = arrayList.size();
        boolean z = false;
        int i2 = 0;
        while (true) {
            linkedList = this.g;
            if (i2 >= size) {
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            EventAnimationDriver eventAnimationDriver = (EventAnimationDriver) obj;
            if (tb3VarF != null && tb3VarF.a(eventAnimationDriver.viewTag, eventAnimationDriver.eventName)) {
                t(eventAnimationDriver.valueNode);
                wb3Var.c(eventAnimationDriver);
                linkedList.add(eventAnimationDriver.valueNode);
                z = true;
            }
        }
        if (z) {
            w(linkedList);
            linkedList.clear();
        }
    }

    public final void l(int i2, int i3, String str) {
        Object obj;
        str.getClass();
        int i4 = 0;
        if (d.y(str, TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_ON, false)) {
            str = "top".concat(str.substring(2));
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        while (true) {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i4);
            i4++;
            EventAnimationDriver eventAnimationDriver = (EventAnimationDriver) obj;
            if (str.equals(eventAnimationDriver.eventName) && i2 == eventAnimationDriver.viewTag && i3 == eventAnimationDriver.valueNode.d) {
                break;
            }
        }
        EventAnimationDriver eventAnimationDriver2 = (EventAnimationDriver) obj;
        if (eventAnimationDriver2 != null) {
            arrayList.remove(eventAnimationDriver2);
        }
        if (str.equals("topScroll")) {
            l(i2, i3, "topScrollEnded");
        }
    }

    public final void m(int i2) {
        hn hnVar = (hn) this.b.get(i2);
        if (hnVar == null) {
            return;
        }
        if (!(hnVar instanceof va8)) {
            l57.y("Animated node connected to view [?] should be of type ".concat(va8.class.getName()));
            return;
        }
        va8 va8Var = (va8) hnVar;
        JavaOnlyMap javaOnlyMap = va8Var.f4365h;
        int i3 = va8Var.f;
        if (i3 == -1 || e94.x(i3) == 2) {
            return;
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = javaOnlyMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            javaOnlyMap.putNull(readableMapKeySetIteratorKeySetIterator.nextKey());
        }
        UIManager uIManager = va8Var.f4366i;
        if (uIManager != null) {
            uIManager.synchronouslyUpdateViewOnUIThread(va8Var.f, javaOnlyMap);
        }
    }

    public final void n(long j) {
        LinkedList linkedList;
        UiThreadUtil.assertOnUiThread();
        SparseArray sparseArray = this.d;
        int size = sparseArray.size();
        int i2 = 0;
        while (true) {
            linkedList = this.g;
            if (i2 >= size) {
                break;
            }
            hn hnVar = (hn) sparseArray.valueAt(i2);
            hnVar.getClass();
            linkedList.add(hnVar);
            i2++;
        }
        sparseArray.clear();
        SparseArray sparseArray2 = this.c;
        int size2 = sparseArray2.size();
        boolean z = false;
        for (int i3 = 0; i3 < size2; i3++) {
            un unVar = (un) sparseArray2.valueAt(i3);
            unVar.b(j);
            eza ezaVar = unVar.b;
            if (ezaVar != null) {
                linkedList.add(ezaVar);
            }
            if (unVar.a) {
                z = true;
            }
        }
        w(linkedList);
        linkedList.clear();
        if (z) {
            WritableArray writableArrayCreateArray = null;
            for (int size3 = sparseArray2.size() - 1; -1 < size3; size3--) {
                un unVar2 = (un) sparseArray2.valueAt(size3);
                if (unVar2.a) {
                    eza ezaVar2 = unVar2.b;
                    if (ezaVar2 == null) {
                        j2b.h("Required value was null.");
                        return;
                    }
                    if (unVar2.c != null) {
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                        readableMapBuilder.put("finished", true);
                        readableMapBuilder.put("value", ezaVar2.e);
                        readableMapBuilder.put("offset", ezaVar2.f);
                        Callback callback = unVar2.c;
                        if (callback != null) {
                            callback.invoke(writableMapCreateMap);
                        }
                    } else {
                        WritableMap writableMapCreateMap2 = Arguments.createMap();
                        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
                        readableMapBuilder2.put("animationId", unVar2.d);
                        readableMapBuilder2.put("finished", true);
                        readableMapBuilder2.put("value", ezaVar2.e);
                        readableMapBuilder2.put("offset", ezaVar2.f);
                        if (writableArrayCreateArray == null) {
                            writableArrayCreateArray = Arguments.createArray();
                        }
                        writableArrayCreateArray.pushMap(writableMapCreateMap2);
                    }
                    sparseArray2.removeAt(size3);
                }
            }
            if (writableArrayCreateArray != null) {
                this.a.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArrayCreateArray);
            }
        }
    }

    public final void o(int i2, double d) {
        hn hnVar = (hn) this.b.get(i2);
        if (hnVar == null || !(hnVar instanceof eza)) {
            l57.y(ij6.k(i2, "setAnimatedNodeOffset: Animated node [", "] does not exist, or is not a 'value' node"));
        } else {
            ((eza) hnVar).f = d;
            this.d.put(i2, hnVar);
        }
    }

    public final void p(int i2, double d) {
        hn hnVar = (hn) this.b.get(i2);
        if (hnVar == null || !(hnVar instanceof eza)) {
            l57.y(ij6.k(i2, "setAnimatedNodeValue: Animated node [", "] does not exist, or is not a 'value' node"));
            return;
        }
        t(hnVar);
        ((eza) hnVar).e = d;
        this.d.put(i2, hnVar);
    }

    public final void q(int i2, int i3, ReadableMap readableMap, Callback callback) {
        un vs9Var;
        readableMap.getClass();
        hn hnVar = (hn) this.b.get(i3);
        if (hnVar == null) {
            l57.y(ij6.k(i3, "startAnimatingNode: Animated node [", "] does not exist"));
            return;
        }
        if (!(hnVar instanceof eza)) {
            l57.y(jl5.f(i3, "startAnimatingNode: Animated node [", "] should be of type ", eza.class.getName()));
            return;
        }
        SparseArray sparseArray = this.c;
        un unVar = (un) sparseArray.get(i2);
        if (unVar != null) {
            unVar.a(readableMap);
            return;
        }
        String string = readableMap.getString("type");
        if (string != null) {
            int iHashCode = string.hashCode();
            if (iHashCode != -1266514778) {
                if (iHashCode != -895679987) {
                    if (iHashCode == 95459258 && string.equals("decay")) {
                        t32 t32Var = new t32();
                        t32Var.g = -1L;
                        t32Var.j = 1;
                        t32Var.k = 1;
                        t32Var.a(readableMap);
                        vs9Var = t32Var;
                        vs9Var.d = i2;
                        vs9Var.c = callback;
                        vs9Var.b = (eza) hnVar;
                        sparseArray.put(i2, vs9Var);
                        return;
                    }
                } else if (string.equals("spring")) {
                    vs9Var = new vs9(readableMap);
                    vs9Var.d = i2;
                    vs9Var.c = callback;
                    vs9Var.b = (eza) hnVar;
                    sparseArray.put(i2, vs9Var);
                    return;
                }
            } else if (string.equals(com.mbridge.msdk.foundation.entity.b.JSON_KEY_FRAME_ADS)) {
                a34 a34Var = new a34();
                a34Var.e = -1L;
                a34Var.f = new double[0];
                a34Var.f23i = 1;
                a34Var.j = 1;
                a34Var.a(readableMap);
                vs9Var = a34Var;
                vs9Var.d = i2;
                vs9Var.c = callback;
                vs9Var.b = (eza) hnVar;
                sparseArray.put(i2, vs9Var);
                return;
            }
        }
        l57.y(jl5.f(i3, "startAnimatingNode: Unsupported animation type [", "]: ", string));
    }

    public final void r(int i2, iv6 iv6Var) {
        hn hnVar = (hn) this.b.get(i2);
        if (hnVar == null || !(hnVar instanceof eza)) {
            l57.y(ij6.k(i2, "startListeningToAnimatedNodeValue: Animated node [", "] does not exist, or is not a 'value' node"));
        } else {
            ((eza) hnVar).g = iv6Var;
        }
    }

    public final void s(int i2) {
        WritableArray writableArrayCreateArray;
        SparseArray sparseArray = this.c;
        int size = sparseArray.size();
        int i3 = 0;
        while (true) {
            writableArrayCreateArray = null;
            if (i3 >= size) {
                break;
            }
            un unVar = (un) sparseArray.valueAt(i3);
            if (unVar.d == i2) {
                if (unVar.c != null) {
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                    readableMapBuilder.put("finished", false);
                    eza ezaVar = unVar.b;
                    if (ezaVar == null) {
                        j2b.h("Required value was null.");
                        return;
                    }
                    readableMapBuilder.put("value", ezaVar.e);
                    eza ezaVar2 = unVar.b;
                    if (ezaVar2 == null) {
                        j2b.h("Required value was null.");
                        return;
                    }
                    readableMapBuilder.put("offset", ezaVar2.f);
                    Callback callback = unVar.c;
                    if (callback == null) {
                        j2b.h("Required value was null.");
                        return;
                    }
                    callback.invoke(writableMapCreateMap);
                } else {
                    WritableMap writableMapCreateMap2 = Arguments.createMap();
                    ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
                    readableMapBuilder2.put("animationId", unVar.d);
                    readableMapBuilder2.put("finished", false);
                    eza ezaVar3 = unVar.b;
                    if (ezaVar3 == null) {
                        j2b.h("Required value was null.");
                        return;
                    }
                    readableMapBuilder2.put("value", ezaVar3.e);
                    eza ezaVar4 = unVar.b;
                    if (ezaVar4 == null) {
                        j2b.h("Required value was null.");
                        return;
                    } else {
                        readableMapBuilder2.put("offset", ezaVar4.f);
                        writableArrayCreateArray = Arguments.createArray();
                        writableArrayCreateArray.pushMap(writableMapCreateMap2);
                    }
                }
                sparseArray.removeAt(i3);
                break;
            }
            i3++;
        }
        if (writableArrayCreateArray != null) {
            this.a.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArrayCreateArray);
        }
    }

    public final void t(hn hnVar) {
        WritableArray writableArrayCreateArray = null;
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i2 >= sparseArray.size()) {
                if (writableArrayCreateArray != null) {
                    this.a.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArrayCreateArray);
                    return;
                }
                return;
            }
            un unVar = (un) sparseArray.valueAt(i2);
            if (Intrinsics.b(hnVar, unVar.b)) {
                eza ezaVar = unVar.b;
                if (ezaVar == null) {
                    j2b.h("Required value was null.");
                    return;
                }
                if (unVar.c != null) {
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                    readableMapBuilder.put("finished", false);
                    readableMapBuilder.put("value", ezaVar.e);
                    readableMapBuilder.put("offset", ezaVar.f);
                    Callback callback = unVar.c;
                    if (callback != null) {
                        callback.invoke(writableMapCreateMap);
                    }
                } else {
                    WritableMap writableMapCreateMap2 = Arguments.createMap();
                    ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
                    readableMapBuilder2.put("animationId", unVar.d);
                    readableMapBuilder2.put("finished", false);
                    readableMapBuilder2.put("value", ezaVar.e);
                    readableMapBuilder2.put("offset", ezaVar.f);
                    if (writableArrayCreateArray == null) {
                        writableArrayCreateArray = Arguments.createArray();
                    }
                    writableArrayCreateArray.pushMap(writableMapCreateMap2);
                }
                sparseArray.removeAt(i2);
                i2--;
            }
            i2++;
        }
    }

    public final void u(int i2) {
        hn hnVar = (hn) this.b.get(i2);
        if (hnVar == null || !(hnVar instanceof eza)) {
            l57.y(ij6.k(i2, "startListeningToAnimatedNodeValue: Animated node [", "] does not exist, or is not a 'value' node"));
        } else {
            ((eza) hnVar).g = null;
        }
    }

    public final void v(int i2, ReadableMap readableMap) {
        hn hnVar = (hn) this.b.get(i2);
        if (hnVar == null) {
            l57.y(ij6.k(i2, "updateAnimatedNode: Animated node [", "] does not exist"));
        } else if (hnVar instanceof ld1) {
            t(hnVar);
            ((ld1) hnVar).f(readableMap);
            this.d.put(i2, hnVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b2 A[Catch: JSApplicationCausedNativeException -> 0x00ac, TRY_LEAVE, TryCatch #0 {JSApplicationCausedNativeException -> 0x00ac, blocks: (B:38:0x00a8, B:41:0x00ae, B:43:0x00b2), top: B:98:0x00a8 }] */
    public final void w(LinkedList linkedList) {
        ArrayList arrayList;
        eza ezaVar;
        iv6 iv6Var;
        ArrayList arrayList2;
        int i2 = this.f;
        int i3 = i2 + 1;
        this.f = i3;
        if (i3 == 0) {
            this.f = i2 + 2;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        Iterator it = linkedList.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            hn hnVar = (hn) it.next();
            int i5 = hnVar.c;
            int i6 = this.f;
            if (i5 != i6) {
                hnVar.c = i6;
                i4++;
                arrayDeque.add(hnVar);
            }
        }
        while (!arrayDeque.isEmpty()) {
            hn hnVar2 = (hn) arrayDeque.poll();
            if (hnVar2 != null && (arrayList2 = hnVar2.a) != null) {
                int size = arrayList2.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList2.get(i7);
                    i7++;
                    hn hnVar3 = (hn) obj;
                    hnVar3.b++;
                    int i8 = hnVar3.c;
                    int i9 = this.f;
                    if (i8 != i9) {
                        hnVar3.c = i9;
                        i4++;
                        arrayDeque.add(hnVar3);
                    }
                }
            }
        }
        int i10 = this.f;
        int i11 = i10 + 1;
        this.f = i11;
        if (i11 == 0) {
            this.f = i10 + 2;
        }
        Iterator it2 = linkedList.iterator();
        int i12 = 0;
        while (it2.hasNext()) {
            hn hnVar4 = (hn) it2.next();
            if (hnVar4.b == 0) {
                int i13 = hnVar4.c;
                int i14 = this.f;
                if (i13 != i14) {
                    hnVar4.c = i14;
                    i12++;
                    arrayDeque.add(hnVar4);
                }
            }
        }
        int i15 = 0;
        while (!arrayDeque.isEmpty()) {
            hn hnVar5 = (hn) arrayDeque.poll();
            if (hnVar5 != null) {
                try {
                    hnVar5.d();
                    if (hnVar5 instanceof va8) {
                        ((va8) hnVar5).e();
                    }
                } catch (JSApplicationCausedNativeException e) {
                    xi3.g("NativeAnimatedNodesManager", "Native animation workaround, frame lost as result of race condition", e);
                }
            } else if (hnVar5 instanceof va8) {
                ((va8) hnVar5).e();
            }
            if ((hnVar5 instanceof eza) && (iv6Var = (ezaVar = (eza) hnVar5).g) != null) {
                double dF = ezaVar.f();
                double d = ezaVar.f;
                double d2 = dF - d;
                switch (iv6Var.a) {
                    case 0:
                        NativeAnimatedModule.startListeningToAnimatedNodeValue$lambda$6(iv6Var.b, iv6Var.c, d2, d);
                        break;
                    default:
                        NativeAnimatedModule nativeAnimatedModule = iv6Var.b;
                        int i16 = iv6Var.c;
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                        readableMapBuilder.put("tag", i16);
                        readableMapBuilder.put("value", d2);
                        readableMapBuilder.put("offset", d);
                        ReactApplicationContext reactApplicationContextIfActiveOrWarn = nativeAnimatedModule.getReactApplicationContextIfActiveOrWarn();
                        if (reactApplicationContextIfActiveOrWarn != null) {
                            reactApplicationContextIfActiveOrWarn.emitDeviceEvent("onAnimatedValueUpdate", writableMapCreateMap);
                        }
                        break;
                }
            }
            if (hnVar5 != null && (arrayList = hnVar5.a) != null) {
                int size2 = arrayList.size();
                int i17 = 0;
                while (i17 < size2) {
                    Object obj2 = arrayList.get(i17);
                    i17++;
                    hn hnVar6 = (hn) obj2;
                    int i18 = hnVar6.b - 1;
                    hnVar6.b = i18;
                    int i19 = hnVar6.c;
                    int i20 = this.f;
                    if (i19 != i20 && i18 == 0) {
                        hnVar6.c = i20;
                        i12++;
                        arrayDeque.add(hnVar6);
                    } else if (i19 == i20) {
                        i15++;
                    }
                }
            }
        }
        if (i4 == i12) {
            this.j = false;
            return;
        }
        if (this.j) {
            return;
        }
        this.j = true;
        xi3.f("NativeAnimatedNodesManager", "Detected animation cycle or disconnected graph. ");
        Iterator it3 = linkedList.iterator();
        while (it3.hasNext()) {
            hn hnVar7 = (hn) it3.next();
            ArrayList arrayList3 = hnVar7.a;
            String strU = arrayList3 != null ? CollectionsKt.U(arrayList3, " ", null, null, null, 62) : null;
            xi3.f("NativeAnimatedNodesManager", hnVar7.c().concat((strU == null || StringsKt.V(strU)) ? "" : " children: ".concat(strU)));
        }
        StringBuilder sbL = v10.l(i4, "Looks like animated nodes graph has ", i15 > 0 ? ij6.k(i15, "cycles (", ")") : "disconnected regions", ", there are ", " but toposort visited only ");
        sbL.append(i12);
        IllegalStateException illegalStateException = new IllegalStateException(sbL.toString());
        boolean z = this.f4520h;
        if (z && i15 == 0) {
            ReactSoftExceptionLogger.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException(illegalStateException));
        } else {
            if (!z) {
                throw illegalStateException;
            }
            ReactSoftExceptionLogger.logSoftException("NativeAnimatedNodesManager", new ReactNoCrashSoftException(illegalStateException));
        }
    }
}
