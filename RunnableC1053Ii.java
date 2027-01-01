package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ii, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC1053Ii implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ Bundle A02;
    public final /* synthetic */ BinderC1058In A03;
    public final /* synthetic */ boolean A04;

    public RunnableC1053Ii(BinderC1058In binderC1058In, int i2, Uri uri, boolean z, Bundle bundle) {
        this.A03 = binderC1058In;
        this.A00 = i2;
        this.A01 = uri;
        this.A04 = z;
        this.A02 = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A03.A01.A02(this.A00, this.A01, this.A04, this.A02);
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
