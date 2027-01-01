package defpackage;

import com.google.api.client.json.JsonToken;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class gk5 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[JsonToken.values().length];
        a = iArr;
        try {
            iArr[JsonToken.START_OBJECT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[JsonToken.START_ARRAY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[JsonToken.END_ARRAY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[JsonToken.FIELD_NAME.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[JsonToken.END_OBJECT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[JsonToken.VALUE_TRUE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[JsonToken.VALUE_FALSE.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            a[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            a[JsonToken.VALUE_NUMBER_INT.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            a[JsonToken.VALUE_STRING.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            a[JsonToken.VALUE_NULL.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
    }
}
