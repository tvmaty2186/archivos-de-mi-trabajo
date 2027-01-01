package com.vungle.ads.internal.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.webkit.WebView;
import defpackage.u11;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i extends Lambda implements Function1 {
    public final /* synthetic */ View a;
    public final /* synthetic */ j b;
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(WebView webView, j jVar, int i2) {
        super(1);
        this.a = webView;
        this.b = jVar;
        this.c = i2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005b A[DONT_GENERATE] */
    public static final void a(j jVar, Bitmap bitmap, int i2) {
        jVar.getClass();
        try {
            jVar.getClass();
            Pair pairA = j.a(bitmap, i2);
            int iIntValue = ((Number) pairA.component1()).intValue();
            String str = (String) pairA.component2();
            Function2 function2 = jVar.a;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(iIntValue), str);
            }
            if (bitmap != null) {
            }
        } catch (Throwable th) {
            try {
                boolean z = u.a;
                t.a("BlackScreenDetector", "Black screen detection failed", th);
                Function2 function3 = jVar.a;
                if (function3 != null) {
                    function3.invoke(-1, "Internal calculation error: " + th.getMessage());
                }
            } finally {
                if (bitmap != null) {
                    bitmap.recycle();
                }
                jVar.a = null;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Bitmap) obj);
        return Unit.a;
    }

    public final void a(Bitmap bitmap) {
        Context context = this.a.getContext();
        context.getClass();
        ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new h(context)).getValue())).d().execute(new u11(this.b, bitmap, this.c, 25));
    }
}
