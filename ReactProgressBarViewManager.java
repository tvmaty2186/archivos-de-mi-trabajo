package com.facebook.react.views.progressbar;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.widget.ProgressBar;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.yoga.YogaMeasureMode;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.tapjoy.TJAdUnitConstants;
import defpackage.ck8;
import defpackage.dk8;
import defpackage.iab;
import defpackage.jr0;
import defpackage.l98;
import defpackage.nl;
import defpackage.oab;
import defpackage.pj8;
import defpackage.qba;
import java.util.WeakHashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 D2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0012H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u001b\u0010\u0017J!\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0011J!\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\u001d\u0010\u0011J\u000f\u0010\u001e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030 H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010&\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020*H\u0014¢\u0006\u0004\b+\u0010,JY\u0010;\u001a\u00020:2\u0006\u0010\n\u001a\u00020-2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.2\u0006\u00101\u001a\u00020.2\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u0002022\u0006\u00107\u001a\u0002042\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b;\u0010<R2\u0010?\u001a\u001a\u0012\u0004\u0012\u00020\u0012\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120>0=8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b?\u0010@\u0012\u0004\bA\u0010\u0005R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/facebook/react/views/progressbar/ReactProgressBarViewManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lcom/facebook/react/views/progressbar/ProgressBarContainerView;", "Ll98;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lqba;", "context", "createViewInstance", "(Lqba;)Lcom/facebook/react/views/progressbar/ProgressBarContainerView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "value", "", "setStyleAttr", "(Lcom/facebook/react/views/progressbar/ProgressBarContainerView;Ljava/lang/String;)V", "", "setColor", "(Lcom/facebook/react/views/progressbar/ProgressBarContainerView;Ljava/lang/Integer;)V", "", "setIndeterminate", "(Lcom/facebook/react/views/progressbar/ProgressBarContainerView;Z)V", "", "setProgress", "(Lcom/facebook/react/views/progressbar/ProgressBarContainerView;D)V", "setAnimating", "setTestID", "setTypeAttr", "createShadowNodeInstance", "()Ll98;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "root", "", "extraData", "updateExtraData", "(Lcom/facebook/react/views/progressbar/ProgressBarContainerView;Ljava/lang/Object;)V", "onAfterUpdateTransaction", "(Lcom/facebook/react/views/progressbar/ProgressBarContainerView;)V", "Liab;", "getDelegate", "()Liab;", "Landroid/content/Context;", "Lcom/facebook/react/bridge/ReadableMap;", "localData", "props", "state", "", TJAdUnitConstants.String.WIDTH, "Lcom/facebook/yoga/YogaMeasureMode;", "widthMode", TJAdUnitConstants.String.HEIGHT, "heightMode", "", "attachmentsPositions", "", "measure", "(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;FLcom/facebook/yoga/YogaMeasureMode;FLcom/facebook/yoga/YogaMeasureMode;[F)J", "Ljava/util/WeakHashMap;", "Landroid/util/Pair;", "measuredStyles", "Ljava/util/WeakHashMap;", "getMeasuredStyles$annotations", "delegate", "Liab;", "Companion", "ck8", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = ReactProgressBarViewManager.REACT_CLASS)
public final class ReactProgressBarViewManager extends BaseViewManager<ProgressBarContainerView, l98> implements oab {

    @NotNull
    public static final String DEFAULT_STYLE = "Normal";

    @NotNull
    public static final String PROP_ANIMATING = "animating";

    @NotNull
    public static final String PROP_ATTR = "typeAttr";

    @NotNull
    public static final String PROP_INDETERMINATE = "indeterminate";

    @NotNull
    public static final String PROP_PROGRESS = "progress";

    @NotNull
    public static final String PROP_STYLE = "styleAttr";

    @NotNull
    public static final String REACT_CLASS = "AndroidProgressBar";

    @NotNull
    public static final ck8 Companion = new ck8();

    @NotNull
    private static final Object progressBarCtorLock = new Object();

    @NotNull
    private final WeakHashMap<Integer, Pair<Integer, Integer>> measuredStyles = new WeakHashMap<>();

    @NotNull
    private final iab delegate = new nl(this, 1);

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public l98 createShadowNodeInstance() {
        return new l98();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public ProgressBarContainerView createViewInstance(@NotNull qba context) {
        context.getClass();
        ProgressBarContainerView progressBarContainerView = new ProgressBarContainerView(context);
        progressBarContainerView.indeterminate = true;
        progressBarContainerView.animating = true;
        return progressBarContainerView;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public iab getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public Class<l98> getShadowNodeClass() {
        return l98.class;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public long measure(@NotNull Context context, @NotNull ReadableMap localData, @NotNull ReadableMap props, @NotNull ReadableMap state, float width, @NotNull YogaMeasureMode widthMode, float height, @NotNull YogaMeasureMode heightMode, @Nullable float[] attachmentsPositions) {
        context.getClass();
        localData.getClass();
        props.getClass();
        state.getClass();
        widthMode.getClass();
        heightMode.getClass();
        ck8 ck8Var = Companion;
        String string = props.getString(PROP_STYLE);
        ck8Var.getClass();
        int iB = ck8.b(string);
        WeakHashMap<Integer, Pair<Integer, Integer>> weakHashMap = this.measuredStyles;
        Integer numValueOf = Integer.valueOf(iB);
        Pair<Integer, Integer> pairCreate = weakHashMap.get(numValueOf);
        if (pairCreate == null) {
            ProgressBar progressBarA = ck8.a(iB, context);
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            progressBarA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            pairCreate = Pair.create(Integer.valueOf(progressBarA.getMeasuredWidth()), Integer.valueOf(progressBarA.getMeasuredHeight()));
            weakHashMap.put(numValueOf, pairCreate);
        }
        Pair<Integer, Integer> pair = pairCreate;
        return h1.u(jr0.S(((Number) pair.first).intValue()), jr0.S(((Number) pair.second).intValue()));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(@NotNull ProgressBarContainerView view) {
        view.getClass();
        view.a();
    }

    @dk8(name = PROP_ANIMATING)
    public void setAnimating(@NotNull ProgressBarContainerView view, boolean value) {
        view.getClass();
        view.setAnimating$ReactAndroid_release(value);
    }

    @dk8(customType = "Color", name = TtmlNode.ATTR_TTS_COLOR)
    public void setColor(@NotNull ProgressBarContainerView view, @Nullable Integer value) {
        view.getClass();
        view.setColor$ReactAndroid_release(value);
    }

    @dk8(name = PROP_INDETERMINATE)
    public void setIndeterminate(@NotNull ProgressBarContainerView view, boolean value) {
        view.getClass();
        view.setIndeterminate$ReactAndroid_release(value);
    }

    @dk8(name = "progress")
    public void setProgress(@NotNull ProgressBarContainerView view, double value) {
        view.getClass();
        view.setProgress$ReactAndroid_release(value);
    }

    @dk8(name = PROP_STYLE)
    public void setStyleAttr(@NotNull ProgressBarContainerView view, @Nullable String value) {
        view.getClass();
        view.setStyle$ReactAndroid_release(value);
    }

    public void setTestID(@NotNull ProgressBarContainerView view, @Nullable String value) {
        view.getClass();
        super.setTestId(view, value);
    }

    public /* bridge */ void setTypeAttr(View view, String str) {
        setTypeAttr((ProgressBarContainerView) view, str);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(@NotNull ProgressBarContainerView root, @NotNull Object extraData) {
        root.getClass();
        extraData.getClass();
    }

    @dk8(name = PROP_ATTR)
    public void setTypeAttr(@NotNull ProgressBarContainerView view, @Nullable String value) {
        view.getClass();
    }

    public /* bridge */ void setAnimating(View view, boolean z) {
        setAnimating((ProgressBarContainerView) view, z);
    }

    public /* bridge */ void setColor(View view, Integer num) {
        setColor((ProgressBarContainerView) view, num);
    }

    public /* bridge */ void setIndeterminate(View view, boolean z) {
        setIndeterminate((ProgressBarContainerView) view, z);
    }

    public /* bridge */ void setProgress(View view, double d) {
        setProgress((ProgressBarContainerView) view, d);
    }

    public /* bridge */ void setStyleAttr(View view, String str) {
        setStyleAttr((ProgressBarContainerView) view, str);
    }

    public /* bridge */ void setTestID(View view, String str) {
        setTestID((ProgressBarContainerView) view, str);
    }

    private static /* synthetic */ void getMeasuredStyles$annotations() {
    }
}
