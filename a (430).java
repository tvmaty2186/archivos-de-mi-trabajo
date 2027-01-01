package com.newleaf.app.android.victor.download;

import defpackage.gz2;
import defpackage.ij6;
import defpackage.qub;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public gz2 a;
    public final CopyOnWriteArrayList b;
    public DownloadQueueController$DispatchMode c;
    public int d;
    public boolean e;
    public boolean f;

    public a(gz2 gz2Var, DownloadQueueController$DispatchMode downloadQueueController$DispatchMode, int i2) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        boolean z = (i2 & 16) == 0;
        gz2Var.getClass();
        downloadQueueController$DispatchMode.getClass();
        this.a = gz2Var;
        this.b = copyOnWriteArrayList;
        this.c = downloadQueueController$DispatchMode;
        this.d = 1;
        this.e = z;
        this.f = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.b(this.a, aVar.a) && Intrinsics.b(this.b, aVar.b) && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + qub.a(ij6.d(this.d, (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31), 31, this.e);
    }

    public final String toString() {
        return "TaskState(request=" + this.a + ", listeners=" + this.b + ", mode=" + this.c + ", transportRetriesRemaining=" + this.d + ", resumeQueueOnTerminalResult=" + this.e + ", submittedToEngine=" + this.f + ")";
    }
}
