package io.adjoe.protection;

import defpackage.v4c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a0 implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ l b;
    public final /* synthetic */ l.b c;
    public final /* synthetic */ m d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ Object g;

    public /* synthetic */ a0(int i2, l.b bVar, l lVar, m mVar, Exception exc, String str) {
        this.b = lVar;
        this.g = exc;
        this.d = mVar;
        this.e = i2;
        this.f = str;
        this.c = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.g;
        switch (i2) {
            case 0:
                String str = this.f;
                l.b bVar = this.c;
                int i3 = this.e;
                this.b.a((Exception) obj, this.d, i3, str, bVar);
                break;
            default:
                int i4 = this.e;
                String str2 = this.f;
                this.b.a((v4c) obj, this.c, this.d, i4, str2);
                break;
        }
    }

    public /* synthetic */ a0(l lVar, v4c v4cVar, l.b bVar, m mVar, int i2, String str) {
        this.b = lVar;
        this.g = v4cVar;
        this.c = bVar;
        this.d = mVar;
        this.e = i2;
        this.f = str;
    }
}
