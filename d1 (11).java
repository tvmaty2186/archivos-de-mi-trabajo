package com.facebook.internal;

import android.net.Uri;
import com.facebook.LoggingBehavior;
import defpackage.wq8;
import java.io.BufferedOutputStream;
import java.io.IOException;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d1 {
    public static final String a;
    public static final String b;
    public static i0 c;

    static {
        String simpleName = wq8.a(d1.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "UrlRedirectCache";
        }
        a = simpleName;
        b = simpleName.concat("_Redirect");
    }

    public static final void a(Uri uri, Uri uri2) {
        if (uri == null || uri2 == null) {
            return;
        }
        BufferedOutputStream bufferedOutputStreamB = null;
        try {
            i0 i0VarB = b();
            String string = uri.toString();
            string.getClass();
            bufferedOutputStreamB = i0VarB.b(string, b);
            String string2 = uri2.toString();
            string2.getClass();
            byte[] bytes = string2.getBytes(Charsets.UTF_8);
            bytes.getClass();
            bufferedOutputStreamB.write(bytes);
        } catch (IOException e) {
            com.facebook.g gVar = t0.d;
            com.facebook.g.q(LoggingBehavior.CACHE, a, "IOException when accessing cache: " + e.getMessage());
        } finally {
            g1.d(bufferedOutputStreamB);
        }
    }

    public static final synchronized i0 b() {
        i0 i0Var;
        try {
            i0Var = c;
            if (i0Var == null) {
                i0Var = new i0(a, new com.facebook.l(7));
            }
            c = i0Var;
        } catch (Throwable th) {
            throw th;
        }
        return i0Var;
    }
}
