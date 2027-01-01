package org.apache.http.message;

import defpackage.ai0;
import defpackage.sh4;
import defpackage.xh4;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class HeaderGroup implements Cloneable, Serializable {
    private static final sh4[] EMPTY = new sh4[0];
    private static final long serialVersionUID = 2608834160639271617L;
    private final List<sh4> headers = new ArrayList(16);

    public void addHeader(sh4 sh4Var) {
        if (sh4Var == null) {
            return;
        }
        this.headers.add(sh4Var);
    }

    public void clear() {
        this.headers.clear();
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean containsHeader(String str) {
        for (int i2 = 0; i2 < this.headers.size(); i2++) {
            if (this.headers.get(i2).getName().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public HeaderGroup copy() {
        HeaderGroup headerGroup = new HeaderGroup();
        headerGroup.headers.addAll(this.headers);
        return headerGroup;
    }

    public sh4[] getAllHeaders() {
        List<sh4> list = this.headers;
        return (sh4[]) list.toArray(new sh4[list.size()]);
    }

    public sh4 getCondensedHeader(String str) {
        sh4[] headers = getHeaders(str);
        if (headers.length == 0) {
            return null;
        }
        if (headers.length == 1) {
            return headers[0];
        }
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(128);
        charArrayBuffer.append(headers[0].getValue());
        for (int i2 = 1; i2 < headers.length; i2++) {
            charArrayBuffer.append(", ");
            charArrayBuffer.append(headers[i2].getValue());
        }
        return new BasicHeader(str.toLowerCase(Locale.ROOT), charArrayBuffer.toString());
    }

    public sh4 getFirstHeader(String str) {
        for (int i2 = 0; i2 < this.headers.size(); i2++) {
            sh4 sh4Var = this.headers.get(i2);
            if (sh4Var.getName().equalsIgnoreCase(str)) {
                return sh4Var;
            }
        }
        return null;
    }

    public sh4[] getHeaders(String str) {
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < this.headers.size(); i2++) {
            sh4 sh4Var = this.headers.get(i2);
            if (sh4Var.getName().equalsIgnoreCase(str)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(sh4Var);
            }
        }
        return arrayList != null ? (sh4[]) arrayList.toArray(new sh4[arrayList.size()]) : EMPTY;
    }

    public sh4 getLastHeader(String str) {
        for (int size = this.headers.size() - 1; size >= 0; size--) {
            sh4 sh4Var = this.headers.get(size);
            if (sh4Var.getName().equalsIgnoreCase(str)) {
                return sh4Var;
            }
        }
        return null;
    }

    public xh4 iterator() {
        return new ai0(this.headers, null);
    }

    public void removeHeader(sh4 sh4Var) {
        if (sh4Var == null) {
            return;
        }
        this.headers.remove(sh4Var);
    }

    public void setHeaders(sh4[] sh4VarArr) {
        clear();
        if (sh4VarArr == null) {
            return;
        }
        Collections.addAll(this.headers, sh4VarArr);
    }

    public String toString() {
        return this.headers.toString();
    }

    public void updateHeader(sh4 sh4Var) {
        if (sh4Var == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            int size = this.headers.size();
            List<sh4> list = this.headers;
            if (i2 >= size) {
                list.add(sh4Var);
                return;
            } else {
                if (list.get(i2).getName().equalsIgnoreCase(sh4Var.getName())) {
                    this.headers.set(i2, sh4Var);
                    return;
                }
                i2++;
            }
        }
    }

    public xh4 iterator(String str) {
        return new ai0(this.headers, str);
    }
}
