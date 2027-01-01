package com.bytedance.sdk.openadsdk.dj.sya;

import com.applovin.sdk.AppLovinWebViewActivity;
import com.bytedance.sdk.openadsdk.utils.oby;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.dj.sya.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0127ycx {
        public static final String dj;
        public static final String lt;
        public static final String lud;
        public static final String sya;
        public static final String ycx;
        public static final String zb;

        static {
            CharSequence[] charSequenceArr = {oby.rmf(), "load_start"};
            StringBuilder sb = new StringBuilder();
            sb.append(charSequenceArr[0]);
            sb.append((CharSequence) "_");
            sb.append(charSequenceArr[1]);
            ycx = sb.toString();
            CharSequence[] charSequenceArr2 = {oby.rmf(), "load_finish"};
            StringBuilder sb2 = new StringBuilder();
            sb2.append(charSequenceArr2[0]);
            sb2.append((CharSequence) "_");
            sb2.append(charSequenceArr2[1]);
            zb = sb2.toString();
            CharSequence[] charSequenceArr3 = {oby.rmf(), AppLovinWebViewActivity.INTENT_EXTRA_KEY_LOAD_URL};
            StringBuilder sb3 = new StringBuilder();
            sb3.append(charSequenceArr3[0]);
            sb3.append((CharSequence) "_");
            sb3.append(charSequenceArr3[1]);
            sya = sb3.toString();
            CharSequence[] charSequenceArr4 = {oby.rmf(), oby.av()};
            StringBuilder sb4 = new StringBuilder();
            sb4.append(charSequenceArr4[0]);
            sb4.append((CharSequence) "_");
            sb4.append(charSequenceArr4[1]);
            dj = sb4.toString();
            CharSequence[] charSequenceArr5 = {oby.rmf(), oby.av(), "show"};
            StringBuilder sb5 = new StringBuilder();
            sb5.append(charSequenceArr5[0]);
            for (int i2 = 1; i2 < 3; i2++) {
                sb5.append((CharSequence) "_");
                sb5.append(charSequenceArr5[i2]);
            }
            lud = sb5.toString();
            CharSequence[] charSequenceArr6 = {oby.rmf(), oby.av(), "progress"};
            StringBuilder sb6 = new StringBuilder();
            sb6.append(charSequenceArr6[0]);
            for (int i3 = 1; i3 < 3; i3++) {
                sb6.append((CharSequence) "_");
                sb6.append(charSequenceArr6[i3]);
            }
            lt = sb6.toString();
        }
    }
}
