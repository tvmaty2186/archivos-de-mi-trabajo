package org.apache.http.message;

import defpackage.n3;
import defpackage.sh4;
import defpackage.wh4;
import defpackage.yk7;
import defpackage.zh0;
import java.io.Serializable;
import java.util.BitSet;
import org.apache.http.ParseException;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class BasicHeader implements sh4, Cloneable, Serializable {
    private static final wh4[] EMPTY_HEADER_ELEMENTS = new wh4[0];
    private static final long serialVersionUID = -5427236326487562174L;
    private final String name;
    private final String value;

    public BasicHeader(String str, String str2) {
        yk7.G(str, "Name");
        this.name = str;
        this.value = str2;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // defpackage.sh4
    public wh4[] getElements() throws ParseException {
        if (getValue() == null) {
            return EMPTY_HEADER_ELEMENTS;
        }
        String value = getValue();
        BitSet bitSet = zh0.a;
        yk7.G(value, "Value");
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(value.length());
        charArrayBuffer.append(value);
        return zh0.a(charArrayBuffer, new n3(0, value.length()));
    }

    @Override // defpackage.su6
    public String getName() {
        return this.name;
    }

    @Override // defpackage.su6
    public String getValue() {
        return this.value;
    }

    public String toString() {
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(64);
        String name = getName();
        String value = getValue();
        int length = name.length() + 2;
        if (value != null) {
            length += value.length();
        }
        charArrayBuffer.ensureCapacity(length);
        charArrayBuffer.append(name);
        charArrayBuffer.append(": ");
        if (value != null) {
            charArrayBuffer.ensureCapacity(value.length() + charArrayBuffer.length());
            for (int i2 = 0; i2 < value.length(); i2++) {
                char cCharAt = value.charAt(i2);
                if (cCharAt == '\r' || cCharAt == '\n' || cCharAt == '\f' || cCharAt == 11) {
                    cCharAt = ' ';
                }
                charArrayBuffer.append(cCharAt);
            }
        }
        return charArrayBuffer.toString();
    }
}
