package defpackage;

import com.tiktok.appevents.edp.TTEDPEventConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tw0 {
    public final String a = TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tw0) && this.a.equals(((tw0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (Boolean.hashCode(false) * 31);
    }

    public final String toString() {
        return yz0.h("Config(useDevSupport=false, jsMainModulePath=", this.a, ")");
    }
}
