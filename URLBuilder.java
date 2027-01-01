package io.ktor.http;

import defpackage.at0;
import defpackage.dd1;
import defpackage.dv9;
import defpackage.gha;
import defpackage.op0;
import io.ktor.utils.io.charsets.EncodingKt;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/URLBuilder;", "", "Companion", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class URLBuilder {
    public static final Url k;
    public String a;
    public boolean b;
    public int c;
    public URLProtocol d;
    public String e;
    public String f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f3303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ParametersBuilder f3304i;
    public UrlDecodedParametersBuilder j;

    static {
        new Companion(0);
        k = URLUtilsKt.a("http://localhost");
    }

    public URLBuilder(int i2) throws CharacterCodingException {
        EmptyList<String> emptyList = EmptyList.INSTANCE;
        Parameters.b.getClass();
        EmptyParameters emptyParameters = Parameters.Companion.b;
        emptyList.getClass();
        emptyParameters.getClass();
        this.a = "";
        this.b = false;
        this.c = 0;
        this.d = null;
        this.e = null;
        this.f = null;
        Set set = CodecsKt.a;
        Charset charset = Charsets.UTF_8;
        charset.getClass();
        StringBuilder sb = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        charsetEncoderNewEncoder.getClass();
        int length = "".length();
        at0 at0Var = new at0();
        EncodingKt.b(charsetEncoderNewEncoder, at0Var, "", 0, length);
        CodecsKt.f(at0Var, new op0(sb, 7));
        this.g = sb.toString();
        ArrayList arrayList = new ArrayList(dd1.o(emptyList, 10));
        for (String str : emptyList) {
            str.getClass();
            StringBuilder sb2 = new StringBuilder();
            Charset charset2 = Charsets.UTF_8;
            int i3 = 0;
            while (i3 < str.length()) {
                char cCharAt = str.charAt(i3);
                if (CodecsKt.b.contains(Character.valueOf(cCharAt)) || CodecsKt.d.contains(Character.valueOf(cCharAt))) {
                    sb2.append(cCharAt);
                    i3++;
                } else {
                    int i4 = (55296 > cCharAt || cCharAt >= 57344) ? 1 : 2;
                    CharsetEncoder charsetEncoderNewEncoder2 = charset2.newEncoder();
                    charsetEncoderNewEncoder2.getClass();
                    int i5 = i4 + i3;
                    at0 at0Var2 = new at0();
                    EncodingKt.b(charsetEncoderNewEncoder2, at0Var2, str, i3, i5);
                    while (!at0Var2.exhausted()) {
                        while (!at0Var2.exhausted()) {
                            sb2.append(CodecsKt.g(at0Var2.readByte()));
                            Unit unit = Unit.a;
                        }
                    }
                    i3 = i5;
                }
            }
            arrayList.add(sb2.toString());
        }
        this.f3303h = arrayList;
        ParametersBuilderImpl parametersBuilderImplA = ParametersKt.a();
        for (String str2 : emptyParameters.names()) {
            List listA = emptyParameters.a(str2);
            listA = listA == null ? EmptyList.INSTANCE : listA;
            String strE = CodecsKt.e(str2, false);
            List<String> list = listA;
            ArrayList arrayList2 = new ArrayList(dd1.o(list, 10));
            for (String str3 : list) {
                str3.getClass();
                arrayList2.add(CodecsKt.e(str3, true));
            }
            parametersBuilderImplA.c(arrayList2, strE);
        }
        this.f3304i = parametersBuilderImplA;
        this.j = new UrlDecodedParametersBuilder(parametersBuilderImplA);
    }

    public final void a() {
        if (this.a.length() <= 0 && !Intrinsics.b(c().getName(), "file")) {
            Url url = k;
            this.a = url.getHost();
            if (this.d == null) {
                this.d = url.getProtocolOrNull();
            }
            if (this.c == 0) {
                e(url.getSpecifiedPort());
            }
        }
    }

    public final Url b() {
        a();
        URLProtocol uRLProtocol = this.d;
        String str = this.a;
        int i2 = this.c;
        List list = this.f3303h;
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.c((String) it.next()));
        }
        Parameters parametersA = UrlDecodedParametersBuilderKt.a(this.j.a);
        String strD = CodecsKt.d(0, 0, 15, this.g);
        String str2 = this.e;
        String strC = str2 != null ? CodecsKt.c(str2) : null;
        String str3 = this.f;
        String strC2 = str3 != null ? CodecsKt.c(str3) : null;
        boolean z = this.b;
        a();
        StringBuilder sb = new StringBuilder(256);
        URLBuilderKt.a(this, sb);
        return new Url(uRLProtocol, str, i2, arrayList, parametersA, strD, strC, strC2, z, sb.toString());
    }

    public final URLProtocol c() {
        URLProtocol uRLProtocol = this.d;
        if (uRLProtocol != null) {
            return uRLProtocol;
        }
        URLProtocol.INSTANCE.getClass();
        return URLProtocol.HTTP;
    }

    public final void d(List list) {
        list.getClass();
        this.f3303h = list;
    }

    public final void e(int i2) {
        if (i2 < 0 || i2 >= 65536) {
            gha.i(dv9.h("Port must be between 0 and 65535, or 0 if not set. Provided: ", i2));
        } else {
            this.c = i2;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(256);
        URLBuilderKt.a(this, sb);
        return sb.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lio/ktor/http/URLBuilder$Companion;", "", "<init>", "()V", "Lio/ktor/http/Url;", "originUrl", "Lio/ktor/http/Url;", "", "INITIAL_CAPACITY", "I", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }

    public URLBuilder() {
        this(0);
    }
}
