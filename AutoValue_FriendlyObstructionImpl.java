package com.google.ads.interactivemedia.v3.impl.data;

import android.view.View;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.api.FriendlyObstructionPurpose;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.js1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_FriendlyObstructionImpl extends FriendlyObstructionImpl {

    @Nullable
    private final String detailedReason;
    private final FriendlyObstructionPurpose purpose;
    private final View view;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder implements FriendlyObstructionImpl.Builder {
        private String detailedReason;
        private FriendlyObstructionPurpose purpose;
        private View view;

        @Override // com.google.ads.interactivemedia.v3.impl.data.FriendlyObstructionImpl.Builder
        public FriendlyObstructionImpl build() {
            FriendlyObstructionPurpose friendlyObstructionPurpose;
            View view = this.view;
            byte[] bArr = null;
            if (view != null && (friendlyObstructionPurpose = this.purpose) != null) {
                return new AutoValue_FriendlyObstructionImpl(view, friendlyObstructionPurpose, this.detailedReason, bArr);
            }
            StringBuilder sb = new StringBuilder();
            if (this.view == null) {
                sb.append(" view");
            }
            if (this.purpose == null) {
                sb.append(" purpose");
            }
            j2b.h("Missing required properties:".concat(sb.toString()));
            return null;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.FriendlyObstructionImpl.Builder
        public FriendlyObstructionImpl.Builder detailedReason(@Nullable String str) {
            this.detailedReason = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.FriendlyObstructionImpl.Builder
        public FriendlyObstructionImpl.Builder purpose(FriendlyObstructionPurpose friendlyObstructionPurpose) {
            if (friendlyObstructionPurpose != null) {
                this.purpose = friendlyObstructionPurpose;
                return this;
            }
            j2b.o("Null purpose");
            return null;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.FriendlyObstructionImpl.Builder
        public FriendlyObstructionImpl.Builder view(View view) {
            if (view != null) {
                this.view = view;
                return this;
            }
            j2b.o("Null view");
            return null;
        }
    }

    private AutoValue_FriendlyObstructionImpl(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, @Nullable String str) {
        this.view = view;
        this.purpose = friendlyObstructionPurpose;
        this.detailedReason = str;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.FriendlyObstructionImpl
    @Nullable
    public String detailedReason() {
        return this.detailedReason;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof FriendlyObstructionImpl) {
            FriendlyObstructionImpl friendlyObstructionImpl = (FriendlyObstructionImpl) obj;
            if (this.view.equals(friendlyObstructionImpl.view()) && this.purpose.equals(friendlyObstructionImpl.purpose()) && ((str = this.detailedReason) != null ? str.equals(friendlyObstructionImpl.detailedReason()) : friendlyObstructionImpl.detailedReason() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((this.view.hashCode() ^ 1000003) * 1000003) ^ this.purpose.hashCode();
        String str = this.detailedReason;
        return (str == null ? 0 : str.hashCode()) ^ (iHashCode * 1000003);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.FriendlyObstructionImpl
    public FriendlyObstructionPurpose purpose() {
        return this.purpose;
    }

    public String toString() {
        FriendlyObstructionPurpose friendlyObstructionPurpose = this.purpose;
        String strValueOf = String.valueOf(this.view);
        String strValueOf2 = String.valueOf(friendlyObstructionPurpose);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        String str = this.detailedReason;
        StringBuilder sb = new StringBuilder(js1.c(length, 39, length2, 17, String.valueOf(str).length()) + 1);
        dv9.x(sb, "FriendlyObstructionImpl{view=", strValueOf, ", purpose=", strValueOf2);
        return ij6.q(sb, ", detailedReason=", str, "}");
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.FriendlyObstructionImpl
    public View view() {
        return this.view;
    }

    public /* synthetic */ AutoValue_FriendlyObstructionImpl(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str, byte[] bArr) {
        this(view, friendlyObstructionPurpose, str);
    }
}
