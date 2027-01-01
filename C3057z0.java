package io.adjoe.foundation;

import defpackage.ti1;
import java.io.File;
import java.util.Comparator;

/* JADX INFO: renamed from: io.adjoe.foundation.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3057z0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ti1.b(((File) obj).getName(), ((File) obj2).getName());
    }
}
