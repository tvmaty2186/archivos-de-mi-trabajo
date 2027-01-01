package com.bumptech.glide.integration.okhttp3;

import android.content.Context;
import com.bumptech.glide.a;
import defpackage.jd7;
import defpackage.kr8;
import defpackage.pd7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class OkHttpGlideModule {
    public final void a(Context context, a aVar, kr8 kr8Var) {
        if (pd7.c == null) {
            synchronized (pd7.class) {
                try {
                    if (pd7.c == null) {
                        pd7.c = new jd7();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        kr8Var.j(new pd7(pd7.c));
    }
}
