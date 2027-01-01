package com.vungle.ads.internal.downloader;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static boolean a(c cVar) {
        cVar.getClass();
        if (cVar.b() != 1) {
            return false;
        }
        int iC = cVar.c();
        if (iC != -1 && iC != 408 && iC != 500) {
            switch (iC) {
                case 502:
                case 503:
                case 504:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }
}
