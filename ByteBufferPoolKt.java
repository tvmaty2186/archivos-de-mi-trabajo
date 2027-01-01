package io.ktor.util.cio;

import com.cicada.player.utils.webVtt.VttCssStyle;
import io.ktor.utils.io.pool.ByteBufferPool;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteBufferPoolKt {
    public static final ByteBufferPool a = new ByteBufferPool(VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 4098);
}
