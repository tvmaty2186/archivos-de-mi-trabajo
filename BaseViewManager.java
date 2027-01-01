package com.facebook.react.uimanager;

import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.events.PointerEventHelper$EVENT;
import com.facebook.react.uimanager.style.OutlineStyle;
import com.facebook.react.views.view.ReactViewGroup;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.R;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.util.TTConst;
import defpackage.ah8;
import defpackage.bi7;
import defpackage.d7b;
import defpackage.d94;
import defpackage.dk8;
import defpackage.dv9;
import defpackage.e94;
import defpackage.eg0;
import defpackage.f6c;
import defpackage.im8;
import defpackage.j2b;
import defpackage.jr0;
import defpackage.lu0;
import defpackage.mp5;
import defpackage.nk;
import defpackage.o96;
import defpackage.qba;
import defpackage.qr0;
import defpackage.r6b;
import defpackage.rr0;
import defpackage.sh0;
import defpackage.tl;
import defpackage.xi3;
import defpackage.yy5;
import defpackage.yzb;
import defpackage.zh8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseViewManager<T extends View, C extends mp5> extends ViewManager<T, C> implements View.OnLayoutChangeListener {
    private static final float CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER = (float) Math.sqrt(5.0d);
    private static final int PERSPECTIVE_ARRAY_INVERTED_CAMERA_DISTANCE_INDEX = 2;
    private static final String STATE_BUSY = "busy";
    private static final String STATE_CHECKED = "checked";
    private static final String STATE_EXPANDED = "expanded";
    private static final String STATE_MIXED = "mixed";
    private static final o96 sMatrixDecompositionContext;
    private static final double[] sTransformDecompositionArray;

    static {
        o96 o96Var = new o96();
        o96Var.a = new double[4];
        o96Var.b = new double[3];
        o96Var.c = new double[3];
        o96Var.d = new double[3];
        o96Var.e = new double[3];
        sMatrixDecompositionContext = o96Var;
        sTransformDecompositionArray = new double[16];
    }

    public BaseViewManager() {
        super(null);
    }

    private void logUnsupportedPropertyWarning(String str) {
        xi3.p("ReactNative", "%s doesn't support property '%s'", getName(), str);
    }

    private static float sanitizeFloatPropertyValue(float f) {
        if (f >= -3.4028235E38f && f <= Float.MAX_VALUE) {
            return f;
        }
        if (f < -3.4028235E38f || f == Float.NEGATIVE_INFINITY) {
            return -3.4028235E38f;
        }
        if (f > Float.MAX_VALUE || f == Float.POSITIVE_INFINITY) {
            return Float.MAX_VALUE;
        }
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        throw new IllegalStateException("Invalid float property value: " + f);
    }

    private static void setPointerEventsFlag(@NonNull View view, PointerEventHelper$EVENT pointerEventHelper$EVENT, boolean z) {
        Integer num = (Integer) view.getTag(R.id.pointer_events);
        int iIntValue = num != null ? num.intValue() : 0;
        int iOrdinal = 1 << pointerEventHelper$EVENT.ordinal();
        view.setTag(R.id.pointer_events, Integer.valueOf(z ? iOrdinal | iIntValue : (~iOrdinal) & iIntValue));
    }

    private void updateViewContentDescription(@NonNull T t) {
        Dynamic dynamic;
        String str = (String) t.getTag(R.id.accessibility_label);
        ReadableMap readableMap = (ReadableMap) t.getTag(R.id.accessibility_state);
        ArrayList arrayList = new ArrayList();
        ReadableMap readableMap2 = (ReadableMap) t.getTag(R.id.accessibility_value);
        if (str != null) {
            arrayList.add(str);
        }
        if (readableMap != null) {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                Dynamic dynamic2 = readableMap.getDynamic(strNextKey);
                if (strNextKey.equals(STATE_CHECKED) && dynamic2.getType() == ReadableType.String && dynamic2.asString().equals(STATE_MIXED)) {
                    arrayList.add(t.getContext().getString(R.string.state_mixed_description));
                } else if (strNextKey.equals(STATE_BUSY) && dynamic2.getType() == ReadableType.Boolean && dynamic2.asBoolean()) {
                    arrayList.add(t.getContext().getString(R.string.state_busy_description));
                }
            }
        }
        if (readableMap2 != null && readableMap2.hasKey("text") && (dynamic = readableMap2.getDynamic("text")) != null && dynamic.getType() == ReadableType.String) {
            arrayList.add(dynamic.asString());
        }
        if (arrayList.isEmpty()) {
            return;
        }
        t.setContentDescription(TextUtils.join(", ", arrayList));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(@NonNull qba qbaVar, @NonNull T t) {
        super.addEventEmitters(qbaVar, t);
        View.OnFocusChangeListener onFocusChangeListener = t.getOnFocusChangeListener();
        sh0 sh0Var = new sh0();
        sh0Var.a = onFocusChangeListener;
        t.setOnFocusChangeListener(sh0Var);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @Nullable
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        eg0 eg0Var = new eg0(8);
        eg0Var.x("topPointerCancel", f6c.C("phasedRegistrationNames", f6c.E("onPointerCancel", "onPointerCancelCapture")));
        eg0Var.x("topPointerDown", f6c.C("phasedRegistrationNames", f6c.E("onPointerDown", "onPointerDownCapture")));
        Boolean bool = Boolean.TRUE;
        eg0Var.x("topPointerEnter", f6c.C("phasedRegistrationNames", f6c.D("bubbled", "onPointerEnter", "captured", "onPointerEnterCapture", "skipBubbling", bool)));
        eg0Var.x("topPointerLeave", f6c.C("phasedRegistrationNames", f6c.D("bubbled", "onPointerLeave", "captured", "onPointerLeaveCapture", "skipBubbling", bool)));
        eg0Var.x("topPointerMove", f6c.C("phasedRegistrationNames", f6c.E("onPointerMove", "onPointerMoveCapture")));
        eg0Var.x("topPointerUp", f6c.C("phasedRegistrationNames", f6c.E("onPointerUp", "onPointerUpCapture")));
        eg0Var.x("topPointerOut", f6c.C("phasedRegistrationNames", f6c.E("onPointerOut", "onPointerOutCapture")));
        eg0Var.x("topPointerOver", f6c.C("phasedRegistrationNames", f6c.E("onPointerOver", "onPointerOverCapture")));
        eg0Var.x("topClick", f6c.C("phasedRegistrationNames", f6c.E("onClick", "onClickCapture")));
        eg0Var.x("topBlur", f6c.C("phasedRegistrationNames", f6c.E("onBlur", "onBlurCapture")));
        eg0Var.x("topFocus", f6c.C("phasedRegistrationNames", f6c.E("onFocus", "onFocusCapture")));
        if (!eg0Var.a) {
            j2b.h("Underlying map has already been built");
            return null;
        }
        eg0Var.a = false;
        exportedCustomDirectEventTypeConstants.putAll((HashMap) eg0Var.b);
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @Nullable
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap();
        }
        HashMap map = new HashMap();
        map.put("topAccessibilityAction", f6c.C("registrationName", "onAccessibilityAction"));
        exportedCustomDirectEventTypeConstants.putAll(map);
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(@NonNull T t) {
        super.onAfterUpdateTransaction(t);
        updateViewAccessibility(t);
        Boolean bool = (Boolean) t.getTag(R.id.invalidate_transform);
        if (bool != null && bool.booleanValue()) {
            t.addOnLayoutChangeListener(this);
            setTransformProperty(t, (ReadableArray) t.getTag(R.id.transform), (ReadableArray) t.getTag(R.id.transform_origin));
            t.setTag(R.id.invalidate_transform, Boolean.FALSE);
        }
        tl.b(t, (ReadableArray) t.getTag(R.id.filter), (Boolean) t.getTag(R.id.use_hardware_layer));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(@NonNull T t) {
        super.onDropViewInstance(t);
        View.OnFocusChangeListener onFocusChangeListener = t.getOnFocusChangeListener();
        if (onFocusChangeListener instanceof sh0) {
            t.setOnFocusChangeListener(((sh0) onFocusChangeListener).a);
        }
        if (t instanceof ViewGroup) {
            ((ViewGroup) t).setOnHierarchyChangeListener(null);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = i8 - i6;
        int i11 = i4 - i2;
        if (i5 - i3 == i9 - i7 && i11 == i10) {
            return;
        }
        ReadableArray readableArray = (ReadableArray) view.getTag(R.id.transform_origin);
        ReadableArray readableArray2 = (ReadableArray) view.getTag(R.id.transform);
        if (readableArray2 == null && readableArray == null) {
            return;
        }
        setTransformProperty(view, readableArray2, readableArray);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @Nullable
    public T prepareToRecycleView(@NonNull qba qbaVar, T t) {
        t.setTag(null);
        t.setTag(R.id.pointer_events, null);
        t.setTag(R.id.react_test_id, null);
        t.setTag(R.id.view_tag_native_id, null);
        t.setTag(R.id.labelled_by, null);
        t.setTag(R.id.accessibility_label, null);
        t.setTag(R.id.accessibility_hint, null);
        t.setTag(R.id.accessibility_role, null);
        t.setTag(R.id.accessibility_state, null);
        t.setTag(R.id.accessibility_actions, null);
        t.setTag(R.id.accessibility_value, null);
        t.setTag(R.id.accessibility_state_expanded, null);
        t.setTag(R.id.view_clipped, null);
        setTransformProperty(t, null, null);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 28) {
            return null;
        }
        t.resetPivot();
        t.setTop(0);
        t.setBottom(0);
        t.setLeft(0);
        t.setRight(0);
        t.setElevation(0.0f);
        if (i2 >= 29) {
            t.setAnimationMatrix(null);
        }
        t.setTag(R.id.transform, null);
        t.setTag(R.id.transform_origin, null);
        t.setTag(R.id.invalidate_transform, null);
        t.removeOnLayoutChangeListener(this);
        t.setTag(R.id.use_hardware_layer, null);
        t.setTag(R.id.filter, null);
        t.setTag(R.id.mix_blend_mode, null);
        tl.b(t, null, null);
        if (i2 >= 28) {
            t.setOutlineAmbientShadowColor(-16777216);
            t.setOutlineSpotShadowColor(-16777216);
        }
        t.setNextFocusDownId(-1);
        t.setNextFocusForwardId(-1);
        t.setNextFocusRightId(-1);
        t.setNextFocusUpId(-1);
        t.setFocusable(false);
        t.setFocusableInTouchMode(false);
        t.setElevation(0.0f);
        t.setAlpha(1.0f);
        setPadding(t, 0, 0, 0, 0);
        t.setForeground(null);
        return t;
    }

    @dk8(name = "accessibilityActions")
    public void setAccessibilityActions(T t, ReadableArray readableArray) {
        if (readableArray == null) {
            return;
        }
        t.setTag(R.id.accessibility_actions, readableArray);
    }

    @dk8(name = "accessibilityCollection")
    public void setAccessibilityCollection(@NonNull T t, @Nullable ReadableMap readableMap) {
        t.setTag(R.id.accessibility_collection, readableMap);
    }

    @dk8(name = "accessibilityCollectionItem")
    public void setAccessibilityCollectionItem(@NonNull T t, @Nullable ReadableMap readableMap) {
        t.setTag(R.id.accessibility_collection_item, readableMap);
    }

    @dk8(name = "accessibilityHint")
    public void setAccessibilityHint(@NonNull T t, @Nullable String str) {
        t.setTag(R.id.accessibility_hint, str);
        updateViewContentDescription(t);
    }

    @dk8(name = "accessibilityLabel")
    public void setAccessibilityLabel(@NonNull T t, @Nullable String str) {
        t.setTag(R.id.accessibility_label, str);
        updateViewContentDescription(t);
    }

    @dk8(name = "accessibilityLabelledBy")
    public void setAccessibilityLabelledBy(@NonNull T t, @Nullable Dynamic dynamic) {
        if (dynamic.isNull()) {
            return;
        }
        if (dynamic.getType() == ReadableType.String) {
            t.setTag(R.id.labelled_by, dynamic.asString());
        } else if (dynamic.getType() == ReadableType.Array) {
            t.setTag(R.id.labelled_by, dynamic.asArray().getString(0));
        }
    }

    @dk8(name = "accessibilityLiveRegion")
    public void setAccessibilityLiveRegion(@NonNull T t, @Nullable String str) {
        if (str == null || str.equals("none")) {
            WeakHashMap weakHashMap = d7b.a;
            t.setAccessibilityLiveRegion(0);
        } else if (str.equals("polite")) {
            WeakHashMap weakHashMap2 = d7b.a;
            t.setAccessibilityLiveRegion(1);
        } else if (str.equals("assertive")) {
            WeakHashMap weakHashMap3 = d7b.a;
            t.setAccessibilityLiveRegion(2);
        }
    }

    @dk8(name = "accessibilityRole")
    public void setAccessibilityRole(@NonNull T t, @Nullable String str) {
        if (str == null) {
            t.setTag(R.id.accessibility_role, null);
        } else {
            t.setTag(R.id.accessibility_role, ReactAccessibilityDelegate$AccessibilityRole.fromValue(str));
        }
    }

    @dk8(name = "accessibilityValue")
    public void setAccessibilityValue(T t, ReadableMap readableMap) {
        if (readableMap == null) {
            t.setTag(R.id.accessibility_value, null);
            t.setContentDescription(null);
        } else {
            t.setTag(R.id.accessibility_value, readableMap);
            if (readableMap.hasKey("text")) {
                updateViewContentDescription(t);
            }
        }
    }

    @dk8(customType = "Color", defaultInt = 0, name = "backgroundColor")
    public void setBackgroundColor(@NonNull T t, int i2) {
        lu0.n0(t, Integer.valueOf(i2));
    }

    public void setBorderBottomLeftRadius(T t, float f) {
        logUnsupportedPropertyWarning("borderBottomLeftRadius");
    }

    public void setBorderBottomRightRadius(T t, float f) {
        logUnsupportedPropertyWarning("borderBottomRightRadius");
    }

    public void setBorderRadius(T t, float f) {
        logUnsupportedPropertyWarning("borderRadius");
    }

    public void setBorderTopLeftRadius(T t, float f) {
        logUnsupportedPropertyWarning("borderTopLeftRadius");
    }

    public void setBorderTopRightRadius(T t, float f) {
        logUnsupportedPropertyWarning("borderTopRightRadius");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dk8(customType = "BoxShadow", name = "boxShadow")
    public void setBoxShadow(T t, @Nullable ReadableArray readableArray) {
        Integer num;
        Integer numValueOf;
        t.getClass();
        if (readableArray == null) {
            lu0.s0(t, EmptyList.INSTANCE);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = readableArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ReadableMap map = readableArray.getMap(i2);
            Context context = t.getContext();
            context.getClass();
            Object rr0Var = null;
            if (map != null && map.hasKey("offsetX") && map.hasKey("offsetY")) {
                float f = (float) map.getDouble("offsetX");
                float f2 = (float) map.getDouble("offsetY");
                if (map.hasKey(TtmlNode.ATTR_TTS_COLOR)) {
                    ReadableType type = map.getType(TtmlNode.ATTR_TTS_COLOR);
                    int i3 = qr0.$EnumSwitchMapping$0[type.ordinal()];
                    if (i3 == 1) {
                        numValueOf = Integer.valueOf(map.getInt(TtmlNode.ATTR_TTS_COLOR));
                    } else {
                        if (i3 != 2) {
                            throw new JSApplicationCausedNativeException("Unsupported color type " + type);
                        }
                        numValueOf = ColorPropConverter.getColor(map.getMap(TtmlNode.ATTR_TTS_COLOR), context);
                    }
                    num = numValueOf;
                } else {
                    num = null;
                }
                rr0Var = new rr0(f, f2, num, map.hasKey("blurRadius") ? Float.valueOf((float) map.getDouble("blurRadius")) : null, map.hasKey("spreadDistance") ? Float.valueOf((float) map.getDouble("spreadDistance")) : null, map.hasKey("inset") ? Boolean.valueOf(map.getBoolean("inset")) : null);
            }
            if (rr0Var == null) {
                j2b.h("Required value was null.");
                return;
            }
            arrayList.add(rr0Var);
        }
        lu0.s0(t, arrayList);
    }

    @dk8(name = "onClick")
    public void setClick(@NonNull T t, boolean z) {
        setPointerEventsFlag(t, PointerEventHelper$EVENT.CLICK, z);
    }

    @dk8(name = "onClickCapture")
    public void setClickCapture(@NonNull T t, boolean z) {
        setPointerEventsFlag(t, PointerEventHelper$EVENT.CLICK_CAPTURE, z);
    }

    @dk8(name = "elevation")
    public void setElevation(@NonNull T t, float f) {
        float fU = jr0.U(f);
        WeakHashMap weakHashMap = d7b.a;
        r6b.s(t, fU);
    }

    @dk8(customType = "Filter", name = "filter")
    public void setFilter(@NonNull T t, @Nullable ReadableArray readableArray) {
        if (e94.y(t) == 2) {
            t.setTag(R.id.filter, readableArray);
        }
    }

    @dk8(name = "importantForAccessibility")
    public void setImportantForAccessibility(@NonNull T t, @Nullable String str) {
        if (str == null || str.equals(TTConst.TRACK_TYPE_AUTO)) {
            WeakHashMap weakHashMap = d7b.a;
            t.setImportantForAccessibility(0);
            return;
        }
        if (str.equals("yes")) {
            WeakHashMap weakHashMap2 = d7b.a;
            t.setImportantForAccessibility(1);
        } else if (str.equals("no")) {
            WeakHashMap weakHashMap3 = d7b.a;
            t.setImportantForAccessibility(2);
        } else if (str.equals("no-hide-descendants")) {
            WeakHashMap weakHashMap4 = d7b.a;
            t.setImportantForAccessibility(4);
        }
    }

    @dk8(name = "mixBlendMode")
    public void setMixBlendMode(@NonNull T t, @Nullable String str) {
        if (e94.y(t) == 2) {
            t.setTag(R.id.mix_blend_mode, nk.n(str));
            if (t.getParent() instanceof View) {
                ((View) t.getParent()).invalidate();
            }
        }
    }

    @dk8(name = "nativeID")
    public void setNativeId(@NonNull T t, @Nullable String str) {
        t.setTag(R.id.view_tag_native_id, str);
        ArrayList arrayList = zh8.a;
        Object tag = t.getTag(R.id.view_tag_native_id);
        String str2 = tag instanceof String ? (String) tag : null;
        if (str2 == null) {
            return;
        }
        Iterator it = zh8.a.iterator();
        if (it.hasNext()) {
            throw dv9.e(it);
        }
        for (Map.Entry entry : zh8.b.entrySet()) {
            if (entry.getKey() != null) {
                j2b.c();
                return;
            } else if (((Set) entry.getValue()).contains(str2)) {
                throw null;
            }
        }
    }

    @dk8(defaultFloat = 1.0f, name = "opacity")
    public void setOpacity(@NonNull T t, float f) {
        t.setAlpha(f);
    }

    @dk8(customType = "Color", name = "outlineColor")
    public void setOutlineColor(T t, @Nullable Integer num) {
        int iIntValue;
        t.getClass();
        if (e94.x(t.getId()) != 2) {
            return;
        }
        bi7 bi7VarW = lu0.w(t);
        if (num == null || (iIntValue = num.intValue()) == bi7VarW.f) {
            return;
        }
        bi7VarW.f = iIntValue;
        bi7VarW.f355h.setColor(iIntValue);
        bi7VarW.invalidateSelf();
    }

    @dk8(name = "outlineOffset")
    public void setOutlineOffset(T t, float f) {
        t.getClass();
        if (e94.x(t.getId()) != 2) {
            return;
        }
        bi7 bi7VarW = lu0.w(t);
        float fU = jr0.U(f);
        if (fU == bi7VarW.d) {
            return;
        }
        bi7VarW.d = fU;
        bi7VarW.invalidateSelf();
    }

    @dk8(name = "outlineStyle")
    public void setOutlineStyle(T t, @Nullable String str) {
        OutlineStyle outlineStyleFromString = str == null ? null : OutlineStyle.fromString(str);
        t.getClass();
        if (e94.x(t.getId()) != 2) {
            return;
        }
        bi7 bi7VarW = lu0.w(t);
        if (outlineStyleFromString == null || outlineStyleFromString == bi7VarW.e) {
            return;
        }
        bi7VarW.e = outlineStyleFromString;
        bi7VarW.f355h.setPathEffect(bi7.b(outlineStyleFromString, bi7VarW.g));
        bi7VarW.invalidateSelf();
    }

    @dk8(name = "outlineWidth")
    public void setOutlineWidth(T t, float f) {
        t.getClass();
        if (e94.x(t.getId()) != 2) {
            return;
        }
        bi7 bi7VarW = lu0.w(t);
        float fU = jr0.U(f);
        Paint paint = bi7VarW.f355h;
        if (fU == bi7VarW.g) {
            return;
        }
        bi7VarW.g = fU;
        paint.setStrokeWidth(fU);
        paint.setPathEffect(bi7.b(bi7VarW.e, fU));
        bi7VarW.invalidateSelf();
    }

    @dk8(name = "onPointerEnter")
    public void setPointerEnter(@NonNull T t, boolean z) {
        setPointerEventsFlag(t, PointerEventHelper$EVENT.ENTER, z);
    }

    @dk8(name = "onPointerEnterCapture")
    public void setPointerEnterCapture(@NonNull T t, boolean z) {
        setPointerEventsFlag(t, PointerEventHelper$EVENT.ENTER_CAPTURE, z);
    }

    @dk8(name = "onPointerLeave")
    public void setPointerLeave(@NonNull T t, boolean z) {
        setPointerEventsFlag(t, PointerEventHelper$EVENT.LEAVE, z);
    }

    @dk8(name = "onPointerLeaveCapture")
    public void setPointerLeaveCapture(@NonNull T t, boolean z) {
        setPointerEventsFlag(t, PointerEventHelper$EVENT.LEAVE_CAPTURE, z);
    }

    @dk8(name = "onPointerMove")
    public void setPointerMove(@NonNull T t, boolean z) {
        setPointerEventsFlag(t, PointerEventHelper$EVENT.MOVE, z);
    }

    @dk8(name = "onPointerMoveCapture")
    public void setPointerMoveCapture(@NonNull T t, boolean z) {
        setPointerEventsFlag(t, PointerEventHelper$EVENT.MOVE_CAPTURE, z);
    }

    @dk8(name = "onPointerOut")
    public void setPointerOut(@NonNull T t, boolean z) {
        setPointerEventsFlag(t, PointerEventHelper$EVENT.OUT, z);
    }

    @dk8(name = "onPointerOutCapture")
    public void setPointerOutCapture(@NonNull T t, boolean z) {
        setPointerEventsFlag(t, PointerEventHelper$EVENT.OUT_CAPTURE, z);
    }

    @dk8(name = "onPointerOver")
    public void setPointerOver(@NonNull T t, boolean z) {
        setPointerEventsFlag(t, PointerEventHelper$EVENT.OVER, z);
    }

    @dk8(name = "onPointerOverCapture")
    public void setPointerOverCapture(@NonNull T t, boolean z) {
        setPointerEventsFlag(t, PointerEventHelper$EVENT.OVER_CAPTURE, z);
    }

    @dk8(name = "renderToHardwareTextureAndroid")
    public void setRenderToHardwareTexture(@NonNull T t, boolean z) {
        t.setTag(R.id.use_hardware_layer, Boolean.valueOf(z));
    }

    @dk8(name = "role")
    public void setRole(@NonNull T t, @Nullable String str) {
        if (str == null) {
            t.setTag(R.id.role, null);
        } else {
            t.setTag(R.id.role, ReactAccessibilityDelegate$Role.fromValue(str));
        }
    }

    @dk8(name = TJAdUnitConstants.String.ROTATION)
    @Deprecated
    public void setRotation(@NonNull T t, float f) {
        t.setRotation(f);
    }

    @dk8(defaultFloat = 1.0f, name = "scaleX")
    @Deprecated
    public void setScaleX(@NonNull T t, float f) {
        t.setScaleX(f);
    }

    @dk8(defaultFloat = 1.0f, name = "scaleY")
    @Deprecated
    public void setScaleY(@NonNull T t, float f) {
        t.setScaleY(f);
    }

    @dk8(name = "screenReaderFocusable")
    public void setScreenReaderFocusable(@NonNull T t, boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            t.setScreenReaderFocusable(z);
        }
    }

    @dk8(customType = "Color", defaultInt = -16777216, name = "shadowColor")
    public void setShadowColor(@NonNull T t, int i2) {
        if (Build.VERSION.SDK_INT >= 28) {
            t.setOutlineAmbientShadowColor(i2);
            t.setOutlineSpotShadowColor(i2);
        }
    }

    @dk8(name = "testID")
    public void setTestId(@NonNull T t, @Nullable String str) {
        t.setTag(R.id.react_test_id, str);
        t.setTag(str);
    }

    @dk8(name = "transform")
    public void setTransform(@NonNull T t, @Nullable ReadableArray readableArray) {
        if (Objects.equals((ReadableArray) t.getTag(R.id.transform), readableArray)) {
            return;
        }
        t.setTag(R.id.transform, readableArray);
        t.setTag(R.id.invalidate_transform, Boolean.TRUE);
    }

    @dk8(name = "transformOrigin")
    public void setTransformOrigin(@NonNull T t, @Nullable ReadableArray readableArray) {
        if (Objects.equals((ReadableArray) t.getTag(R.id.transform_origin), readableArray)) {
            return;
        }
        t.setTag(R.id.transform_origin, readableArray);
        t.setTag(R.id.invalidate_transform, Boolean.TRUE);
    }

    public void setTransformProperty(@NonNull T t, @Nullable ReadableArray readableArray, @Nullable ReadableArray readableArray2) {
        float f;
        char c;
        char c2;
        float f2 = 0.0f;
        if (readableArray == null) {
            t.setTranslationX(jr0.U(0.0f));
            t.setTranslationY(jr0.U(0.0f));
            t.setRotation(0.0f);
            t.setRotationX(0.0f);
            t.setRotationY(0.0f);
            t.setScaleX(1.0f);
            t.setScaleY(1.0f);
            t.setCameraDistance(0.0f);
            return;
        }
        boolean z = e94.y(t) == 2;
        o96 o96Var = sMatrixDecompositionContext;
        double[] dArr = o96Var.a;
        double[] dArr2 = o96Var.e;
        double[] dArr3 = o96Var.d;
        double[] dArr4 = o96Var.c;
        double[] dArr5 = o96Var.b;
        yy5.a(dArr);
        yy5.a(dArr5);
        yy5.a(dArr4);
        yy5.a(dArr3);
        yy5.a(dArr2);
        double[] dArr6 = sTransformDecompositionArray;
        TransformHelper.c(readableArray, dArr6, jr0.S(t.getWidth()), jr0.S(t.getHeight()), readableArray2, z);
        yzb.d(dArr6.length == 16);
        double[] dArr7 = o96Var.a;
        if (d94.G(dArr6[15])) {
            f = 0.0f;
            c = 0;
            c2 = 1;
        } else {
            double[][] dArr8 = new double[4][];
            int i2 = 0;
            while (i2 < 4) {
                dArr8[i2] = new double[4];
                i2++;
                f2 = f2;
            }
            f = f2;
            double[] dArr9 = new double[16];
            c = 0;
            for (int i3 = 0; i3 < 4; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    int i5 = (i3 * 4) + i4;
                    double d = dArr6[i5] / dArr6[15];
                    dArr8[i3][i4] = d;
                    if (i4 == 3) {
                        d = 0.0d;
                    }
                    dArr9[i5] = d;
                }
            }
            c2 = 1;
            dArr9[15] = 1.0d;
            if (!d94.G(d94.o(dArr9))) {
                if (d94.G(dArr8[0][3]) && d94.G(dArr8[1][3]) && d94.G(dArr8[2][3])) {
                    dArr7[2] = 0.0d;
                    dArr7[1] = 0.0d;
                    dArr7[0] = 0.0d;
                    dArr7[3] = 1.0d;
                } else {
                    double[] dArr10 = {dArr8[0][3], dArr8[1][3], dArr8[2][3], dArr8[3][3]};
                    double dO = d94.o(dArr9);
                    if (!d94.G(dO)) {
                        double d2 = dArr9[0];
                        double d3 = dArr9[1];
                        double d4 = dArr9[2];
                        double d5 = dArr9[3];
                        double d6 = dArr9[4];
                        double d7 = dArr9[5];
                        double d8 = dArr9[6];
                        double d9 = dArr9[7];
                        double d10 = dArr9[8];
                        double d11 = dArr9[9];
                        double d12 = dArr9[10];
                        double d13 = dArr9[11];
                        double d14 = dArr9[12];
                        double d15 = dArr9[13];
                        double d16 = dArr9[14];
                        double d17 = dArr9[15];
                        double d18 = d8 * d13;
                        double d19 = d9 * d12;
                        double d20 = d9 * d11;
                        double d21 = d7 * d13;
                        double d22 = d8 * d11;
                        double d23 = d7 * d12;
                        double d24 = ((d23 * d17) + ((((d20 * d16) + ((d18 * d15) - (d19 * d15))) - (d21 * d16)) - (d22 * d17))) / dO;
                        double d25 = d5 * d12;
                        double d26 = d4 * d13;
                        double d27 = d5 * d11;
                        double d28 = d3 * d13;
                        double d29 = d4 * d11;
                        double d30 = (d29 * d17) + (d28 * d16) + (((d25 * d15) - (d26 * d15)) - (d27 * d16));
                        double d31 = d3 * d12;
                        double d32 = d4 * d9;
                        double d33 = d5 * d8;
                        double d34 = d5 * d7;
                        double d35 = d3 * d9;
                        double d36 = d4 * d7;
                        double d37 = d3 * d8;
                        double d38 = ((d37 * d17) + ((((d34 * d16) + ((d32 * d15) - (d33 * d15))) - (d35 * d16)) - (d36 * d17))) / dO;
                        double d39 = (((d36 * d13) + ((d35 * d12) + (((d33 * d11) - (d32 * d11)) - (d34 * d12)))) - (d37 * d13)) / dO;
                        double d40 = (d19 * d14) - (d18 * d14);
                        double d41 = d9 * d10;
                        double d42 = d6 * d13;
                        double d43 = (d42 * d16) + (d40 - (d41 * d16));
                        double d44 = d8 * d10;
                        double d45 = (d44 * d17) + d43;
                        double d46 = d6 * d12;
                        double d47 = (d26 * d14) - (d25 * d14);
                        double d48 = d5 * d10;
                        double d49 = (d48 * d16) + d47;
                        double d50 = d2 * d13;
                        double d51 = d4 * d10;
                        double d52 = d2 * d12;
                        double d53 = ((d52 * d17) + ((d49 - (d50 * d16)) - (d51 * d17))) / dO;
                        double d54 = d5 * d6;
                        double d55 = d9 * d2;
                        double d56 = d4 * d6;
                        double d57 = d8 * d2;
                        double d58 = (((d56 * d17) + ((d55 * d16) + (((d33 * d14) - (d32 * d14)) - (d54 * d16)))) - (d57 * d17)) / dO;
                        double d59 = ((d57 * d13) + ((((d54 * d12) + ((d32 * d10) - (d33 * d10))) - (d55 * d12)) - (d56 * d13))) / dO;
                        double d60 = ((d41 * d15) + ((d21 * d14) - (d20 * d14))) - (d42 * d15);
                        double d61 = d7 * d10;
                        double d62 = d6 * d11;
                        double d63 = ((d62 * d17) + (d60 - (d61 * d17))) / dO;
                        double d64 = d3 * d10;
                        double d65 = (d64 * d17) + (d50 * d15) + (((d27 * d14) - (d28 * d14)) - (d48 * d15));
                        double d66 = d2 * d11;
                        double d67 = d3 * d6;
                        double d68 = d2 * d7;
                        dArr9 = new double[]{d24, (d30 - (d31 * d17)) / dO, d38, d39, (d45 - (d46 * d17)) / dO, d53, d58, d59, d63, (d65 - (d66 * d17)) / dO, ((d17 * d68) + ((((d54 * d15) + ((d35 * d14) - (d34 * d14))) - (d55 * d15)) - (d67 * d17))) / dO, (((d67 * d13) + ((d55 * d11) + (((d34 * d10) - (d35 * d10)) - (d54 * d11)))) - (d13 * d68)) / dO, (((d61 * d16) + ((d46 * d15) + (((d22 * d14) - (d23 * d14)) - (d44 * d15)))) - (d62 * d16)) / dO, ((d66 * d16) + ((((d51 * d15) + ((d31 * d14) - (d29 * d14))) - (d52 * d15)) - (d64 * d16))) / dO, (((d67 * d16) + ((d15 * d57) + (((d36 * d14) - (d14 * d37)) - (d56 * d15)))) - (d16 * d68)) / dO, ((d68 * d12) + ((((d56 * d11) + ((d37 * d10) - (d36 * d10))) - (d57 * d11)) - (d67 * d12))) / dO};
                    }
                    double[] dArr11 = {dArr9[0], dArr9[4], dArr9[8], dArr9[12], dArr9[1], dArr9[5], dArr9[9], dArr9[13], dArr9[2], dArr9[6], dArr9[10], dArr9[14], dArr9[3], dArr9[7], dArr9[11], dArr9[15]};
                    dArr7.getClass();
                    double d69 = dArr10[0];
                    double d70 = dArr10[1];
                    double d71 = dArr10[2];
                    double d72 = dArr10[3];
                    dArr7[0] = (dArr11[12] * d72) + (dArr11[8] * d71) + (dArr11[4] * d70) + (dArr11[0] * d69);
                    dArr7[1] = (dArr11[13] * d72) + (dArr11[9] * d71) + (dArr11[5] * d70) + (dArr11[1] * d69);
                    dArr7[2] = (dArr11[14] * d72) + (dArr11[10] * d71) + (dArr11[6] * d70) + (dArr11[2] * d69);
                    dArr7[3] = (d72 * dArr11[15]) + (d71 * dArr11[11]) + (d70 * dArr11[7]) + (d69 * dArr11[3]);
                }
                for (int i6 = 0; i6 < 3; i6++) {
                    dArr3[i6] = dArr8[3][i6];
                }
                double[][] dArr12 = new double[3][];
                for (int i7 = 0; i7 < 3; i7++) {
                    dArr12[i7] = new double[3];
                }
                for (int i8 = 0; i8 < 3; i8++) {
                    double[] dArr13 = dArr12[i8];
                    double[] dArr14 = dArr8[i8];
                    dArr13[0] = dArr14[0];
                    dArr13[1] = dArr14[1];
                    dArr13[2] = dArr14[2];
                }
                double dX = d94.X(dArr12[0]);
                dArr5[0] = dX;
                double[] dArrY = d94.Y(dX, dArr12[0]);
                dArr12[0] = dArrY;
                double dW = d94.W(dArrY, dArr12[1]);
                dArr4[0] = dW;
                double[] dArrV = d94.V(dArr12[1], dArr12[0], -dW);
                dArr12[1] = dArrV;
                double dX2 = d94.X(dArrV);
                dArr5[1] = dX2;
                dArr12[1] = d94.Y(dX2, dArr12[1]);
                dArr4[0] = dArr4[0] / dArr5[1];
                double dW2 = d94.W(dArr12[0], dArr12[2]);
                dArr4[1] = dW2;
                double[] dArrV2 = d94.V(dArr12[2], dArr12[0], -dW2);
                dArr12[2] = dArrV2;
                double dW3 = d94.W(dArr12[1], dArrV2);
                dArr4[2] = dW3;
                double[] dArrV3 = d94.V(dArr12[2], dArr12[1], -dW3);
                dArr12[2] = dArrV3;
                double dX3 = d94.X(dArrV3);
                dArr5[2] = dX3;
                double[] dArrY2 = d94.Y(dX3, dArr12[2]);
                dArr12[2] = dArrY2;
                double d73 = dArr4[1];
                double d74 = dArr5[2];
                dArr4[1] = d73 / d74;
                dArr4[2] = dArr4[2] / d74;
                double[] dArr15 = dArr12[1];
                dArr15.getClass();
                double d75 = dArr15[1];
                double d76 = dArrY2[2];
                double d77 = dArr15[2];
                double d78 = dArrY2[1];
                double d79 = dArrY2[0];
                double d80 = dArr15[0];
                if (d94.W(dArr12[0], new double[]{(d75 * d76) - (d77 * d78), (d77 * d79) - (d76 * d80), (d80 * d78) - (d75 * d79)}) < 0.0d) {
                    for (int i9 = 0; i9 < 3; i9++) {
                        dArr5[i9] = dArr5[i9] * (-1.0d);
                        double[] dArr16 = dArr12[i9];
                        dArr16[0] = dArr16[0] * (-1.0d);
                        dArr16[1] = dArr16[1] * (-1.0d);
                        dArr16[2] = dArr16[2] * (-1.0d);
                    }
                }
                double[] dArr17 = dArr12[2];
                dArr2[0] = Math.round((-Math.atan2(dArr17[1], dArr17[2])) * 57.29577951308232d * 1000.0d) * 0.001d;
                double[] dArr18 = dArr12[2];
                double d81 = -dArr18[0];
                double d82 = dArr18[1];
                double d83 = dArr18[2];
                dArr2[1] = Math.round((-Math.atan2(d81, Math.sqrt((d83 * d83) + (d82 * d82)))) * 57.29577951308232d * 1000.0d) * 0.001d;
                dArr2[2] = Math.round((-Math.atan2(dArr12[1][0], dArr12[0][0])) * 57.29577951308232d * 1000.0d) * 0.001d;
            }
        }
        o96 o96Var2 = sMatrixDecompositionContext;
        double[] dArr19 = o96Var2.d;
        double[] dArr20 = o96Var2.b;
        double[] dArr21 = o96Var2.e;
        t.setTranslationX(jr0.U(sanitizeFloatPropertyValue((float) dArr19[c])));
        t.setTranslationY(jr0.U(sanitizeFloatPropertyValue((float) o96Var2.d[c2])));
        t.setRotation(sanitizeFloatPropertyValue((float) dArr21[2]));
        t.setRotationX(sanitizeFloatPropertyValue((float) dArr21[c]));
        t.setRotationY(sanitizeFloatPropertyValue((float) dArr21[c2]));
        t.setScaleX(sanitizeFloatPropertyValue((float) dArr20[c]));
        t.setScaleY(sanitizeFloatPropertyValue((float) dArr20[c2]));
        double[] dArr22 = o96Var2.a;
        if (dArr22.length > 2) {
            float f3 = (float) dArr22[2];
            if (f3 == f) {
                f3 = 7.8125E-4f;
            }
            float f4 = (-1.0f) / f3;
            float f5 = d94.v().density;
            t.setCameraDistance(sanitizeFloatPropertyValue(f5 * f5 * f4 * CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER));
        }
    }

    @dk8(defaultFloat = 0.0f, name = "translateX")
    @Deprecated
    public void setTranslateX(@NonNull T t, float f) {
        t.setTranslationX(jr0.U(f));
    }

    @dk8(defaultFloat = 0.0f, name = "translateY")
    @Deprecated
    public void setTranslateY(@NonNull T t, float f) {
        t.setTranslationY(jr0.U(f));
    }

    @dk8(name = "accessibilityState")
    public void setViewState(@NonNull T t, @Nullable ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        if (readableMap.hasKey(STATE_EXPANDED)) {
            t.setTag(R.id.accessibility_state_expanded, Boolean.valueOf(readableMap.getBoolean(STATE_EXPANDED)));
        }
        if (readableMap.hasKey("selected")) {
            boolean zIsSelected = t.isSelected();
            boolean z = readableMap.getBoolean("selected");
            t.setSelected(z);
            if (t.isAccessibilityFocused() && zIsSelected && !z) {
                t.announceForAccessibility(t.getContext().getString(R.string.state_unselected_description));
            }
        } else {
            t.setSelected(false);
        }
        t.setTag(R.id.accessibility_state, readableMap);
        if (readableMap.hasKey("disabled") && !readableMap.getBoolean("disabled")) {
            t.setEnabled(true);
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            if (strNextKey.equals(STATE_BUSY) || strNextKey.equals(STATE_EXPANDED) || (strNextKey.equals(STATE_CHECKED) && readableMap.getType(STATE_CHECKED) == ReadableType.String)) {
                updateViewContentDescription(t);
                return;
            } else if (t.isAccessibilityFocused()) {
                t.sendAccessibilityEvent(1);
            }
        }
    }

    @dk8(name = "zIndex")
    public void setZIndex(@NonNull T t, float f) {
        ViewGroupManager.setViewZIndex(t, Math.round(f));
        ViewParent parent = t.getParent();
        if (parent instanceof im8) {
            ((ReactViewGroup) ((im8) parent)).p();
        }
    }

    public void updateViewAccessibility(@NonNull T t) {
        boolean zIsFocusable = t.isFocusable();
        int importantForAccessibility = t.getImportantForAccessibility();
        Map map = ah8.u;
        if (d7b.d(t) != null) {
            return;
        }
        if (t.getTag(R.id.accessibility_role) == null && t.getTag(R.id.accessibility_state) == null && t.getTag(R.id.accessibility_actions) == null && t.getTag(R.id.react_test_id) == null && t.getTag(R.id.accessibility_collection_item) == null && t.getTag(R.id.accessibility_links) == null && t.getTag(R.id.role) == null) {
            return;
        }
        d7b.o(t, new ah8(t, importantForAccessibility, zIsFocusable));
    }

    public BaseViewManager(@Nullable ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @dk8(name = "onMoveShouldSetResponder")
    public void setMoveShouldSetResponder(@NonNull T t, boolean z) {
    }

    @dk8(name = "onMoveShouldSetResponderCapture")
    public void setMoveShouldSetResponderCapture(@NonNull T t, boolean z) {
    }

    @dk8(name = "onResponderEnd")
    public void setResponderEnd(@NonNull T t, boolean z) {
    }

    @dk8(name = "onResponderGrant")
    public void setResponderGrant(@NonNull T t, boolean z) {
    }

    @dk8(name = "onResponderMove")
    public void setResponderMove(@NonNull T t, boolean z) {
    }

    @dk8(name = "onResponderReject")
    public void setResponderReject(@NonNull T t, boolean z) {
    }

    @dk8(name = "onResponderRelease")
    public void setResponderRelease(@NonNull T t, boolean z) {
    }

    @dk8(name = "onResponderStart")
    public void setResponderStart(@NonNull T t, boolean z) {
    }

    @dk8(name = "onResponderTerminate")
    public void setResponderTerminate(@NonNull T t, boolean z) {
    }

    @dk8(name = "onResponderTerminationRequest")
    public void setResponderTerminationRequest(@NonNull T t, boolean z) {
    }

    @dk8(name = "onShouldBlockNativeResponder")
    public void setShouldBlockNativeResponder(@NonNull T t, boolean z) {
    }

    @dk8(name = "onStartShouldSetResponder")
    public void setStartShouldSetResponder(@NonNull T t, boolean z) {
    }

    @dk8(name = "onStartShouldSetResponderCapture")
    public void setStartShouldSetResponderCapture(@NonNull T t, boolean z) {
    }

    @dk8(name = "onTouchCancel")
    public void setTouchCancel(@NonNull T t, boolean z) {
    }

    @dk8(name = "onTouchEnd")
    public void setTouchEnd(@NonNull T t, boolean z) {
    }

    @dk8(name = "onTouchMove")
    public void setTouchMove(@NonNull T t, boolean z) {
    }

    @dk8(name = "onTouchStart")
    public void setTouchStart(@NonNull T t, boolean z) {
    }
}
