package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class wza extends Thread {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ qza c;
    public final /* synthetic */ yza d;

    public wza(yza yzaVar, Context context, String str, qza qzaVar) {
        this.d = yzaVar;
        this.a = context;
        this.b = str;
        this.c = qzaVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        this.d.h(this.a, this.b, this.c);
    }
}
