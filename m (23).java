package com.tapjoy;

import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m implements DialogInterface.OnClickListener {
    public final /* synthetic */ String a;
    public final /* synthetic */ TJAdUnitJSBridge b;

    public m(TJAdUnitJSBridge tJAdUnitJSBridge, String str) {
        this.b = tJAdUnitJSBridge;
        this.a = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        int i3;
        if (i2 != -3) {
            i3 = 0;
            if (i2 != -2 && i2 == -1) {
                i3 = 2;
            }
        } else {
            i3 = 1;
        }
        try {
            this.b.invokeJSCallback(this.a, Integer.valueOf(i3));
        } catch (Exception e) {
            TapjoyLog.w(e.getMessage());
        }
    }
}
