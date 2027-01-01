package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import defpackage.br8;
import defpackage.z69;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class EmptyHeaderView extends SimpleComponent implements br8 {
    public final Context d;
    public final View e;

    public EmptyHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.d = context;
        this.e = new View(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(z69.a(80.0f), z69.a(10.0f));
        layoutParams.addRule(14);
        layoutParams.bottomMargin = z69.a(10.0f);
        addView(this.e, layoutParams);
    }
}
