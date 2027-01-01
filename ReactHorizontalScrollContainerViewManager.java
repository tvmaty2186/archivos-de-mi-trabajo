package com.facebook.react.views.scroll;

import android.view.View;
import com.facebook.react.views.view.ReactViewGroup;
import com.facebook.react.views.view.ReactViewManager;
import defpackage.bl8;
import defpackage.e94;
import defpackage.fi8;
import defpackage.j2b;
import defpackage.pj8;
import defpackage.pv9;
import defpackage.qba;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/facebook/react/views/scroll/ReactHorizontalScrollContainerViewManager;", "Lcom/facebook/react/views/view/ReactViewManager;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "", "reactTag", "Lqba;", "context", "Lbl8;", "initialProps", "Lpv9;", "stateWrapper", "Lcom/facebook/react/views/view/ReactViewGroup;", "createViewInstance", "(ILqba;Lbl8;Lpv9;)Lcom/facebook/react/views/view/ReactViewGroup;", "(Lqba;)Lcom/facebook/react/views/view/ReactViewGroup;", "Companion", "fi8", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = ReactHorizontalScrollContainerViewManager.REACT_CLASS)
public final class ReactHorizontalScrollContainerViewManager extends ReactViewManager {

    @NotNull
    public static final fi8 Companion = new fi8();

    @NotNull
    public static final String REACT_CLASS = "AndroidHorizontalScrollContentView";

    @Nullable
    private static Integer uiManagerType;

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public ReactViewGroup createViewInstance(int reactTag, @NotNull qba context, @Nullable bl8 initialProps, @Nullable pv9 stateWrapper) {
        context.getClass();
        if (uiManagerType != null) {
            j2b.h("Check failed.");
            return null;
        }
        uiManagerType = Integer.valueOf(e94.x(reactTag));
        View viewCreateViewInstance = super.createViewInstance(reactTag, context, initialProps, stateWrapper);
        viewCreateViewInstance.getClass();
        ReactViewGroup reactViewGroup = (ReactViewGroup) viewCreateViewInstance;
        uiManagerType = null;
        return reactViewGroup;
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    @NotNull
    public ReactViewGroup createViewInstance(@NotNull qba context) {
        context.getClass();
        Integer num = uiManagerType;
        if (num == null) {
            j2b.h("Required value was null.");
            return null;
        }
        if (num.intValue() == 2) {
            return new ReactViewGroup(context);
        }
        return new ReactHorizontalScrollContainerLegacyView(context);
    }
}
