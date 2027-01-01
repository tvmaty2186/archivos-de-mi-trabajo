package io.adjoe.core.net;

import io.adjoe.sdk.Playtime;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class jg {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[Playtime.CampaignType.values().length];
        a = iArr;
        try {
            iArr[Playtime.CampaignType.ORGANIC.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[Playtime.CampaignType.AFFILIATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[Playtime.CampaignType.INCENT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[Playtime.CampaignType.NETWORK.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[Playtime.CampaignType.NONE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
