package com.facebook.ads.redexgen.X;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.util.Pair;
import android.view.Surface;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public interface InterfaceC1300Sn {
    @MetaExoPlayerCustomization
    void A5h(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i2, Object obj);

    int A6R();

    int A6T(MediaCodec.BufferInfo bufferInfo);

    ByteBuffer A8v(int i2);

    ByteBuffer A9H(int i2);

    MediaFormat A9I();

    @MetaExoPlayerCustomization
    Pair<Long, Integer> A9M();

    @MetaExoPlayerCustomization
    int A9x();

    void AIV(int i2, int i3, int i4, long j, int i5);

    void AIX(int i2, int i3, C1183No c1183No, long j, int i4);

    void AIp();

    void AIv(int i2, long j);

    void AIw(int i2, boolean z);

    void AKs(InterfaceC1299Sm interfaceC1299Sm, Handler handler);

    void AKt(Surface surface);

    void ALA(int i2);

    void flush();

    @MetaExoPlayerCustomization
    @Deprecated
    void reset();

    @MetaExoPlayerCustomization
    void start();

    @MetaExoPlayerCustomization
    @Deprecated
    void stop();
}
