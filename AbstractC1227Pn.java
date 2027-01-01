package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.common.Metadata;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1227Pn implements InterfaceC1465Zi {
    public abstract Metadata A0R(C08058e c08058e, ByteBuffer byteBuffer);

    @Override // com.facebook.ads.redexgen.X.InterfaceC1465Zi
    public final Metadata A6N(C08058e c08058e) {
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC1131Ln.A01(c08058e.A02);
        AbstractC1131Ln.A07(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (c08058e.A04()) {
            return null;
        }
        return A0R(c08058e, byteBuffer);
    }
}
