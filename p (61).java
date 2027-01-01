package com.vungle.ads.internal.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.vungle.ads.internal.g1;
import com.vungle.ads.internal.k1;
import defpackage.d5c;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class p {
    public static final p b = new p();
    public Executor a;

    public static void a(String str, k1 k1Var) {
        k1Var.getClass();
        if (str.length() == 0 || !kotlin.text.d.y(str, "file://", false)) {
            boolean z = u.a;
            t.c("p", "the valid uri is required.");
            return;
        }
        String strSubstring = str.substring(7);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(strSubstring, options);
        k1Var.invoke(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
    }

    public final void a(String str, g1 g1Var) {
        g1Var.getClass();
        if (this.a == null) {
            boolean z = u.a;
            t.c("p", "ImageLoader not initialized.");
        } else if (str.length() == 0) {
            boolean z2 = u.a;
            t.c("p", "the uri is required.");
        } else {
            Executor executor = this.a;
            if (executor != null) {
                executor.execute(new d5c(14, str, g1Var));
            }
        }
    }

    public static final void a(String str, Function1 function1) {
        function1.getClass();
        if (kotlin.text.d.y(str, "file://", false)) {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str.substring(7));
            if (bitmapDecodeFile != null) {
                function1.invoke(bitmapDecodeFile);
            } else {
                boolean z = u.a;
                t.c("p", "decode bitmap failed.");
            }
        }
    }

    public final void a(com.vungle.ads.internal.executor.j jVar) {
        jVar.getClass();
        this.a = jVar;
    }
}
