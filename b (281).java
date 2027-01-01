package com.newleaf.app.android.victor.cmsrn.bundle;

import defpackage.vt0;
import defpackage.y02;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public final long a;
    public final vt0 b;
    public final BundleDownloader$OperationOwner c;
    public final String d;
    public boolean e;

    public b(long j, vt0 vt0Var, BundleDownloader$OperationOwner bundleDownloader$OperationOwner, String str) {
        bundleDownloader$OperationOwner.getClass();
        this.a = j;
        this.b = vt0Var;
        this.c = bundleDownloader$OperationOwner;
        this.d = str;
        this.e = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.b.equals(bVar.b) && this.c == bVar.c && this.d.equals(bVar.d) && this.e == bVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + y02.d((this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31)) * 31, 31, this.d);
    }

    public final String toString() {
        return "ActiveBundleOperation(token=" + this.a + ", identity=" + this.b + ", owner=" + this.c + ", taskId=" + this.d + ", installing=" + this.e + ")";
    }
}
