package defpackage;

import com.tencent.mmkv.MMKVLogLevel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class i36 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[MMKVLogLevel.values().length];
        a = iArr;
        try {
            iArr[MMKVLogLevel.LevelDebug.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[MMKVLogLevel.LevelWarning.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[MMKVLogLevel.LevelError.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[MMKVLogLevel.LevelNone.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[MMKVLogLevel.LevelInfo.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
