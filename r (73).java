package com.facebook.soloader;

import defpackage.dv9;
import defpackage.my5;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class r {
    public final String a;
    public final List b;

    public r(String str, List list, int i2) {
        switch (i2) {
            case 2:
                str.getClass();
                list.getClass();
                this.a = str;
                this.b = list;
                break;
            default:
                list.getClass();
                this.a = str;
                this.b = list;
                break;
        }
    }

    public static r a(InputStream inputStream) throws IOException {
        String str;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        byte b = dataInputStream.readByte();
        if (b == 1) {
            str = "arm64-v8a";
        } else if (b == 2) {
            str = "armeabi-v7a";
        } else if (b == 3) {
            str = "x86_64";
        } else {
            if (b != 4) {
                my5.h(dv9.h("Unrecognized arch id: ", b));
                return null;
            }
            str = "x86";
        }
        int i2 = dataInputStream.readShort() & 65535;
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < i2; i3++) {
            byte[] bArr = new byte[dataInputStream.readShort() & 65535];
            dataInputStream.readFully(bArr);
            arrayList.add(new String(bArr, StandardCharsets.UTF_8));
        }
        return new r(str, arrayList);
    }

    public r(String str, ArrayList arrayList) {
        this.a = str;
        this.b = Collections.unmodifiableList(arrayList);
    }
}
