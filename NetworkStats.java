package com.aliyun.player.nativeclass;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class NetworkStats {
    public double videoDownloadSpeedKbps = 0.0d;
    public double audioDownloadSpeedKbps = 0.0d;
    public int rttMs = 0;
    public int packetLossRatePercentage = 0;
    NetworkLevel networkLevel = NetworkLevel.Network_UNKNOW;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum NetworkLevel {
        Network_UNKNOW(-1),
        Network_EXCELLENT(0),
        Network_GOOD(1),
        Network_POOR(2),
        Network_BAD(3),
        Network_VERY_BAD(4),
        Network_DISCONNECTED(5);

        private int mValue;

        NetworkLevel(int i2) {
            this.mValue = i2;
        }

        public int getValue() {
            return this.mValue;
        }
    }

    public String toString() {
        return "NetworkStats{videoDownloadSpeedKbps=" + this.videoDownloadSpeedKbps + ", audioDownloadSpeedKbps=" + this.audioDownloadSpeedKbps + ", rttMs=" + this.rttMs + ", packetLossRatePercentage=" + this.packetLossRatePercentage + ", netWorkLevel=" + this.networkLevel + '}';
    }
}
