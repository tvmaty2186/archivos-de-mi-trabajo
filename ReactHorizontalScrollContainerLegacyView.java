package com.facebook.react.views.scroll;

import com.facebook.react.views.view.ReactViewGroup;
import defpackage.f94;
import defpackage.qba;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001R$\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/facebook/react/views/scroll/ReactHorizontalScrollContainerLegacyView;", "Lcom/facebook/react/views/view/ReactViewGroup;", "", "value", "getRemoveClippedSubviews", "()Z", "setRemoveClippedSubviews", "(Z)V", "removeClippedSubviews", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactHorizontalScrollContainerLegacyView extends ReactViewGroup {
    public final boolean v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactHorizontalScrollContainerLegacyView(qba qbaVar) {
        super(qbaVar);
        qbaVar.getClass();
        this.v = f94.A(qbaVar);
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, defpackage.hh8
    /* JADX INFO: renamed from: getRemoveClippedSubviews */
    public boolean get_removeClippedSubviews() {
        return super.get_removeClippedSubviews();
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        if (this.v) {
            setLeft(0);
            setTop(i3);
            setRight(i4 - i2);
            setBottom(i5);
        }
    }

    @Override // com.facebook.react.views.view.ReactViewGroup
    public void setRemoveClippedSubviews(boolean z) {
        if (this.v) {
            super.setRemoveClippedSubviews(false);
        } else {
            super.setRemoveClippedSubviews(z);
        }
    }
}
