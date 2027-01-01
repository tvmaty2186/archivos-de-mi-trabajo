package com.tapjoy;

import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b implements DialogInterface.OnClickListener {
    public final /* synthetic */ TJActivity a;

    public b(TJActivity tJActivity) {
        this.a = tJActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        this.a.a();
        dialogInterface.cancel();
    }
}
