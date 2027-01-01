package com.facebook.react.views.unimplementedview;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.facebook.react.uimanager.ViewGroupManager;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.dk8;
import defpackage.iab;
import defpackage.nl;
import defpackage.oab;
import defpackage.pj8;
import defpackage.qba;
import defpackage.yl8;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/facebook/react/views/unimplementedview/ReactUnimplementedViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/facebook/react/views/unimplementedview/ReactUnimplementedView;", "<init>", "()V", "Liab;", "getDelegate", "()Liab;", "Lqba;", "reactContext", "createViewInstance", "(Lqba;)Lcom/facebook/react/views/unimplementedview/ReactUnimplementedView;", "", "getName", "()Ljava/lang/String;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "value", "", "setName", "(Lcom/facebook/react/views/unimplementedview/ReactUnimplementedView;Ljava/lang/String;)V", "delegate", "Liab;", "Companion", "yl8", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@pj8(name = ReactUnimplementedViewManager.REACT_CLASS)
public final class ReactUnimplementedViewManager extends ViewGroupManager<ReactUnimplementedView> implements oab {

    @NotNull
    public static final yl8 Companion = new yl8();

    @NotNull
    public static final String REACT_CLASS = "UnimplementedNativeView";

    @NotNull
    private final iab delegate;

    public ReactUnimplementedViewManager() {
        super(null, 1, null);
        this.delegate = new nl(this, 8);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @NotNull
    public ReactUnimplementedView createViewInstance(@NotNull qba reactContext) {
        reactContext.getClass();
        ReactUnimplementedView reactUnimplementedView = new ReactUnimplementedView(reactContext);
        AppCompatTextView appCompatTextView = new AppCompatTextView(reactContext);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        appCompatTextView.setGravity(17);
        appCompatTextView.setTextColor(-1);
        appCompatTextView.setText("");
        reactUnimplementedView.setGravity(1);
        reactUnimplementedView.setOrientation(1);
        reactUnimplementedView.addView(appCompatTextView);
        return reactUnimplementedView;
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

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.pq4
    public /* bridge */ /* synthetic */ void removeAllViews(@NotNull View view) {
        super.removeAllViews(view);
    }

    @dk8(name = "name")
    public void setName(@NotNull ReactUnimplementedView view, @Nullable String value) {
        view.getClass();
        if (value == null) {
            value = "<null component name>";
        }
        view.setName$ReactAndroid_release(value);
    }

    public /* bridge */ void setName(View view, String str) {
        setName((ReactUnimplementedView) view, str);
    }
}
