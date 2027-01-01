package com.facebook.react.views.text;

import android.text.Layout;
import defpackage.ox2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@ox2
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/react/views/text/PreparedLayout;", "", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PreparedLayout {
    public final Layout a;
    public final int b;
    public final float c;
    public final int[] d;

    public PreparedLayout(Layout layout, int i2, float f, int[] iArr) {
        layout.getClass();
        iArr.getClass();
        this.a = layout;
        this.b = i2;
        this.c = f;
        this.d = iArr;
    }
}
