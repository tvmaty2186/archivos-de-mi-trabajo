package com.moloco.sdk.internal.publisher.nativead.ui;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class h implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ h(int i2, Function0 function0) {
        this.a = i2;
        this.b = function0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                int i3 = c.a;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                function0.invoke();
                break;
        }
    }
}
