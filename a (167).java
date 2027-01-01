package androidx.work;

import defpackage.dv9;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.jz;
import defpackage.l8c;
import defpackage.m22;
import defpackage.mq5;
import defpackage.vy5;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final a b;
    public final HashMap a;

    static {
        a aVar = new a(new LinkedHashMap());
        mq5.k0(aVar);
        b = aVar;
    }

    public a(a aVar) {
        aVar.getClass();
        this.a = new HashMap(aVar.a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    public static final a a(byte[] bArr) {
        boolean z;
        bArr.getClass();
        if (bArr.length > 10240) {
            j2b.h("Data cannot occupy more than 10240 bytes when serialized");
            return null;
        }
        if (bArr.length == 0) {
            return b;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            byte[] bArr2 = new byte[2];
            byteArrayInputStream.read(bArr2);
            int i2 = 0;
            if (bArr2[0] == -84) {
                z = true;
                if (bArr2[1] != -19) {
                    z = false;
                }
            } else {
                z = false;
            }
            byteArrayInputStream.reset();
            if (z) {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i3 = objectInputStream.readInt();
                    while (i2 < i3) {
                        String utf = objectInputStream.readUTF();
                        utf.getClass();
                        linkedHashMap.put(utf, objectInputStream.readObject());
                        i2++;
                    }
                    objectInputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(objectInputStream, th);
                        throw th2;
                    }
                }
            } else {
                DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                try {
                    mq5.v(dataInputStream);
                    int i4 = dataInputStream.readInt();
                    while (i2 < i4) {
                        Serializable serializableW = mq5.w(dataInputStream, dataInputStream.readByte());
                        String utf2 = dataInputStream.readUTF();
                        utf2.getClass();
                        linkedHashMap.put(utf2, serializableW);
                        i2++;
                    }
                    dataInputStream.close();
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        l8c.b(dataInputStream, th3);
                        throw th4;
                    }
                }
            }
        } catch (IOException e) {
            vy5.c().b(m22.a, "Error in Data#fromByteArray: ", e);
        } catch (ClassNotFoundException e2) {
            vy5.c().b(m22.a, "Error in Data#fromByteArray: ", e2);
        }
        return new a(linkedHashMap);
    }

    public static final byte[] d(a aVar) {
        return mq5.k0(aVar);
    }

    public final String b(String str) {
        Object obj = this.a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final boolean c(String str) {
        Object obj = this.a.get(str);
        return obj != null && String.class.isAssignableFrom(obj.getClass());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj != null && a.class.equals(obj.getClass())) {
                HashMap map = ((a) obj).a;
                HashMap map2 = this.a;
                Set<String> setKeySet = map2.keySet();
                if (Intrinsics.b(setKeySet, map.keySet())) {
                    for (String str : setKeySet) {
                        Object obj2 = map2.get(str);
                        Object obj3 = map.get(str);
                        if (obj2 == null || obj3 == null) {
                            zEquals = obj2 == obj3;
                        } else if (obj2 instanceof Object[]) {
                            Object[] objArr = (Object[]) obj2;
                            if (obj3 instanceof Object[]) {
                                zEquals = jz.c(objArr, (Object[]) obj3);
                            } else {
                                zEquals = obj2.equals(obj3);
                            }
                        } else {
                            zEquals = obj2.equals(obj3);
                        }
                        if (!zEquals) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (Map.Entry entry : this.a.entrySet()) {
            Object value = entry.getValue();
            iHashCode += value instanceof Object[] ? Objects.hashCode(entry.getKey()) ^ Arrays.deepHashCode((Object[]) value) : entry.hashCode();
        }
        return iHashCode * 31;
    }

    public final String toString() {
        return dv9.l(new StringBuilder("Data {"), CollectionsKt.U(this.a.entrySet(), null, null, null, new Function1<Map.Entry<? extends String, ? extends Object>, CharSequence>() { // from class: androidx.work.Data$toString$1$content$1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(Map.Entry<String, ? extends Object> entry) {
                entry.getClass();
                String key = entry.getKey();
                Object value = entry.getValue();
                StringBuilder sbS = ij6.s(key, " : ");
                if (value instanceof Object[]) {
                    value = Arrays.toString((Object[]) value);
                    value.getClass();
                }
                sbS.append(value);
                return sbS.toString();
            }
        }, 31), "}");
    }

    public a(LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        this.a = new HashMap(linkedHashMap);
    }
}
