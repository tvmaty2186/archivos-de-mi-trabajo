package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a0;
import defpackage.y02;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i {
    public final a0 a;
    public final File b;
    public final Integer c;
    public final String d;
    public final String e;
    public final k f;
    public final h g;

    public i(a0 a0Var, File file, Integer num, String str, String str2, k kVar, h hVar) {
        str.getClass();
        this.a = a0Var;
        this.b = file;
        this.c = num;
        this.d = str;
        this.e = str2;
        this.f = kVar;
        this.g = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (Intrinsics.b(this.a, iVar.a) && this.b.equals(iVar.b) && Intrinsics.b(this.c, iVar.c) && Intrinsics.b(this.d, iVar.d) && Intrinsics.b(this.e, iVar.e) && this.f == iVar.f && Intrinsics.b(this.g, iVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        a0 a0Var = this.a;
        int iHashCode = (this.b.hashCode() + ((a0Var == null ? 0 : a0Var.hashCode()) * 31)) * 31;
        Integer num = this.c;
        int iD = y02.d((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.d);
        String str = this.e;
        int iHashCode2 = (this.f.hashCode() + ((iD + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        h hVar = this.g;
        return iHashCode2 + (hVar != null ? hVar.hashCode() : 0);
    }

    public final String toString() {
        return "Linear(skipOffset=" + this.a + ", localMediaResource=" + this.b + ", localMediaResourceBitrate=" + this.c + ", networkMediaResource=" + this.d + ", clickThroughUrl=" + this.e + ", tracking=" + this.f + ", icon=" + this.g + ')';
    }
}
