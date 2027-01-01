package com.tapjoy;

import android.graphics.Color;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ TJTaskHandler b;
    public final /* synthetic */ k c;

    public h(k kVar, String str, TJTaskHandler tJTaskHandler) {
        this.c = kVar;
        this.a = str;
        this.b = tJTaskHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            TapjoyLog.d("setBackgroundColor: " + this.a);
            this.c.a.d.setBackgroundColor(Color.parseColor(this.a));
            this.b.onComplete(Boolean.TRUE);
        } catch (Exception unused) {
            TapjoyLog.d("Error setting background color. backgroundView: " + this.c.a.d + ", hexColor: " + this.a);
            this.b.onComplete(Boolean.FALSE);
        }
    }
}
