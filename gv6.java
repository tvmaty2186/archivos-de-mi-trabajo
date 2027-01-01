package defpackage;

import com.explorestack.protobuf.adcom.Ad;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import io.bidmachine.LabelData;
import io.bidmachine.PrivacySheetData;
import io.bidmachine.TrackEventType;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class gv6 extends pw2 {
    public final bs8 d;
    public final ph6 e;
    public final s57 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv6(Ad ad) {
        super(ad);
        ad.getClass();
        bs8 bs8Var = new bs8(new mk3(15));
        this.d = bs8Var;
        this.e = new ph6(bs8Var, 11);
        this.f = new s57(8);
        Ad.Display.Native r8 = ad.getDisplay().getNative();
        r8.getClass();
        Ad.Display.Native.LinkAsset link = r8.getLink();
        if (link != null && link != Ad.Display.Native.LinkAsset.getDefaultInstance()) {
            Map mapA = a();
            String url = link.getUrl();
            url.getClass();
            ((ConcurrentHashMap) mapA).put("clickUrl", url);
            int trkrCount = link.getTrkrCount();
            for (int i2 = 0; i2 < trkrCount; i2++) {
                TrackEventType trackEventType = TrackEventType.Click;
                String trkr = link.getTrkr(i2);
                trackEventType.getClass();
                lb0.c(this.b, trackEventType, trkr);
            }
        }
        for (Ad.Display.Native.Asset asset : r8.getAssetList()) {
            int id = asset.getId();
            if (id == 4) {
                Ad.Display.Native.Asset.VideoAsset defaultInstance = Ad.Display.Native.Asset.VideoAsset.getDefaultInstance();
                defaultInstance.getClass();
                if (!Intrinsics.b(asset.getVideo().getCurl(), defaultInstance.getCurl())) {
                    Map mapA2 = a();
                    String curl = asset.getVideo().getCurl();
                    curl.getClass();
                    ((ConcurrentHashMap) mapA2).put("videoUrl", curl);
                }
                if (!Intrinsics.b(asset.getVideo().getAdm(), defaultInstance.getAdm())) {
                    Map mapA3 = a();
                    String adm = asset.getVideo().getAdm();
                    adm.getClass();
                    ((ConcurrentHashMap) mapA3).put("videoAdm", adm);
                }
            } else if (id == 7) {
                Map mapA4 = a();
                String value = asset.getData().getValue();
                value.getClass();
                ((ConcurrentHashMap) mapA4).put(CampaignEx.JSON_KEY_STAR, Float.valueOf(Float.parseFloat(value)));
                Unit unit = Unit.a;
            } else if (id == 8) {
                Map mapA5 = a();
                String value2 = asset.getData().getValue();
                value2.getClass();
                ((ConcurrentHashMap) mapA5).put("cta", value2);
            } else if (id == 123) {
                Map mapA6 = a();
                String text = asset.getTitle().getText();
                text.getClass();
                ((ConcurrentHashMap) mapA6).put("title", text);
            } else if (id == 124) {
                Map mapA7 = a();
                String url2 = asset.getImage().getUrl();
                url2.getClass();
                ((ConcurrentHashMap) mapA7).put("iconUrl", url2);
            } else if (id == 127) {
                Map mapA8 = a();
                String value3 = asset.getData().getValue();
                value3.getClass();
                ((ConcurrentHashMap) mapA8).put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, value3);
            } else if (id != 128) {
                Object privacySheetData = null;
                switch (id) {
                    case 101:
                        bs8 bs8Var2 = this.d;
                        Ad.Display.Native.Asset.LabelAsset label = asset.getLabel();
                        label.getClass();
                        LabelData labelDataL = bs8Var2.l(label);
                        if (labelDataL != null) {
                            ((ConcurrentHashMap) a()).put("adLabel", labelDataL);
                        }
                        break;
                    case 102:
                        ph6 ph6Var = this.e;
                        ph6Var.getClass();
                        try {
                            String value4 = asset.getData().getValue();
                            value4.getClass();
                            h78 h78VarH = f6c.H(value4);
                            if (h78VarH != null) {
                                bs8 bs8Var3 = (bs8) ph6Var.b;
                                Ad.Display.Native.Asset.LabelAsset label2 = asset.getLabel();
                                label2.getClass();
                                LabelData labelDataL2 = bs8Var3.l(label2);
                                if (labelDataL2 != null) {
                                    privacySheetData = new PrivacySheetData(labelDataL2, h78VarH);
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        if (privacySheetData != null) {
                            ((ConcurrentHashMap) a()).put("privacySheet", privacySheetData);
                        }
                        break;
                    case 103:
                        this.f.getClass();
                        try {
                            if (asset.hasDisclaimer()) {
                                Ad.Display.Native.Asset.DisclaimerAsset disclaimer = asset.getDisclaimer();
                                String text2 = disclaimer.getText();
                                text2.getClass();
                                privacySheetData = new h5c(text2, x20.X(Integer.valueOf(disclaimer.getPercent()), 100.0f, 100.0f));
                            }
                        } catch (Throwable unused2) {
                        }
                        if (privacySheetData != null) {
                            ((ConcurrentHashMap) a()).put("disclaimer", privacySheetData);
                        }
                        break;
                }
            } else {
                Map mapA9 = a();
                String url3 = asset.getImage().getUrl();
                url3.getClass();
                ((ConcurrentHashMap) mapA9).put("imageUrl", url3);
            }
        }
    }

    @Override // defpackage.pw2, defpackage.md
    public final boolean b() {
        return true;
    }
}
