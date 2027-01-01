package io.adjoe.protection;

import android.content.Context;
import defpackage.cu9;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class x implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ l b;
    public final /* synthetic */ m c;
    public final /* synthetic */ String d;
    public final /* synthetic */ l.b e;
    public final /* synthetic */ Object f;

    public /* synthetic */ x(cu9 cu9Var, l.b bVar, l lVar, m mVar, String str) {
        this.b = lVar;
        this.f = cu9Var;
        this.c = mVar;
        this.d = str;
        this.e = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.f;
        l.b bVar = this.e;
        String str = this.d;
        m mVar = this.c;
        l lVar = this.b;
        switch (i2) {
            case 0:
                lVar.a((cu9) obj, mVar, str, bVar);
                break;
            default:
                lVar.a(mVar, str, bVar, (Context) obj);
                break;
        }
    }

    public /* synthetic */ x(l lVar, m mVar, String str, l.b bVar, Context context) {
        this.b = lVar;
        this.c = mVar;
        this.d = str;
        this.e = bVar;
        this.f = context;
    }
}
