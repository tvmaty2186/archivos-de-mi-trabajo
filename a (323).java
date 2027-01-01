package com.opensource.svgaplayer;

import com.opensource.svgaplayer.proto.MovieEntity;
import defpackage.in7;
import defpackage.l8c;
import defpackage.q29;
import defpackage.s5;
import defpackage.w29;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a implements Runnable {
    public final /* synthetic */ c a;
    public final /* synthetic */ InputStream b;
    public final /* synthetic */ String c;
    public final /* synthetic */ w29 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ boolean f;

    public a(c cVar, InputStream inputStream, String str, w29 w29Var, String str2, boolean z) {
        this.a = cVar;
        this.b = inputStream;
        this.c = str;
        this.d = w29Var;
        this.e = str2;
        this.f = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        StringBuilder sb;
        try {
            try {
                byte[] bArrD = c.d(this.a, this.b);
                c cVar = this.a;
                if (bArrD != null) {
                    boolean z = true;
                    boolean z2 = false;
                    if (c.c(cVar, bArrD)) {
                        SVGACache$Type sVGACache$Type = q29.a;
                        if (!q29.a(this.c).exists() || in7.f3035h) {
                            int i2 = 0;
                            synchronized (i2) {
                                if (!q29.a(this.c).exists()) {
                                    in7.f3035h = true;
                                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrD);
                                    try {
                                        c.e(this.a, byteArrayInputStream, this.c);
                                        in7.f3035h = false;
                                        Unit unit = Unit.a;
                                        byteArrayInputStream.close();
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            l8c.b(byteArrayInputStream, th);
                                            throw th2;
                                        }
                                    }
                                }
                                Unit unit2 = Unit.a;
                            }
                        }
                        c.a(this.d, this.a, this.c, this.e);
                    } else {
                        if (q29.a != SVGACache$Type.DEFAULT) {
                            z = false;
                        }
                        if (!z) {
                            c.e.execute(new s5(bArrD, 26, this, z2));
                        }
                        byte[] bArrB = c.b(this.a, bArrD);
                        if (bArrB != null) {
                            MovieEntity movieEntityDecode = MovieEntity.ADAPTER.decode(bArrB);
                            movieEntityDecode.getClass();
                            final d dVar = new d(movieEntityDecode, new File(this.c));
                            dVar.d(new Function0<Unit>() { // from class: com.opensource.svgaplayer.SVGAParser$decodeFromInputStream$1$$special$$inlined$let$lambda$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m497invoke() {
                                    a aVar = this;
                                    c cVar2 = aVar.a;
                                    c.h(dVar, aVar.d, aVar.e);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m497invoke();
                                    return Unit.a;
                                }
                            });
                        } else {
                            c.i(new Exception("inflate(bytes) cause exception"), this.d, this.e);
                        }
                    }
                } else {
                    c.i(new Exception("readAsBytes(inputStream) cause exception"), this.d, this.e);
                }
                if (this.f) {
                    this.b.close();
                }
                sb = new StringBuilder("================ decode ");
            } catch (Exception e) {
                c.i(e, this.d, this.e);
                if (this.f) {
                    this.b.close();
                }
                sb = new StringBuilder("================ decode ");
            }
            sb.append(this.e);
            sb.append(" from input stream end ================");
        } catch (Throwable th3) {
            if (this.f) {
                this.b.close();
            }
            StringBuilder sb2 = new StringBuilder("================ decode ");
            sb2.append(this.e);
            sb2.append(" from input stream end ================");
            throw th3;
        }
    }
}
