package com.google.android.material.tabs;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import defpackage.jw;
import defpackage.pe8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class TabItem extends View {
    public final CharSequence a;
    public final Drawable b;
    public final int c;

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        jw jwVarP = jw.p(context, attributeSet, pe8.d0);
        TypedArray typedArray = (TypedArray) jwVarP.b;
        this.a = typedArray.getText(2);
        this.b = jwVarP.h(0);
        this.c = typedArray.getResourceId(1, 0);
        jwVarP.r();
    }
}
