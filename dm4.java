package defpackage;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.google.api.client.util.GenericData$Flags;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class dm4 extends c74 {

    @ml5(ApmOkHttpEventUploader.HEADER_ACCEPT)
    private List<String> accept;

    @ml5("Accept-Encoding")
    private List<String> acceptEncoding;

    @ml5("Age")
    private List<Long> age;

    @ml5("WWW-Authenticate")
    private List<String> authenticate;

    @ml5("Authorization")
    private List<String> authorization;

    @ml5(HttpHeaders.CACHE_CONTROL)
    private List<String> cacheControl;

    @ml5(HttpHeaders.CONTENT_ENCODING)
    private List<String> contentEncoding;

    @ml5(HttpHeaders.CONTENT_LENGTH)
    private List<Long> contentLength;

    @ml5(HttpHeaders.CONTENT_MD5)
    private List<String> contentMD5;

    @ml5("Content-Range")
    private List<String> contentRange;

    @ml5("Content-Type")
    private List<String> contentType;

    @ml5("Cookie")
    private List<String> cookie;

    @ml5(HttpHeaders.DATE)
    private List<String> date;

    @ml5("ETag")
    private List<String> etag;

    @ml5(HttpHeaders.EXPIRES)
    private List<String> expires;

    @ml5("If-Match")
    private List<String> ifMatch;

    @ml5("If-Modified-Since")
    private List<String> ifModifiedSince;

    @ml5("If-None-Match")
    private List<String> ifNoneMatch;

    @ml5("If-Range")
    private List<String> ifRange;

    @ml5("If-Unmodified-Since")
    private List<String> ifUnmodifiedSince;

    @ml5(HttpHeaders.LAST_MODIFIED)
    private List<String> lastModified;

    @ml5(HttpHeaders.LOCATION)
    private List<String> location;

    @ml5("MIME-Version")
    private List<String> mimeVersion;

    @ml5("Range")
    private List<String> range;

    @ml5(CommonGatewayClient.HEADER_RETRY_AFTER)
    private List<String> retryAfter;

    @ml5("User-Agent")
    private List<String> userAgent;

    @ml5("Warning")
    private List<String> warning;

    public dm4() {
        super(EnumSet.of(GenericData$Flags.IGNORE_CASE));
        this.acceptEncoding = new ArrayList(Collections.singleton("gzip"));
    }

    public static void a(Logger logger, StringBuilder sb, StringBuilder sb2, q53 q53Var, String str, Object obj) {
        if (obj == null || m02.c(obj)) {
            return;
        }
        String string = obj instanceof Enum ? yk3.b((Enum) obj).d : obj.toString();
        String str2 = (("Authorization".equalsIgnoreCase(str) || "Cookie".equalsIgnoreCase(str)) && (logger == null || !logger.isLoggable(Level.ALL))) ? "<Not Logged>" : string;
        if (sb != null) {
            js1.s(sb, str, ": ", str2);
            sb.append(wy9.a);
        }
        if (sb2 != null) {
            dv9.x(sb2, " -H '", str, ": ", str2);
            sb2.append("'");
        }
        ((HttpURLConnection) q53Var.e).addRequestProperty(str, string);
    }

    public static ArrayList d(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return arrayList;
    }

    public final void b(rha rhaVar, StringBuilder sb) {
        clear();
        List listAsList = Arrays.asList(dm4.class);
        a81 a81VarB = a81.b(dm4.class, true);
        mna mnaVar = new mna(this);
        ArrayList arrayList = (ArrayList) rhaVar.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            String str = (String) arrayList.get(i2);
            String str2 = (String) ((ArrayList) rhaVar.c).get(i2);
            if (sb != null) {
                sb.append(str + ": " + str2);
                sb.append(wy9.a);
            }
            yk3 yk3VarA = a81VarB.a(str);
            if (yk3VarA != null) {
                Field field = yk3VarA.b;
                Type typeJ = m02.j(listAsList, field.getGenericType());
                if (tv.G(typeJ)) {
                    Class clsB = tv.B(listAsList, tv.s(typeJ));
                    mnaVar.F(field, clsB, m02.i(m02.j(listAsList, clsB), str2));
                } else if (tv.H(tv.B(listAsList, typeJ), Iterable.class)) {
                    Collection collectionF = (Collection) yk3.a(field, this);
                    if (collectionF == null) {
                        collectionF = m02.f(typeJ);
                        yk3VarA.e(this, collectionF);
                    }
                    collectionF.add(m02.i(m02.j(listAsList, typeJ == Object.class ? null : tv.r(typeJ, Iterable.class, 0)), str2));
                } else {
                    yk3VarA.e(this, m02.i(m02.j(listAsList, typeJ), str2));
                }
            } else {
                ArrayList arrayList2 = (ArrayList) get(str);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    super.set(str, arrayList2);
                }
                arrayList2.add(str2);
            }
        }
        mnaVar.O();
    }

    public final Long c() {
        List<Long> list = this.age;
        return list == null ? null : list.get(0);
    }

    @Override // defpackage.c74, java.util.AbstractMap
    public final c74 clone() {
        return (dm4) super.clone();
    }

    public final List e() {
        return this.authenticate;
    }

    public final List f() {
        return this.authorization;
    }

    public final String getContentType() {
        List<String> list = this.contentType;
        return list == null ? null : list.get(0);
    }

    public final String i() {
        List<String> list = this.cacheControl;
        return list == null ? null : list.get(0);
    }

    public final String j() {
        List<String> list = this.location;
        return list == null ? null : list.get(0);
    }

    public final String k() {
        List<String> list = this.userAgent;
        return list == null ? null : list.get(0);
    }

    public final void l(String str, String str2) {
        super.set(str, str2);
    }

    public final void m(String str) {
        this.authorization = d(str);
    }

    public final void n() {
        this.ifMatch = null;
    }

    public final void o() {
        this.ifModifiedSince = null;
    }

    public final void p() {
        this.ifNoneMatch = null;
    }

    public final void q() {
        this.ifRange = null;
    }

    public final void r() {
        this.ifUnmodifiedSince = null;
    }

    public final void s(String str) {
        this.userAgent = d(str);
    }

    @Override // defpackage.c74
    public final c74 set(String str, Object obj) {
        super.set(str, obj);
        return this;
    }

    @Override // defpackage.c74, java.util.AbstractMap
    public final Object clone() {
        return (dm4) super.clone();
    }
}
