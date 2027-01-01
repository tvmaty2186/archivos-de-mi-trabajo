package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzaak implements Comparator {
    static final /* synthetic */ zzaak zza = new zzaak();

    private /* synthetic */ zzaak() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        return ((zzaay) ((List) obj).get(0)).compareTo((zzaay) ((List) obj2).get(0));
    }
}
