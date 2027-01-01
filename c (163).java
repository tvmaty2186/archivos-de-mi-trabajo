package com.opensource.svgaplayer;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.opensource.svgaplayer.proto.MovieEntity;
import defpackage.gi5;
import defpackage.ky0;
import defpackage.l8c;
import defpackage.mk3;
import defpackage.ns4;
import defpackage.q29;
import defpackage.t01;
import defpackage.v29;
import defpackage.w29;
import defpackage.x29;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.Inflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c {
    public static final AtomicInteger c = new AtomicInteger(0);
    public static final c d = new c(null);
    public static final ExecutorService e = Executors.newCachedThreadPool(v29.b);
    public Context a;
    public final mk3 b;

    public c(Context context) {
        this.a = context != null ? context.getApplicationContext() : null;
        SVGACache$Type sVGACache$Type = q29.a;
        q29.f(context, SVGACache$Type.DEFAULT);
        this.b = new mk3(16);
    }

    public static final void a(w29 w29Var, c cVar, String str, String str2) {
        if (cVar.a == null) {
            return;
        }
        try {
            File fileA = q29.a(str);
            File file = new File(fileA, "movie.binary");
            if (!file.isFile()) {
                file = null;
            }
            if (file != null) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        MovieEntity movieEntityDecode = MovieEntity.ADAPTER.decode(fileInputStream);
                        movieEntityDecode.getClass();
                        h(new d(movieEntityDecode, fileA), w29Var, str2);
                        Unit unit = Unit.a;
                        fileInputStream.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            l8c.b(fileInputStream, th);
                            throw th2;
                        }
                    }
                } catch (Exception e2) {
                    fileA.delete();
                    file.delete();
                    throw e2;
                }
            }
            File file2 = new File(fileA, "movie.spec");
            File file3 = file2.isFile() ? file2 : null;
            if (file3 != null) {
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(file3);
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            byte[] bArr = new byte[VttCssStyle.STYLE_HAS_SHADOW_WIDTH];
                            while (true) {
                                int i2 = fileInputStream2.read(bArr, 0, VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
                                if (i2 == -1) {
                                    h(new d(fileA, new JSONObject(byteArrayOutputStream.toString())), w29Var, str2);
                                    Unit unit2 = Unit.a;
                                    byteArrayOutputStream.close();
                                    fileInputStream2.close();
                                    return;
                                }
                                byteArrayOutputStream.write(bArr, 0, i2);
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    l8c.b(fileInputStream2, th);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                l8c.b(byteArrayOutputStream, th4);
                                throw th5;
                            }
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                } catch (Exception e3) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str2);
                    sb.append(" movie.spec change to entity fail");
                    fileA.delete();
                    file3.delete();
                    throw e3;
                }
            }
        } catch (Exception e4) {
            i(e4, w29Var, str2);
        }
    }

    public static final byte[] b(c cVar, byte[] bArr) throws IOException {
        Inflater inflater = new Inflater();
        inflater.setInput(bArr, 0, bArr.length);
        byte[] bArr2 = new byte[VttCssStyle.STYLE_HAS_SHADOW_WIDTH];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                int iInflate = inflater.inflate(bArr2, 0, VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
                if (iInflate <= 0) {
                    inflater.end();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr2, 0, iInflate);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(byteArrayOutputStream, th);
                    throw th2;
                }
            }
        }
    }

    public static final boolean c(c cVar, byte[] bArr) {
        return bArr.length > 4 && bArr[0] == 80 && bArr[1] == 75 && bArr[2] == 3 && bArr[3] == 4;
    }

    public static final byte[] d(c cVar, InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[VttCssStyle.STYLE_HAS_SHADOW_WIDTH];
            while (true) {
                int i2 = inputStream.read(bArr, 0, VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
                if (i2 <= 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(byteArrayOutputStream, th);
                throw th2;
            }
        }
    }

    public static final void e(c cVar, ByteArrayInputStream byteArrayInputStream, String str) throws Exception {
        File fileA = q29.a(str);
        fileA.mkdirs();
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(byteArrayInputStream);
            try {
                ZipInputStream zipInputStream = new ZipInputStream(bufferedInputStream);
                while (true) {
                    try {
                        ZipEntry nextEntry = zipInputStream.getNextEntry();
                        if (nextEntry == null) {
                            Unit unit = Unit.a;
                            zipInputStream.close();
                            bufferedInputStream.close();
                            return;
                        }
                        String name = nextEntry.getName();
                        name.getClass();
                        if (!StringsKt.M(name, "../", false)) {
                            String name2 = nextEntry.getName();
                            name2.getClass();
                            if (!StringsKt.M(name2, "/", false)) {
                                File file = new File(fileA, nextEntry.getName());
                                String absolutePath = fileA.getAbsolutePath();
                                absolutePath.getClass();
                                String canonicalPath = new File(absolutePath).getCanonicalPath();
                                String canonicalPath2 = file.getCanonicalPath();
                                canonicalPath2.getClass();
                                canonicalPath.getClass();
                                if (!kotlin.text.d.y(canonicalPath2, canonicalPath, false)) {
                                    throw new IOException("Found Zip Path Traversal Vulnerability with ".concat(canonicalPath));
                                }
                                FileOutputStream fileOutputStream = new FileOutputStream(file);
                                try {
                                    byte[] bArr = new byte[VttCssStyle.STYLE_HAS_SHADOW_WIDTH];
                                    while (true) {
                                        int i2 = zipInputStream.read(bArr);
                                        if (i2 <= 0) {
                                            break;
                                        } else {
                                            fileOutputStream.write(bArr, 0, i2);
                                        }
                                    }
                                    Unit unit2 = Unit.a;
                                    fileOutputStream.close();
                                    zipInputStream.closeEntry();
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        l8c.b(fileOutputStream, th);
                                        throw th2;
                                    }
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            l8c.b(zipInputStream, th3);
                            throw th4;
                        }
                    }
                    try {
                        throw th;
                    } catch (Throwable th5) {
                        l8c.b(bufferedInputStream, th);
                        throw th5;
                    }
                }
            } catch (Throwable th6) {
                throw th6;
            }
        } catch (Exception e2) {
            SVGACache$Type sVGACache$Type = q29.a;
            String absolutePath2 = fileA.getAbsolutePath();
            absolutePath2.getClass();
            q29.d(absolutePath2);
            fileA.delete();
            throw e2;
        }
    }

    public static void h(d dVar, w29 w29Var, String str) {
        new Handler(Looper.getMainLooper()).post(new ky0(str, 12, w29Var, dVar));
    }

    public static void i(Exception exc, w29 w29Var, String str) {
        exc.printStackTrace();
        StringBuilder sb = new StringBuilder("================ ");
        sb.append(str);
        sb.append(" parser error ================");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" parse error");
        new Handler(Looper.getMainLooper()).post(new gi5(w29Var, 22));
    }

    public final void f(InputStream inputStream, String str, w29 w29Var, boolean z, String str2) {
        str.getClass();
        if (this.a == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("================ decode ");
        sb.append(str2);
        sb.append(" from input stream ================");
        e.execute(new a(this, inputStream, str, w29Var, str2, z));
    }

    public final Function0 g(final URL url, final w29 w29Var) {
        if (this.a == null) {
            return null;
        }
        final String string = url.toString();
        string.getClass();
        StringBuilder sb = new StringBuilder("================ decode from url: ");
        sb.append(string);
        sb.append(" ================");
        SVGACache$Type sVGACache$Type = q29.a;
        String string2 = url.toString();
        string2.getClass();
        final String strB = q29.b(string2);
        boolean zExists = (q29.a == SVGACache$Type.DEFAULT ? q29.a(strB) : q29.c(strB)).exists();
        ExecutorService executorService = e;
        if (zExists) {
            executorService.execute(new t01(6, this, strB, w29Var, string, false));
            return null;
        }
        final x29 x29Var = null;
        Function1<InputStream, Unit> function1 = new Function1<InputStream, Unit>(strB, w29Var, x29Var, string) { // from class: com.opensource.svgaplayer.SVGAParser$decodeFromURL$2
            final /* synthetic */ String $cacheKey;
            final /* synthetic */ w29 $callback;
            final /* synthetic */ x29 $playCallback;
            final /* synthetic */ String $urlPath;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.$urlPath = string;
            }

            public final void invoke(@NotNull InputStream inputStream) {
                inputStream.getClass();
                this.this$0.f(inputStream, this.$cacheKey, this.$callback, false, this.$urlPath);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((InputStream) obj);
                return Unit.a;
            }
        };
        Function1<Exception, Unit> function2 = new Function1<Exception, Unit>() { // from class: com.opensource.svgaplayer.SVGAParser$decodeFromURL$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull Exception exc) {
                exc.getClass();
                StringBuilder sb2 = new StringBuilder("================ svga file: ");
                sb2.append(url);
                sb2.append(" download fail ================");
                c cVar = this.this$0;
                w29 w29Var2 = w29Var;
                String str = string;
                AtomicInteger atomicInteger = c.c;
                cVar.getClass();
                c.i(exc, w29Var2, str);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Exception) obj);
                return Unit.a;
            }
        };
        mk3 mk3Var = this.b;
        mk3Var.getClass();
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = false;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.opensource.svgaplayer.SVGAParser$FileDownloader$resume$cancelBlock$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m496invoke();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m496invoke() {
                ref$BooleanRef.element = true;
            }
        };
        executorService.execute(new ns4(mk3Var, url, ref$BooleanRef, function1, function2, 2));
        return function0;
    }
}
