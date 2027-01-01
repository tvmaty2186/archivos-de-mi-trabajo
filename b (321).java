package com.facebook.imageformat;

import defpackage.cd1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public static final c a;
    public static final c b;
    public static final c c;
    public static final c d;
    public static final c e;
    public static final c f;
    public static final c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f908i;
    public static final c j;
    public static final c k;
    public static final c l;
    public static final c m;
    public static final c n;
    public static final List o;

    static {
        c cVar = new c("JPEG", "jpeg");
        a = cVar;
        c cVar2 = new c("PNG", "png");
        b = cVar2;
        c cVar3 = new c("GIF", "gif");
        c = cVar3;
        c cVar4 = new c("BMP", "bmp");
        d = cVar4;
        c cVar5 = new c("ICO", "ico");
        e = cVar5;
        c cVar6 = new c("WEBP_SIMPLE", "webp");
        f = cVar6;
        c cVar7 = new c("WEBP_LOSSLESS", "webp");
        g = cVar7;
        c cVar8 = new c("WEBP_EXTENDED", "webp");
        f907h = cVar8;
        c cVar9 = new c("WEBP_EXTENDED_WITH_ALPHA", "webp");
        f908i = cVar9;
        c cVar10 = new c("WEBP_ANIMATED", "webp");
        j = cVar10;
        c cVar11 = new c("HEIF", "heif");
        k = cVar11;
        l = new c("DNG", "dng");
        c cVar12 = new c("BINARY_XML", "xml");
        m = cVar12;
        c cVar13 = new c("AVIF", "avif");
        n = cVar13;
        o = cd1.i(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10, cVar11, cVar12, cVar13);
    }
}
