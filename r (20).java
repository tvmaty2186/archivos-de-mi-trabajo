package io.adjoe.protection.core;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class r {
    private final int a;

    @Nullable
    private final String b;

    @Nullable
    private final l c;

    public r(int i2, @Nullable String str, @Nullable l lVar) {
        this.a = i2;
        this.b = str;
        this.c = lVar;
    }

    @Nullable
    public final l a() {
        return this.c;
    }

    @Nullable
    public final String b() {
        return this.b;
    }

    public final boolean c() {
        int i2 = this.a;
        return i2 >= 200 && i2 < 300;
    }

    public final String toString() {
        return "Result{code=" + this.a + ", response='" + this.b + "', errorResponse=" + this.c + ", headers=null}";
    }
}
