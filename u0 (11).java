package com.facebook.internal;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.FacebookContentProvider;
import defpackage.jl5;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class u0 {
    public final UUID a;
    public final Bitmap b;
    public final Uri c;
    public final String d;
    public final String e;
    public final boolean f;
    public final boolean g;

    public u0(UUID uuid, Bitmap bitmap, Uri uri) {
        String strValueOf;
        uuid.getClass();
        this.a = uuid;
        this.b = bitmap;
        this.c = uri;
        if (uri != null) {
            String scheme = uri.getScheme();
            if ("content".equalsIgnoreCase(scheme)) {
                this.f = true;
                String authority = uri.getAuthority();
                this.g = (authority == null || kotlin.text.d.y(authority, "media", false)) ? false : true;
            } else if ("file".equalsIgnoreCase(uri.getScheme())) {
                this.g = true;
            } else if (!g1.z(uri)) {
                com.facebook.g0.f(jl5.h("Unsupported scheme for media Uri : ", scheme));
                throw null;
            }
        } else {
            if (bitmap == null) {
                com.facebook.g0.f("Cannot share media without a bitmap or Uri set");
                throw null;
            }
            this.g = true;
        }
        String string = this.g ? UUID.randomUUID().toString() : null;
        this.e = string;
        if (this.g) {
            int i2 = FacebookContentProvider.a;
            strValueOf = String.format("%s%s/%s/%s", Arrays.copyOf(new Object[]{"content://com.facebook.app.FacebookContentProvider", com.facebook.j0.b(), uuid.toString(), string}, 4));
        } else {
            strValueOf = String.valueOf(uri);
        }
        this.d = strValueOf;
    }
}
