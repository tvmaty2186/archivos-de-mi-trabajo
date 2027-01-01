package com.vungle.ads.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c extends h {
    public c() {
        super("IMPRESSION_LOGGED", 4, 0);
    }

    @Override // com.vungle.ads.internal.h
    public final boolean a(h hVar) {
        hVar.getClass();
        return hVar == h.f || hVar == h.g || hVar == h.c;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "impressionLogged";
    }
}
