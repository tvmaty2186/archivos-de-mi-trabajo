package org.apache.http.message;

import defpackage.jr0;
import defpackage.su6;
import defpackage.yk7;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class BasicNameValuePair implements su6, Cloneable, Serializable {
    private static final long serialVersionUID = -6437800749411518984L;
    private final String name;
    private final String value;

    public BasicNameValuePair(String str, String str2) {
        yk7.G(str, "Name");
        this.name = str;
        this.value = str2;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof su6) {
            BasicNameValuePair basicNameValuePair = (BasicNameValuePair) obj;
            if (this.name.equals(basicNameValuePair.name) && jr0.i(this.value, basicNameValuePair.value)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.su6
    public String getName() {
        return this.name;
    }

    @Override // defpackage.su6
    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        return jr0.B(jr0.B(17, this.name), this.value);
    }

    public String toString() {
        String str = this.value;
        String str2 = this.name;
        if (str == null) {
            return str2;
        }
        StringBuilder sb = new StringBuilder(this.value.length() + str2.length() + 1);
        sb.append(this.name);
        sb.append("=");
        sb.append(this.value);
        return sb.toString();
    }
}
