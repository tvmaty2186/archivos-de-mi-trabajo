package com.facebook.internal;

import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d0 implements FilenameFilter {
    public final /* synthetic */ int a;

    public /* synthetic */ d0(int i2) {
        this.a = i2;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        switch (this.a) {
            case 0:
                str.getClass();
                return !kotlin.text.d.y(str, "buffer", false);
            case 1:
                str.getClass();
                return kotlin.text.d.y(str, "buffer", false);
            default:
                return Pattern.matches("cpu[0-9]+", str);
        }
    }
}
