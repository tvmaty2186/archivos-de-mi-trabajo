package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.applovin.sdk.AppLovinMediationProvider;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ReactAccessibilityDelegate$AccessibilityRole;
import com.newleaf.app.android.victor.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class ah8 extends wg3 {
    public static final Map u = b.h(new Pair("activate", Integer.valueOf(f4.g.b())), new Pair("longpress", Integer.valueOf(f4.f2737h.b())), new Pair("increment", Integer.valueOf(f4.k.b())), new Pair("decrement", Integer.valueOf(f4.l.b())), new Pair("expand", Integer.valueOf(f4.m.b())), new Pair("collapse", Integer.valueOf(f4.n.b())));
    public static int v = 1056964608;
    public static final HashMap w = new HashMap();
    public final View q;
    public final zg8 r;
    public final HashMap s;
    public View t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah8(View view, int i2, boolean z) {
        super(view);
        view.getClass();
        this.q = view;
        this.r = new zg8();
        this.s = new HashMap();
        view.setFocusable(z);
        view.setImportantForAccessibility(i2);
    }

    public final vg3 B(View view) {
        view.getClass();
        return (vg3) super.b(view);
    }

    @Override // defpackage.wg3, defpackage.r3
    public gz6 b(View view) {
        view.getClass();
        return null;
    }

    @Override // defpackage.r3
    public final void d(View view, AccessibilityEvent accessibilityEvent) {
        view.getClass();
        accessibilityEvent.getClass();
        super.d(view, accessibilityEvent);
        ReadableMap readableMap = (ReadableMap) view.getTag(R.id.accessibility_value);
        if (readableMap != null && readableMap.hasKey("min") && readableMap.hasKey("now") && readableMap.hasKey(AppLovinMediationProvider.MAX)) {
            Dynamic dynamic = readableMap.getDynamic("min");
            Dynamic dynamic2 = readableMap.getDynamic("now");
            Dynamic dynamic3 = readableMap.getDynamic(AppLovinMediationProvider.MAX);
            ReadableType type = dynamic.getType();
            ReadableType readableType = ReadableType.Number;
            if (type == readableType && dynamic2.getType() == readableType && dynamic3.getType() == readableType) {
                int iAsInt = dynamic.asInt();
                int iAsInt2 = dynamic2.asInt();
                int iAsInt3 = dynamic3.asInt();
                if (iAsInt3 <= iAsInt || iAsInt2 < iAsInt || iAsInt3 < iAsInt2) {
                    return;
                }
                accessibilityEvent.setItemCount(iAsInt3 - iAsInt);
                accessibilityEvent.setCurrentItemIndex(iAsInt2);
            }
        }
    }

    @Override // defpackage.wg3, defpackage.r3
    public void e(View view, l4 l4Var) {
        String string;
        int iIntValue;
        view.getClass();
        super.e(view, l4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = l4Var.a;
        if (view.getTag(R.id.accessibility_state_expanded) != null) {
            Object tag = view.getTag(R.id.accessibility_state_expanded);
            tag.getClass();
            l4Var.a(((Boolean) tag).booleanValue() ? 524288 : 262144);
        }
        ReactAccessibilityDelegate$AccessibilityRole.Companion.getClass();
        ReactAccessibilityDelegate$AccessibilityRole reactAccessibilityDelegate$AccessibilityRoleC = wg8.c(view);
        String str = (String) view.getTag(R.id.accessibility_hint);
        if (reactAccessibilityDelegate$AccessibilityRoleC != null) {
            Context context = view.getContext();
            context.getClass();
            d94.P(l4Var, reactAccessibilityDelegate$AccessibilityRoleC, context);
        }
        if (str != null) {
            l4Var.E(str);
        }
        Object tag2 = view.getTag(R.id.labelled_by);
        if (tag2 != null) {
            View rootView = view.getRootView();
            rootView.getClass();
            View viewA = zh8.a(rootView, (String) tag2);
            this.t = viewA;
            if (viewA != null) {
                accessibilityNodeInfo.setLabeledBy(viewA);
            }
        }
        ReadableMap readableMap = (ReadableMap) view.getTag(R.id.accessibility_state);
        if (readableMap != null) {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                Dynamic dynamic = readableMap.getDynamic(strNextKey);
                if (Intrinsics.b(strNextKey, "selected") && dynamic.getType() == ReadableType.Boolean) {
                    accessibilityNodeInfo.setSelected(dynamic.asBoolean());
                } else if (Intrinsics.b(strNextKey, "disabled") && dynamic.getType() == ReadableType.Boolean) {
                    accessibilityNodeInfo.setEnabled(!dynamic.asBoolean());
                } else if (Intrinsics.b(strNextKey, "checked") && dynamic.getType() == ReadableType.Boolean) {
                    boolean zAsBoolean = dynamic.asBoolean();
                    l4Var.p(true);
                    accessibilityNodeInfo.setChecked(zAsBoolean);
                }
            }
        }
        ReadableArray readableArray = (ReadableArray) view.getTag(R.id.accessibility_actions);
        ReadableMap readableMap2 = (ReadableMap) view.getTag(R.id.accessibility_collection_item);
        if (readableMap2 != null) {
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(readableMap2.getInt("rowIndex"), readableMap2.getInt("rowSpan"), readableMap2.getInt("columnIndex"), readableMap2.getInt("columnSpan"), readableMap2.getBoolean("heading")));
        }
        if (readableArray != null) {
            int size = readableArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                ReadableMap map = readableArray.getMap(i2);
                if (map == null || !map.hasKey("name")) {
                    zg0.p("Unknown accessibility action.");
                    return;
                }
                String string2 = map.getString("name");
                if (map.hasKey("label")) {
                    string = map.getString("label");
                    yzb.f(string);
                } else {
                    string = "";
                }
                Integer num = (Integer) u.get(string2);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    HashMap map2 = w;
                    Object objValueOf = map2.get(string2);
                    if (objValueOf == null) {
                        int i3 = v;
                        v = i3 + 1;
                        objValueOf = Integer.valueOf(i3);
                        map2.put(string2, objValueOf);
                    }
                    iIntValue = ((Number) objValueOf).intValue();
                }
                this.s.put(Integer.valueOf(iIntValue), string2);
                l4Var.b(new f4(iIntValue, string));
            }
        }
        ReadableMap readableMap3 = (ReadableMap) view.getTag(R.id.accessibility_value);
        if (readableMap3 != null && readableMap3.hasKey("min") && readableMap3.hasKey("now") && readableMap3.hasKey(AppLovinMediationProvider.MAX)) {
            Dynamic dynamic2 = readableMap3.getDynamic("min");
            Dynamic dynamic3 = readableMap3.getDynamic("now");
            Dynamic dynamic4 = readableMap3.getDynamic(AppLovinMediationProvider.MAX);
            ReadableType type = dynamic2.getType();
            ReadableType readableType = ReadableType.Number;
            if (type == readableType && dynamic3.getType() == readableType && dynamic4.getType() == readableType) {
                int iAsInt = dynamic2.asInt();
                int iAsInt2 = dynamic3.asInt();
                int iAsInt3 = dynamic4.asInt();
                if (iAsInt3 > iAsInt && iAsInt2 >= iAsInt && iAsInt3 >= iAsInt2) {
                    accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(0, iAsInt, iAsInt3, iAsInt2));
                }
            }
        }
        String str2 = (String) view.getTag(R.id.react_test_id);
        if (str2 != null) {
            accessibilityNodeInfo.setViewIdResourceName(str2);
        }
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        boolean z = contentDescription == null || contentDescription.length() == 0;
        CharSequence charSequenceJ = l4Var.j();
        boolean z2 = z && (charSequenceJ == null || charSequenceJ.length() == 0);
        boolean z3 = (readableArray == null && readableMap == null && tag2 == null && reactAccessibilityDelegate$AccessibilityRoleC == null) ? false : true;
        if (z2 && z3) {
            l4Var.u(d94.w(view, l4Var));
        }
    }

    @Override // defpackage.r3
    public boolean h(View view, int i2, Bundle bundle) {
        view.getClass();
        if (i2 == 524288) {
            view.setTag(R.id.accessibility_state_expanded, Boolean.FALSE);
        }
        if (i2 == 262144) {
            view.setTag(R.id.accessibility_state_expanded, Boolean.TRUE);
        }
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.s;
        if (!map.containsKey(numValueOf)) {
            return super.h(view, i2, bundle);
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("actionName", (String) map.get(Integer.valueOf(i2)));
        Context context = view.getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        if (reactContext.hasActiveReactInstance()) {
            int id = view.getId();
            int iX = jr0.x(reactContext);
            UIManager uIManagerZ = jr0.z(reactContext, e94.x(id), true);
            if (uIManagerZ != null) {
                uIManagerZ.getEventDispatcher().d(new sd7(writableMapCreateMap, iX, id));
            }
        } else {
            ReactSoftExceptionLogger.logSoftException("ReactAccessibilityDelegate", new ReactNoCrashSoftException("Cannot get RCTEventEmitter, no CatalystInstance"));
        }
        Object tag = view.getTag(R.id.accessibility_role);
        tag.getClass();
        ReactAccessibilityDelegate$AccessibilityRole reactAccessibilityDelegate$AccessibilityRole = (ReactAccessibilityDelegate$AccessibilityRole) tag;
        ReadableMap readableMap = (ReadableMap) view.getTag(R.id.accessibility_value);
        if (reactAccessibilityDelegate$AccessibilityRole != ReactAccessibilityDelegate$AccessibilityRole.ADJUSTABLE || (i2 != f4.k.b() && i2 != f4.l.b())) {
            return true;
        }
        if (readableMap != null && !readableMap.hasKey("text")) {
            zg8 zg8Var = this.r;
            if (zg8Var.hasMessages(1, view)) {
                zg8Var.removeMessages(1, view);
            }
            Message messageObtainMessage = zg8Var.obtainMessage(1, view);
            messageObtainMessage.getClass();
            zg8Var.sendMessageDelayed(messageObtainMessage, 200L);
        }
        return super.h(view, i2, bundle);
    }

    @Override // defpackage.wg3
    public int p(float f, float f2) {
        return Integer.MIN_VALUE;
    }

    @Override // defpackage.wg3
    public boolean v(int i2, int i3, Bundle bundle) {
        return false;
    }

    @Override // defpackage.wg3
    public void x(int i2, l4 l4Var) {
        l4Var.u("");
        l4Var.o(new Rect(0, 0, 1, 1));
    }

    @Override // defpackage.wg3
    public void q(ArrayList arrayList) {
    }
}
