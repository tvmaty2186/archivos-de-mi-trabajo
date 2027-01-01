package com.bytedance.sdk.component.zb.ycx;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class xkz implements Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public abstract boolean dj();

    public abstract jc fby();

    public abstract Map<String, List<String>> jc();

    public abstract String jw();

    public abstract syc lt();

    public abstract String lud() throws IOException;

    public abstract int sya();

    public abstract lt ul();

    public abstract long ycx();

    public abstract long zb();
}
