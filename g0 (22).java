package com.facebook.internal;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 implements Comparable {
    public final File a;
    public final long b;

    public g0(File file) {
        file.getClass();
        this.a = file;
        this.b = file.lastModified();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        g0 g0Var = (g0) obj;
        g0Var.getClass();
        long j = this.b;
        long j2 = g0Var.b;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        return this.a.compareTo(g0Var.a);
    }

    public final boolean equals(Object obj) {
        int iCompareTo;
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        long j = this.b;
        long j2 = g0Var.b;
        if (j < j2) {
            iCompareTo = -1;
        } else {
            iCompareTo = j > j2 ? 1 : this.a.compareTo(g0Var.a);
        }
        return iCompareTo == 0;
    }

    public final int hashCode() {
        return ((this.a.hashCode() + 1073) * 37) + ((int) (this.b % 2147483647L));
    }
}
