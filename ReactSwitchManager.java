package com.facebook.react.views.switchview;

import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.yoga.YogaMeasureMode;
import com.mbridge.msdk.MBridgeConstans;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.tapjoy.TJAdUnitConstants;
import defpackage.dk8;
import defpackage.dl8;
import defpackage.el8;
import defpackage.iab;
import defpackage.jr0;
import defpackage.me2;
import defpackage.nl;
import defpackage.oab;
import defpackage.qba;
import defpackage.td7;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0000\u0018\u0000 D2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001d\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001e\u0010\u001bJ!\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b!\u0010 J!\u0010\"\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b\"\u0010 J!\u0010#\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b#\u0010 J!\u0010$\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b$\u0010 J\u001f\u0010%\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b%\u0010\u001bJ\u001f\u0010'\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0002H\u0014¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00020.H\u0014¢\u0006\u0004\b/\u00100J_\u0010?\u001a\u00020>2\u0006\u0010\u000f\u001a\u0002012\b\u00103\u001a\u0004\u0018\u0001022\b\u00104\u001a\u0004\u0018\u0001022\b\u00105\u001a\u0004\u0018\u0001022\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u0002062\u0006\u0010;\u001a\u0002082\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b?\u0010@J\u001f\u0010A\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bA\u0010\u001bR\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/facebook/react/views/switchview/ReactSwitchManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lcom/facebook/react/views/switchview/ReactSwitch;", "Lel8;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "createShadowNodeInstance", "()Lel8;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "Lqba;", "context", "createViewInstance", "(Lqba;)Lcom/facebook/react/views/switchview/ReactSwitch;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "backgroundColor", "", "setBackgroundColor", "(Lcom/facebook/react/views/switchview/ReactSwitch;I)V", "", "value", "setDisabled", "(Lcom/facebook/react/views/switchview/ReactSwitch;Z)V", "setEnabled", "setOn", "setValue", "setThumbTintColor", "(Lcom/facebook/react/views/switchview/ReactSwitch;Ljava/lang/Integer;)V", "setThumbColor", "setTrackColorForFalse", "setTrackColorForTrue", "setTrackTintColor", "setNativeValue", "reactContext", "addEventEmitters", "(Lqba;Lcom/facebook/react/views/switchview/ReactSwitch;)V", "root", "", "extraData", "updateExtraData", "(Lcom/facebook/react/views/switchview/ReactSwitch;Ljava/lang/Object;)V", "Liab;", "getDelegate", "()Liab;", "Landroid/content/Context;", "Lcom/facebook/react/bridge/ReadableMap;", "localData", "props", "state", "", TJAdUnitConstants.String.WIDTH, "Lcom/facebook/yoga/YogaMeasureMode;", "widthMode", TJAdUnitConstants.String.HEIGHT, "heightMode", "", "attachmentsPositions", "", "measure", "(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;FLcom/facebook/yoga/YogaMeasureMode;FLcom/facebook/yoga/YogaMeasureMode;[F)J", "setValueInternal", "delegate", "Liab;", "Companion", "dl8", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactSwitchManager extends BaseViewManager<ReactSwitch, el8> implements oab {

    @NotNull
    public static final dl8 Companion = new dl8();

    @NotNull
    private static final CompoundButton.OnCheckedChangeListener ON_CHECKED_CHANGE_LISTENER = new me2();

    @NotNull
    public static final String REACT_CLASS = "AndroidSwitch";

    @NotNull
    private final iab delegate = new nl(this, 3);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ON_CHECKED_CHANGE_LISTENER$lambda$2(CompoundButton compoundButton, boolean z) {
        compoundButton.getClass();
        Context context = compoundButton.getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        int id = compoundButton.getId();
        EventDispatcher eventDispatcherS = jr0.s(reactContext, id);
        if (eventDispatcherS != null) {
            eventDispatcherS.d(new td7(jr0.x(reactContext), id, 1, z));
        }
    }

    private final void setValueInternal(ReactSwitch view, boolean value) {
        view.setOnCheckedChangeListener(null);
        view.setOn(value);
        view.setOnCheckedChangeListener(ON_CHECKED_CHANGE_LISTENER);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(@NotNull qba reactContext, @NotNull ReactSwitch view) {
        reactContext.getClass();
        view.getClass();
        view.setOnCheckedChangeListener(ON_CHECKED_CHANGE_LISTENER);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public el8 createShadowNodeInstance() {
        el8 el8Var = new el8();
        el8Var.C(el8Var);
        return el8Var;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public ReactSwitch createViewInstance(@NotNull qba context) {
        context.getClass();
        ReactSwitch reactSwitch = new ReactSwitch(context);
        reactSwitch.setShowText(false);
        return reactSwitch;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    /* JADX INFO: renamed from: getDelegate, reason: from getter */
    public iab getMDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public Class<el8> getShadowNodeClass() {
        return el8.class;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public long measure(@NotNull Context context, @Nullable ReadableMap localData, @Nullable ReadableMap props, @Nullable ReadableMap state, float width, @NotNull YogaMeasureMode widthMode, float height, @NotNull YogaMeasureMode heightMode, @Nullable float[] attachmentsPositions) {
        context.getClass();
        widthMode.getClass();
        heightMode.getClass();
        ReactSwitch reactSwitch = new ReactSwitch(context);
        reactSwitch.setShowText(false);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        reactSwitch.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        return h1.u(jr0.S(reactSwitch.getMeasuredWidth()), jr0.S(reactSwitch.getMeasuredHeight()));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setBackgroundColor(@NotNull ReactSwitch view, int backgroundColor) {
        view.getClass();
        view.setBackgroundColor(backgroundColor);
    }

    @dk8(defaultBoolean = false, name = "disabled")
    public void setDisabled(@NotNull ReactSwitch view, boolean value) {
        view.getClass();
        view.setEnabled(!value);
    }

    @dk8(defaultBoolean = true, name = TJAdUnitConstants.String.ENABLED)
    public void setEnabled(@NotNull ReactSwitch view, boolean value) {
        view.getClass();
        view.setEnabled(value);
    }

    public void setNativeValue(@NotNull ReactSwitch view, boolean value) {
        view.getClass();
        setValueInternal(view, value);
    }

    @dk8(name = TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_ON)
    public void setOn(@NotNull ReactSwitch view, boolean value) {
        view.getClass();
        setValueInternal(view, value);
    }

    @dk8(customType = "Color", name = "thumbColor")
    public void setThumbColor(@NotNull ReactSwitch view, @Nullable Integer value) {
        view.getClass();
        view.setThumbColor(value);
    }

    @dk8(customType = "Color", name = "thumbTintColor")
    public void setThumbTintColor(@NotNull ReactSwitch view, @Nullable Integer value) {
        view.getClass();
        setThumbColor(view, value);
    }

    @dk8(customType = "Color", name = "trackColorForFalse")
    public void setTrackColorForFalse(@NotNull ReactSwitch view, @Nullable Integer value) {
        view.getClass();
        view.setTrackColorForFalse(value);
    }

    @dk8(customType = "Color", name = "trackColorForTrue")
    public void setTrackColorForTrue(@NotNull ReactSwitch view, @Nullable Integer value) {
        view.getClass();
        view.setTrackColorForTrue(value);
    }

    @dk8(customType = "Color", name = "trackTintColor")
    public void setTrackTintColor(@NotNull ReactSwitch view, @Nullable Integer value) {
        view.getClass();
        view.setTrackColor(value);
    }

    @dk8(name = "value")
    public void setValue(@NotNull ReactSwitch view, boolean value) {
        view.getClass();
        setValueInternal(view, value);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(@NotNull ReactSwitch root, @NotNull Object extraData) {
        root.getClass();
        extraData.getClass();
    }

    public /* bridge */ void setEnabled(View view, boolean z) {
        setEnabled((ReactSwitch) view, z);
    }

    public /* bridge */ void setNativeValue(View view, boolean z) {
        setNativeValue((ReactSwitch) view, z);
    }

    public /* bridge */ void setOn(View view, boolean z) {
        setOn((ReactSwitch) view, z);
    }

    public /* bridge */ void setThumbColor(View view, Integer num) {
        setThumbColor((ReactSwitch) view, num);
    }

    public /* bridge */ void setThumbTintColor(View view, Integer num) {
        setThumbTintColor((ReactSwitch) view, num);
    }

    public /* bridge */ void setTrackColorForFalse(View view, Integer num) {
        setTrackColorForFalse((ReactSwitch) view, num);
    }

    public /* bridge */ void setTrackColorForTrue(View view, Integer num) {
        setTrackColorForTrue((ReactSwitch) view, num);
    }

    public /* bridge */ void setTrackTintColor(View view, Integer num) {
        setTrackTintColor((ReactSwitch) view, num);
    }

    public /* bridge */ void setValue(View view, boolean z) {
        setValue((ReactSwitch) view, z);
    }

    public /* bridge */ void setDisabled(View view, boolean z) {
        setDisabled((ReactSwitch) view, z);
    }
}
