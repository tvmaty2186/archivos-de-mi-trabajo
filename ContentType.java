package org.apache.http.entity;

import com.alibaba.sdk.android.oss.common.OSSConstants;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import defpackage.c94;
import defpackage.d12;
import defpackage.js1;
import defpackage.n3;
import defpackage.sh4;
import defpackage.su6;
import defpackage.vo1;
import defpackage.wh4;
import defpackage.yh0;
import defpackage.yk7;
import defpackage.yl4;
import defpackage.zg0;
import defpackage.zh0;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import org.apache.http.ParseException;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ContentType implements Serializable {
    public static final ContentType APPLICATION_ATOM_XML;
    public static final ContentType APPLICATION_FORM_URLENCODED;
    public static final ContentType APPLICATION_JSON;
    public static final ContentType APPLICATION_OCTET_STREAM;
    public static final ContentType APPLICATION_SOAP_XML;
    public static final ContentType APPLICATION_SVG_XML;
    public static final ContentType APPLICATION_XHTML_XML;
    public static final ContentType APPLICATION_XML;
    private static final Map<String, ContentType> CONTENT_TYPE_MAP;
    public static final ContentType DEFAULT_BINARY;
    public static final ContentType DEFAULT_TEXT;
    public static final ContentType IMAGE_BMP;
    public static final ContentType IMAGE_GIF;
    public static final ContentType IMAGE_JPEG;
    public static final ContentType IMAGE_PNG;
    public static final ContentType IMAGE_SVG;
    public static final ContentType IMAGE_TIFF;
    public static final ContentType IMAGE_WEBP;
    public static final ContentType MULTIPART_FORM_DATA;
    public static final ContentType TEXT_HTML;
    public static final ContentType TEXT_PLAIN;
    public static final ContentType TEXT_XML;
    public static final ContentType WILDCARD;
    private static final long serialVersionUID = -7768694718232371896L;
    private final Charset charset;
    private final String mimeType;
    private final su6[] params;

    static {
        Charset charset = vo1.c;
        ContentType contentTypeCreate = create("application/atom+xml", charset);
        APPLICATION_ATOM_XML = contentTypeCreate;
        ContentType contentTypeCreate2 = create("application/x-www-form-urlencoded", charset);
        APPLICATION_FORM_URLENCODED = contentTypeCreate2;
        Charset charset2 = vo1.a;
        ContentType contentTypeCreate3 = create(ApmOkHttpEventUploader.CONTENT_TYPE_JSON, charset2);
        APPLICATION_JSON = contentTypeCreate3;
        APPLICATION_OCTET_STREAM = create(OSSConstants.DEFAULT_OBJECT_CONTENT_TYPE, (Charset) null);
        APPLICATION_SOAP_XML = create("application/soap+xml", charset2);
        ContentType contentTypeCreate4 = create("application/svg+xml", charset);
        APPLICATION_SVG_XML = contentTypeCreate4;
        ContentType contentTypeCreate5 = create("application/xhtml+xml", charset);
        APPLICATION_XHTML_XML = contentTypeCreate5;
        ContentType contentTypeCreate6 = create("application/xml", charset);
        APPLICATION_XML = contentTypeCreate6;
        ContentType contentTypeCreate7 = create("image/bmp");
        IMAGE_BMP = contentTypeCreate7;
        ContentType contentTypeCreate8 = create("image/gif");
        IMAGE_GIF = contentTypeCreate8;
        ContentType contentTypeCreate9 = create("image/jpeg");
        IMAGE_JPEG = contentTypeCreate9;
        ContentType contentTypeCreate10 = create("image/png");
        IMAGE_PNG = contentTypeCreate10;
        ContentType contentTypeCreate11 = create("image/svg+xml");
        IMAGE_SVG = contentTypeCreate11;
        ContentType contentTypeCreate12 = create("image/tiff");
        IMAGE_TIFF = contentTypeCreate12;
        ContentType contentTypeCreate13 = create("image/webp");
        IMAGE_WEBP = contentTypeCreate13;
        ContentType contentTypeCreate14 = create("multipart/form-data", charset);
        MULTIPART_FORM_DATA = contentTypeCreate14;
        ContentType contentTypeCreate15 = create("text/html", charset);
        TEXT_HTML = contentTypeCreate15;
        ContentType contentTypeCreate16 = create("text/plain", charset);
        TEXT_PLAIN = contentTypeCreate16;
        ContentType contentTypeCreate17 = create("text/xml", charset);
        TEXT_XML = contentTypeCreate17;
        WILDCARD = create("*/*", (Charset) null);
        ContentType[] contentTypeArr = {contentTypeCreate, contentTypeCreate2, contentTypeCreate3, contentTypeCreate4, contentTypeCreate5, contentTypeCreate6, contentTypeCreate7, contentTypeCreate8, contentTypeCreate9, contentTypeCreate10, contentTypeCreate11, contentTypeCreate12, contentTypeCreate13, contentTypeCreate14, contentTypeCreate15, contentTypeCreate16, contentTypeCreate17};
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < 17; i2++) {
            ContentType contentType = contentTypeArr[i2];
            map.put(contentType.getMimeType(), contentType);
        }
        CONTENT_TYPE_MAP = Collections.unmodifiableMap(map);
        DEFAULT_TEXT = TEXT_PLAIN;
        DEFAULT_BINARY = APPLICATION_OCTET_STREAM;
    }

    public ContentType(String str, Charset charset) {
        this.mimeType = str;
        this.charset = charset;
        this.params = null;
    }

    private static ContentType create(String str, su6[] su6VarArr, boolean z) {
        Charset charsetForName;
        int length = su6VarArr.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                su6 su6Var = su6VarArr[i2];
                if (su6Var.getName().equalsIgnoreCase("charset")) {
                    String value = su6Var.getValue();
                    if (!d12.F(value)) {
                        try {
                            charsetForName = Charset.forName(value);
                            break;
                        } catch (UnsupportedCharsetException e) {
                            if (z) {
                                throw e;
                            }
                            charsetForName = null;
                            break;
                        }
                    }
                } else {
                    i2++;
                }
            }
            charsetForName = null;
            break;
        }
        if (su6VarArr.length <= 0) {
            su6VarArr = null;
        }
        return new ContentType(str, charsetForName, su6VarArr);
    }

    public static ContentType get(yl4 yl4Var) throws ParseException, UnsupportedCharsetException {
        sh4 contentType;
        if (yl4Var != null && (contentType = yl4Var.getContentType()) != null) {
            wh4[] elements = contentType.getElements();
            if (elements.length > 0) {
                return create(elements[0], true);
            }
        }
        return null;
    }

    public static ContentType getByMimeType(String str) {
        if (str == null) {
            return null;
        }
        return CONTENT_TYPE_MAP.get(str);
    }

    public static ContentType getLenient(yl4 yl4Var) {
        sh4 contentType;
        if (yl4Var != null && (contentType = yl4Var.getContentType()) != null) {
            try {
                wh4[] elements = contentType.getElements();
                if (elements.length > 0) {
                    return create(elements[0], false);
                }
            } catch (ParseException unused) {
            }
        }
        return null;
    }

    public static ContentType getLenientOrDefault(yl4 yl4Var) throws ParseException, UnsupportedCharsetException {
        ContentType contentType = get(yl4Var);
        return contentType != null ? contentType : DEFAULT_TEXT;
    }

    public static ContentType getOrDefault(yl4 yl4Var) throws ParseException, UnsupportedCharsetException {
        ContentType contentType = get(yl4Var);
        return contentType != null ? contentType : DEFAULT_TEXT;
    }

    public static ContentType parse(String str) throws ParseException, UnsupportedCharsetException {
        yk7.G(str, "Content type");
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(str.length());
        charArrayBuffer.append(str);
        wh4[] wh4VarArrA = zh0.a(charArrayBuffer, new n3(0, str.length()));
        if (wh4VarArrA.length > 0) {
            return create(wh4VarArrA[0], true);
        }
        throw new ParseException("Invalid content type: ".concat(str));
    }

    private static boolean valid(String str) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\"' || cCharAt == ',' || cCharAt == ';') {
                return false;
            }
        }
        return true;
    }

    public Charset getCharset() {
        return this.charset;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public String getParameter(String str) {
        yk7.E(str, "Parameter name");
        su6[] su6VarArr = this.params;
        if (su6VarArr == null) {
            return null;
        }
        for (su6 su6Var : su6VarArr) {
            if (su6Var.getName().equalsIgnoreCase(str)) {
                return su6Var.getValue();
            }
        }
        return null;
    }

    public String toString() {
        int length;
        int length2;
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(64);
        charArrayBuffer.append(this.mimeType);
        if (this.params != null) {
            charArrayBuffer.append("; ");
            su6[] su6VarArr = this.params;
            yk7.G(su6VarArr, "Header parameter array");
            if (su6VarArr.length < 1) {
                length = 0;
            } else {
                length = (su6VarArr.length - 1) * 2;
                for (su6 su6Var : su6VarArr) {
                    if (su6Var == null) {
                        length2 = 0;
                    } else {
                        length2 = su6Var.getName().length();
                        String value = su6Var.getValue();
                        if (value != null) {
                            length2 = js1.d(3, length2, value);
                        }
                    }
                    length += length2;
                }
            }
            charArrayBuffer.ensureCapacity(length);
            for (int i2 = 0; i2 < su6VarArr.length; i2++) {
                if (i2 > 0) {
                    charArrayBuffer.append("; ");
                }
                c94.o(charArrayBuffer, su6VarArr[i2], false);
            }
        } else if (this.charset != null) {
            charArrayBuffer.append("; charset=");
            charArrayBuffer.append(this.charset.name());
        }
        return charArrayBuffer.toString();
    }

    public ContentType withCharset(Charset charset) {
        return create(getMimeType(), charset);
    }

    public ContentType withParameters(su6... su6VarArr) throws UnsupportedCharsetException {
        if (su6VarArr.length == 0) {
            return this;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        su6[] su6VarArr2 = this.params;
        if (su6VarArr2 != null) {
            for (su6 su6Var : su6VarArr2) {
                linkedHashMap.put(su6Var.getName(), su6Var.getValue());
            }
        }
        for (su6 su6Var2 : su6VarArr) {
            linkedHashMap.put(su6Var2.getName(), su6Var2.getValue());
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size() + 1);
        if (this.charset != null && !linkedHashMap.containsKey("charset")) {
            arrayList.add(new BasicNameValuePair("charset", this.charset.name()));
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new BasicNameValuePair((String) entry.getKey(), (String) entry.getValue()));
        }
        return create(getMimeType(), (su6[]) arrayList.toArray(new su6[arrayList.size()]), true);
    }

    public ContentType withCharset(String str) {
        return create(getMimeType(), str);
    }

    public ContentType(String str, Charset charset, su6[] su6VarArr) {
        this.mimeType = str;
        this.charset = charset;
        this.params = su6VarArr;
    }

    public static ContentType create(String str) {
        return create(str, (Charset) null);
    }

    public static ContentType create(String str, String str2) throws UnsupportedCharsetException {
        return create(str, !d12.F(str2) ? Charset.forName(str2) : null);
    }

    private static ContentType create(wh4 wh4Var, boolean z) {
        return create(((yh0) wh4Var).a, (su6[]) ((yh0) wh4Var).c.clone(), z);
    }

    public static ContentType create(String str, Charset charset) {
        yk7.D(str);
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (valid(lowerCase)) {
            return new ContentType(lowerCase, charset);
        }
        zg0.p("MIME type may not contain reserved characters");
        return null;
    }

    public static ContentType create(String str, su6... su6VarArr) throws UnsupportedCharsetException {
        yk7.D(str);
        if (valid(str.toLowerCase(Locale.ROOT))) {
            return create(str, su6VarArr, true);
        }
        zg0.p("MIME type may not contain reserved characters");
        return null;
    }
}
