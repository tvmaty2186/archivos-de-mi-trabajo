package okhttp3;

import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import defpackage.abc;
import defpackage.aw0;
import defpackage.bt0;
import defpackage.cea;
import defpackage.fq9;
import defpackage.fx8;
import defpackage.hn8;
import defpackage.ho3;
import defpackage.in8;
import defpackage.l8c;
import defpackage.ou8;
import defpackage.qhc;
import defpackage.sa2;
import defpackage.um4;
import defpackage.vm4;
import defpackage.yh4;
import defpackage.ys0;
import defpackage.z61;
import defpackage.zh4;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.Util;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.platform.Platform;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a {
    public static final String k;
    public static final String l;
    public final vm4 a;
    public final zh4 b;
    public final String c;
    public final Protocol d;
    public final int e;
    public final String f;
    public final zh4 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f3817h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f3818i;
    public final long j;

    static {
        StringBuilder sb = new StringBuilder();
        Platform.Companion companion = Platform.INSTANCE;
        sb.append(companion.get().getPrefix());
        sb.append("-Sent-Millis");
        k = sb.toString();
        l = companion.get().getPrefix() + "-Received-Millis";
    }

    public a(fq9 fq9Var) throws IOException {
        vm4 vm4VarB;
        TlsVersion tlsVersionA;
        fq9Var.getClass();
        fq9 fq9Var2 = fq9Var;
        try {
            in8 in8Var = new in8(fq9Var);
            String utf8LineStrict = in8Var.readUtf8LineStrict(Long.MAX_VALUE);
            try {
                um4 um4Var = new um4();
                um4Var.e(null, utf8LineStrict);
                vm4VarB = um4Var.b();
            } catch (IllegalArgumentException unused) {
                vm4VarB = null;
            }
            if (vm4VarB == null) {
                IOException iOException = new IOException("Cache corruption for ".concat(utf8LineStrict));
                Platform.INSTANCE.get().log("cache corruption", 5, iOException);
                throw iOException;
            }
            this.a = vm4VarB;
            this.c = in8Var.readUtf8LineStrict(Long.MAX_VALUE);
            yh4 yh4Var = new yh4();
            int iM = qhc.M(in8Var);
            for (int i2 = 0; i2 < iM; i2++) {
                yh4Var.b(in8Var.readUtf8LineStrict(Long.MAX_VALUE));
            }
            this.b = yh4Var.e();
            StatusLine statusLine = StatusLine.INSTANCE.parse(in8Var.readUtf8LineStrict(Long.MAX_VALUE));
            this.d = statusLine.protocol;
            this.e = statusLine.code;
            this.f = statusLine.message;
            yh4 yh4Var2 = new yh4();
            int iM2 = qhc.M(in8Var);
            for (int i3 = 0; i3 < iM2; i3++) {
                yh4Var2.b(in8Var.readUtf8LineStrict(Long.MAX_VALUE));
            }
            String str = k;
            String strF = yh4Var2.f(str);
            String str2 = l;
            String strF2 = yh4Var2.f(str2);
            yh4Var2.g(str);
            yh4Var2.g(str2);
            this.f3818i = strF != null ? Long.parseLong(strF) : 0L;
            this.j = strF2 != null ? Long.parseLong(strF2) : 0L;
            this.g = yh4Var2.e();
            if (Intrinsics.b(this.a.a, "https")) {
                String utf8LineStrict2 = in8Var.readUtf8LineStrict(Long.MAX_VALUE);
                if (utf8LineStrict2.length() > 0) {
                    throw new IOException("expected \"\" but was \"" + utf8LineStrict2 + '\"');
                }
                z61 z61VarT = z61.b.t(in8Var.readUtf8LineStrict(Long.MAX_VALUE));
                List listA = a(in8Var);
                List listA2 = a(in8Var);
                if (in8Var.exhausted()) {
                    tlsVersionA = TlsVersion.SSL_3_0;
                } else {
                    cea ceaVar = TlsVersion.Companion;
                    String utf8LineStrict3 = in8Var.readUtf8LineStrict(Long.MAX_VALUE);
                    ceaVar.getClass();
                    tlsVersionA = cea.a(utf8LineStrict3);
                }
                tlsVersionA.getClass();
                listA.getClass();
                listA2.getClass();
                final List immutableList = Util.toImmutableList(listA);
                this.f3817h = new d(tlsVersionA, z61VarT, Util.toImmutableList(listA2), new Function0<List<? extends Certificate>>() { // from class: okhttp3.Handshake$Companion$get$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final List<Certificate> invoke() {
                        return immutableList;
                    }
                });
            } else {
                this.f3817h = null;
            }
            Unit unit = Unit.a;
            fq9Var2.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(fq9Var2, th);
                throw th2;
            }
        }
    }

    public static List a(in8 in8Var) throws IOException {
        int iM = qhc.M(in8Var);
        if (iM == -1) {
            return EmptyList.INSTANCE;
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
            ArrayList arrayList = new ArrayList(iM);
            int i2 = 0;
            for (int i3 = 0; i3 < iM; i3++) {
                String utf8LineStrict = in8Var.readUtf8LineStrict(Long.MAX_VALUE);
                bt0 bt0Var = new bt0();
                ByteString.Companion.getClass();
                ByteString byteStringA = aw0.a(utf8LineStrict);
                if (byteStringA == null) {
                    throw new IOException("Corrupt certificate in cache entry");
                }
                bt0Var.h0(byteStringA);
                arrayList.add(certificateFactory.generateCertificate(new ys0(bt0Var, i2)));
            }
            return arrayList;
        } catch (CertificateException e) {
            ho3.h(e.getMessage());
            return null;
        }
    }

    public static void b(hn8 hn8Var, List list) throws IOException {
        try {
            hn8Var.writeDecimalLong(list.size());
            hn8Var.writeByte(10);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                byte[] encoded = ((Certificate) it.next()).getEncoded();
                aw0 aw0Var = ByteString.Companion;
                encoded.getClass();
                aw0Var.getClass();
                hn8Var.writeUtf8(aw0.d(encoded, 0, -1234567890).base64());
                hn8Var.writeByte(10);
            }
        } catch (CertificateEncodingException e) {
            ho3.h(e.getMessage());
        }
    }

    public final void c(DiskLruCache.Editor editor) {
        vm4 vm4Var = this.a;
        d dVar = this.f3817h;
        zh4 zh4Var = this.g;
        zh4 zh4Var2 = this.b;
        hn8 hn8VarC = sa2.c(editor.newSink(0));
        try {
            hn8VarC.writeUtf8(vm4Var.f4393i);
            hn8VarC.writeByte(10);
            hn8VarC.writeUtf8(this.c);
            hn8VarC.writeByte(10);
            hn8VarC.writeDecimalLong(zh4Var2.size());
            hn8VarC.writeByte(10);
            int size = zh4Var2.size();
            for (int i2 = 0; i2 < size; i2++) {
                hn8VarC.writeUtf8(zh4Var2.e(i2));
                hn8VarC.writeUtf8(": ");
                hn8VarC.writeUtf8(zh4Var2.l(i2));
                hn8VarC.writeByte(10);
            }
            hn8VarC.writeUtf8(new StatusLine(this.d, this.e, this.f).toString());
            hn8VarC.writeByte(10);
            hn8VarC.writeDecimalLong(zh4Var.size() + 2);
            hn8VarC.writeByte(10);
            int size2 = zh4Var.size();
            for (int i3 = 0; i3 < size2; i3++) {
                hn8VarC.writeUtf8(zh4Var.e(i3));
                hn8VarC.writeUtf8(": ");
                hn8VarC.writeUtf8(zh4Var.l(i3));
                hn8VarC.writeByte(10);
            }
            hn8VarC.writeUtf8(k);
            hn8VarC.writeUtf8(": ");
            hn8VarC.writeDecimalLong(this.f3818i);
            hn8VarC.writeByte(10);
            hn8VarC.writeUtf8(l);
            hn8VarC.writeUtf8(": ");
            hn8VarC.writeDecimalLong(this.j);
            hn8VarC.writeByte(10);
            if (Intrinsics.b(vm4Var.a, "https")) {
                hn8VarC.writeByte(10);
                dVar.getClass();
                hn8VarC.writeUtf8(dVar.b.a);
                hn8VarC.writeByte(10);
                b(hn8VarC, dVar.c());
                b(hn8VarC, dVar.c);
                hn8VarC.writeUtf8(dVar.a.javaName());
                hn8VarC.writeByte(10);
            }
            Unit unit = Unit.a;
            hn8VarC.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(hn8VarC, th);
                throw th2;
            }
        }
    }

    public a(fx8 fx8Var) {
        zh4 zh4Var;
        ou8 ou8Var = fx8Var.a;
        this.a = ou8Var.a;
        fx8 fx8Var2 = fx8Var.f2806h;
        fx8Var2.getClass();
        zh4 zh4Var2 = fx8Var2.a.c;
        zh4 zh4Var3 = fx8Var.f;
        Set setD0 = qhc.d0(zh4Var3);
        if (setD0.isEmpty()) {
            zh4Var = Util.EMPTY_HEADERS;
        } else {
            ArrayList arrayList = new ArrayList(20);
            int size = zh4Var2.size();
            for (int i2 = 0; i2 < size; i2++) {
                String strE = zh4Var2.e(i2);
                if (setD0.contains(strE)) {
                    String strL = zh4Var2.l(i2);
                    strE.getClass();
                    strL.getClass();
                    abc.p(strE);
                    abc.s(strL, strE);
                    arrayList.add(strE);
                    arrayList.add(StringsKt.x0(strL).toString());
                }
            }
            zh4Var = new zh4((String[]) arrayList.toArray(new String[0]));
        }
        this.b = zh4Var;
        this.c = ou8Var.b;
        this.d = fx8Var.b;
        this.e = fx8Var.d;
        this.f = fx8Var.c;
        this.g = zh4Var3;
        this.f3817h = fx8Var.e;
        this.f3818i = fx8Var.k;
        this.j = fx8Var.l;
    }
}
