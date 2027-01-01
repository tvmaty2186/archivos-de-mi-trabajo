package com.aliyun.player.source;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class BitStreamSource extends SourceBase {
    public static final int EINVAL = 22;
    public static final int EIO = 5;
    public static final int SEEK_CUR = 1;
    public static final int SEEK_END = 2;
    public static final int SEEK_SET = 0;
    public static final int SEEK_SIZE = 65536;
    private ReadCallback mReadCallback = null;
    private SeekCallback mSeekCallback = null;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ReadCallback {
        int read(byte[] bArr);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface SeekCallback {
        long seek(long j, int i2);
    }

    public BitStreamSource() {
        this.mQuality = "AUTO";
        this.mForceQuality = true;
    }

    public ReadCallback getReadCallback() {
        return this.mReadCallback;
    }

    public SeekCallback getSeekCallback() {
        return this.mSeekCallback;
    }

    public void setReadCallback(ReadCallback readCallback) {
        this.mReadCallback = readCallback;
    }

    public void setSeekCallback(SeekCallback seekCallback) {
        this.mSeekCallback = seekCallback;
    }
}
