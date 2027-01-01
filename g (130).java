package com.vungle.ads.internal.util;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import defpackage.bg1;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g extends Lambda implements Function0 {
    public final /* synthetic */ View a;
    public final /* synthetic */ Lazy b;
    public final /* synthetic */ j c;
    public final /* synthetic */ Window d;
    public final /* synthetic */ Function1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(WebView webView, Lazy lazy, j jVar, Window window, i iVar) {
        super(0);
        this.a = webView;
        this.b = lazy;
        this.c = jVar;
        this.d = window;
        this.e = iVar;
    }

    public final void a() {
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        int[] iArr = new int[2];
        this.a.getLocationInWindow(iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        ((com.vungle.ads.internal.executor.d) j.a(this.b)).c.execute(new bg1(width, height, this.c, this.d, new Rect(i2, i3, i2 + width, i3 + height), this.e));
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.a;
    }

    public static final void a(int i2, int i3, j jVar, Window window, Rect rect, Function1 function1) {
        Bitmap bitmapCreateBitmap;
        jVar.getClass();
        rect.getClass();
        function1.getClass();
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
            try {
                j.a(jVar, window, rect, bitmapCreateBitmap, function1);
            } catch (Throwable th) {
                th = th;
                boolean z = u.a;
                t.a("BlackScreenDetector", "Bitmap creation failed", th);
                if (bitmapCreateBitmap != null) {
                    bitmapCreateBitmap.recycle();
                }
                function1.invoke(null);
            }
        } catch (Throwable th2) {
            th = th2;
            bitmapCreateBitmap = null;
        }
    }
}
