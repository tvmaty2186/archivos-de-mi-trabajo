package retrofit2;

import com.applovin.shadow.okhttp3.HttpUrl;
import com.explorestack.protobuf.openrtb.LossReason;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bt0;
import defpackage.cg6;
import defpackage.gha;
import defpackage.jl5;
import defpackage.kt0;
import defpackage.kx3;
import defpackage.l2c;
import defpackage.lx3;
import defpackage.mu8;
import defpackage.sq6;
import defpackage.tq6;
import defpackage.tu8;
import defpackage.um4;
import defpackage.uq6;
import defpackage.vm4;
import defpackage.xj6;
import defpackage.xz8;
import defpackage.yh4;
import defpackage.zg0;
import defpackage.zh4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
final class RequestBuilder {
    private static final String PATH_SEGMENT_ALWAYS_ENCODE_SET = " \"<>^`{}|\\?#";
    private final vm4 baseUrl;
    private tu8 body;
    private cg6 contentType;
    private kx3 formBuilder;
    private final boolean hasBody;
    private final yh4 headersBuilder;
    private final String method;
    private sq6 multipartBuilder;
    private String relativeUrl;
    private final mu8 requestBuilder = new mu8();
    private um4 urlBuilder;
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final Pattern PATH_TRAVERSAL = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes9.dex */
    public static class ContentTypeOverridingRequestBody extends tu8 {
        private final cg6 contentType;
        private final tu8 delegate;

        public ContentTypeOverridingRequestBody(tu8 tu8Var, cg6 cg6Var) {
            this.delegate = tu8Var;
            this.contentType = cg6Var;
        }

        @Override // defpackage.tu8
        public long contentLength() throws IOException {
            return this.delegate.contentLength();
        }

        @Override // defpackage.tu8
        public cg6 contentType() {
            return this.contentType;
        }

        @Override // defpackage.tu8
        public void writeTo(kt0 kt0Var) throws IOException {
            this.delegate.writeTo(kt0Var);
        }
    }

    public RequestBuilder(String str, vm4 vm4Var, String str2, zh4 zh4Var, cg6 cg6Var, boolean z, boolean z2, boolean z3) {
        this.method = str;
        this.baseUrl = vm4Var;
        this.relativeUrl = str2;
        this.contentType = cg6Var;
        this.hasBody = z;
        if (zh4Var != null) {
            this.headersBuilder = zh4Var.i();
        } else {
            this.headersBuilder = new yh4();
        }
        if (z2) {
            this.formBuilder = new kx3();
        } else if (z3) {
            sq6 sq6Var = new sq6();
            this.multipartBuilder = sq6Var;
            sq6Var.d(uq6.f4312h);
        }
    }

    private static void canonicalizeForPath(bt0 bt0Var, String str, int i2, int i3, boolean z) {
        bt0 bt0Var2 = null;
        while (i2 < i3) {
            int iCodePointAt = str.codePointAt(i2);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt < 32 || iCodePointAt >= 127 || PATH_SEGMENT_ALWAYS_ENCODE_SET.indexOf(iCodePointAt) != -1 || (!z && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    if (bt0Var2 == null) {
                        bt0Var2 = new bt0();
                    }
                    bt0Var2.D0(iCodePointAt);
                    while (!bt0Var2.exhausted()) {
                        byte b = bt0Var2.readByte();
                        bt0Var.m0(37);
                        char[] cArr = HEX_DIGITS;
                        bt0Var.m0(cArr[((b & 255) >> 4) & 15]);
                        bt0Var.m0(cArr[b & 15]);
                    }
                } else {
                    bt0Var.D0(iCodePointAt);
                }
            }
            i2 += Character.charCount(iCodePointAt);
        }
    }

    public void addFormField(String str, String str2, boolean z) {
        kx3 kx3Var = this.formBuilder;
        if (z) {
            kx3Var.getClass();
            str.getClass();
            str2.getClass();
            kx3Var.a.add(xj6.e(str, 0, HttpUrl.FORM_ENCODE_SET, 0, 83, true));
            kx3Var.b.add(xj6.e(str2, 0, HttpUrl.FORM_ENCODE_SET, 0, 83, true));
            return;
        }
        kx3Var.getClass();
        str.getClass();
        str2.getClass();
        kx3Var.a.add(xj6.e(str, 0, HttpUrl.FORM_ENCODE_SET, 0, 91, false));
        kx3Var.b.add(xj6.e(str2, 0, HttpUrl.FORM_ENCODE_SET, 0, 91, false));
    }

    public void addHeader(String str, String str2) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            this.headersBuilder.a(str, str2);
            return;
        }
        try {
            Pattern pattern = cg6.e;
            this.contentType = xz8.E(str2);
        } catch (IllegalArgumentException e) {
            l2c.l(jl5.h("Malformed content type: ", str2), e);
        }
    }

    public void addHeaders(zh4 zh4Var) {
        yh4 yh4Var = this.headersBuilder;
        yh4Var.getClass();
        zh4Var.getClass();
        int size = zh4Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            yh4Var.c(zh4Var.e(i2), zh4Var.l(i2));
        }
    }

    public void addPart(zh4 zh4Var, tu8 tu8Var) {
        this.multipartBuilder.a(zh4Var, tu8Var);
    }

    public void addPathParam(String str, String str2, boolean z) {
        if (this.relativeUrl == null) {
            l2c.o();
            return;
        }
        String strCanonicalizeForPath = canonicalizeForPath(str2, z);
        String strReplace = this.relativeUrl.replace("{" + str + "}", strCanonicalizeForPath);
        if (PATH_TRAVERSAL.matcher(strReplace).matches()) {
            zg0.p(jl5.h("@Path parameters shouldn't perform path traversal ('.' or '..'): ", str2));
        } else {
            this.relativeUrl = strReplace;
        }
    }

    public void addQueryParam(String str, String str2, boolean z) {
        um4 um4Var;
        String str3 = this.relativeUrl;
        if (str3 != null) {
            vm4 vm4Var = this.baseUrl;
            vm4Var.getClass();
            try {
                um4Var = new um4();
                um4Var.e(vm4Var, str3);
            } catch (IllegalArgumentException unused) {
                um4Var = null;
            }
            this.urlBuilder = um4Var;
            if (um4Var == null) {
                StringBuilder sb = new StringBuilder("Malformed URL. Base: ");
                sb.append(this.baseUrl);
                gha.p(sb, ", Relative: ", this.relativeUrl);
                return;
            }
            this.relativeUrl = null;
        }
        um4 um4Var2 = this.urlBuilder;
        if (z) {
            um4Var2.getClass();
            str.getClass();
            if (um4Var2.g == null) {
                um4Var2.g = new ArrayList();
            }
            ArrayList arrayList = um4Var2.g;
            arrayList.getClass();
            arrayList.add(xj6.e(str, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, 0, LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE, true));
            ArrayList arrayList2 = um4Var2.g;
            arrayList2.getClass();
            arrayList2.add(str2 != null ? xj6.e(str2, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, 0, LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE, true) : null);
            return;
        }
        um4Var2.getClass();
        str.getClass();
        if (um4Var2.g == null) {
            um4Var2.g = new ArrayList();
        }
        ArrayList arrayList3 = um4Var2.g;
        arrayList3.getClass();
        arrayList3.add(xj6.e(str, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, 0, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, false));
        ArrayList arrayList4 = um4Var2.g;
        arrayList4.getClass();
        arrayList4.add(str2 != null ? xj6.e(str2, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, 0, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, false) : null);
    }

    public <T> void addTag(Class<T> cls, T t) {
        this.requestBuilder.g(cls, t);
    }

    public mu8 get() {
        vm4 vm4VarK;
        um4 um4Var = this.urlBuilder;
        if (um4Var != null) {
            vm4VarK = um4Var.b();
        } else {
            vm4VarK = this.baseUrl.k(this.relativeUrl);
            if (vm4VarK == null) {
                StringBuilder sb = new StringBuilder("Malformed URL. Base: ");
                sb.append(this.baseUrl);
                gha.p(sb, ", Relative: ", this.relativeUrl);
                return null;
            }
        }
        tu8 contentTypeOverridingRequestBody = this.body;
        if (contentTypeOverridingRequestBody == null) {
            kx3 kx3Var = this.formBuilder;
            if (kx3Var != null) {
                contentTypeOverridingRequestBody = new lx3(kx3Var.a, kx3Var.b);
            } else {
                sq6 sq6Var = this.multipartBuilder;
                if (sq6Var != null) {
                    contentTypeOverridingRequestBody = sq6Var.c();
                } else if (this.hasBody) {
                    contentTypeOverridingRequestBody = tu8.create((cg6) null, new byte[0]);
                }
            }
        }
        cg6 cg6Var = this.contentType;
        if (cg6Var != null) {
            if (contentTypeOverridingRequestBody != null) {
                contentTypeOverridingRequestBody = new ContentTypeOverridingRequestBody(contentTypeOverridingRequestBody, cg6Var);
            } else {
                this.headersBuilder.a("Content-Type", cg6Var.a);
            }
        }
        mu8 mu8Var = this.requestBuilder;
        mu8Var.getClass();
        mu8Var.a = vm4VarK;
        mu8Var.c = this.headersBuilder.e().i();
        mu8Var.f(contentTypeOverridingRequestBody, this.method);
        return mu8Var;
    }

    public void setBody(tu8 tu8Var) {
        this.body = tu8Var;
    }

    public void setRelativeUrl(Object obj) {
        this.relativeUrl = obj.toString();
    }

    public void addPart(tq6 tq6Var) {
        this.multipartBuilder.b(tq6Var);
    }

    private static String canonicalizeForPath(String str, boolean z) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt < 127 && PATH_SEGMENT_ALWAYS_ENCODE_SET.indexOf(iCodePointAt) == -1 && (z || (iCodePointAt != 47 && iCodePointAt != 37))) {
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                bt0 bt0Var = new bt0();
                bt0Var.B0(0, iCharCount, str);
                canonicalizeForPath(bt0Var, str, iCharCount, length, z);
                return bt0Var.readUtf8();
            }
        }
        return str;
    }
}
