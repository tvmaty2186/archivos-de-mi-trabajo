package defpackage;

import java.io.IOException;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class k74 extends c74 {
    private static final rb3 URI_FRAGMENT_ESCAPER = new wn7("=&-_.!~*'()@:$,;/?:", false);
    private String fragment;
    private String host;
    private List<String> pathParts;
    private int port;
    private String scheme;
    private String userInfo;
    private boolean verbatim;

    public k74(URL url) {
        String protocol = url.getProtocol();
        String host = url.getHost();
        int port = url.getPort();
        String path = url.getPath();
        String ref = url.getRef();
        String query = url.getQuery();
        String userInfo = url.getUserInfo();
        this.port = -1;
        this.scheme = protocol.toLowerCase(Locale.US);
        this.host = host;
        this.port = port;
        this.pathParts = toPathParts(path, false);
        this.verbatim = false;
        this.fragment = ref != null ? f51.a(ref) : null;
        if (query != null) {
            String str = twa.a;
            try {
                twa.a(new StringReader(query), this, true);
            } catch (IOException e) {
                Object obj = gca.a;
                kd4.k(e);
                throw null;
            }
        }
        this.userInfo = userInfo != null ? f51.a(userInfo) : null;
    }

    public static boolean a(boolean z, StringBuilder sb, String str, Object obj, boolean z2) {
        String strA;
        if (z) {
            sb.append('?');
            z = false;
        } else {
            sb.append('&');
        }
        sb.append(str);
        if (z2) {
            strA = obj.toString();
        } else {
            strA = f51.d.a(obj.toString());
        }
        if (strA.length() != 0) {
            sb.append('=');
            sb.append(strA);
        }
        return z;
    }

    public static void addQueryParams(Set<Map.Entry<String, Object>> set, StringBuilder sb, boolean z) {
        boolean zA = true;
        for (Map.Entry<String, Object> entry : set) {
            Object value = entry.getValue();
            if (value != null) {
                String key = z ? entry.getKey() : f51.d.a(entry.getKey());
                if (value instanceof Collection) {
                    Iterator it = ((Collection) value).iterator();
                    while (it.hasNext()) {
                        zA = a(zA, sb, key, it.next(), z);
                    }
                } else {
                    zA = a(zA, sb, key, value, z);
                }
            }
        }
    }

    public static List<String> toPathParts(String str, boolean z) {
        if (str == null || str.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        boolean z2 = true;
        while (z2) {
            int iIndexOf = str.indexOf(47, i2);
            boolean z3 = iIndexOf != -1;
            String strSubstring = z3 ? str.substring(i2, iIndexOf) : str.substring(i2);
            if (!z) {
                wn7 wn7Var = f51.a;
                try {
                    strSubstring = URLDecoder.decode(strSubstring.replace(Marker.ANY_NON_NULL_MARKER, "%2B"), StandardCharsets.UTF_8.name());
                } catch (UnsupportedEncodingException e) {
                    kd4.k(e);
                    return null;
                }
            }
            arrayList.add(strSubstring);
            i2 = iIndexOf + 1;
            z2 = z3;
        }
        return arrayList;
    }

    public void appendRawPath(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        List<String> pathParts = toPathParts(str, this.verbatim);
        List<String> list = this.pathParts;
        if (list == null || list.isEmpty()) {
            this.pathParts = pathParts;
            return;
        }
        int size = this.pathParts.size();
        int i2 = size - 1;
        this.pathParts.set(i2, this.pathParts.get(i2) + pathParts.get(0));
        this.pathParts.addAll(pathParts.subList(1, pathParts.size()));
    }

    public final void b(StringBuilder sb) {
        int size = this.pathParts.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strA = this.pathParts.get(i2);
            if (i2 != 0) {
                sb.append('/');
            }
            if (strA.length() != 0) {
                if (!this.verbatim) {
                    strA = f51.b.a(strA);
                }
                sb.append(strA);
            }
        }
    }

    public final String build() {
        return buildAuthority() + buildRelativeUrl();
    }

    public final String buildAuthority() {
        StringBuilder sb = new StringBuilder();
        String str = this.scheme;
        str.getClass();
        sb.append(str);
        sb.append("://");
        String strA = this.userInfo;
        if (strA != null) {
            if (!this.verbatim) {
                strA = f51.c.a(strA);
            }
            sb.append(strA);
            sb.append('@');
        }
        String str2 = this.host;
        str2.getClass();
        sb.append(str2);
        int i2 = this.port;
        if (i2 != -1) {
            sb.append(':');
            sb.append(i2);
        }
        return sb.toString();
    }

    public final String buildRelativeUrl() {
        StringBuilder sb = new StringBuilder();
        if (this.pathParts != null) {
            b(sb);
        }
        addQueryParams(entrySet(), sb, this.verbatim);
        String strA = this.fragment;
        if (strA != null) {
            sb.append('#');
            if (!this.verbatim) {
                strA = URI_FRAGMENT_ESCAPER.a(strA);
            }
            sb.append(strA);
        }
        return sb.toString();
    }

    @Override // defpackage.c74, java.util.AbstractMap
    public k74 clone() {
        k74 k74Var = (k74) super.clone();
        if (this.pathParts != null) {
            k74Var.pathParts = new ArrayList(this.pathParts);
        }
        return k74Var;
    }

    @Override // defpackage.c74, java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (super.equals(obj) && (obj instanceof k74)) {
            return build().equals(((k74) obj).build());
        }
        return false;
    }

    public Collection<Object> getAll(String str) {
        Object obj = get(str);
        if (obj == null) {
            return Collections.EMPTY_SET;
        }
        return obj instanceof Collection ? Collections.unmodifiableCollection((Collection) obj) : Collections.singleton(obj);
    }

    public Object getFirst(String str) {
        Object obj = get(str);
        if (!(obj instanceof Collection)) {
            return obj;
        }
        Iterator it = ((Collection) obj).iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public String getFragment() {
        return this.fragment;
    }

    public String getHost() {
        return this.host;
    }

    public List<String> getPathParts() {
        return this.pathParts;
    }

    public int getPort() {
        return this.port;
    }

    public String getRawPath() {
        if (this.pathParts == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        b(sb);
        return sb.toString();
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final String getUserInfo() {
        return this.userInfo;
    }

    @Override // defpackage.c74, java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return build().hashCode();
    }

    public final void setFragment(String str) {
        this.fragment = str;
    }

    public final void setHost(String str) {
        str.getClass();
        this.host = str;
    }

    public void setPathParts(List<String> list) {
        this.pathParts = list;
    }

    public final void setPort(int i2) {
        xz8.j(i2 >= -1, "expected port >= -1");
        this.port = i2;
    }

    public void setRawPath(String str) {
        this.pathParts = toPathParts(str, this.verbatim);
    }

    public final void setScheme(String str) {
        str.getClass();
        this.scheme = str;
    }

    public final void setUserInfo(String str) {
        this.userInfo = str;
    }

    @Override // defpackage.c74, java.util.AbstractMap
    public String toString() {
        return build();
    }

    public final URI toURI() {
        try {
            return new URI(build());
        } catch (URISyntaxException e) {
            zg0.t(e);
            return null;
        }
    }

    public final URL toURL() {
        try {
            return new URL(build());
        } catch (MalformedURLException e) {
            zg0.t(e);
            return null;
        }
    }

    @Override // defpackage.c74
    public k74 set(String str, Object obj) {
        super.set(str, obj);
        return this;
    }

    public final URL toURL(String str) {
        try {
            return new URL(toURL(), str);
        } catch (MalformedURLException e) {
            zg0.t(e);
            return null;
        }
    }

    public static List<String> toPathParts(String str) {
        return toPathParts(str, false);
    }

    public k74(String str) {
        try {
            this(new URL(str));
        } catch (MalformedURLException e) {
            zg0.t(e);
            throw null;
        }
    }
}
