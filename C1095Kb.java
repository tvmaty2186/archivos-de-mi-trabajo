package com.facebook.ads.redexgen.X;

import android.util.SparseBooleanArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1095Kb {
    public static String[] A02 = {"5FV08b95yLvtZwZrNxGpn8iKRE", "GXQcNhF1paiKbMyxV9", "Wo8eluhVPqVsTbP5KKxt", "wjBjQ78OlGhMWfzsjfzFWV8qQjT", "YpT7RYUrHnZfByTATm5ldFxQvD9tLwOd", "HeJj8ROU5xVgtZb2mGvRb", "dbFS2unVwrrJA2FQ7HsqBfbhqAqEC2Oq", "EEG8Nl4mUCP5n3Hlp7DD9mLhAb1vjNJk"};
    public boolean A00;
    public final SparseBooleanArray A01 = new SparseBooleanArray();

    public final C1095Kb A00(int i2) {
        AbstractC1131Ln.A08(!this.A00);
        this.A01.append(i2, true);
        return this;
    }

    public final C1095Kb A01(int i2, boolean z) {
        if (z) {
            C1095Kb c1095KbA00 = A00(i2);
            if (A02[2].length() != 20) {
                throw new RuntimeException();
            }
            A02[4] = "T7xmkUdaLIne0yF5owMg3GCob8tJwFRt";
            return c1095KbA00;
        }
        return this;
    }

    public final C1095Kb A02(C1096Kc c1096Kc) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = c1096Kc.A01(i2);
            A00(i3);
        }
        return this;
    }

    public final C1095Kb A03(int... iArr) {
        for (int i2 : iArr) {
            A00(i2);
        }
        return this;
    }

    public final C1096Kc A04() {
        AbstractC1131Ln.A08(!this.A00);
        this.A00 = true;
        return new C1096Kc(this.A01);
    }
}
