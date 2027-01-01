package com.facebook.ads.redexgen.X;

import android.net.Uri;
import com.facebook.ads.androidx.media3.common.MediaItem;
import com.facebook.ads.androidx.media3.common.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1103Kj {
    public Uri A00;
    public C1339Ud A04;
    public Object A05;
    public String A06;
    public String A07;
    public String A08;
    public C1104Kk A01 = new C1104Kk();
    public C1106Km A02 = new C1106Km();
    public List<StreamKey> A09 = Collections.emptyList();
    public List<MediaItem.SubtitleConfiguration> A0A = Collections.emptyList();
    public C1109Kp A03 = new C1109Kp();

    public final C1103Kj A00(Uri uri) {
        this.A00 = uri;
        return this;
    }

    public final C1103Kj A01(Object obj) {
        this.A05 = obj;
        return this;
    }

    public final C1103Kj A02(String str) {
        this.A06 = str;
        return this;
    }

    public final C1103Kj A03(String str) {
        this.A07 = (String) AbstractC1131Ln.A01(str);
        return this;
    }

    public final C1103Kj A04(List<StreamKey> streamKeys) {
        List<StreamKey> listEmptyList;
        if (streamKeys != null && !streamKeys.isEmpty()) {
            listEmptyList = Collections.unmodifiableList(new ArrayList(streamKeys));
        } else {
            listEmptyList = Collections.emptyList();
        }
        this.A09 = listEmptyList;
        return this;
    }

    public final C1342Ug A05() {
        AbstractC1131Ln.A08(this.A02.A00 == null || this.A02.A03 != null);
        C1343Uh c1343Uh = null;
        Uri uri = this.A00;
        if (uri != null) {
            c1343Uh = new C1343Uh(uri, this.A08, this.A02.A03 != null ? this.A02.A08() : null, null, this.A09, this.A06, this.A0A, this.A05);
        }
        return new C1342Ug(this.A07 != null ? this.A07 : "", this.A01.A0B(), c1343Uh, this.A03.A05(), this.A04 != null ? this.A04 : C1339Ud.A0Z);
    }
}
