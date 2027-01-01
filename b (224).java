package com.opensource.svgaplayer;

import com.opensource.svgaplayer.proto.MovieEntity;
import defpackage.l8c;
import defpackage.q29;
import defpackage.w29;
import java.io.File;
import java.io.FileInputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b implements Runnable {
    public final /* synthetic */ c a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ w29 d;

    public b(w29 w29Var, c cVar, String str, String str2) {
        this.a = cVar;
        this.b = str;
        this.c = str2;
        this.d = w29Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb;
        String str = this.c;
        w29 w29Var = this.d;
        c cVar = this.a;
        String str2 = this.b;
        try {
            try {
                StringBuilder sb2 = new StringBuilder("================ decode ");
                sb2.append(str2);
                sb2.append(" from svga cachel file to entity ================");
                FileInputStream fileInputStream = new FileInputStream(q29.c(str));
                try {
                    byte[] bArrD = c.d(cVar, fileInputStream);
                    if (bArrD == null) {
                        c.i(new Exception("readAsBytes(inputStream) cause exception"), w29Var, str2);
                    } else if (c.c(cVar, bArrD)) {
                        c.a(w29Var, cVar, str, str2);
                    } else {
                        byte[] bArrB = c.b(cVar, bArrD);
                        if (bArrB != null) {
                            MovieEntity movieEntityDecode = MovieEntity.ADAPTER.decode(bArrB);
                            movieEntityDecode.getClass();
                            final d dVar = new d(movieEntityDecode, new File(str));
                            dVar.d(new Function0<Unit>() { // from class: com.opensource.svgaplayer.SVGAParser$decodeFromSVGAFileCacheKey$1$$special$$inlined$use$lambda$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m498invoke() {
                                    b bVar = this;
                                    c cVar2 = bVar.a;
                                    c.h(dVar, bVar.d, bVar.b);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m498invoke();
                                    return Unit.a;
                                }
                            });
                        } else {
                            c.i(new Exception("inflate(bytes) cause exception"), w29Var, str2);
                        }
                    }
                    Unit unit = Unit.a;
                    fileInputStream.close();
                    sb = new StringBuilder("================ decode ");
                    sb.append(str2);
                    sb.append(" from svga cachel file to entity end ================");
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(fileInputStream, th);
                        throw th2;
                    }
                }
            } catch (Exception e) {
                c.i(e, w29Var, str2);
                sb = new StringBuilder("================ decode ");
            }
        } catch (Throwable th3) {
            StringBuilder sb3 = new StringBuilder("================ decode ");
            sb3.append(str2);
            sb3.append(" from svga cachel file to entity end ================");
            throw th3;
        }
    }
}
