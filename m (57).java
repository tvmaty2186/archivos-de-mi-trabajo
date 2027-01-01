package com.facebook.soloader;

import java.util.zip.ZipEntry;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends z implements Comparable {
    public final ZipEntry c;
    public final int d;

    public m(String str, ZipEntry zipEntry, int i2) {
        super(str, String.valueOf(zipEntry.getCrc()));
        this.c = zipEntry;
        this.d = i2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a.compareTo(((m) obj).a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            if (this.c.equals(mVar.c) && this.d == mVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.d * 31);
    }
}
