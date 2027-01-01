package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.AbstractMessage;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.StringValue;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.d3;
import com.explorestack.protobuf.e3;
import com.explorestack.protobuf.i5;
import com.explorestack.protobuf.j;
import com.explorestack.protobuf.k5;
import com.explorestack.protobuf.n;
import com.explorestack.protobuf.t3;
import com.explorestack.protobuf.y4;
import com.facebook.imageutils.TiffUtil;
import defpackage.do3;
import defpackage.g2;
import defpackage.il7;
import defpackage.k5c;
import defpackage.v64;
import defpackage.xy9;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class MaskedSignals extends GeneratedMessageV3 implements MaskedSignalsOrBuilder {
    public static final int ACCESS_FIELD_NUMBER = 39;
    public static final int ACCURACY_FIELD_NUMBER = 12;
    public static final int ATTS_FIELD_NUMBER = 44;
    public static final int BATTERYLEVEL_FIELD_NUMBER = 30;
    public static final int BUYERUID_FIELD_NUMBER = 5;
    public static final int CARRIER_FIELD_NUMBER = 7;
    public static final int CPUNAME_FIELD_NUMBER = 40;
    public static final int CPUVENDOR_FIELD_NUMBER = 41;
    public static final int DEVICENAME_FIELD_NUMBER = 34;
    public static final int DEVICE_CITY_FIELD_NUMBER = 16;
    public static final int DEVICE_LAT_FIELD_NUMBER = 10;
    public static final int DEVICE_LON_FIELD_NUMBER = 11;
    public static final int DEVICE_ZIP_FIELD_NUMBER = 14;
    public static final int DISKSPACE_FIELD_NUMBER = 26;
    public static final int EXTERNAL_USER_IDS_FIELD_NUMBER = 6;
    public static final int FREEMEM_FIELD_NUMBER = 29;
    public static final int GENDER_FIELD_NUMBER = 46;
    public static final int GPUNAME_FIELD_NUMBER = 42;
    public static final int GPUVENDOR_FIELD_NUMBER = 43;
    public static final int HEADSETNAME_FIELD_NUMBER = 32;
    public static final int HWV_FIELD_NUMBER = 22;
    public static final int IFA_FIELD_NUMBER = 1;
    public static final int IFV_FIELD_NUMBER = 3;
    public static final int INPUTLANGUAGE_FIELD_NUMBER = 38;
    public static final int KEYWORDS_FIELD_NUMBER = 47;
    public static final int LASTBOOTUP_FIELD_NUMBER = 35;
    public static final int LASTBOOTUP_HISTORY_FIELD_NUMBER = 48;
    public static final int LASTBOOTUP_V2_FIELD_NUMBER = 36;
    public static final int LASTFIX_FIELD_NUMBER = 13;
    public static final int LMT_FIELD_NUMBER = 2;
    public static final int MCCMNC_FIELD_NUMBER = 8;
    public static final int METRO_FIELD_NUMBER = 15;
    public static final int MODEL_FIELD_NUMBER = 21;
    public static final int PPI_FIELD_NUMBER = 23;
    public static final int PXRATIO_FIELD_NUMBER = 24;
    public static final int SCREENBRIGHT_FIELD_NUMBER = 31;
    public static final int SIM_CARRIER_FIELD_NUMBER = 9;
    public static final int TIME_FIELD_NUMBER = 37;
    public static final int TOTALDISK_FIELD_NUMBER = 27;
    public static final int TOTALMEM_FIELD_NUMBER = 28;
    public static final int UA_FIELD_NUMBER = 25;
    public static final int USER_CITY_FIELD_NUMBER = 20;
    public static final int USER_ID_FIELD_NUMBER = 4;
    public static final int USER_LAT_FIELD_NUMBER = 17;
    public static final int USER_LON_FIELD_NUMBER = 18;
    public static final int USER_ZIP_FIELD_NUMBER = 19;
    public static final int VOLUME_LEVEL_FIELD_NUMBER = 33;
    public static final int YOB_FIELD_NUMBER = 45;
    private static final long serialVersionUID = 0;
    private StringValue access_;
    private StringValue accuracy_;
    private StringValue atts_;
    private StringValue batterylevel_;
    private StringValue buyeruid_;
    private StringValue carrier_;
    private StringValue cpuname_;
    private StringValue cpuvendor_;
    private StringValue deviceCity_;
    private StringValue deviceLat_;
    private StringValue deviceLon_;
    private StringValue deviceZip_;
    private StringValue devicename_;
    private StringValue diskspace_;
    private StringValue externalUserIds_;
    private StringValue freemem_;
    private StringValue gender_;
    private StringValue gpuname_;
    private StringValue gpuvendor_;
    private StringValue headsetname_;
    private StringValue hwv_;
    private StringValue ifa_;
    private StringValue ifv_;
    private StringValue inputlanguage_;
    private StringValue keywords_;
    private StringValue lastbootupHistory_;
    private StringValue lastbootupV2_;
    private StringValue lastbootup_;
    private StringValue lastfix_;
    private StringValue lmt_;
    private StringValue mccmnc_;
    private byte memoizedIsInitialized;
    private StringValue metro_;
    private StringValue model_;
    private StringValue ppi_;
    private StringValue pxratio_;
    private StringValue screenbright_;
    private StringValue simCarrier_;
    private StringValue time_;
    private StringValue totaldisk_;
    private StringValue totalmem_;
    private StringValue ua_;
    private StringValue userCity_;
    private StringValue userId_;
    private StringValue userLat_;
    private StringValue userLon_;
    private StringValue userZip_;
    private StringValue volumeLevel_;
    private StringValue yob_;
    private static final MaskedSignals DEFAULT_INSTANCE = new MaskedSignals();
    private static final il7 PARSER = new g2() { // from class: io.bidmachine.protobuf.sdk.MaskedSignals.1
        @Override // defpackage.il7
        public MaskedSignals parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
            return new MaskedSignals(jVar, a2Var);
        }
    };

    private MaskedSignals(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        StringValue.Builder builder;
        this();
        a2Var.getClass();
        i5 i5VarB = k5.b();
        boolean z = false;
        while (!z) {
            try {
                try {
                    int iF = jVar.F();
                    switch (iF) {
                        case 0:
                            break;
                        case 10:
                            StringValue stringValue = this.ifa_;
                            builder = stringValue != null ? stringValue.toBuilder() : null;
                            StringValue stringValue2 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.ifa_ = stringValue2;
                            if (builder != null) {
                                builder.mergeFrom(stringValue2);
                                this.ifa_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 18:
                            StringValue stringValue3 = this.lmt_;
                            builder = stringValue3 != null ? stringValue3.toBuilder() : null;
                            StringValue stringValue4 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.lmt_ = stringValue4;
                            if (builder != null) {
                                builder.mergeFrom(stringValue4);
                                this.lmt_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 26:
                            StringValue stringValue5 = this.ifv_;
                            builder = stringValue5 != null ? stringValue5.toBuilder() : null;
                            StringValue stringValue6 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.ifv_ = stringValue6;
                            if (builder != null) {
                                builder.mergeFrom(stringValue6);
                                this.ifv_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 34:
                            StringValue stringValue7 = this.userId_;
                            builder = stringValue7 != null ? stringValue7.toBuilder() : null;
                            StringValue stringValue8 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.userId_ = stringValue8;
                            if (builder != null) {
                                builder.mergeFrom(stringValue8);
                                this.userId_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 42:
                            StringValue stringValue9 = this.buyeruid_;
                            builder = stringValue9 != null ? stringValue9.toBuilder() : null;
                            StringValue stringValue10 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.buyeruid_ = stringValue10;
                            if (builder != null) {
                                builder.mergeFrom(stringValue10);
                                this.buyeruid_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 50:
                            StringValue stringValue11 = this.externalUserIds_;
                            builder = stringValue11 != null ? stringValue11.toBuilder() : null;
                            StringValue stringValue12 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.externalUserIds_ = stringValue12;
                            if (builder != null) {
                                builder.mergeFrom(stringValue12);
                                this.externalUserIds_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 58:
                            StringValue stringValue13 = this.carrier_;
                            builder = stringValue13 != null ? stringValue13.toBuilder() : null;
                            StringValue stringValue14 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.carrier_ = stringValue14;
                            if (builder != null) {
                                builder.mergeFrom(stringValue14);
                                this.carrier_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 66:
                            StringValue stringValue15 = this.mccmnc_;
                            builder = stringValue15 != null ? stringValue15.toBuilder() : null;
                            StringValue stringValue16 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.mccmnc_ = stringValue16;
                            if (builder != null) {
                                builder.mergeFrom(stringValue16);
                                this.mccmnc_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 74:
                            StringValue stringValue17 = this.simCarrier_;
                            builder = stringValue17 != null ? stringValue17.toBuilder() : null;
                            StringValue stringValue18 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.simCarrier_ = stringValue18;
                            if (builder != null) {
                                builder.mergeFrom(stringValue18);
                                this.simCarrier_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 82:
                            StringValue stringValue19 = this.deviceLat_;
                            builder = stringValue19 != null ? stringValue19.toBuilder() : null;
                            StringValue stringValue20 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.deviceLat_ = stringValue20;
                            if (builder != null) {
                                builder.mergeFrom(stringValue20);
                                this.deviceLat_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 90:
                            StringValue stringValue21 = this.deviceLon_;
                            builder = stringValue21 != null ? stringValue21.toBuilder() : null;
                            StringValue stringValue22 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.deviceLon_ = stringValue22;
                            if (builder != null) {
                                builder.mergeFrom(stringValue22);
                                this.deviceLon_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 98:
                            StringValue stringValue23 = this.accuracy_;
                            builder = stringValue23 != null ? stringValue23.toBuilder() : null;
                            StringValue stringValue24 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.accuracy_ = stringValue24;
                            if (builder != null) {
                                builder.mergeFrom(stringValue24);
                                this.accuracy_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 106:
                            StringValue stringValue25 = this.lastfix_;
                            builder = stringValue25 != null ? stringValue25.toBuilder() : null;
                            StringValue stringValue26 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.lastfix_ = stringValue26;
                            if (builder != null) {
                                builder.mergeFrom(stringValue26);
                                this.lastfix_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 114:
                            StringValue stringValue27 = this.deviceZip_;
                            builder = stringValue27 != null ? stringValue27.toBuilder() : null;
                            StringValue stringValue28 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.deviceZip_ = stringValue28;
                            if (builder != null) {
                                builder.mergeFrom(stringValue28);
                                this.deviceZip_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case INVALID_ADS_ENDPOINT_VALUE:
                            StringValue stringValue29 = this.metro_;
                            builder = stringValue29 != null ? stringValue29.toBuilder() : null;
                            StringValue stringValue30 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.metro_ = stringValue30;
                            if (builder != null) {
                                builder.mergeFrom(stringValue30);
                                this.metro_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 130:
                            StringValue stringValue31 = this.deviceCity_;
                            builder = stringValue31 != null ? stringValue31.toBuilder() : null;
                            StringValue stringValue32 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.deviceCity_ = stringValue32;
                            if (builder != null) {
                                builder.mergeFrom(stringValue32);
                                this.deviceCity_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 138:
                            StringValue stringValue33 = this.userLat_;
                            builder = stringValue33 != null ? stringValue33.toBuilder() : null;
                            StringValue stringValue34 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.userLat_ = stringValue34;
                            if (builder != null) {
                                builder.mergeFrom(stringValue34);
                                this.userLat_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 146:
                            StringValue stringValue35 = this.userLon_;
                            builder = stringValue35 != null ? stringValue35.toBuilder() : null;
                            StringValue stringValue36 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.userLon_ = stringValue36;
                            if (builder != null) {
                                builder.mergeFrom(stringValue36);
                                this.userLon_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 154:
                            StringValue stringValue37 = this.userZip_;
                            builder = stringValue37 != null ? stringValue37.toBuilder() : null;
                            StringValue stringValue38 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.userZip_ = stringValue38;
                            if (builder != null) {
                                builder.mergeFrom(stringValue38);
                                this.userZip_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 162:
                            StringValue stringValue39 = this.userCity_;
                            builder = stringValue39 != null ? stringValue39.toBuilder() : null;
                            StringValue stringValue40 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.userCity_ = stringValue40;
                            if (builder != null) {
                                builder.mergeFrom(stringValue40);
                                this.userCity_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 170:
                            StringValue stringValue41 = this.model_;
                            builder = stringValue41 != null ? stringValue41.toBuilder() : null;
                            StringValue stringValue42 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.model_ = stringValue42;
                            if (builder != null) {
                                builder.mergeFrom(stringValue42);
                                this.model_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 178:
                            StringValue stringValue43 = this.hwv_;
                            builder = stringValue43 != null ? stringValue43.toBuilder() : null;
                            StringValue stringValue44 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.hwv_ = stringValue44;
                            if (builder != null) {
                                builder.mergeFrom(stringValue44);
                                this.hwv_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 186:
                            StringValue stringValue45 = this.ppi_;
                            builder = stringValue45 != null ? stringValue45.toBuilder() : null;
                            StringValue stringValue46 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.ppi_ = stringValue46;
                            if (builder != null) {
                                builder.mergeFrom(stringValue46);
                                this.ppi_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 194:
                            StringValue stringValue47 = this.pxratio_;
                            builder = stringValue47 != null ? stringValue47.toBuilder() : null;
                            StringValue stringValue48 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.pxratio_ = stringValue48;
                            if (builder != null) {
                                builder.mergeFrom(stringValue48);
                                this.pxratio_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 202:
                            StringValue stringValue49 = this.ua_;
                            builder = stringValue49 != null ? stringValue49.toBuilder() : null;
                            StringValue stringValue50 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.ua_ = stringValue50;
                            if (builder != null) {
                                builder.mergeFrom(stringValue50);
                                this.ua_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 210:
                            StringValue stringValue51 = this.diskspace_;
                            builder = stringValue51 != null ? stringValue51.toBuilder() : null;
                            StringValue stringValue52 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.diskspace_ = stringValue52;
                            if (builder != null) {
                                builder.mergeFrom(stringValue52);
                                this.diskspace_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 218:
                            StringValue stringValue53 = this.totaldisk_;
                            builder = stringValue53 != null ? stringValue53.toBuilder() : null;
                            StringValue stringValue54 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.totaldisk_ = stringValue54;
                            if (builder != null) {
                                builder.mergeFrom(stringValue54);
                                this.totaldisk_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case PRIVACY_ICON_FALLBACK_ERROR_VALUE:
                            StringValue stringValue55 = this.totalmem_;
                            builder = stringValue55 != null ? stringValue55.toBuilder() : null;
                            StringValue stringValue56 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.totalmem_ = stringValue56;
                            if (builder != null) {
                                builder.mergeFrom(stringValue56);
                                this.totalmem_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 234:
                            StringValue stringValue57 = this.freemem_;
                            builder = stringValue57 != null ? stringValue57.toBuilder() : null;
                            StringValue stringValue58 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.freemem_ = stringValue58;
                            if (builder != null) {
                                builder.mergeFrom(stringValue58);
                                this.freemem_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 242:
                            StringValue stringValue59 = this.batterylevel_;
                            builder = stringValue59 != null ? stringValue59.toBuilder() : null;
                            StringValue stringValue60 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.batterylevel_ = stringValue60;
                            if (builder != null) {
                                builder.mergeFrom(stringValue60);
                                this.batterylevel_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 250:
                            StringValue stringValue61 = this.screenbright_;
                            builder = stringValue61 != null ? stringValue61.toBuilder() : null;
                            StringValue stringValue62 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.screenbright_ = stringValue62;
                            if (builder != null) {
                                builder.mergeFrom(stringValue62);
                                this.screenbright_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 258:
                            StringValue stringValue63 = this.headsetname_;
                            builder = stringValue63 != null ? stringValue63.toBuilder() : null;
                            StringValue stringValue64 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.headsetname_ = stringValue64;
                            if (builder != null) {
                                builder.mergeFrom(stringValue64);
                                this.headsetname_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 266:
                            StringValue stringValue65 = this.volumeLevel_;
                            builder = stringValue65 != null ? stringValue65.toBuilder() : null;
                            StringValue stringValue66 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.volumeLevel_ = stringValue66;
                            if (builder != null) {
                                builder.mergeFrom(stringValue66);
                                this.volumeLevel_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case TiffUtil.TIFF_TAG_ORIENTATION /* 274 */:
                            StringValue stringValue67 = this.devicename_;
                            builder = stringValue67 != null ? stringValue67.toBuilder() : null;
                            StringValue stringValue68 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.devicename_ = stringValue68;
                            if (builder != null) {
                                builder.mergeFrom(stringValue68);
                                this.devicename_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 282:
                            StringValue stringValue69 = this.lastbootup_;
                            builder = stringValue69 != null ? stringValue69.toBuilder() : null;
                            StringValue stringValue70 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.lastbootup_ = stringValue70;
                            if (builder != null) {
                                builder.mergeFrom(stringValue70);
                                this.lastbootup_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 290:
                            StringValue stringValue71 = this.lastbootupV2_;
                            builder = stringValue71 != null ? stringValue71.toBuilder() : null;
                            StringValue stringValue72 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.lastbootupV2_ = stringValue72;
                            if (builder != null) {
                                builder.mergeFrom(stringValue72);
                                this.lastbootupV2_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 298:
                            StringValue stringValue73 = this.time_;
                            builder = stringValue73 != null ? stringValue73.toBuilder() : null;
                            StringValue stringValue74 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.time_ = stringValue74;
                            if (builder != null) {
                                builder.mergeFrom(stringValue74);
                                this.time_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 306:
                            StringValue stringValue75 = this.inputlanguage_;
                            builder = stringValue75 != null ? stringValue75.toBuilder() : null;
                            StringValue stringValue76 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.inputlanguage_ = stringValue76;
                            if (builder != null) {
                                builder.mergeFrom(stringValue76);
                                this.inputlanguage_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case LINK_COMMAND_OPEN_FAILED_VALUE:
                            StringValue stringValue77 = this.access_;
                            builder = stringValue77 != null ? stringValue77.toBuilder() : null;
                            StringValue stringValue78 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.access_ = stringValue78;
                            if (builder != null) {
                                builder.mergeFrom(stringValue78);
                                this.access_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case MRAID_UNRECOGNIZED_COMMAND_VALUE:
                            StringValue stringValue79 = this.cpuname_;
                            builder = stringValue79 != null ? stringValue79.toBuilder() : null;
                            StringValue stringValue80 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.cpuname_ = stringValue80;
                            if (builder != null) {
                                builder.mergeFrom(stringValue80);
                                this.cpuname_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 330:
                            StringValue stringValue81 = this.cpuvendor_;
                            builder = stringValue81 != null ? stringValue81.toBuilder() : null;
                            StringValue stringValue82 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.cpuvendor_ = stringValue82;
                            if (builder != null) {
                                builder.mergeFrom(stringValue82);
                                this.cpuvendor_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 338:
                            StringValue stringValue83 = this.gpuname_;
                            builder = stringValue83 != null ? stringValue83.toBuilder() : null;
                            StringValue stringValue84 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.gpuname_ = stringValue84;
                            if (builder != null) {
                                builder.mergeFrom(stringValue84);
                                this.gpuname_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 346:
                            StringValue stringValue85 = this.gpuvendor_;
                            builder = stringValue85 != null ? stringValue85.toBuilder() : null;
                            StringValue stringValue86 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.gpuvendor_ = stringValue86;
                            if (builder != null) {
                                builder.mergeFrom(stringValue86);
                                this.gpuvendor_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 354:
                            StringValue stringValue87 = this.atts_;
                            builder = stringValue87 != null ? stringValue87.toBuilder() : null;
                            StringValue stringValue88 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.atts_ = stringValue88;
                            if (builder != null) {
                                builder.mergeFrom(stringValue88);
                                this.atts_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 362:
                            StringValue stringValue89 = this.yob_;
                            builder = stringValue89 != null ? stringValue89.toBuilder() : null;
                            StringValue stringValue90 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.yob_ = stringValue90;
                            if (builder != null) {
                                builder.mergeFrom(stringValue90);
                                this.yob_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 370:
                            StringValue stringValue91 = this.gender_;
                            builder = stringValue91 != null ? stringValue91.toBuilder() : null;
                            StringValue stringValue92 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.gender_ = stringValue92;
                            if (builder != null) {
                                builder.mergeFrom(stringValue92);
                                this.gender_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 378:
                            StringValue stringValue93 = this.keywords_;
                            builder = stringValue93 != null ? stringValue93.toBuilder() : null;
                            StringValue stringValue94 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.keywords_ = stringValue94;
                            if (builder != null) {
                                builder.mergeFrom(stringValue94);
                                this.keywords_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        case 386:
                            StringValue stringValue95 = this.lastbootupHistory_;
                            builder = stringValue95 != null ? stringValue95.toBuilder() : null;
                            StringValue stringValue96 = (StringValue) jVar.v(StringValue.parser(), a2Var);
                            this.lastbootupHistory_ = stringValue96;
                            if (builder != null) {
                                builder.mergeFrom(stringValue96);
                                this.lastbootupHistory_ = builder.buildPartial();
                            } else {
                                continue;
                            }
                            break;
                        default:
                            if (!parseUnknownField(jVar, i5VarB, a2Var, iF)) {
                                break;
                            }
                            break;
                    }
                    z = true;
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(this);
                } catch (IOException e2) {
                    throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                }
            } catch (Throwable th) {
                this.unknownFields = i5VarB.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        this.unknownFields = i5VarB.build();
        makeExtensionsImmutable();
    }

    public static MaskedSignals getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SDKContextProto.internal_static_bidmachine_protobuf_sdk_context_MaskedSignals_descriptor;
    }

    public static Builder newBuilder(MaskedSignals maskedSignals) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(maskedSignals);
    }

    public static MaskedSignals parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (MaskedSignals) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static MaskedSignals parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (MaskedSignals) PARSER.parseFrom(byteBuffer);
    }

    public static il7 parser() {
        return PARSER;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MaskedSignals)) {
            return super.equals(obj);
        }
        MaskedSignals maskedSignals = (MaskedSignals) obj;
        if (hasIfa() != maskedSignals.hasIfa()) {
            return false;
        }
        if ((hasIfa() && !getIfa().equals(maskedSignals.getIfa())) || hasLmt() != maskedSignals.hasLmt()) {
            return false;
        }
        if ((hasLmt() && !getLmt().equals(maskedSignals.getLmt())) || hasIfv() != maskedSignals.hasIfv()) {
            return false;
        }
        if ((hasIfv() && !getIfv().equals(maskedSignals.getIfv())) || hasUserId() != maskedSignals.hasUserId()) {
            return false;
        }
        if ((hasUserId() && !getUserId().equals(maskedSignals.getUserId())) || hasBuyeruid() != maskedSignals.hasBuyeruid()) {
            return false;
        }
        if ((hasBuyeruid() && !getBuyeruid().equals(maskedSignals.getBuyeruid())) || hasExternalUserIds() != maskedSignals.hasExternalUserIds()) {
            return false;
        }
        if ((hasExternalUserIds() && !getExternalUserIds().equals(maskedSignals.getExternalUserIds())) || hasCarrier() != maskedSignals.hasCarrier()) {
            return false;
        }
        if ((hasCarrier() && !getCarrier().equals(maskedSignals.getCarrier())) || hasMccmnc() != maskedSignals.hasMccmnc()) {
            return false;
        }
        if ((hasMccmnc() && !getMccmnc().equals(maskedSignals.getMccmnc())) || hasSimCarrier() != maskedSignals.hasSimCarrier()) {
            return false;
        }
        if ((hasSimCarrier() && !getSimCarrier().equals(maskedSignals.getSimCarrier())) || hasDeviceLat() != maskedSignals.hasDeviceLat()) {
            return false;
        }
        if ((hasDeviceLat() && !getDeviceLat().equals(maskedSignals.getDeviceLat())) || hasDeviceLon() != maskedSignals.hasDeviceLon()) {
            return false;
        }
        if ((hasDeviceLon() && !getDeviceLon().equals(maskedSignals.getDeviceLon())) || hasAccuracy() != maskedSignals.hasAccuracy()) {
            return false;
        }
        if ((hasAccuracy() && !getAccuracy().equals(maskedSignals.getAccuracy())) || hasLastfix() != maskedSignals.hasLastfix()) {
            return false;
        }
        if ((hasLastfix() && !getLastfix().equals(maskedSignals.getLastfix())) || hasDeviceZip() != maskedSignals.hasDeviceZip()) {
            return false;
        }
        if ((hasDeviceZip() && !getDeviceZip().equals(maskedSignals.getDeviceZip())) || hasMetro() != maskedSignals.hasMetro()) {
            return false;
        }
        if ((hasMetro() && !getMetro().equals(maskedSignals.getMetro())) || hasDeviceCity() != maskedSignals.hasDeviceCity()) {
            return false;
        }
        if ((hasDeviceCity() && !getDeviceCity().equals(maskedSignals.getDeviceCity())) || hasUserLat() != maskedSignals.hasUserLat()) {
            return false;
        }
        if ((hasUserLat() && !getUserLat().equals(maskedSignals.getUserLat())) || hasUserLon() != maskedSignals.hasUserLon()) {
            return false;
        }
        if ((hasUserLon() && !getUserLon().equals(maskedSignals.getUserLon())) || hasUserZip() != maskedSignals.hasUserZip()) {
            return false;
        }
        if ((hasUserZip() && !getUserZip().equals(maskedSignals.getUserZip())) || hasUserCity() != maskedSignals.hasUserCity()) {
            return false;
        }
        if ((hasUserCity() && !getUserCity().equals(maskedSignals.getUserCity())) || hasModel() != maskedSignals.hasModel()) {
            return false;
        }
        if ((hasModel() && !getModel().equals(maskedSignals.getModel())) || hasHwv() != maskedSignals.hasHwv()) {
            return false;
        }
        if ((hasHwv() && !getHwv().equals(maskedSignals.getHwv())) || hasPpi() != maskedSignals.hasPpi()) {
            return false;
        }
        if ((hasPpi() && !getPpi().equals(maskedSignals.getPpi())) || hasPxratio() != maskedSignals.hasPxratio()) {
            return false;
        }
        if ((hasPxratio() && !getPxratio().equals(maskedSignals.getPxratio())) || hasUa() != maskedSignals.hasUa()) {
            return false;
        }
        if ((hasUa() && !getUa().equals(maskedSignals.getUa())) || hasDiskspace() != maskedSignals.hasDiskspace()) {
            return false;
        }
        if ((hasDiskspace() && !getDiskspace().equals(maskedSignals.getDiskspace())) || hasTotaldisk() != maskedSignals.hasTotaldisk()) {
            return false;
        }
        if ((hasTotaldisk() && !getTotaldisk().equals(maskedSignals.getTotaldisk())) || hasTotalmem() != maskedSignals.hasTotalmem()) {
            return false;
        }
        if ((hasTotalmem() && !getTotalmem().equals(maskedSignals.getTotalmem())) || hasFreemem() != maskedSignals.hasFreemem()) {
            return false;
        }
        if ((hasFreemem() && !getFreemem().equals(maskedSignals.getFreemem())) || hasBatterylevel() != maskedSignals.hasBatterylevel()) {
            return false;
        }
        if ((hasBatterylevel() && !getBatterylevel().equals(maskedSignals.getBatterylevel())) || hasScreenbright() != maskedSignals.hasScreenbright()) {
            return false;
        }
        if ((hasScreenbright() && !getScreenbright().equals(maskedSignals.getScreenbright())) || hasHeadsetname() != maskedSignals.hasHeadsetname()) {
            return false;
        }
        if ((hasHeadsetname() && !getHeadsetname().equals(maskedSignals.getHeadsetname())) || hasVolumeLevel() != maskedSignals.hasVolumeLevel()) {
            return false;
        }
        if ((hasVolumeLevel() && !getVolumeLevel().equals(maskedSignals.getVolumeLevel())) || hasDevicename() != maskedSignals.hasDevicename()) {
            return false;
        }
        if ((hasDevicename() && !getDevicename().equals(maskedSignals.getDevicename())) || hasLastbootup() != maskedSignals.hasLastbootup()) {
            return false;
        }
        if ((hasLastbootup() && !getLastbootup().equals(maskedSignals.getLastbootup())) || hasLastbootupV2() != maskedSignals.hasLastbootupV2()) {
            return false;
        }
        if ((hasLastbootupV2() && !getLastbootupV2().equals(maskedSignals.getLastbootupV2())) || hasLastbootupHistory() != maskedSignals.hasLastbootupHistory()) {
            return false;
        }
        if ((hasLastbootupHistory() && !getLastbootupHistory().equals(maskedSignals.getLastbootupHistory())) || hasTime() != maskedSignals.hasTime()) {
            return false;
        }
        if ((hasTime() && !getTime().equals(maskedSignals.getTime())) || hasInputlanguage() != maskedSignals.hasInputlanguage()) {
            return false;
        }
        if ((hasInputlanguage() && !getInputlanguage().equals(maskedSignals.getInputlanguage())) || hasAccess() != maskedSignals.hasAccess()) {
            return false;
        }
        if ((hasAccess() && !getAccess().equals(maskedSignals.getAccess())) || hasCpuname() != maskedSignals.hasCpuname()) {
            return false;
        }
        if ((hasCpuname() && !getCpuname().equals(maskedSignals.getCpuname())) || hasCpuvendor() != maskedSignals.hasCpuvendor()) {
            return false;
        }
        if ((hasCpuvendor() && !getCpuvendor().equals(maskedSignals.getCpuvendor())) || hasGpuname() != maskedSignals.hasGpuname()) {
            return false;
        }
        if ((hasGpuname() && !getGpuname().equals(maskedSignals.getGpuname())) || hasGpuvendor() != maskedSignals.hasGpuvendor()) {
            return false;
        }
        if ((hasGpuvendor() && !getGpuvendor().equals(maskedSignals.getGpuvendor())) || hasAtts() != maskedSignals.hasAtts()) {
            return false;
        }
        if ((hasAtts() && !getAtts().equals(maskedSignals.getAtts())) || hasYob() != maskedSignals.hasYob()) {
            return false;
        }
        if ((hasYob() && !getYob().equals(maskedSignals.getYob())) || hasGender() != maskedSignals.hasGender()) {
            return false;
        }
        if ((!hasGender() || getGender().equals(maskedSignals.getGender())) && hasKeywords() == maskedSignals.hasKeywords()) {
            return (!hasKeywords() || getKeywords().equals(maskedSignals.getKeywords())) && this.unknownFields.equals(maskedSignals.unknownFields);
        }
        return false;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getAccess() {
        StringValue stringValue = this.access_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getAccessOrBuilder() {
        return getAccess();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getAccuracy() {
        StringValue stringValue = this.accuracy_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getAccuracyOrBuilder() {
        return getAccuracy();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getAtts() {
        StringValue stringValue = this.atts_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getAttsOrBuilder() {
        return getAtts();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getBatterylevel() {
        StringValue stringValue = this.batterylevel_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getBatterylevelOrBuilder() {
        return getBatterylevel();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getBuyeruid() {
        StringValue stringValue = this.buyeruid_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getBuyeruidOrBuilder() {
        return getBuyeruid();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getCarrier() {
        StringValue stringValue = this.carrier_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getCarrierOrBuilder() {
        return getCarrier();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getCpuname() {
        StringValue stringValue = this.cpuname_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getCpunameOrBuilder() {
        return getCpuname();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getCpuvendor() {
        StringValue stringValue = this.cpuvendor_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getCpuvendorOrBuilder() {
        return getCpuvendor();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getDeviceCity() {
        StringValue stringValue = this.deviceCity_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getDeviceCityOrBuilder() {
        return getDeviceCity();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getDeviceLat() {
        StringValue stringValue = this.deviceLat_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getDeviceLatOrBuilder() {
        return getDeviceLat();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getDeviceLon() {
        StringValue stringValue = this.deviceLon_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getDeviceLonOrBuilder() {
        return getDeviceLon();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getDeviceZip() {
        StringValue stringValue = this.deviceZip_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getDeviceZipOrBuilder() {
        return getDeviceZip();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getDevicename() {
        StringValue stringValue = this.devicename_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getDevicenameOrBuilder() {
        return getDevicename();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getDiskspace() {
        StringValue stringValue = this.diskspace_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getDiskspaceOrBuilder() {
        return getDiskspace();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getExternalUserIds() {
        StringValue stringValue = this.externalUserIds_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getExternalUserIdsOrBuilder() {
        return getExternalUserIds();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getFreemem() {
        StringValue stringValue = this.freemem_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getFreememOrBuilder() {
        return getFreemem();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getGender() {
        StringValue stringValue = this.gender_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getGenderOrBuilder() {
        return getGender();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getGpuname() {
        StringValue stringValue = this.gpuname_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getGpunameOrBuilder() {
        return getGpuname();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getGpuvendor() {
        StringValue stringValue = this.gpuvendor_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getGpuvendorOrBuilder() {
        return getGpuvendor();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getHeadsetname() {
        StringValue stringValue = this.headsetname_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getHeadsetnameOrBuilder() {
        return getHeadsetname();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getHwv() {
        StringValue stringValue = this.hwv_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getHwvOrBuilder() {
        return getHwv();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getIfa() {
        StringValue stringValue = this.ifa_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getIfaOrBuilder() {
        return getIfa();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getIfv() {
        StringValue stringValue = this.ifv_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getIfvOrBuilder() {
        return getIfv();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getInputlanguage() {
        StringValue stringValue = this.inputlanguage_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getInputlanguageOrBuilder() {
        return getInputlanguage();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getKeywords() {
        StringValue stringValue = this.keywords_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getKeywordsOrBuilder() {
        return getKeywords();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getLastbootup() {
        StringValue stringValue = this.lastbootup_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getLastbootupHistory() {
        StringValue stringValue = this.lastbootupHistory_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getLastbootupHistoryOrBuilder() {
        return getLastbootupHistory();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getLastbootupOrBuilder() {
        return getLastbootup();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getLastbootupV2() {
        StringValue stringValue = this.lastbootupV2_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getLastbootupV2OrBuilder() {
        return getLastbootupV2();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getLastfix() {
        StringValue stringValue = this.lastfix_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getLastfixOrBuilder() {
        return getLastfix();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getLmt() {
        StringValue stringValue = this.lmt_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getLmtOrBuilder() {
        return getLmt();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getMccmnc() {
        StringValue stringValue = this.mccmnc_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getMccmncOrBuilder() {
        return getMccmnc();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getMetro() {
        StringValue stringValue = this.metro_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getMetroOrBuilder() {
        return getMetro();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getModel() {
        StringValue stringValue = this.model_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getModelOrBuilder() {
        return getModel();
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public il7 getParserForType() {
        return PARSER;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getPpi() {
        StringValue stringValue = this.ppi_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getPpiOrBuilder() {
        return getPpi();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getPxratio() {
        StringValue stringValue = this.pxratio_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getPxratioOrBuilder() {
        return getPxratio();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getScreenbright() {
        StringValue stringValue = this.screenbright_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getScreenbrightOrBuilder() {
        return getScreenbright();
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iO = this.ifa_ != null ? n.o(1, getIfa()) : 0;
        if (this.lmt_ != null) {
            iO += n.o(2, getLmt());
        }
        if (this.ifv_ != null) {
            iO += n.o(3, getIfv());
        }
        if (this.userId_ != null) {
            iO += n.o(4, getUserId());
        }
        if (this.buyeruid_ != null) {
            iO += n.o(5, getBuyeruid());
        }
        if (this.externalUserIds_ != null) {
            iO += n.o(6, getExternalUserIds());
        }
        if (this.carrier_ != null) {
            iO += n.o(7, getCarrier());
        }
        if (this.mccmnc_ != null) {
            iO += n.o(8, getMccmnc());
        }
        if (this.simCarrier_ != null) {
            iO += n.o(9, getSimCarrier());
        }
        if (this.deviceLat_ != null) {
            iO += n.o(10, getDeviceLat());
        }
        if (this.deviceLon_ != null) {
            iO += n.o(11, getDeviceLon());
        }
        if (this.accuracy_ != null) {
            iO += n.o(12, getAccuracy());
        }
        if (this.lastfix_ != null) {
            iO += n.o(13, getLastfix());
        }
        if (this.deviceZip_ != null) {
            iO += n.o(14, getDeviceZip());
        }
        if (this.metro_ != null) {
            iO += n.o(15, getMetro());
        }
        if (this.deviceCity_ != null) {
            iO += n.o(16, getDeviceCity());
        }
        if (this.userLat_ != null) {
            iO += n.o(17, getUserLat());
        }
        if (this.userLon_ != null) {
            iO += n.o(18, getUserLon());
        }
        if (this.userZip_ != null) {
            iO += n.o(19, getUserZip());
        }
        if (this.userCity_ != null) {
            iO += n.o(20, getUserCity());
        }
        if (this.model_ != null) {
            iO += n.o(21, getModel());
        }
        if (this.hwv_ != null) {
            iO += n.o(22, getHwv());
        }
        if (this.ppi_ != null) {
            iO += n.o(23, getPpi());
        }
        if (this.pxratio_ != null) {
            iO += n.o(24, getPxratio());
        }
        if (this.ua_ != null) {
            iO += n.o(25, getUa());
        }
        if (this.diskspace_ != null) {
            iO += n.o(26, getDiskspace());
        }
        if (this.totaldisk_ != null) {
            iO += n.o(27, getTotaldisk());
        }
        if (this.totalmem_ != null) {
            iO += n.o(28, getTotalmem());
        }
        if (this.freemem_ != null) {
            iO += n.o(29, getFreemem());
        }
        if (this.batterylevel_ != null) {
            iO += n.o(30, getBatterylevel());
        }
        if (this.screenbright_ != null) {
            iO += n.o(31, getScreenbright());
        }
        if (this.headsetname_ != null) {
            iO += n.o(32, getHeadsetname());
        }
        if (this.volumeLevel_ != null) {
            iO += n.o(33, getVolumeLevel());
        }
        if (this.devicename_ != null) {
            iO += n.o(34, getDevicename());
        }
        if (this.lastbootup_ != null) {
            iO += n.o(35, getLastbootup());
        }
        if (this.lastbootupV2_ != null) {
            iO += n.o(36, getLastbootupV2());
        }
        if (this.time_ != null) {
            iO += n.o(37, getTime());
        }
        if (this.inputlanguage_ != null) {
            iO += n.o(38, getInputlanguage());
        }
        if (this.access_ != null) {
            iO += n.o(39, getAccess());
        }
        if (this.cpuname_ != null) {
            iO += n.o(40, getCpuname());
        }
        if (this.cpuvendor_ != null) {
            iO += n.o(41, getCpuvendor());
        }
        if (this.gpuname_ != null) {
            iO += n.o(42, getGpuname());
        }
        if (this.gpuvendor_ != null) {
            iO += n.o(43, getGpuvendor());
        }
        if (this.atts_ != null) {
            iO += n.o(44, getAtts());
        }
        if (this.yob_ != null) {
            iO += n.o(45, getYob());
        }
        if (this.gender_ != null) {
            iO += n.o(46, getGender());
        }
        if (this.keywords_ != null) {
            iO += n.o(47, getKeywords());
        }
        if (this.lastbootupHistory_ != null) {
            iO += n.o(48, getLastbootupHistory());
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iO;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getSimCarrier() {
        StringValue stringValue = this.simCarrier_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getSimCarrierOrBuilder() {
        return getSimCarrier();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getTime() {
        StringValue stringValue = this.time_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getTimeOrBuilder() {
        return getTime();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getTotaldisk() {
        StringValue stringValue = this.totaldisk_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getTotaldiskOrBuilder() {
        return getTotaldisk();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getTotalmem() {
        StringValue stringValue = this.totalmem_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getTotalmemOrBuilder() {
        return getTotalmem();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getUa() {
        StringValue stringValue = this.ua_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getUaOrBuilder() {
        return getUa();
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.MessageOrBuilder
    public final k5 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getUserCity() {
        StringValue stringValue = this.userCity_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getUserCityOrBuilder() {
        return getUserCity();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getUserId() {
        StringValue stringValue = this.userId_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getUserIdOrBuilder() {
        return getUserId();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getUserLat() {
        StringValue stringValue = this.userLat_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getUserLatOrBuilder() {
        return getUserLat();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getUserLon() {
        StringValue stringValue = this.userLon_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getUserLonOrBuilder() {
        return getUserLon();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getUserZip() {
        StringValue stringValue = this.userZip_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getUserZipOrBuilder() {
        return getUserZip();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getVolumeLevel() {
        StringValue stringValue = this.volumeLevel_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getVolumeLevelOrBuilder() {
        return getVolumeLevel();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public StringValue getYob() {
        StringValue stringValue = this.yob_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public xy9 getYobOrBuilder() {
        return getYob();
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasAccess() {
        return this.access_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasAccuracy() {
        return this.accuracy_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasAtts() {
        return this.atts_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasBatterylevel() {
        return this.batterylevel_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasBuyeruid() {
        return this.buyeruid_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasCarrier() {
        return this.carrier_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasCpuname() {
        return this.cpuname_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasCpuvendor() {
        return this.cpuvendor_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasDeviceCity() {
        return this.deviceCity_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasDeviceLat() {
        return this.deviceLat_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasDeviceLon() {
        return this.deviceLon_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasDeviceZip() {
        return this.deviceZip_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasDevicename() {
        return this.devicename_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasDiskspace() {
        return this.diskspace_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasExternalUserIds() {
        return this.externalUserIds_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasFreemem() {
        return this.freemem_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasGender() {
        return this.gender_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasGpuname() {
        return this.gpuname_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasGpuvendor() {
        return this.gpuvendor_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasHeadsetname() {
        return this.headsetname_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasHwv() {
        return this.hwv_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasIfa() {
        return this.ifa_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasIfv() {
        return this.ifv_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasInputlanguage() {
        return this.inputlanguage_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasKeywords() {
        return this.keywords_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasLastbootup() {
        return this.lastbootup_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasLastbootupHistory() {
        return this.lastbootupHistory_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasLastbootupV2() {
        return this.lastbootupV2_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasLastfix() {
        return this.lastfix_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasLmt() {
        return this.lmt_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasMccmnc() {
        return this.mccmnc_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasMetro() {
        return this.metro_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasModel() {
        return this.model_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasPpi() {
        return this.ppi_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasPxratio() {
        return this.pxratio_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasScreenbright() {
        return this.screenbright_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasSimCarrier() {
        return this.simCarrier_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasTime() {
        return this.time_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasTotaldisk() {
        return this.totaldisk_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasTotalmem() {
        return this.totalmem_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasUa() {
        return this.ua_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasUserCity() {
        return this.userCity_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasUserId() {
        return this.userId_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasUserLat() {
        return this.userLat_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasUserLon() {
        return this.userLon_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasUserZip() {
        return this.userZip_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasVolumeLevel() {
        return this.volumeLevel_ != null;
    }

    @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
    public boolean hasYob() {
        return this.yob_ != null;
    }

    @Override // com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.Message
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasIfa()) {
            iHashCode = k5c.b(iHashCode, 37, 1, 53) + getIfa().hashCode();
        }
        if (hasLmt()) {
            iHashCode = k5c.b(iHashCode, 37, 2, 53) + getLmt().hashCode();
        }
        if (hasIfv()) {
            iHashCode = k5c.b(iHashCode, 37, 3, 53) + getIfv().hashCode();
        }
        if (hasUserId()) {
            iHashCode = k5c.b(iHashCode, 37, 4, 53) + getUserId().hashCode();
        }
        if (hasBuyeruid()) {
            iHashCode = k5c.b(iHashCode, 37, 5, 53) + getBuyeruid().hashCode();
        }
        if (hasExternalUserIds()) {
            iHashCode = k5c.b(iHashCode, 37, 6, 53) + getExternalUserIds().hashCode();
        }
        if (hasCarrier()) {
            iHashCode = k5c.b(iHashCode, 37, 7, 53) + getCarrier().hashCode();
        }
        if (hasMccmnc()) {
            iHashCode = k5c.b(iHashCode, 37, 8, 53) + getMccmnc().hashCode();
        }
        if (hasSimCarrier()) {
            iHashCode = k5c.b(iHashCode, 37, 9, 53) + getSimCarrier().hashCode();
        }
        if (hasDeviceLat()) {
            iHashCode = k5c.b(iHashCode, 37, 10, 53) + getDeviceLat().hashCode();
        }
        if (hasDeviceLon()) {
            iHashCode = k5c.b(iHashCode, 37, 11, 53) + getDeviceLon().hashCode();
        }
        if (hasAccuracy()) {
            iHashCode = k5c.b(iHashCode, 37, 12, 53) + getAccuracy().hashCode();
        }
        if (hasLastfix()) {
            iHashCode = k5c.b(iHashCode, 37, 13, 53) + getLastfix().hashCode();
        }
        if (hasDeviceZip()) {
            iHashCode = k5c.b(iHashCode, 37, 14, 53) + getDeviceZip().hashCode();
        }
        if (hasMetro()) {
            iHashCode = k5c.b(iHashCode, 37, 15, 53) + getMetro().hashCode();
        }
        if (hasDeviceCity()) {
            iHashCode = k5c.b(iHashCode, 37, 16, 53) + getDeviceCity().hashCode();
        }
        if (hasUserLat()) {
            iHashCode = k5c.b(iHashCode, 37, 17, 53) + getUserLat().hashCode();
        }
        if (hasUserLon()) {
            iHashCode = k5c.b(iHashCode, 37, 18, 53) + getUserLon().hashCode();
        }
        if (hasUserZip()) {
            iHashCode = k5c.b(iHashCode, 37, 19, 53) + getUserZip().hashCode();
        }
        if (hasUserCity()) {
            iHashCode = k5c.b(iHashCode, 37, 20, 53) + getUserCity().hashCode();
        }
        if (hasModel()) {
            iHashCode = k5c.b(iHashCode, 37, 21, 53) + getModel().hashCode();
        }
        if (hasHwv()) {
            iHashCode = k5c.b(iHashCode, 37, 22, 53) + getHwv().hashCode();
        }
        if (hasPpi()) {
            iHashCode = k5c.b(iHashCode, 37, 23, 53) + getPpi().hashCode();
        }
        if (hasPxratio()) {
            iHashCode = k5c.b(iHashCode, 37, 24, 53) + getPxratio().hashCode();
        }
        if (hasUa()) {
            iHashCode = k5c.b(iHashCode, 37, 25, 53) + getUa().hashCode();
        }
        if (hasDiskspace()) {
            iHashCode = k5c.b(iHashCode, 37, 26, 53) + getDiskspace().hashCode();
        }
        if (hasTotaldisk()) {
            iHashCode = k5c.b(iHashCode, 37, 27, 53) + getTotaldisk().hashCode();
        }
        if (hasTotalmem()) {
            iHashCode = k5c.b(iHashCode, 37, 28, 53) + getTotalmem().hashCode();
        }
        if (hasFreemem()) {
            iHashCode = k5c.b(iHashCode, 37, 29, 53) + getFreemem().hashCode();
        }
        if (hasBatterylevel()) {
            iHashCode = k5c.b(iHashCode, 37, 30, 53) + getBatterylevel().hashCode();
        }
        if (hasScreenbright()) {
            iHashCode = k5c.b(iHashCode, 37, 31, 53) + getScreenbright().hashCode();
        }
        if (hasHeadsetname()) {
            iHashCode = k5c.b(iHashCode, 37, 32, 53) + getHeadsetname().hashCode();
        }
        if (hasVolumeLevel()) {
            iHashCode = k5c.b(iHashCode, 37, 33, 53) + getVolumeLevel().hashCode();
        }
        if (hasDevicename()) {
            iHashCode = k5c.b(iHashCode, 37, 34, 53) + getDevicename().hashCode();
        }
        if (hasLastbootup()) {
            iHashCode = k5c.b(iHashCode, 37, 35, 53) + getLastbootup().hashCode();
        }
        if (hasLastbootupV2()) {
            iHashCode = k5c.b(iHashCode, 37, 36, 53) + getLastbootupV2().hashCode();
        }
        if (hasLastbootupHistory()) {
            iHashCode = k5c.b(iHashCode, 37, 48, 53) + getLastbootupHistory().hashCode();
        }
        if (hasTime()) {
            iHashCode = k5c.b(iHashCode, 37, 37, 53) + getTime().hashCode();
        }
        if (hasInputlanguage()) {
            iHashCode = k5c.b(iHashCode, 37, 38, 53) + getInputlanguage().hashCode();
        }
        if (hasAccess()) {
            iHashCode = k5c.b(iHashCode, 37, 39, 53) + getAccess().hashCode();
        }
        if (hasCpuname()) {
            iHashCode = k5c.b(iHashCode, 37, 40, 53) + getCpuname().hashCode();
        }
        if (hasCpuvendor()) {
            iHashCode = k5c.b(iHashCode, 37, 41, 53) + getCpuvendor().hashCode();
        }
        if (hasGpuname()) {
            iHashCode = k5c.b(iHashCode, 37, 42, 53) + getGpuname().hashCode();
        }
        if (hasGpuvendor()) {
            iHashCode = k5c.b(iHashCode, 37, 43, 53) + getGpuvendor().hashCode();
        }
        if (hasAtts()) {
            iHashCode = k5c.b(iHashCode, 37, 44, 53) + getAtts().hashCode();
        }
        if (hasYob()) {
            iHashCode = k5c.b(iHashCode, 37, 45, 53) + getYob().hashCode();
        }
        if (hasGender()) {
            iHashCode = k5c.b(iHashCode, 37, 46, 53) + getGender().hashCode();
        }
        if (hasKeywords()) {
            iHashCode = k5c.b(iHashCode, 37, 47, 53) + getKeywords().hashCode();
        }
        int iHashCode2 = this.unknownFields.a.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public t3 internalGetFieldAccessorTable() {
        t3 t3Var = SDKContextProto.internal_static_bidmachine_protobuf_sdk_context_MaskedSignals_fieldAccessorTable;
        t3Var.c(MaskedSignals.class, Builder.class);
        return t3Var;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    public final boolean isInitialized() {
        byte b = this.memoizedIsInitialized;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(e3 e3Var) {
        return new Builder(e3Var);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3
    public Object newInstance(v64 v64Var) {
        return new MaskedSignals();
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite
    public void writeTo(n nVar) throws IOException {
        if (this.ifa_ != null) {
            nVar.N(1, getIfa());
        }
        if (this.lmt_ != null) {
            nVar.N(2, getLmt());
        }
        if (this.ifv_ != null) {
            nVar.N(3, getIfv());
        }
        if (this.userId_ != null) {
            nVar.N(4, getUserId());
        }
        if (this.buyeruid_ != null) {
            nVar.N(5, getBuyeruid());
        }
        if (this.externalUserIds_ != null) {
            nVar.N(6, getExternalUserIds());
        }
        if (this.carrier_ != null) {
            nVar.N(7, getCarrier());
        }
        if (this.mccmnc_ != null) {
            nVar.N(8, getMccmnc());
        }
        if (this.simCarrier_ != null) {
            nVar.N(9, getSimCarrier());
        }
        if (this.deviceLat_ != null) {
            nVar.N(10, getDeviceLat());
        }
        if (this.deviceLon_ != null) {
            nVar.N(11, getDeviceLon());
        }
        if (this.accuracy_ != null) {
            nVar.N(12, getAccuracy());
        }
        if (this.lastfix_ != null) {
            nVar.N(13, getLastfix());
        }
        if (this.deviceZip_ != null) {
            nVar.N(14, getDeviceZip());
        }
        if (this.metro_ != null) {
            nVar.N(15, getMetro());
        }
        if (this.deviceCity_ != null) {
            nVar.N(16, getDeviceCity());
        }
        if (this.userLat_ != null) {
            nVar.N(17, getUserLat());
        }
        if (this.userLon_ != null) {
            nVar.N(18, getUserLon());
        }
        if (this.userZip_ != null) {
            nVar.N(19, getUserZip());
        }
        if (this.userCity_ != null) {
            nVar.N(20, getUserCity());
        }
        if (this.model_ != null) {
            nVar.N(21, getModel());
        }
        if (this.hwv_ != null) {
            nVar.N(22, getHwv());
        }
        if (this.ppi_ != null) {
            nVar.N(23, getPpi());
        }
        if (this.pxratio_ != null) {
            nVar.N(24, getPxratio());
        }
        if (this.ua_ != null) {
            nVar.N(25, getUa());
        }
        if (this.diskspace_ != null) {
            nVar.N(26, getDiskspace());
        }
        if (this.totaldisk_ != null) {
            nVar.N(27, getTotaldisk());
        }
        if (this.totalmem_ != null) {
            nVar.N(28, getTotalmem());
        }
        if (this.freemem_ != null) {
            nVar.N(29, getFreemem());
        }
        if (this.batterylevel_ != null) {
            nVar.N(30, getBatterylevel());
        }
        if (this.screenbright_ != null) {
            nVar.N(31, getScreenbright());
        }
        if (this.headsetname_ != null) {
            nVar.N(32, getHeadsetname());
        }
        if (this.volumeLevel_ != null) {
            nVar.N(33, getVolumeLevel());
        }
        if (this.devicename_ != null) {
            nVar.N(34, getDevicename());
        }
        if (this.lastbootup_ != null) {
            nVar.N(35, getLastbootup());
        }
        if (this.lastbootupV2_ != null) {
            nVar.N(36, getLastbootupV2());
        }
        if (this.time_ != null) {
            nVar.N(37, getTime());
        }
        if (this.inputlanguage_ != null) {
            nVar.N(38, getInputlanguage());
        }
        if (this.access_ != null) {
            nVar.N(39, getAccess());
        }
        if (this.cpuname_ != null) {
            nVar.N(40, getCpuname());
        }
        if (this.cpuvendor_ != null) {
            nVar.N(41, getCpuvendor());
        }
        if (this.gpuname_ != null) {
            nVar.N(42, getGpuname());
        }
        if (this.gpuvendor_ != null) {
            nVar.N(43, getGpuvendor());
        }
        if (this.atts_ != null) {
            nVar.N(44, getAtts());
        }
        if (this.yob_ != null) {
            nVar.N(45, getYob());
        }
        if (this.gender_ != null) {
            nVar.N(46, getGender());
        }
        if (this.keywords_ != null) {
            nVar.N(47, getKeywords());
        }
        if (this.lastbootupHistory_ != null) {
            nVar.N(48, getLastbootupHistory());
        }
        this.unknownFields.writeTo(nVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder extends d3 implements MaskedSignalsOrBuilder {
        private y4 accessBuilder_;
        private StringValue access_;
        private y4 accuracyBuilder_;
        private StringValue accuracy_;
        private y4 attsBuilder_;
        private StringValue atts_;
        private y4 batterylevelBuilder_;
        private StringValue batterylevel_;
        private y4 buyeruidBuilder_;
        private StringValue buyeruid_;
        private y4 carrierBuilder_;
        private StringValue carrier_;
        private y4 cpunameBuilder_;
        private StringValue cpuname_;
        private y4 cpuvendorBuilder_;
        private StringValue cpuvendor_;
        private y4 deviceCityBuilder_;
        private StringValue deviceCity_;
        private y4 deviceLatBuilder_;
        private StringValue deviceLat_;
        private y4 deviceLonBuilder_;
        private StringValue deviceLon_;
        private y4 deviceZipBuilder_;
        private StringValue deviceZip_;
        private y4 devicenameBuilder_;
        private StringValue devicename_;
        private y4 diskspaceBuilder_;
        private StringValue diskspace_;
        private y4 externalUserIdsBuilder_;
        private StringValue externalUserIds_;
        private y4 freememBuilder_;
        private StringValue freemem_;
        private y4 genderBuilder_;
        private StringValue gender_;
        private y4 gpunameBuilder_;
        private StringValue gpuname_;
        private y4 gpuvendorBuilder_;
        private StringValue gpuvendor_;
        private y4 headsetnameBuilder_;
        private StringValue headsetname_;
        private y4 hwvBuilder_;
        private StringValue hwv_;
        private y4 ifaBuilder_;
        private StringValue ifa_;
        private y4 ifvBuilder_;
        private StringValue ifv_;
        private y4 inputlanguageBuilder_;
        private StringValue inputlanguage_;
        private y4 keywordsBuilder_;
        private StringValue keywords_;
        private y4 lastbootupBuilder_;
        private y4 lastbootupHistoryBuilder_;
        private StringValue lastbootupHistory_;
        private y4 lastbootupV2Builder_;
        private StringValue lastbootupV2_;
        private StringValue lastbootup_;
        private y4 lastfixBuilder_;
        private StringValue lastfix_;
        private y4 lmtBuilder_;
        private StringValue lmt_;
        private y4 mccmncBuilder_;
        private StringValue mccmnc_;
        private y4 metroBuilder_;
        private StringValue metro_;
        private y4 modelBuilder_;
        private StringValue model_;
        private y4 ppiBuilder_;
        private StringValue ppi_;
        private y4 pxratioBuilder_;
        private StringValue pxratio_;
        private y4 screenbrightBuilder_;
        private StringValue screenbright_;
        private y4 simCarrierBuilder_;
        private StringValue simCarrier_;
        private y4 timeBuilder_;
        private StringValue time_;
        private y4 totaldiskBuilder_;
        private StringValue totaldisk_;
        private y4 totalmemBuilder_;
        private StringValue totalmem_;
        private y4 uaBuilder_;
        private StringValue ua_;
        private y4 userCityBuilder_;
        private StringValue userCity_;
        private y4 userIdBuilder_;
        private StringValue userId_;
        private y4 userLatBuilder_;
        private StringValue userLat_;
        private y4 userLonBuilder_;
        private StringValue userLon_;
        private y4 userZipBuilder_;
        private StringValue userZip_;
        private y4 volumeLevelBuilder_;
        private StringValue volumeLevel_;
        private y4 yobBuilder_;
        private StringValue yob_;

        private Builder() {
            super(null);
            maybeForceBuilderInitialization();
        }

        private y4 getAccessFieldBuilder() {
            if (this.accessBuilder_ == null) {
                this.accessBuilder_ = new y4(getAccess(), getParentForChildren(), isClean());
                this.access_ = null;
            }
            return this.accessBuilder_;
        }

        private y4 getAccuracyFieldBuilder() {
            if (this.accuracyBuilder_ == null) {
                this.accuracyBuilder_ = new y4(getAccuracy(), getParentForChildren(), isClean());
                this.accuracy_ = null;
            }
            return this.accuracyBuilder_;
        }

        private y4 getAttsFieldBuilder() {
            if (this.attsBuilder_ == null) {
                this.attsBuilder_ = new y4(getAtts(), getParentForChildren(), isClean());
                this.atts_ = null;
            }
            return this.attsBuilder_;
        }

        private y4 getBatterylevelFieldBuilder() {
            if (this.batterylevelBuilder_ == null) {
                this.batterylevelBuilder_ = new y4(getBatterylevel(), getParentForChildren(), isClean());
                this.batterylevel_ = null;
            }
            return this.batterylevelBuilder_;
        }

        private y4 getBuyeruidFieldBuilder() {
            if (this.buyeruidBuilder_ == null) {
                this.buyeruidBuilder_ = new y4(getBuyeruid(), getParentForChildren(), isClean());
                this.buyeruid_ = null;
            }
            return this.buyeruidBuilder_;
        }

        private y4 getCarrierFieldBuilder() {
            if (this.carrierBuilder_ == null) {
                this.carrierBuilder_ = new y4(getCarrier(), getParentForChildren(), isClean());
                this.carrier_ = null;
            }
            return this.carrierBuilder_;
        }

        private y4 getCpunameFieldBuilder() {
            if (this.cpunameBuilder_ == null) {
                this.cpunameBuilder_ = new y4(getCpuname(), getParentForChildren(), isClean());
                this.cpuname_ = null;
            }
            return this.cpunameBuilder_;
        }

        private y4 getCpuvendorFieldBuilder() {
            if (this.cpuvendorBuilder_ == null) {
                this.cpuvendorBuilder_ = new y4(getCpuvendor(), getParentForChildren(), isClean());
                this.cpuvendor_ = null;
            }
            return this.cpuvendorBuilder_;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SDKContextProto.internal_static_bidmachine_protobuf_sdk_context_MaskedSignals_descriptor;
        }

        private y4 getDeviceCityFieldBuilder() {
            if (this.deviceCityBuilder_ == null) {
                this.deviceCityBuilder_ = new y4(getDeviceCity(), getParentForChildren(), isClean());
                this.deviceCity_ = null;
            }
            return this.deviceCityBuilder_;
        }

        private y4 getDeviceLatFieldBuilder() {
            if (this.deviceLatBuilder_ == null) {
                this.deviceLatBuilder_ = new y4(getDeviceLat(), getParentForChildren(), isClean());
                this.deviceLat_ = null;
            }
            return this.deviceLatBuilder_;
        }

        private y4 getDeviceLonFieldBuilder() {
            if (this.deviceLonBuilder_ == null) {
                this.deviceLonBuilder_ = new y4(getDeviceLon(), getParentForChildren(), isClean());
                this.deviceLon_ = null;
            }
            return this.deviceLonBuilder_;
        }

        private y4 getDeviceZipFieldBuilder() {
            if (this.deviceZipBuilder_ == null) {
                this.deviceZipBuilder_ = new y4(getDeviceZip(), getParentForChildren(), isClean());
                this.deviceZip_ = null;
            }
            return this.deviceZipBuilder_;
        }

        private y4 getDevicenameFieldBuilder() {
            if (this.devicenameBuilder_ == null) {
                this.devicenameBuilder_ = new y4(getDevicename(), getParentForChildren(), isClean());
                this.devicename_ = null;
            }
            return this.devicenameBuilder_;
        }

        private y4 getDiskspaceFieldBuilder() {
            if (this.diskspaceBuilder_ == null) {
                this.diskspaceBuilder_ = new y4(getDiskspace(), getParentForChildren(), isClean());
                this.diskspace_ = null;
            }
            return this.diskspaceBuilder_;
        }

        private y4 getExternalUserIdsFieldBuilder() {
            if (this.externalUserIdsBuilder_ == null) {
                this.externalUserIdsBuilder_ = new y4(getExternalUserIds(), getParentForChildren(), isClean());
                this.externalUserIds_ = null;
            }
            return this.externalUserIdsBuilder_;
        }

        private y4 getFreememFieldBuilder() {
            if (this.freememBuilder_ == null) {
                this.freememBuilder_ = new y4(getFreemem(), getParentForChildren(), isClean());
                this.freemem_ = null;
            }
            return this.freememBuilder_;
        }

        private y4 getGenderFieldBuilder() {
            if (this.genderBuilder_ == null) {
                this.genderBuilder_ = new y4(getGender(), getParentForChildren(), isClean());
                this.gender_ = null;
            }
            return this.genderBuilder_;
        }

        private y4 getGpunameFieldBuilder() {
            if (this.gpunameBuilder_ == null) {
                this.gpunameBuilder_ = new y4(getGpuname(), getParentForChildren(), isClean());
                this.gpuname_ = null;
            }
            return this.gpunameBuilder_;
        }

        private y4 getGpuvendorFieldBuilder() {
            if (this.gpuvendorBuilder_ == null) {
                this.gpuvendorBuilder_ = new y4(getGpuvendor(), getParentForChildren(), isClean());
                this.gpuvendor_ = null;
            }
            return this.gpuvendorBuilder_;
        }

        private y4 getHeadsetnameFieldBuilder() {
            if (this.headsetnameBuilder_ == null) {
                this.headsetnameBuilder_ = new y4(getHeadsetname(), getParentForChildren(), isClean());
                this.headsetname_ = null;
            }
            return this.headsetnameBuilder_;
        }

        private y4 getHwvFieldBuilder() {
            if (this.hwvBuilder_ == null) {
                this.hwvBuilder_ = new y4(getHwv(), getParentForChildren(), isClean());
                this.hwv_ = null;
            }
            return this.hwvBuilder_;
        }

        private y4 getIfaFieldBuilder() {
            if (this.ifaBuilder_ == null) {
                this.ifaBuilder_ = new y4(getIfa(), getParentForChildren(), isClean());
                this.ifa_ = null;
            }
            return this.ifaBuilder_;
        }

        private y4 getIfvFieldBuilder() {
            if (this.ifvBuilder_ == null) {
                this.ifvBuilder_ = new y4(getIfv(), getParentForChildren(), isClean());
                this.ifv_ = null;
            }
            return this.ifvBuilder_;
        }

        private y4 getInputlanguageFieldBuilder() {
            if (this.inputlanguageBuilder_ == null) {
                this.inputlanguageBuilder_ = new y4(getInputlanguage(), getParentForChildren(), isClean());
                this.inputlanguage_ = null;
            }
            return this.inputlanguageBuilder_;
        }

        private y4 getKeywordsFieldBuilder() {
            if (this.keywordsBuilder_ == null) {
                this.keywordsBuilder_ = new y4(getKeywords(), getParentForChildren(), isClean());
                this.keywords_ = null;
            }
            return this.keywordsBuilder_;
        }

        private y4 getLastbootupFieldBuilder() {
            if (this.lastbootupBuilder_ == null) {
                this.lastbootupBuilder_ = new y4(getLastbootup(), getParentForChildren(), isClean());
                this.lastbootup_ = null;
            }
            return this.lastbootupBuilder_;
        }

        private y4 getLastbootupHistoryFieldBuilder() {
            if (this.lastbootupHistoryBuilder_ == null) {
                this.lastbootupHistoryBuilder_ = new y4(getLastbootupHistory(), getParentForChildren(), isClean());
                this.lastbootupHistory_ = null;
            }
            return this.lastbootupHistoryBuilder_;
        }

        private y4 getLastbootupV2FieldBuilder() {
            if (this.lastbootupV2Builder_ == null) {
                this.lastbootupV2Builder_ = new y4(getLastbootupV2(), getParentForChildren(), isClean());
                this.lastbootupV2_ = null;
            }
            return this.lastbootupV2Builder_;
        }

        private y4 getLastfixFieldBuilder() {
            if (this.lastfixBuilder_ == null) {
                this.lastfixBuilder_ = new y4(getLastfix(), getParentForChildren(), isClean());
                this.lastfix_ = null;
            }
            return this.lastfixBuilder_;
        }

        private y4 getLmtFieldBuilder() {
            if (this.lmtBuilder_ == null) {
                this.lmtBuilder_ = new y4(getLmt(), getParentForChildren(), isClean());
                this.lmt_ = null;
            }
            return this.lmtBuilder_;
        }

        private y4 getMccmncFieldBuilder() {
            if (this.mccmncBuilder_ == null) {
                this.mccmncBuilder_ = new y4(getMccmnc(), getParentForChildren(), isClean());
                this.mccmnc_ = null;
            }
            return this.mccmncBuilder_;
        }

        private y4 getMetroFieldBuilder() {
            if (this.metroBuilder_ == null) {
                this.metroBuilder_ = new y4(getMetro(), getParentForChildren(), isClean());
                this.metro_ = null;
            }
            return this.metroBuilder_;
        }

        private y4 getModelFieldBuilder() {
            if (this.modelBuilder_ == null) {
                this.modelBuilder_ = new y4(getModel(), getParentForChildren(), isClean());
                this.model_ = null;
            }
            return this.modelBuilder_;
        }

        private y4 getPpiFieldBuilder() {
            if (this.ppiBuilder_ == null) {
                this.ppiBuilder_ = new y4(getPpi(), getParentForChildren(), isClean());
                this.ppi_ = null;
            }
            return this.ppiBuilder_;
        }

        private y4 getPxratioFieldBuilder() {
            if (this.pxratioBuilder_ == null) {
                this.pxratioBuilder_ = new y4(getPxratio(), getParentForChildren(), isClean());
                this.pxratio_ = null;
            }
            return this.pxratioBuilder_;
        }

        private y4 getScreenbrightFieldBuilder() {
            if (this.screenbrightBuilder_ == null) {
                this.screenbrightBuilder_ = new y4(getScreenbright(), getParentForChildren(), isClean());
                this.screenbright_ = null;
            }
            return this.screenbrightBuilder_;
        }

        private y4 getSimCarrierFieldBuilder() {
            if (this.simCarrierBuilder_ == null) {
                this.simCarrierBuilder_ = new y4(getSimCarrier(), getParentForChildren(), isClean());
                this.simCarrier_ = null;
            }
            return this.simCarrierBuilder_;
        }

        private y4 getTimeFieldBuilder() {
            if (this.timeBuilder_ == null) {
                this.timeBuilder_ = new y4(getTime(), getParentForChildren(), isClean());
                this.time_ = null;
            }
            return this.timeBuilder_;
        }

        private y4 getTotaldiskFieldBuilder() {
            if (this.totaldiskBuilder_ == null) {
                this.totaldiskBuilder_ = new y4(getTotaldisk(), getParentForChildren(), isClean());
                this.totaldisk_ = null;
            }
            return this.totaldiskBuilder_;
        }

        private y4 getTotalmemFieldBuilder() {
            if (this.totalmemBuilder_ == null) {
                this.totalmemBuilder_ = new y4(getTotalmem(), getParentForChildren(), isClean());
                this.totalmem_ = null;
            }
            return this.totalmemBuilder_;
        }

        private y4 getUaFieldBuilder() {
            if (this.uaBuilder_ == null) {
                this.uaBuilder_ = new y4(getUa(), getParentForChildren(), isClean());
                this.ua_ = null;
            }
            return this.uaBuilder_;
        }

        private y4 getUserCityFieldBuilder() {
            if (this.userCityBuilder_ == null) {
                this.userCityBuilder_ = new y4(getUserCity(), getParentForChildren(), isClean());
                this.userCity_ = null;
            }
            return this.userCityBuilder_;
        }

        private y4 getUserIdFieldBuilder() {
            if (this.userIdBuilder_ == null) {
                this.userIdBuilder_ = new y4(getUserId(), getParentForChildren(), isClean());
                this.userId_ = null;
            }
            return this.userIdBuilder_;
        }

        private y4 getUserLatFieldBuilder() {
            if (this.userLatBuilder_ == null) {
                this.userLatBuilder_ = new y4(getUserLat(), getParentForChildren(), isClean());
                this.userLat_ = null;
            }
            return this.userLatBuilder_;
        }

        private y4 getUserLonFieldBuilder() {
            if (this.userLonBuilder_ == null) {
                this.userLonBuilder_ = new y4(getUserLon(), getParentForChildren(), isClean());
                this.userLon_ = null;
            }
            return this.userLonBuilder_;
        }

        private y4 getUserZipFieldBuilder() {
            if (this.userZipBuilder_ == null) {
                this.userZipBuilder_ = new y4(getUserZip(), getParentForChildren(), isClean());
                this.userZip_ = null;
            }
            return this.userZipBuilder_;
        }

        private y4 getVolumeLevelFieldBuilder() {
            if (this.volumeLevelBuilder_ == null) {
                this.volumeLevelBuilder_ = new y4(getVolumeLevel(), getParentForChildren(), isClean());
                this.volumeLevel_ = null;
            }
            return this.volumeLevelBuilder_;
        }

        private y4 getYobFieldBuilder() {
            if (this.yobBuilder_ == null) {
                this.yobBuilder_ = new y4(getYob(), getParentForChildren(), isClean());
                this.yob_ = null;
            }
            return this.yobBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public MaskedSignals build() {
            MaskedSignals maskedSignalsBuildPartial = buildPartial();
            if (maskedSignalsBuildPartial.isInitialized()) {
                return maskedSignalsBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) maskedSignalsBuildPartial);
        }

        @Override // com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public MaskedSignals buildPartial() {
            MaskedSignals maskedSignals = new MaskedSignals(this);
            y4 y4Var = this.ifaBuilder_;
            if (y4Var == null) {
                maskedSignals.ifa_ = this.ifa_;
            } else {
                maskedSignals.ifa_ = (StringValue) y4Var.a();
            }
            y4 y4Var2 = this.lmtBuilder_;
            if (y4Var2 == null) {
                maskedSignals.lmt_ = this.lmt_;
            } else {
                maskedSignals.lmt_ = (StringValue) y4Var2.a();
            }
            y4 y4Var3 = this.ifvBuilder_;
            if (y4Var3 == null) {
                maskedSignals.ifv_ = this.ifv_;
            } else {
                maskedSignals.ifv_ = (StringValue) y4Var3.a();
            }
            y4 y4Var4 = this.userIdBuilder_;
            if (y4Var4 == null) {
                maskedSignals.userId_ = this.userId_;
            } else {
                maskedSignals.userId_ = (StringValue) y4Var4.a();
            }
            y4 y4Var5 = this.buyeruidBuilder_;
            if (y4Var5 == null) {
                maskedSignals.buyeruid_ = this.buyeruid_;
            } else {
                maskedSignals.buyeruid_ = (StringValue) y4Var5.a();
            }
            y4 y4Var6 = this.externalUserIdsBuilder_;
            if (y4Var6 == null) {
                maskedSignals.externalUserIds_ = this.externalUserIds_;
            } else {
                maskedSignals.externalUserIds_ = (StringValue) y4Var6.a();
            }
            y4 y4Var7 = this.carrierBuilder_;
            if (y4Var7 == null) {
                maskedSignals.carrier_ = this.carrier_;
            } else {
                maskedSignals.carrier_ = (StringValue) y4Var7.a();
            }
            y4 y4Var8 = this.mccmncBuilder_;
            if (y4Var8 == null) {
                maskedSignals.mccmnc_ = this.mccmnc_;
            } else {
                maskedSignals.mccmnc_ = (StringValue) y4Var8.a();
            }
            y4 y4Var9 = this.simCarrierBuilder_;
            if (y4Var9 == null) {
                maskedSignals.simCarrier_ = this.simCarrier_;
            } else {
                maskedSignals.simCarrier_ = (StringValue) y4Var9.a();
            }
            y4 y4Var10 = this.deviceLatBuilder_;
            if (y4Var10 == null) {
                maskedSignals.deviceLat_ = this.deviceLat_;
            } else {
                maskedSignals.deviceLat_ = (StringValue) y4Var10.a();
            }
            y4 y4Var11 = this.deviceLonBuilder_;
            if (y4Var11 == null) {
                maskedSignals.deviceLon_ = this.deviceLon_;
            } else {
                maskedSignals.deviceLon_ = (StringValue) y4Var11.a();
            }
            y4 y4Var12 = this.accuracyBuilder_;
            if (y4Var12 == null) {
                maskedSignals.accuracy_ = this.accuracy_;
            } else {
                maskedSignals.accuracy_ = (StringValue) y4Var12.a();
            }
            y4 y4Var13 = this.lastfixBuilder_;
            if (y4Var13 == null) {
                maskedSignals.lastfix_ = this.lastfix_;
            } else {
                maskedSignals.lastfix_ = (StringValue) y4Var13.a();
            }
            y4 y4Var14 = this.deviceZipBuilder_;
            if (y4Var14 == null) {
                maskedSignals.deviceZip_ = this.deviceZip_;
            } else {
                maskedSignals.deviceZip_ = (StringValue) y4Var14.a();
            }
            y4 y4Var15 = this.metroBuilder_;
            if (y4Var15 == null) {
                maskedSignals.metro_ = this.metro_;
            } else {
                maskedSignals.metro_ = (StringValue) y4Var15.a();
            }
            y4 y4Var16 = this.deviceCityBuilder_;
            if (y4Var16 == null) {
                maskedSignals.deviceCity_ = this.deviceCity_;
            } else {
                maskedSignals.deviceCity_ = (StringValue) y4Var16.a();
            }
            y4 y4Var17 = this.userLatBuilder_;
            if (y4Var17 == null) {
                maskedSignals.userLat_ = this.userLat_;
            } else {
                maskedSignals.userLat_ = (StringValue) y4Var17.a();
            }
            y4 y4Var18 = this.userLonBuilder_;
            if (y4Var18 == null) {
                maskedSignals.userLon_ = this.userLon_;
            } else {
                maskedSignals.userLon_ = (StringValue) y4Var18.a();
            }
            y4 y4Var19 = this.userZipBuilder_;
            if (y4Var19 == null) {
                maskedSignals.userZip_ = this.userZip_;
            } else {
                maskedSignals.userZip_ = (StringValue) y4Var19.a();
            }
            y4 y4Var20 = this.userCityBuilder_;
            if (y4Var20 == null) {
                maskedSignals.userCity_ = this.userCity_;
            } else {
                maskedSignals.userCity_ = (StringValue) y4Var20.a();
            }
            y4 y4Var21 = this.modelBuilder_;
            if (y4Var21 == null) {
                maskedSignals.model_ = this.model_;
            } else {
                maskedSignals.model_ = (StringValue) y4Var21.a();
            }
            y4 y4Var22 = this.hwvBuilder_;
            if (y4Var22 == null) {
                maskedSignals.hwv_ = this.hwv_;
            } else {
                maskedSignals.hwv_ = (StringValue) y4Var22.a();
            }
            y4 y4Var23 = this.ppiBuilder_;
            if (y4Var23 == null) {
                maskedSignals.ppi_ = this.ppi_;
            } else {
                maskedSignals.ppi_ = (StringValue) y4Var23.a();
            }
            y4 y4Var24 = this.pxratioBuilder_;
            if (y4Var24 == null) {
                maskedSignals.pxratio_ = this.pxratio_;
            } else {
                maskedSignals.pxratio_ = (StringValue) y4Var24.a();
            }
            y4 y4Var25 = this.uaBuilder_;
            if (y4Var25 == null) {
                maskedSignals.ua_ = this.ua_;
            } else {
                maskedSignals.ua_ = (StringValue) y4Var25.a();
            }
            y4 y4Var26 = this.diskspaceBuilder_;
            if (y4Var26 == null) {
                maskedSignals.diskspace_ = this.diskspace_;
            } else {
                maskedSignals.diskspace_ = (StringValue) y4Var26.a();
            }
            y4 y4Var27 = this.totaldiskBuilder_;
            if (y4Var27 == null) {
                maskedSignals.totaldisk_ = this.totaldisk_;
            } else {
                maskedSignals.totaldisk_ = (StringValue) y4Var27.a();
            }
            y4 y4Var28 = this.totalmemBuilder_;
            if (y4Var28 == null) {
                maskedSignals.totalmem_ = this.totalmem_;
            } else {
                maskedSignals.totalmem_ = (StringValue) y4Var28.a();
            }
            y4 y4Var29 = this.freememBuilder_;
            if (y4Var29 == null) {
                maskedSignals.freemem_ = this.freemem_;
            } else {
                maskedSignals.freemem_ = (StringValue) y4Var29.a();
            }
            y4 y4Var30 = this.batterylevelBuilder_;
            if (y4Var30 == null) {
                maskedSignals.batterylevel_ = this.batterylevel_;
            } else {
                maskedSignals.batterylevel_ = (StringValue) y4Var30.a();
            }
            y4 y4Var31 = this.screenbrightBuilder_;
            if (y4Var31 == null) {
                maskedSignals.screenbright_ = this.screenbright_;
            } else {
                maskedSignals.screenbright_ = (StringValue) y4Var31.a();
            }
            y4 y4Var32 = this.headsetnameBuilder_;
            if (y4Var32 == null) {
                maskedSignals.headsetname_ = this.headsetname_;
            } else {
                maskedSignals.headsetname_ = (StringValue) y4Var32.a();
            }
            y4 y4Var33 = this.volumeLevelBuilder_;
            if (y4Var33 == null) {
                maskedSignals.volumeLevel_ = this.volumeLevel_;
            } else {
                maskedSignals.volumeLevel_ = (StringValue) y4Var33.a();
            }
            y4 y4Var34 = this.devicenameBuilder_;
            if (y4Var34 == null) {
                maskedSignals.devicename_ = this.devicename_;
            } else {
                maskedSignals.devicename_ = (StringValue) y4Var34.a();
            }
            y4 y4Var35 = this.lastbootupBuilder_;
            if (y4Var35 == null) {
                maskedSignals.lastbootup_ = this.lastbootup_;
            } else {
                maskedSignals.lastbootup_ = (StringValue) y4Var35.a();
            }
            y4 y4Var36 = this.lastbootupV2Builder_;
            if (y4Var36 == null) {
                maskedSignals.lastbootupV2_ = this.lastbootupV2_;
            } else {
                maskedSignals.lastbootupV2_ = (StringValue) y4Var36.a();
            }
            y4 y4Var37 = this.lastbootupHistoryBuilder_;
            if (y4Var37 == null) {
                maskedSignals.lastbootupHistory_ = this.lastbootupHistory_;
            } else {
                maskedSignals.lastbootupHistory_ = (StringValue) y4Var37.a();
            }
            y4 y4Var38 = this.timeBuilder_;
            if (y4Var38 == null) {
                maskedSignals.time_ = this.time_;
            } else {
                maskedSignals.time_ = (StringValue) y4Var38.a();
            }
            y4 y4Var39 = this.inputlanguageBuilder_;
            if (y4Var39 == null) {
                maskedSignals.inputlanguage_ = this.inputlanguage_;
            } else {
                maskedSignals.inputlanguage_ = (StringValue) y4Var39.a();
            }
            y4 y4Var40 = this.accessBuilder_;
            if (y4Var40 == null) {
                maskedSignals.access_ = this.access_;
            } else {
                maskedSignals.access_ = (StringValue) y4Var40.a();
            }
            y4 y4Var41 = this.cpunameBuilder_;
            if (y4Var41 == null) {
                maskedSignals.cpuname_ = this.cpuname_;
            } else {
                maskedSignals.cpuname_ = (StringValue) y4Var41.a();
            }
            y4 y4Var42 = this.cpuvendorBuilder_;
            if (y4Var42 == null) {
                maskedSignals.cpuvendor_ = this.cpuvendor_;
            } else {
                maskedSignals.cpuvendor_ = (StringValue) y4Var42.a();
            }
            y4 y4Var43 = this.gpunameBuilder_;
            if (y4Var43 == null) {
                maskedSignals.gpuname_ = this.gpuname_;
            } else {
                maskedSignals.gpuname_ = (StringValue) y4Var43.a();
            }
            y4 y4Var44 = this.gpuvendorBuilder_;
            if (y4Var44 == null) {
                maskedSignals.gpuvendor_ = this.gpuvendor_;
            } else {
                maskedSignals.gpuvendor_ = (StringValue) y4Var44.a();
            }
            y4 y4Var45 = this.attsBuilder_;
            if (y4Var45 == null) {
                maskedSignals.atts_ = this.atts_;
            } else {
                maskedSignals.atts_ = (StringValue) y4Var45.a();
            }
            y4 y4Var46 = this.yobBuilder_;
            if (y4Var46 == null) {
                maskedSignals.yob_ = this.yob_;
            } else {
                maskedSignals.yob_ = (StringValue) y4Var46.a();
            }
            y4 y4Var47 = this.genderBuilder_;
            if (y4Var47 == null) {
                maskedSignals.gender_ = this.gender_;
            } else {
                maskedSignals.gender_ = (StringValue) y4Var47.a();
            }
            y4 y4Var48 = this.keywordsBuilder_;
            if (y4Var48 == null) {
                maskedSignals.keywords_ = this.keywords_;
            } else {
                maskedSignals.keywords_ = (StringValue) y4Var48.a();
            }
            onBuilt();
            return maskedSignals;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            if (this.ifaBuilder_ == null) {
                this.ifa_ = null;
            } else {
                this.ifa_ = null;
                this.ifaBuilder_ = null;
            }
            if (this.lmtBuilder_ == null) {
                this.lmt_ = null;
            } else {
                this.lmt_ = null;
                this.lmtBuilder_ = null;
            }
            if (this.ifvBuilder_ == null) {
                this.ifv_ = null;
            } else {
                this.ifv_ = null;
                this.ifvBuilder_ = null;
            }
            if (this.userIdBuilder_ == null) {
                this.userId_ = null;
            } else {
                this.userId_ = null;
                this.userIdBuilder_ = null;
            }
            if (this.buyeruidBuilder_ == null) {
                this.buyeruid_ = null;
            } else {
                this.buyeruid_ = null;
                this.buyeruidBuilder_ = null;
            }
            if (this.externalUserIdsBuilder_ == null) {
                this.externalUserIds_ = null;
            } else {
                this.externalUserIds_ = null;
                this.externalUserIdsBuilder_ = null;
            }
            if (this.carrierBuilder_ == null) {
                this.carrier_ = null;
            } else {
                this.carrier_ = null;
                this.carrierBuilder_ = null;
            }
            if (this.mccmncBuilder_ == null) {
                this.mccmnc_ = null;
            } else {
                this.mccmnc_ = null;
                this.mccmncBuilder_ = null;
            }
            if (this.simCarrierBuilder_ == null) {
                this.simCarrier_ = null;
            } else {
                this.simCarrier_ = null;
                this.simCarrierBuilder_ = null;
            }
            if (this.deviceLatBuilder_ == null) {
                this.deviceLat_ = null;
            } else {
                this.deviceLat_ = null;
                this.deviceLatBuilder_ = null;
            }
            if (this.deviceLonBuilder_ == null) {
                this.deviceLon_ = null;
            } else {
                this.deviceLon_ = null;
                this.deviceLonBuilder_ = null;
            }
            if (this.accuracyBuilder_ == null) {
                this.accuracy_ = null;
            } else {
                this.accuracy_ = null;
                this.accuracyBuilder_ = null;
            }
            if (this.lastfixBuilder_ == null) {
                this.lastfix_ = null;
            } else {
                this.lastfix_ = null;
                this.lastfixBuilder_ = null;
            }
            if (this.deviceZipBuilder_ == null) {
                this.deviceZip_ = null;
            } else {
                this.deviceZip_ = null;
                this.deviceZipBuilder_ = null;
            }
            if (this.metroBuilder_ == null) {
                this.metro_ = null;
            } else {
                this.metro_ = null;
                this.metroBuilder_ = null;
            }
            if (this.deviceCityBuilder_ == null) {
                this.deviceCity_ = null;
            } else {
                this.deviceCity_ = null;
                this.deviceCityBuilder_ = null;
            }
            if (this.userLatBuilder_ == null) {
                this.userLat_ = null;
            } else {
                this.userLat_ = null;
                this.userLatBuilder_ = null;
            }
            if (this.userLonBuilder_ == null) {
                this.userLon_ = null;
            } else {
                this.userLon_ = null;
                this.userLonBuilder_ = null;
            }
            if (this.userZipBuilder_ == null) {
                this.userZip_ = null;
            } else {
                this.userZip_ = null;
                this.userZipBuilder_ = null;
            }
            if (this.userCityBuilder_ == null) {
                this.userCity_ = null;
            } else {
                this.userCity_ = null;
                this.userCityBuilder_ = null;
            }
            if (this.modelBuilder_ == null) {
                this.model_ = null;
            } else {
                this.model_ = null;
                this.modelBuilder_ = null;
            }
            if (this.hwvBuilder_ == null) {
                this.hwv_ = null;
            } else {
                this.hwv_ = null;
                this.hwvBuilder_ = null;
            }
            if (this.ppiBuilder_ == null) {
                this.ppi_ = null;
            } else {
                this.ppi_ = null;
                this.ppiBuilder_ = null;
            }
            if (this.pxratioBuilder_ == null) {
                this.pxratio_ = null;
            } else {
                this.pxratio_ = null;
                this.pxratioBuilder_ = null;
            }
            if (this.uaBuilder_ == null) {
                this.ua_ = null;
            } else {
                this.ua_ = null;
                this.uaBuilder_ = null;
            }
            if (this.diskspaceBuilder_ == null) {
                this.diskspace_ = null;
            } else {
                this.diskspace_ = null;
                this.diskspaceBuilder_ = null;
            }
            if (this.totaldiskBuilder_ == null) {
                this.totaldisk_ = null;
            } else {
                this.totaldisk_ = null;
                this.totaldiskBuilder_ = null;
            }
            if (this.totalmemBuilder_ == null) {
                this.totalmem_ = null;
            } else {
                this.totalmem_ = null;
                this.totalmemBuilder_ = null;
            }
            if (this.freememBuilder_ == null) {
                this.freemem_ = null;
            } else {
                this.freemem_ = null;
                this.freememBuilder_ = null;
            }
            if (this.batterylevelBuilder_ == null) {
                this.batterylevel_ = null;
            } else {
                this.batterylevel_ = null;
                this.batterylevelBuilder_ = null;
            }
            if (this.screenbrightBuilder_ == null) {
                this.screenbright_ = null;
            } else {
                this.screenbright_ = null;
                this.screenbrightBuilder_ = null;
            }
            if (this.headsetnameBuilder_ == null) {
                this.headsetname_ = null;
            } else {
                this.headsetname_ = null;
                this.headsetnameBuilder_ = null;
            }
            if (this.volumeLevelBuilder_ == null) {
                this.volumeLevel_ = null;
            } else {
                this.volumeLevel_ = null;
                this.volumeLevelBuilder_ = null;
            }
            if (this.devicenameBuilder_ == null) {
                this.devicename_ = null;
            } else {
                this.devicename_ = null;
                this.devicenameBuilder_ = null;
            }
            if (this.lastbootupBuilder_ == null) {
                this.lastbootup_ = null;
            } else {
                this.lastbootup_ = null;
                this.lastbootupBuilder_ = null;
            }
            if (this.lastbootupV2Builder_ == null) {
                this.lastbootupV2_ = null;
            } else {
                this.lastbootupV2_ = null;
                this.lastbootupV2Builder_ = null;
            }
            if (this.lastbootupHistoryBuilder_ == null) {
                this.lastbootupHistory_ = null;
            } else {
                this.lastbootupHistory_ = null;
                this.lastbootupHistoryBuilder_ = null;
            }
            if (this.timeBuilder_ == null) {
                this.time_ = null;
            } else {
                this.time_ = null;
                this.timeBuilder_ = null;
            }
            if (this.inputlanguageBuilder_ == null) {
                this.inputlanguage_ = null;
            } else {
                this.inputlanguage_ = null;
                this.inputlanguageBuilder_ = null;
            }
            if (this.accessBuilder_ == null) {
                this.access_ = null;
            } else {
                this.access_ = null;
                this.accessBuilder_ = null;
            }
            if (this.cpunameBuilder_ == null) {
                this.cpuname_ = null;
            } else {
                this.cpuname_ = null;
                this.cpunameBuilder_ = null;
            }
            if (this.cpuvendorBuilder_ == null) {
                this.cpuvendor_ = null;
            } else {
                this.cpuvendor_ = null;
                this.cpuvendorBuilder_ = null;
            }
            if (this.gpunameBuilder_ == null) {
                this.gpuname_ = null;
            } else {
                this.gpuname_ = null;
                this.gpunameBuilder_ = null;
            }
            if (this.gpuvendorBuilder_ == null) {
                this.gpuvendor_ = null;
            } else {
                this.gpuvendor_ = null;
                this.gpuvendorBuilder_ = null;
            }
            if (this.attsBuilder_ == null) {
                this.atts_ = null;
            } else {
                this.atts_ = null;
                this.attsBuilder_ = null;
            }
            if (this.yobBuilder_ == null) {
                this.yob_ = null;
            } else {
                this.yob_ = null;
                this.yobBuilder_ = null;
            }
            if (this.genderBuilder_ == null) {
                this.gender_ = null;
            } else {
                this.gender_ = null;
                this.genderBuilder_ = null;
            }
            if (this.keywordsBuilder_ == null) {
                this.keywords_ = null;
                return this;
            }
            this.keywords_ = null;
            this.keywordsBuilder_ = null;
            return this;
        }

        public Builder clearAccess() {
            if (this.accessBuilder_ == null) {
                this.access_ = null;
                onChanged();
                return this;
            }
            this.access_ = null;
            this.accessBuilder_ = null;
            return this;
        }

        public Builder clearAccuracy() {
            if (this.accuracyBuilder_ == null) {
                this.accuracy_ = null;
                onChanged();
                return this;
            }
            this.accuracy_ = null;
            this.accuracyBuilder_ = null;
            return this;
        }

        public Builder clearAtts() {
            if (this.attsBuilder_ == null) {
                this.atts_ = null;
                onChanged();
                return this;
            }
            this.atts_ = null;
            this.attsBuilder_ = null;
            return this;
        }

        public Builder clearBatterylevel() {
            if (this.batterylevelBuilder_ == null) {
                this.batterylevel_ = null;
                onChanged();
                return this;
            }
            this.batterylevel_ = null;
            this.batterylevelBuilder_ = null;
            return this;
        }

        public Builder clearBuyeruid() {
            if (this.buyeruidBuilder_ == null) {
                this.buyeruid_ = null;
                onChanged();
                return this;
            }
            this.buyeruid_ = null;
            this.buyeruidBuilder_ = null;
            return this;
        }

        public Builder clearCarrier() {
            if (this.carrierBuilder_ == null) {
                this.carrier_ = null;
                onChanged();
                return this;
            }
            this.carrier_ = null;
            this.carrierBuilder_ = null;
            return this;
        }

        public Builder clearCpuname() {
            if (this.cpunameBuilder_ == null) {
                this.cpuname_ = null;
                onChanged();
                return this;
            }
            this.cpuname_ = null;
            this.cpunameBuilder_ = null;
            return this;
        }

        public Builder clearCpuvendor() {
            if (this.cpuvendorBuilder_ == null) {
                this.cpuvendor_ = null;
                onChanged();
                return this;
            }
            this.cpuvendor_ = null;
            this.cpuvendorBuilder_ = null;
            return this;
        }

        public Builder clearDeviceCity() {
            if (this.deviceCityBuilder_ == null) {
                this.deviceCity_ = null;
                onChanged();
                return this;
            }
            this.deviceCity_ = null;
            this.deviceCityBuilder_ = null;
            return this;
        }

        public Builder clearDeviceLat() {
            if (this.deviceLatBuilder_ == null) {
                this.deviceLat_ = null;
                onChanged();
                return this;
            }
            this.deviceLat_ = null;
            this.deviceLatBuilder_ = null;
            return this;
        }

        public Builder clearDeviceLon() {
            if (this.deviceLonBuilder_ == null) {
                this.deviceLon_ = null;
                onChanged();
                return this;
            }
            this.deviceLon_ = null;
            this.deviceLonBuilder_ = null;
            return this;
        }

        public Builder clearDeviceZip() {
            if (this.deviceZipBuilder_ == null) {
                this.deviceZip_ = null;
                onChanged();
                return this;
            }
            this.deviceZip_ = null;
            this.deviceZipBuilder_ = null;
            return this;
        }

        public Builder clearDevicename() {
            if (this.devicenameBuilder_ == null) {
                this.devicename_ = null;
                onChanged();
                return this;
            }
            this.devicename_ = null;
            this.devicenameBuilder_ = null;
            return this;
        }

        public Builder clearDiskspace() {
            if (this.diskspaceBuilder_ == null) {
                this.diskspace_ = null;
                onChanged();
                return this;
            }
            this.diskspace_ = null;
            this.diskspaceBuilder_ = null;
            return this;
        }

        public Builder clearExternalUserIds() {
            if (this.externalUserIdsBuilder_ == null) {
                this.externalUserIds_ = null;
                onChanged();
                return this;
            }
            this.externalUserIds_ = null;
            this.externalUserIdsBuilder_ = null;
            return this;
        }

        public Builder clearFreemem() {
            if (this.freememBuilder_ == null) {
                this.freemem_ = null;
                onChanged();
                return this;
            }
            this.freemem_ = null;
            this.freememBuilder_ = null;
            return this;
        }

        public Builder clearGender() {
            if (this.genderBuilder_ == null) {
                this.gender_ = null;
                onChanged();
                return this;
            }
            this.gender_ = null;
            this.genderBuilder_ = null;
            return this;
        }

        public Builder clearGpuname() {
            if (this.gpunameBuilder_ == null) {
                this.gpuname_ = null;
                onChanged();
                return this;
            }
            this.gpuname_ = null;
            this.gpunameBuilder_ = null;
            return this;
        }

        public Builder clearGpuvendor() {
            if (this.gpuvendorBuilder_ == null) {
                this.gpuvendor_ = null;
                onChanged();
                return this;
            }
            this.gpuvendor_ = null;
            this.gpuvendorBuilder_ = null;
            return this;
        }

        public Builder clearHeadsetname() {
            if (this.headsetnameBuilder_ == null) {
                this.headsetname_ = null;
                onChanged();
                return this;
            }
            this.headsetname_ = null;
            this.headsetnameBuilder_ = null;
            return this;
        }

        public Builder clearHwv() {
            if (this.hwvBuilder_ == null) {
                this.hwv_ = null;
                onChanged();
                return this;
            }
            this.hwv_ = null;
            this.hwvBuilder_ = null;
            return this;
        }

        public Builder clearIfa() {
            if (this.ifaBuilder_ == null) {
                this.ifa_ = null;
                onChanged();
                return this;
            }
            this.ifa_ = null;
            this.ifaBuilder_ = null;
            return this;
        }

        public Builder clearIfv() {
            if (this.ifvBuilder_ == null) {
                this.ifv_ = null;
                onChanged();
                return this;
            }
            this.ifv_ = null;
            this.ifvBuilder_ = null;
            return this;
        }

        public Builder clearInputlanguage() {
            if (this.inputlanguageBuilder_ == null) {
                this.inputlanguage_ = null;
                onChanged();
                return this;
            }
            this.inputlanguage_ = null;
            this.inputlanguageBuilder_ = null;
            return this;
        }

        public Builder clearKeywords() {
            if (this.keywordsBuilder_ == null) {
                this.keywords_ = null;
                onChanged();
                return this;
            }
            this.keywords_ = null;
            this.keywordsBuilder_ = null;
            return this;
        }

        public Builder clearLastbootup() {
            if (this.lastbootupBuilder_ == null) {
                this.lastbootup_ = null;
                onChanged();
                return this;
            }
            this.lastbootup_ = null;
            this.lastbootupBuilder_ = null;
            return this;
        }

        public Builder clearLastbootupHistory() {
            if (this.lastbootupHistoryBuilder_ == null) {
                this.lastbootupHistory_ = null;
                onChanged();
                return this;
            }
            this.lastbootupHistory_ = null;
            this.lastbootupHistoryBuilder_ = null;
            return this;
        }

        public Builder clearLastbootupV2() {
            if (this.lastbootupV2Builder_ == null) {
                this.lastbootupV2_ = null;
                onChanged();
                return this;
            }
            this.lastbootupV2_ = null;
            this.lastbootupV2Builder_ = null;
            return this;
        }

        public Builder clearLastfix() {
            if (this.lastfixBuilder_ == null) {
                this.lastfix_ = null;
                onChanged();
                return this;
            }
            this.lastfix_ = null;
            this.lastfixBuilder_ = null;
            return this;
        }

        public Builder clearLmt() {
            if (this.lmtBuilder_ == null) {
                this.lmt_ = null;
                onChanged();
                return this;
            }
            this.lmt_ = null;
            this.lmtBuilder_ = null;
            return this;
        }

        public Builder clearMccmnc() {
            if (this.mccmncBuilder_ == null) {
                this.mccmnc_ = null;
                onChanged();
                return this;
            }
            this.mccmnc_ = null;
            this.mccmncBuilder_ = null;
            return this;
        }

        public Builder clearMetro() {
            if (this.metroBuilder_ == null) {
                this.metro_ = null;
                onChanged();
                return this;
            }
            this.metro_ = null;
            this.metroBuilder_ = null;
            return this;
        }

        public Builder clearModel() {
            if (this.modelBuilder_ == null) {
                this.model_ = null;
                onChanged();
                return this;
            }
            this.model_ = null;
            this.modelBuilder_ = null;
            return this;
        }

        public Builder clearPpi() {
            if (this.ppiBuilder_ == null) {
                this.ppi_ = null;
                onChanged();
                return this;
            }
            this.ppi_ = null;
            this.ppiBuilder_ = null;
            return this;
        }

        public Builder clearPxratio() {
            if (this.pxratioBuilder_ == null) {
                this.pxratio_ = null;
                onChanged();
                return this;
            }
            this.pxratio_ = null;
            this.pxratioBuilder_ = null;
            return this;
        }

        public Builder clearScreenbright() {
            if (this.screenbrightBuilder_ == null) {
                this.screenbright_ = null;
                onChanged();
                return this;
            }
            this.screenbright_ = null;
            this.screenbrightBuilder_ = null;
            return this;
        }

        public Builder clearSimCarrier() {
            if (this.simCarrierBuilder_ == null) {
                this.simCarrier_ = null;
                onChanged();
                return this;
            }
            this.simCarrier_ = null;
            this.simCarrierBuilder_ = null;
            return this;
        }

        public Builder clearTime() {
            if (this.timeBuilder_ == null) {
                this.time_ = null;
                onChanged();
                return this;
            }
            this.time_ = null;
            this.timeBuilder_ = null;
            return this;
        }

        public Builder clearTotaldisk() {
            if (this.totaldiskBuilder_ == null) {
                this.totaldisk_ = null;
                onChanged();
                return this;
            }
            this.totaldisk_ = null;
            this.totaldiskBuilder_ = null;
            return this;
        }

        public Builder clearTotalmem() {
            if (this.totalmemBuilder_ == null) {
                this.totalmem_ = null;
                onChanged();
                return this;
            }
            this.totalmem_ = null;
            this.totalmemBuilder_ = null;
            return this;
        }

        public Builder clearUa() {
            if (this.uaBuilder_ == null) {
                this.ua_ = null;
                onChanged();
                return this;
            }
            this.ua_ = null;
            this.uaBuilder_ = null;
            return this;
        }

        public Builder clearUserCity() {
            if (this.userCityBuilder_ == null) {
                this.userCity_ = null;
                onChanged();
                return this;
            }
            this.userCity_ = null;
            this.userCityBuilder_ = null;
            return this;
        }

        public Builder clearUserId() {
            if (this.userIdBuilder_ == null) {
                this.userId_ = null;
                onChanged();
                return this;
            }
            this.userId_ = null;
            this.userIdBuilder_ = null;
            return this;
        }

        public Builder clearUserLat() {
            if (this.userLatBuilder_ == null) {
                this.userLat_ = null;
                onChanged();
                return this;
            }
            this.userLat_ = null;
            this.userLatBuilder_ = null;
            return this;
        }

        public Builder clearUserLon() {
            if (this.userLonBuilder_ == null) {
                this.userLon_ = null;
                onChanged();
                return this;
            }
            this.userLon_ = null;
            this.userLonBuilder_ = null;
            return this;
        }

        public Builder clearUserZip() {
            if (this.userZipBuilder_ == null) {
                this.userZip_ = null;
                onChanged();
                return this;
            }
            this.userZip_ = null;
            this.userZipBuilder_ = null;
            return this;
        }

        public Builder clearVolumeLevel() {
            if (this.volumeLevelBuilder_ == null) {
                this.volumeLevel_ = null;
                onChanged();
                return this;
            }
            this.volumeLevel_ = null;
            this.volumeLevelBuilder_ = null;
            return this;
        }

        public Builder clearYob() {
            if (this.yobBuilder_ == null) {
                this.yob_ = null;
                onChanged();
                return this;
            }
            this.yob_ = null;
            this.yobBuilder_ = null;
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: clone */
        public Builder mo379clone() {
            return (Builder) super.mo379clone();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getAccess() {
            y4 y4Var = this.accessBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.access_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getAccessBuilder() {
            onChanged();
            return (StringValue.Builder) getAccessFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getAccessOrBuilder() {
            y4 y4Var = this.accessBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.access_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getAccuracy() {
            y4 y4Var = this.accuracyBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.accuracy_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getAccuracyBuilder() {
            onChanged();
            return (StringValue.Builder) getAccuracyFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getAccuracyOrBuilder() {
            y4 y4Var = this.accuracyBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.accuracy_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getAtts() {
            y4 y4Var = this.attsBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.atts_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getAttsBuilder() {
            onChanged();
            return (StringValue.Builder) getAttsFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getAttsOrBuilder() {
            y4 y4Var = this.attsBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.atts_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getBatterylevel() {
            y4 y4Var = this.batterylevelBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.batterylevel_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getBatterylevelBuilder() {
            onChanged();
            return (StringValue.Builder) getBatterylevelFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getBatterylevelOrBuilder() {
            y4 y4Var = this.batterylevelBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.batterylevel_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getBuyeruid() {
            y4 y4Var = this.buyeruidBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.buyeruid_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getBuyeruidBuilder() {
            onChanged();
            return (StringValue.Builder) getBuyeruidFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getBuyeruidOrBuilder() {
            y4 y4Var = this.buyeruidBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.buyeruid_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getCarrier() {
            y4 y4Var = this.carrierBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.carrier_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getCarrierBuilder() {
            onChanged();
            return (StringValue.Builder) getCarrierFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getCarrierOrBuilder() {
            y4 y4Var = this.carrierBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.carrier_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getCpuname() {
            y4 y4Var = this.cpunameBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.cpuname_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getCpunameBuilder() {
            onChanged();
            return (StringValue.Builder) getCpunameFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getCpunameOrBuilder() {
            y4 y4Var = this.cpunameBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.cpuname_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getCpuvendor() {
            y4 y4Var = this.cpuvendorBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.cpuvendor_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getCpuvendorBuilder() {
            onChanged();
            return (StringValue.Builder) getCpuvendorFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getCpuvendorOrBuilder() {
            y4 y4Var = this.cpuvendorBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.cpuvendor_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return SDKContextProto.internal_static_bidmachine_protobuf_sdk_context_MaskedSignals_descriptor;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getDeviceCity() {
            y4 y4Var = this.deviceCityBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.deviceCity_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getDeviceCityBuilder() {
            onChanged();
            return (StringValue.Builder) getDeviceCityFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getDeviceCityOrBuilder() {
            y4 y4Var = this.deviceCityBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.deviceCity_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getDeviceLat() {
            y4 y4Var = this.deviceLatBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.deviceLat_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getDeviceLatBuilder() {
            onChanged();
            return (StringValue.Builder) getDeviceLatFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getDeviceLatOrBuilder() {
            y4 y4Var = this.deviceLatBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.deviceLat_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getDeviceLon() {
            y4 y4Var = this.deviceLonBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.deviceLon_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getDeviceLonBuilder() {
            onChanged();
            return (StringValue.Builder) getDeviceLonFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getDeviceLonOrBuilder() {
            y4 y4Var = this.deviceLonBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.deviceLon_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getDeviceZip() {
            y4 y4Var = this.deviceZipBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.deviceZip_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getDeviceZipBuilder() {
            onChanged();
            return (StringValue.Builder) getDeviceZipFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getDeviceZipOrBuilder() {
            y4 y4Var = this.deviceZipBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.deviceZip_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getDevicename() {
            y4 y4Var = this.devicenameBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.devicename_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getDevicenameBuilder() {
            onChanged();
            return (StringValue.Builder) getDevicenameFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getDevicenameOrBuilder() {
            y4 y4Var = this.devicenameBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.devicename_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getDiskspace() {
            y4 y4Var = this.diskspaceBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.diskspace_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getDiskspaceBuilder() {
            onChanged();
            return (StringValue.Builder) getDiskspaceFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getDiskspaceOrBuilder() {
            y4 y4Var = this.diskspaceBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.diskspace_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getExternalUserIds() {
            y4 y4Var = this.externalUserIdsBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.externalUserIds_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getExternalUserIdsBuilder() {
            onChanged();
            return (StringValue.Builder) getExternalUserIdsFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getExternalUserIdsOrBuilder() {
            y4 y4Var = this.externalUserIdsBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.externalUserIds_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getFreemem() {
            y4 y4Var = this.freememBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.freemem_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getFreememBuilder() {
            onChanged();
            return (StringValue.Builder) getFreememFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getFreememOrBuilder() {
            y4 y4Var = this.freememBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.freemem_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getGender() {
            y4 y4Var = this.genderBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.gender_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getGenderBuilder() {
            onChanged();
            return (StringValue.Builder) getGenderFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getGenderOrBuilder() {
            y4 y4Var = this.genderBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.gender_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getGpuname() {
            y4 y4Var = this.gpunameBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.gpuname_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getGpunameBuilder() {
            onChanged();
            return (StringValue.Builder) getGpunameFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getGpunameOrBuilder() {
            y4 y4Var = this.gpunameBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.gpuname_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getGpuvendor() {
            y4 y4Var = this.gpuvendorBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.gpuvendor_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getGpuvendorBuilder() {
            onChanged();
            return (StringValue.Builder) getGpuvendorFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getGpuvendorOrBuilder() {
            y4 y4Var = this.gpuvendorBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.gpuvendor_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getHeadsetname() {
            y4 y4Var = this.headsetnameBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.headsetname_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getHeadsetnameBuilder() {
            onChanged();
            return (StringValue.Builder) getHeadsetnameFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getHeadsetnameOrBuilder() {
            y4 y4Var = this.headsetnameBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.headsetname_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getHwv() {
            y4 y4Var = this.hwvBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.hwv_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getHwvBuilder() {
            onChanged();
            return (StringValue.Builder) getHwvFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getHwvOrBuilder() {
            y4 y4Var = this.hwvBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.hwv_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getIfa() {
            y4 y4Var = this.ifaBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.ifa_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getIfaBuilder() {
            onChanged();
            return (StringValue.Builder) getIfaFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getIfaOrBuilder() {
            y4 y4Var = this.ifaBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.ifa_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getIfv() {
            y4 y4Var = this.ifvBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.ifv_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getIfvBuilder() {
            onChanged();
            return (StringValue.Builder) getIfvFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getIfvOrBuilder() {
            y4 y4Var = this.ifvBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.ifv_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getInputlanguage() {
            y4 y4Var = this.inputlanguageBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.inputlanguage_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getInputlanguageBuilder() {
            onChanged();
            return (StringValue.Builder) getInputlanguageFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getInputlanguageOrBuilder() {
            y4 y4Var = this.inputlanguageBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.inputlanguage_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getKeywords() {
            y4 y4Var = this.keywordsBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.keywords_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getKeywordsBuilder() {
            onChanged();
            return (StringValue.Builder) getKeywordsFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getKeywordsOrBuilder() {
            y4 y4Var = this.keywordsBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.keywords_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getLastbootup() {
            y4 y4Var = this.lastbootupBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.lastbootup_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getLastbootupBuilder() {
            onChanged();
            return (StringValue.Builder) getLastbootupFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getLastbootupHistory() {
            y4 y4Var = this.lastbootupHistoryBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.lastbootupHistory_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getLastbootupHistoryBuilder() {
            onChanged();
            return (StringValue.Builder) getLastbootupHistoryFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getLastbootupHistoryOrBuilder() {
            y4 y4Var = this.lastbootupHistoryBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.lastbootupHistory_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getLastbootupOrBuilder() {
            y4 y4Var = this.lastbootupBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.lastbootup_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getLastbootupV2() {
            y4 y4Var = this.lastbootupV2Builder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.lastbootupV2_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getLastbootupV2Builder() {
            onChanged();
            return (StringValue.Builder) getLastbootupV2FieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getLastbootupV2OrBuilder() {
            y4 y4Var = this.lastbootupV2Builder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.lastbootupV2_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getLastfix() {
            y4 y4Var = this.lastfixBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.lastfix_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getLastfixBuilder() {
            onChanged();
            return (StringValue.Builder) getLastfixFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getLastfixOrBuilder() {
            y4 y4Var = this.lastfixBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.lastfix_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getLmt() {
            y4 y4Var = this.lmtBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.lmt_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getLmtBuilder() {
            onChanged();
            return (StringValue.Builder) getLmtFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getLmtOrBuilder() {
            y4 y4Var = this.lmtBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.lmt_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getMccmnc() {
            y4 y4Var = this.mccmncBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.mccmnc_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getMccmncBuilder() {
            onChanged();
            return (StringValue.Builder) getMccmncFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getMccmncOrBuilder() {
            y4 y4Var = this.mccmncBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.mccmnc_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getMetro() {
            y4 y4Var = this.metroBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.metro_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getMetroBuilder() {
            onChanged();
            return (StringValue.Builder) getMetroFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getMetroOrBuilder() {
            y4 y4Var = this.metroBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.metro_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getModel() {
            y4 y4Var = this.modelBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.model_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getModelBuilder() {
            onChanged();
            return (StringValue.Builder) getModelFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getModelOrBuilder() {
            y4 y4Var = this.modelBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.model_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getPpi() {
            y4 y4Var = this.ppiBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.ppi_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getPpiBuilder() {
            onChanged();
            return (StringValue.Builder) getPpiFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getPpiOrBuilder() {
            y4 y4Var = this.ppiBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.ppi_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getPxratio() {
            y4 y4Var = this.pxratioBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.pxratio_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getPxratioBuilder() {
            onChanged();
            return (StringValue.Builder) getPxratioFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getPxratioOrBuilder() {
            y4 y4Var = this.pxratioBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.pxratio_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getScreenbright() {
            y4 y4Var = this.screenbrightBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.screenbright_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getScreenbrightBuilder() {
            onChanged();
            return (StringValue.Builder) getScreenbrightFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getScreenbrightOrBuilder() {
            y4 y4Var = this.screenbrightBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.screenbright_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getSimCarrier() {
            y4 y4Var = this.simCarrierBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.simCarrier_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getSimCarrierBuilder() {
            onChanged();
            return (StringValue.Builder) getSimCarrierFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getSimCarrierOrBuilder() {
            y4 y4Var = this.simCarrierBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.simCarrier_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getTime() {
            y4 y4Var = this.timeBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.time_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getTimeBuilder() {
            onChanged();
            return (StringValue.Builder) getTimeFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getTimeOrBuilder() {
            y4 y4Var = this.timeBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.time_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getTotaldisk() {
            y4 y4Var = this.totaldiskBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.totaldisk_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getTotaldiskBuilder() {
            onChanged();
            return (StringValue.Builder) getTotaldiskFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getTotaldiskOrBuilder() {
            y4 y4Var = this.totaldiskBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.totaldisk_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getTotalmem() {
            y4 y4Var = this.totalmemBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.totalmem_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getTotalmemBuilder() {
            onChanged();
            return (StringValue.Builder) getTotalmemFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getTotalmemOrBuilder() {
            y4 y4Var = this.totalmemBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.totalmem_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getUa() {
            y4 y4Var = this.uaBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.ua_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getUaBuilder() {
            onChanged();
            return (StringValue.Builder) getUaFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getUaOrBuilder() {
            y4 y4Var = this.uaBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.ua_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getUserCity() {
            y4 y4Var = this.userCityBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.userCity_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getUserCityBuilder() {
            onChanged();
            return (StringValue.Builder) getUserCityFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getUserCityOrBuilder() {
            y4 y4Var = this.userCityBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.userCity_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getUserId() {
            y4 y4Var = this.userIdBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.userId_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getUserIdBuilder() {
            onChanged();
            return (StringValue.Builder) getUserIdFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getUserIdOrBuilder() {
            y4 y4Var = this.userIdBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.userId_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getUserLat() {
            y4 y4Var = this.userLatBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.userLat_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getUserLatBuilder() {
            onChanged();
            return (StringValue.Builder) getUserLatFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getUserLatOrBuilder() {
            y4 y4Var = this.userLatBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.userLat_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getUserLon() {
            y4 y4Var = this.userLonBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.userLon_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getUserLonBuilder() {
            onChanged();
            return (StringValue.Builder) getUserLonFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getUserLonOrBuilder() {
            y4 y4Var = this.userLonBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.userLon_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getUserZip() {
            y4 y4Var = this.userZipBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.userZip_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getUserZipBuilder() {
            onChanged();
            return (StringValue.Builder) getUserZipFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getUserZipOrBuilder() {
            y4 y4Var = this.userZipBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.userZip_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getVolumeLevel() {
            y4 y4Var = this.volumeLevelBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.volumeLevel_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getVolumeLevelBuilder() {
            onChanged();
            return (StringValue.Builder) getVolumeLevelFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getVolumeLevelOrBuilder() {
            y4 y4Var = this.volumeLevelBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.volumeLevel_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public StringValue getYob() {
            y4 y4Var = this.yobBuilder_;
            if (y4Var != null) {
                return (StringValue) y4Var.d();
            }
            StringValue stringValue = this.yob_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        public StringValue.Builder getYobBuilder() {
            onChanged();
            return (StringValue.Builder) getYobFieldBuilder().c();
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public xy9 getYobOrBuilder() {
            y4 y4Var = this.yobBuilder_;
            if (y4Var != null) {
                return (xy9) y4Var.e();
            }
            StringValue stringValue = this.yob_;
            return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasAccess() {
            return (this.accessBuilder_ == null && this.access_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasAccuracy() {
            return (this.accuracyBuilder_ == null && this.accuracy_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasAtts() {
            return (this.attsBuilder_ == null && this.atts_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasBatterylevel() {
            return (this.batterylevelBuilder_ == null && this.batterylevel_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasBuyeruid() {
            return (this.buyeruidBuilder_ == null && this.buyeruid_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasCarrier() {
            return (this.carrierBuilder_ == null && this.carrier_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasCpuname() {
            return (this.cpunameBuilder_ == null && this.cpuname_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasCpuvendor() {
            return (this.cpuvendorBuilder_ == null && this.cpuvendor_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasDeviceCity() {
            return (this.deviceCityBuilder_ == null && this.deviceCity_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasDeviceLat() {
            return (this.deviceLatBuilder_ == null && this.deviceLat_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasDeviceLon() {
            return (this.deviceLonBuilder_ == null && this.deviceLon_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasDeviceZip() {
            return (this.deviceZipBuilder_ == null && this.deviceZip_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasDevicename() {
            return (this.devicenameBuilder_ == null && this.devicename_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasDiskspace() {
            return (this.diskspaceBuilder_ == null && this.diskspace_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasExternalUserIds() {
            return (this.externalUserIdsBuilder_ == null && this.externalUserIds_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasFreemem() {
            return (this.freememBuilder_ == null && this.freemem_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasGender() {
            return (this.genderBuilder_ == null && this.gender_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasGpuname() {
            return (this.gpunameBuilder_ == null && this.gpuname_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasGpuvendor() {
            return (this.gpuvendorBuilder_ == null && this.gpuvendor_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasHeadsetname() {
            return (this.headsetnameBuilder_ == null && this.headsetname_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasHwv() {
            return (this.hwvBuilder_ == null && this.hwv_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasIfa() {
            return (this.ifaBuilder_ == null && this.ifa_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasIfv() {
            return (this.ifvBuilder_ == null && this.ifv_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasInputlanguage() {
            return (this.inputlanguageBuilder_ == null && this.inputlanguage_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasKeywords() {
            return (this.keywordsBuilder_ == null && this.keywords_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasLastbootup() {
            return (this.lastbootupBuilder_ == null && this.lastbootup_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasLastbootupHistory() {
            return (this.lastbootupHistoryBuilder_ == null && this.lastbootupHistory_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasLastbootupV2() {
            return (this.lastbootupV2Builder_ == null && this.lastbootupV2_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasLastfix() {
            return (this.lastfixBuilder_ == null && this.lastfix_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasLmt() {
            return (this.lmtBuilder_ == null && this.lmt_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasMccmnc() {
            return (this.mccmncBuilder_ == null && this.mccmnc_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasMetro() {
            return (this.metroBuilder_ == null && this.metro_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasModel() {
            return (this.modelBuilder_ == null && this.model_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasPpi() {
            return (this.ppiBuilder_ == null && this.ppi_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasPxratio() {
            return (this.pxratioBuilder_ == null && this.pxratio_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasScreenbright() {
            return (this.screenbrightBuilder_ == null && this.screenbright_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasSimCarrier() {
            return (this.simCarrierBuilder_ == null && this.simCarrier_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasTime() {
            return (this.timeBuilder_ == null && this.time_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasTotaldisk() {
            return (this.totaldiskBuilder_ == null && this.totaldisk_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasTotalmem() {
            return (this.totalmemBuilder_ == null && this.totalmem_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasUa() {
            return (this.uaBuilder_ == null && this.ua_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasUserCity() {
            return (this.userCityBuilder_ == null && this.userCity_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasUserId() {
            return (this.userIdBuilder_ == null && this.userId_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasUserLat() {
            return (this.userLatBuilder_ == null && this.userLat_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasUserLon() {
            return (this.userLonBuilder_ == null && this.userLon_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasUserZip() {
            return (this.userZipBuilder_ == null && this.userZip_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasVolumeLevel() {
            return (this.volumeLevelBuilder_ == null && this.volumeLevel_ == null) ? false : true;
        }

        @Override // io.bidmachine.protobuf.sdk.MaskedSignalsOrBuilder
        public boolean hasYob() {
            return (this.yobBuilder_ == null && this.yob_ == null) ? false : true;
        }

        @Override // com.explorestack.protobuf.d3
        public t3 internalGetFieldAccessorTable() {
            t3 t3Var = SDKContextProto.internal_static_bidmachine_protobuf_sdk_context_MaskedSignals_fieldAccessorTable;
            t3Var.c(MaskedSignals.class, Builder.class);
            return t3Var;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeAccess(StringValue stringValue) {
            y4 y4Var = this.accessBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.access_;
            if (stringValue2 != null) {
                this.access_ = do3.c(stringValue2, stringValue);
            } else {
                this.access_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeAccuracy(StringValue stringValue) {
            y4 y4Var = this.accuracyBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.accuracy_;
            if (stringValue2 != null) {
                this.accuracy_ = do3.c(stringValue2, stringValue);
            } else {
                this.accuracy_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeAtts(StringValue stringValue) {
            y4 y4Var = this.attsBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.atts_;
            if (stringValue2 != null) {
                this.atts_ = do3.c(stringValue2, stringValue);
            } else {
                this.atts_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeBatterylevel(StringValue stringValue) {
            y4 y4Var = this.batterylevelBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.batterylevel_;
            if (stringValue2 != null) {
                this.batterylevel_ = do3.c(stringValue2, stringValue);
            } else {
                this.batterylevel_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeBuyeruid(StringValue stringValue) {
            y4 y4Var = this.buyeruidBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.buyeruid_;
            if (stringValue2 != null) {
                this.buyeruid_ = do3.c(stringValue2, stringValue);
            } else {
                this.buyeruid_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeCarrier(StringValue stringValue) {
            y4 y4Var = this.carrierBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.carrier_;
            if (stringValue2 != null) {
                this.carrier_ = do3.c(stringValue2, stringValue);
            } else {
                this.carrier_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeCpuname(StringValue stringValue) {
            y4 y4Var = this.cpunameBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.cpuname_;
            if (stringValue2 != null) {
                this.cpuname_ = do3.c(stringValue2, stringValue);
            } else {
                this.cpuname_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeCpuvendor(StringValue stringValue) {
            y4 y4Var = this.cpuvendorBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.cpuvendor_;
            if (stringValue2 != null) {
                this.cpuvendor_ = do3.c(stringValue2, stringValue);
            } else {
                this.cpuvendor_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeDeviceCity(StringValue stringValue) {
            y4 y4Var = this.deviceCityBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.deviceCity_;
            if (stringValue2 != null) {
                this.deviceCity_ = do3.c(stringValue2, stringValue);
            } else {
                this.deviceCity_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeDeviceLat(StringValue stringValue) {
            y4 y4Var = this.deviceLatBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.deviceLat_;
            if (stringValue2 != null) {
                this.deviceLat_ = do3.c(stringValue2, stringValue);
            } else {
                this.deviceLat_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeDeviceLon(StringValue stringValue) {
            y4 y4Var = this.deviceLonBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.deviceLon_;
            if (stringValue2 != null) {
                this.deviceLon_ = do3.c(stringValue2, stringValue);
            } else {
                this.deviceLon_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeDeviceZip(StringValue stringValue) {
            y4 y4Var = this.deviceZipBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.deviceZip_;
            if (stringValue2 != null) {
                this.deviceZip_ = do3.c(stringValue2, stringValue);
            } else {
                this.deviceZip_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeDevicename(StringValue stringValue) {
            y4 y4Var = this.devicenameBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.devicename_;
            if (stringValue2 != null) {
                this.devicename_ = do3.c(stringValue2, stringValue);
            } else {
                this.devicename_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeDiskspace(StringValue stringValue) {
            y4 y4Var = this.diskspaceBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.diskspace_;
            if (stringValue2 != null) {
                this.diskspace_ = do3.c(stringValue2, stringValue);
            } else {
                this.diskspace_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeExternalUserIds(StringValue stringValue) {
            y4 y4Var = this.externalUserIdsBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.externalUserIds_;
            if (stringValue2 != null) {
                this.externalUserIds_ = do3.c(stringValue2, stringValue);
            } else {
                this.externalUserIds_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeFreemem(StringValue stringValue) {
            y4 y4Var = this.freememBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.freemem_;
            if (stringValue2 != null) {
                this.freemem_ = do3.c(stringValue2, stringValue);
            } else {
                this.freemem_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeFrom(MaskedSignals maskedSignals) {
            if (maskedSignals == MaskedSignals.getDefaultInstance()) {
                return this;
            }
            if (maskedSignals.hasIfa()) {
                mergeIfa(maskedSignals.getIfa());
            }
            if (maskedSignals.hasLmt()) {
                mergeLmt(maskedSignals.getLmt());
            }
            if (maskedSignals.hasIfv()) {
                mergeIfv(maskedSignals.getIfv());
            }
            if (maskedSignals.hasUserId()) {
                mergeUserId(maskedSignals.getUserId());
            }
            if (maskedSignals.hasBuyeruid()) {
                mergeBuyeruid(maskedSignals.getBuyeruid());
            }
            if (maskedSignals.hasExternalUserIds()) {
                mergeExternalUserIds(maskedSignals.getExternalUserIds());
            }
            if (maskedSignals.hasCarrier()) {
                mergeCarrier(maskedSignals.getCarrier());
            }
            if (maskedSignals.hasMccmnc()) {
                mergeMccmnc(maskedSignals.getMccmnc());
            }
            if (maskedSignals.hasSimCarrier()) {
                mergeSimCarrier(maskedSignals.getSimCarrier());
            }
            if (maskedSignals.hasDeviceLat()) {
                mergeDeviceLat(maskedSignals.getDeviceLat());
            }
            if (maskedSignals.hasDeviceLon()) {
                mergeDeviceLon(maskedSignals.getDeviceLon());
            }
            if (maskedSignals.hasAccuracy()) {
                mergeAccuracy(maskedSignals.getAccuracy());
            }
            if (maskedSignals.hasLastfix()) {
                mergeLastfix(maskedSignals.getLastfix());
            }
            if (maskedSignals.hasDeviceZip()) {
                mergeDeviceZip(maskedSignals.getDeviceZip());
            }
            if (maskedSignals.hasMetro()) {
                mergeMetro(maskedSignals.getMetro());
            }
            if (maskedSignals.hasDeviceCity()) {
                mergeDeviceCity(maskedSignals.getDeviceCity());
            }
            if (maskedSignals.hasUserLat()) {
                mergeUserLat(maskedSignals.getUserLat());
            }
            if (maskedSignals.hasUserLon()) {
                mergeUserLon(maskedSignals.getUserLon());
            }
            if (maskedSignals.hasUserZip()) {
                mergeUserZip(maskedSignals.getUserZip());
            }
            if (maskedSignals.hasUserCity()) {
                mergeUserCity(maskedSignals.getUserCity());
            }
            if (maskedSignals.hasModel()) {
                mergeModel(maskedSignals.getModel());
            }
            if (maskedSignals.hasHwv()) {
                mergeHwv(maskedSignals.getHwv());
            }
            if (maskedSignals.hasPpi()) {
                mergePpi(maskedSignals.getPpi());
            }
            if (maskedSignals.hasPxratio()) {
                mergePxratio(maskedSignals.getPxratio());
            }
            if (maskedSignals.hasUa()) {
                mergeUa(maskedSignals.getUa());
            }
            if (maskedSignals.hasDiskspace()) {
                mergeDiskspace(maskedSignals.getDiskspace());
            }
            if (maskedSignals.hasTotaldisk()) {
                mergeTotaldisk(maskedSignals.getTotaldisk());
            }
            if (maskedSignals.hasTotalmem()) {
                mergeTotalmem(maskedSignals.getTotalmem());
            }
            if (maskedSignals.hasFreemem()) {
                mergeFreemem(maskedSignals.getFreemem());
            }
            if (maskedSignals.hasBatterylevel()) {
                mergeBatterylevel(maskedSignals.getBatterylevel());
            }
            if (maskedSignals.hasScreenbright()) {
                mergeScreenbright(maskedSignals.getScreenbright());
            }
            if (maskedSignals.hasHeadsetname()) {
                mergeHeadsetname(maskedSignals.getHeadsetname());
            }
            if (maskedSignals.hasVolumeLevel()) {
                mergeVolumeLevel(maskedSignals.getVolumeLevel());
            }
            if (maskedSignals.hasDevicename()) {
                mergeDevicename(maskedSignals.getDevicename());
            }
            if (maskedSignals.hasLastbootup()) {
                mergeLastbootup(maskedSignals.getLastbootup());
            }
            if (maskedSignals.hasLastbootupV2()) {
                mergeLastbootupV2(maskedSignals.getLastbootupV2());
            }
            if (maskedSignals.hasLastbootupHistory()) {
                mergeLastbootupHistory(maskedSignals.getLastbootupHistory());
            }
            if (maskedSignals.hasTime()) {
                mergeTime(maskedSignals.getTime());
            }
            if (maskedSignals.hasInputlanguage()) {
                mergeInputlanguage(maskedSignals.getInputlanguage());
            }
            if (maskedSignals.hasAccess()) {
                mergeAccess(maskedSignals.getAccess());
            }
            if (maskedSignals.hasCpuname()) {
                mergeCpuname(maskedSignals.getCpuname());
            }
            if (maskedSignals.hasCpuvendor()) {
                mergeCpuvendor(maskedSignals.getCpuvendor());
            }
            if (maskedSignals.hasGpuname()) {
                mergeGpuname(maskedSignals.getGpuname());
            }
            if (maskedSignals.hasGpuvendor()) {
                mergeGpuvendor(maskedSignals.getGpuvendor());
            }
            if (maskedSignals.hasAtts()) {
                mergeAtts(maskedSignals.getAtts());
            }
            if (maskedSignals.hasYob()) {
                mergeYob(maskedSignals.getYob());
            }
            if (maskedSignals.hasGender()) {
                mergeGender(maskedSignals.getGender());
            }
            if (maskedSignals.hasKeywords()) {
                mergeKeywords(maskedSignals.getKeywords());
            }
            mergeUnknownFields(((GeneratedMessageV3) maskedSignals).unknownFields);
            onChanged();
            return this;
        }

        public Builder mergeGender(StringValue stringValue) {
            y4 y4Var = this.genderBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.gender_;
            if (stringValue2 != null) {
                this.gender_ = do3.c(stringValue2, stringValue);
            } else {
                this.gender_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeGpuname(StringValue stringValue) {
            y4 y4Var = this.gpunameBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.gpuname_;
            if (stringValue2 != null) {
                this.gpuname_ = do3.c(stringValue2, stringValue);
            } else {
                this.gpuname_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeGpuvendor(StringValue stringValue) {
            y4 y4Var = this.gpuvendorBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.gpuvendor_;
            if (stringValue2 != null) {
                this.gpuvendor_ = do3.c(stringValue2, stringValue);
            } else {
                this.gpuvendor_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeHeadsetname(StringValue stringValue) {
            y4 y4Var = this.headsetnameBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.headsetname_;
            if (stringValue2 != null) {
                this.headsetname_ = do3.c(stringValue2, stringValue);
            } else {
                this.headsetname_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeHwv(StringValue stringValue) {
            y4 y4Var = this.hwvBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.hwv_;
            if (stringValue2 != null) {
                this.hwv_ = do3.c(stringValue2, stringValue);
            } else {
                this.hwv_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeIfa(StringValue stringValue) {
            y4 y4Var = this.ifaBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.ifa_;
            if (stringValue2 != null) {
                this.ifa_ = do3.c(stringValue2, stringValue);
            } else {
                this.ifa_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeIfv(StringValue stringValue) {
            y4 y4Var = this.ifvBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.ifv_;
            if (stringValue2 != null) {
                this.ifv_ = do3.c(stringValue2, stringValue);
            } else {
                this.ifv_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeInputlanguage(StringValue stringValue) {
            y4 y4Var = this.inputlanguageBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.inputlanguage_;
            if (stringValue2 != null) {
                this.inputlanguage_ = do3.c(stringValue2, stringValue);
            } else {
                this.inputlanguage_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeKeywords(StringValue stringValue) {
            y4 y4Var = this.keywordsBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.keywords_;
            if (stringValue2 != null) {
                this.keywords_ = do3.c(stringValue2, stringValue);
            } else {
                this.keywords_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeLastbootup(StringValue stringValue) {
            y4 y4Var = this.lastbootupBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.lastbootup_;
            if (stringValue2 != null) {
                this.lastbootup_ = do3.c(stringValue2, stringValue);
            } else {
                this.lastbootup_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeLastbootupHistory(StringValue stringValue) {
            y4 y4Var = this.lastbootupHistoryBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.lastbootupHistory_;
            if (stringValue2 != null) {
                this.lastbootupHistory_ = do3.c(stringValue2, stringValue);
            } else {
                this.lastbootupHistory_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeLastbootupV2(StringValue stringValue) {
            y4 y4Var = this.lastbootupV2Builder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.lastbootupV2_;
            if (stringValue2 != null) {
                this.lastbootupV2_ = do3.c(stringValue2, stringValue);
            } else {
                this.lastbootupV2_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeLastfix(StringValue stringValue) {
            y4 y4Var = this.lastfixBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.lastfix_;
            if (stringValue2 != null) {
                this.lastfix_ = do3.c(stringValue2, stringValue);
            } else {
                this.lastfix_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeLmt(StringValue stringValue) {
            y4 y4Var = this.lmtBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.lmt_;
            if (stringValue2 != null) {
                this.lmt_ = do3.c(stringValue2, stringValue);
            } else {
                this.lmt_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeMccmnc(StringValue stringValue) {
            y4 y4Var = this.mccmncBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.mccmnc_;
            if (stringValue2 != null) {
                this.mccmnc_ = do3.c(stringValue2, stringValue);
            } else {
                this.mccmnc_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeMetro(StringValue stringValue) {
            y4 y4Var = this.metroBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.metro_;
            if (stringValue2 != null) {
                this.metro_ = do3.c(stringValue2, stringValue);
            } else {
                this.metro_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeModel(StringValue stringValue) {
            y4 y4Var = this.modelBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.model_;
            if (stringValue2 != null) {
                this.model_ = do3.c(stringValue2, stringValue);
            } else {
                this.model_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergePpi(StringValue stringValue) {
            y4 y4Var = this.ppiBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.ppi_;
            if (stringValue2 != null) {
                this.ppi_ = do3.c(stringValue2, stringValue);
            } else {
                this.ppi_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergePxratio(StringValue stringValue) {
            y4 y4Var = this.pxratioBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.pxratio_;
            if (stringValue2 != null) {
                this.pxratio_ = do3.c(stringValue2, stringValue);
            } else {
                this.pxratio_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeScreenbright(StringValue stringValue) {
            y4 y4Var = this.screenbrightBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.screenbright_;
            if (stringValue2 != null) {
                this.screenbright_ = do3.c(stringValue2, stringValue);
            } else {
                this.screenbright_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeSimCarrier(StringValue stringValue) {
            y4 y4Var = this.simCarrierBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.simCarrier_;
            if (stringValue2 != null) {
                this.simCarrier_ = do3.c(stringValue2, stringValue);
            } else {
                this.simCarrier_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeTime(StringValue stringValue) {
            y4 y4Var = this.timeBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.time_;
            if (stringValue2 != null) {
                this.time_ = do3.c(stringValue2, stringValue);
            } else {
                this.time_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeTotaldisk(StringValue stringValue) {
            y4 y4Var = this.totaldiskBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.totaldisk_;
            if (stringValue2 != null) {
                this.totaldisk_ = do3.c(stringValue2, stringValue);
            } else {
                this.totaldisk_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeTotalmem(StringValue stringValue) {
            y4 y4Var = this.totalmemBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.totalmem_;
            if (stringValue2 != null) {
                this.totalmem_ = do3.c(stringValue2, stringValue);
            } else {
                this.totalmem_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeUa(StringValue stringValue) {
            y4 y4Var = this.uaBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.ua_;
            if (stringValue2 != null) {
                this.ua_ = do3.c(stringValue2, stringValue);
            } else {
                this.ua_ = stringValue;
            }
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public final Builder mergeUnknownFields(k5 k5Var) {
            return (Builder) super.mergeUnknownFields(k5Var);
        }

        public Builder mergeUserCity(StringValue stringValue) {
            y4 y4Var = this.userCityBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.userCity_;
            if (stringValue2 != null) {
                this.userCity_ = do3.c(stringValue2, stringValue);
            } else {
                this.userCity_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeUserId(StringValue stringValue) {
            y4 y4Var = this.userIdBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.userId_;
            if (stringValue2 != null) {
                this.userId_ = do3.c(stringValue2, stringValue);
            } else {
                this.userId_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeUserLat(StringValue stringValue) {
            y4 y4Var = this.userLatBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.userLat_;
            if (stringValue2 != null) {
                this.userLat_ = do3.c(stringValue2, stringValue);
            } else {
                this.userLat_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeUserLon(StringValue stringValue) {
            y4 y4Var = this.userLonBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.userLon_;
            if (stringValue2 != null) {
                this.userLon_ = do3.c(stringValue2, stringValue);
            } else {
                this.userLon_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeUserZip(StringValue stringValue) {
            y4 y4Var = this.userZipBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.userZip_;
            if (stringValue2 != null) {
                this.userZip_ = do3.c(stringValue2, stringValue);
            } else {
                this.userZip_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeVolumeLevel(StringValue stringValue) {
            y4 y4Var = this.volumeLevelBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.volumeLevel_;
            if (stringValue2 != null) {
                this.volumeLevel_ = do3.c(stringValue2, stringValue);
            } else {
                this.volumeLevel_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder mergeYob(StringValue stringValue) {
            y4 y4Var = this.yobBuilder_;
            if (y4Var != null) {
                y4Var.f(stringValue);
                return this;
            }
            StringValue stringValue2 = this.yob_;
            if (stringValue2 != null) {
                this.yob_ = do3.c(stringValue2, stringValue);
            } else {
                this.yob_ = stringValue;
            }
            onChanged();
            return this;
        }

        public Builder setAccess(StringValue.Builder builder) {
            y4 y4Var = this.accessBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.access_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setAccuracy(StringValue.Builder builder) {
            y4 y4Var = this.accuracyBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.accuracy_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setAtts(StringValue.Builder builder) {
            y4 y4Var = this.attsBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.atts_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setBatterylevel(StringValue.Builder builder) {
            y4 y4Var = this.batterylevelBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.batterylevel_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setBuyeruid(StringValue.Builder builder) {
            y4 y4Var = this.buyeruidBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.buyeruid_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setCarrier(StringValue.Builder builder) {
            y4 y4Var = this.carrierBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.carrier_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setCpuname(StringValue.Builder builder) {
            y4 y4Var = this.cpunameBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.cpuname_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setCpuvendor(StringValue.Builder builder) {
            y4 y4Var = this.cpuvendorBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.cpuvendor_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setDeviceCity(StringValue.Builder builder) {
            y4 y4Var = this.deviceCityBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.deviceCity_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setDeviceLat(StringValue.Builder builder) {
            y4 y4Var = this.deviceLatBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.deviceLat_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setDeviceLon(StringValue.Builder builder) {
            y4 y4Var = this.deviceLonBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.deviceLon_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setDeviceZip(StringValue.Builder builder) {
            y4 y4Var = this.deviceZipBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.deviceZip_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setDevicename(StringValue.Builder builder) {
            y4 y4Var = this.devicenameBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.devicename_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setDiskspace(StringValue.Builder builder) {
            y4 y4Var = this.diskspaceBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.diskspace_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setExternalUserIds(StringValue.Builder builder) {
            y4 y4Var = this.externalUserIdsBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.externalUserIds_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setFreemem(StringValue.Builder builder) {
            y4 y4Var = this.freememBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.freemem_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setGender(StringValue.Builder builder) {
            y4 y4Var = this.genderBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.gender_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setGpuname(StringValue.Builder builder) {
            y4 y4Var = this.gpunameBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.gpuname_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setGpuvendor(StringValue.Builder builder) {
            y4 y4Var = this.gpuvendorBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.gpuvendor_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setHeadsetname(StringValue.Builder builder) {
            y4 y4Var = this.headsetnameBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.headsetname_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setHwv(StringValue.Builder builder) {
            y4 y4Var = this.hwvBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.hwv_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setIfa(StringValue.Builder builder) {
            y4 y4Var = this.ifaBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.ifa_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setIfv(StringValue.Builder builder) {
            y4 y4Var = this.ifvBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.ifv_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setInputlanguage(StringValue.Builder builder) {
            y4 y4Var = this.inputlanguageBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.inputlanguage_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setKeywords(StringValue.Builder builder) {
            y4 y4Var = this.keywordsBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.keywords_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setLastbootup(StringValue.Builder builder) {
            y4 y4Var = this.lastbootupBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.lastbootup_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setLastbootupHistory(StringValue.Builder builder) {
            y4 y4Var = this.lastbootupHistoryBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.lastbootupHistory_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setLastbootupV2(StringValue.Builder builder) {
            y4 y4Var = this.lastbootupV2Builder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.lastbootupV2_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setLastfix(StringValue.Builder builder) {
            y4 y4Var = this.lastfixBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.lastfix_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setLmt(StringValue.Builder builder) {
            y4 y4Var = this.lmtBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.lmt_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setMccmnc(StringValue.Builder builder) {
            y4 y4Var = this.mccmncBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.mccmnc_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setMetro(StringValue.Builder builder) {
            y4 y4Var = this.metroBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.metro_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setModel(StringValue.Builder builder) {
            y4 y4Var = this.modelBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.model_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setPpi(StringValue.Builder builder) {
            y4 y4Var = this.ppiBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.ppi_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setPxratio(StringValue.Builder builder) {
            y4 y4Var = this.pxratioBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.pxratio_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setScreenbright(StringValue.Builder builder) {
            y4 y4Var = this.screenbrightBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.screenbright_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setSimCarrier(StringValue.Builder builder) {
            y4 y4Var = this.simCarrierBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.simCarrier_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setTime(StringValue.Builder builder) {
            y4 y4Var = this.timeBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.time_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setTotaldisk(StringValue.Builder builder) {
            y4 y4Var = this.totaldiskBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.totaldisk_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setTotalmem(StringValue.Builder builder) {
            y4 y4Var = this.totalmemBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.totalmem_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setUa(StringValue.Builder builder) {
            y4 y4Var = this.uaBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.ua_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setUserCity(StringValue.Builder builder) {
            y4 y4Var = this.userCityBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.userCity_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setUserId(StringValue.Builder builder) {
            y4 y4Var = this.userIdBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.userId_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setUserLat(StringValue.Builder builder) {
            y4 y4Var = this.userLatBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.userLat_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setUserLon(StringValue.Builder builder) {
            y4 y4Var = this.userLonBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.userLon_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setUserZip(StringValue.Builder builder) {
            y4 y4Var = this.userZipBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.userZip_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setVolumeLevel(StringValue.Builder builder) {
            y4 y4Var = this.volumeLevelBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.volumeLevel_ = builder.build();
            onChanged();
            return this;
        }

        public Builder setYob(StringValue.Builder builder) {
            y4 y4Var = this.yobBuilder_;
            if (y4Var != null) {
                y4Var.h(builder.build());
                return this;
            }
            this.yob_ = builder.build();
            onChanged();
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.Message.Builder
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            super.addRepeatedField(fieldDescriptor, obj);
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.Message.Builder
        public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            super.clearField(fieldDescriptor);
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder, com.explorestack.protobuf.MessageOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType */
        public MaskedSignals mo387getDefaultInstanceForType() {
            return MaskedSignals.getDefaultInstance();
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.Message.Builder
        public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            super.setField(fieldDescriptor, obj);
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.Message.Builder
        public Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
            super.setRepeatedField(fieldDescriptor, i2, obj);
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.Message.Builder
        public final Builder setUnknownFields(k5 k5Var) {
            super.setUnknownFields(k5Var);
            return this;
        }

        @Override // com.explorestack.protobuf.d3, com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            super.clearOneof(oneofDescriptor);
            return this;
        }

        private Builder(e3 e3Var) {
            super(e3Var);
            maybeForceBuilderInitialization();
        }

        public Builder setAccess(StringValue stringValue) {
            y4 y4Var = this.accessBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.access_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setAccuracy(StringValue stringValue) {
            y4 y4Var = this.accuracyBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.accuracy_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setAtts(StringValue stringValue) {
            y4 y4Var = this.attsBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.atts_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setBatterylevel(StringValue stringValue) {
            y4 y4Var = this.batterylevelBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.batterylevel_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setBuyeruid(StringValue stringValue) {
            y4 y4Var = this.buyeruidBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.buyeruid_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setCarrier(StringValue stringValue) {
            y4 y4Var = this.carrierBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.carrier_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setCpuname(StringValue stringValue) {
            y4 y4Var = this.cpunameBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.cpuname_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setCpuvendor(StringValue stringValue) {
            y4 y4Var = this.cpuvendorBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.cpuvendor_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setDeviceCity(StringValue stringValue) {
            y4 y4Var = this.deviceCityBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.deviceCity_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setDeviceLat(StringValue stringValue) {
            y4 y4Var = this.deviceLatBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.deviceLat_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setDeviceLon(StringValue stringValue) {
            y4 y4Var = this.deviceLonBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.deviceLon_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setDeviceZip(StringValue stringValue) {
            y4 y4Var = this.deviceZipBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.deviceZip_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setDevicename(StringValue stringValue) {
            y4 y4Var = this.devicenameBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.devicename_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setDiskspace(StringValue stringValue) {
            y4 y4Var = this.diskspaceBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.diskspace_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setExternalUserIds(StringValue stringValue) {
            y4 y4Var = this.externalUserIdsBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.externalUserIds_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setFreemem(StringValue stringValue) {
            y4 y4Var = this.freememBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.freemem_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setGender(StringValue stringValue) {
            y4 y4Var = this.genderBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.gender_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setGpuname(StringValue stringValue) {
            y4 y4Var = this.gpunameBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.gpuname_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setGpuvendor(StringValue stringValue) {
            y4 y4Var = this.gpuvendorBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.gpuvendor_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setHeadsetname(StringValue stringValue) {
            y4 y4Var = this.headsetnameBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.headsetname_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setHwv(StringValue stringValue) {
            y4 y4Var = this.hwvBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.hwv_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setIfa(StringValue stringValue) {
            y4 y4Var = this.ifaBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.ifa_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setIfv(StringValue stringValue) {
            y4 y4Var = this.ifvBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.ifv_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setInputlanguage(StringValue stringValue) {
            y4 y4Var = this.inputlanguageBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.inputlanguage_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setKeywords(StringValue stringValue) {
            y4 y4Var = this.keywordsBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.keywords_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setLastbootup(StringValue stringValue) {
            y4 y4Var = this.lastbootupBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.lastbootup_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setLastbootupHistory(StringValue stringValue) {
            y4 y4Var = this.lastbootupHistoryBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.lastbootupHistory_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setLastbootupV2(StringValue stringValue) {
            y4 y4Var = this.lastbootupV2Builder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.lastbootupV2_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setLastfix(StringValue stringValue) {
            y4 y4Var = this.lastfixBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.lastfix_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setLmt(StringValue stringValue) {
            y4 y4Var = this.lmtBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.lmt_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setMccmnc(StringValue stringValue) {
            y4 y4Var = this.mccmncBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.mccmnc_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setMetro(StringValue stringValue) {
            y4 y4Var = this.metroBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.metro_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setModel(StringValue stringValue) {
            y4 y4Var = this.modelBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.model_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setPpi(StringValue stringValue) {
            y4 y4Var = this.ppiBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.ppi_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setPxratio(StringValue stringValue) {
            y4 y4Var = this.pxratioBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.pxratio_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setScreenbright(StringValue stringValue) {
            y4 y4Var = this.screenbrightBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.screenbright_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setSimCarrier(StringValue stringValue) {
            y4 y4Var = this.simCarrierBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.simCarrier_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setTime(StringValue stringValue) {
            y4 y4Var = this.timeBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.time_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setTotaldisk(StringValue stringValue) {
            y4 y4Var = this.totaldiskBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.totaldisk_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setTotalmem(StringValue stringValue) {
            y4 y4Var = this.totalmemBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.totalmem_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setUa(StringValue stringValue) {
            y4 y4Var = this.uaBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.ua_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setUserCity(StringValue stringValue) {
            y4 y4Var = this.userCityBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.userCity_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setUserId(StringValue stringValue) {
            y4 y4Var = this.userIdBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.userId_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setUserLat(StringValue stringValue) {
            y4 y4Var = this.userLatBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.userLat_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setUserLon(StringValue stringValue) {
            y4 y4Var = this.userLonBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.userLon_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setUserZip(StringValue stringValue) {
            y4 y4Var = this.userZipBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.userZip_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setVolumeLevel(StringValue stringValue) {
            y4 y4Var = this.volumeLevelBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.volumeLevel_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        public Builder setYob(StringValue stringValue) {
            y4 y4Var = this.yobBuilder_;
            if (y4Var == null) {
                stringValue.getClass();
                this.yob_ = stringValue;
                onChanged();
                return this;
            }
            y4Var.h(stringValue);
            return this;
        }

        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof MaskedSignals) {
                return mergeFrom((MaskedSignals) message);
            }
            super.mergeFrom(message);
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0023  */
        @Override // com.explorestack.protobuf.AbstractMessage.Builder, com.explorestack.protobuf.MessageLite.Builder, com.explorestack.protobuf.Message.Builder
        public Builder mergeFrom(j jVar, a2 a2Var) throws Throwable {
            MaskedSignals maskedSignals = null;
            try {
                try {
                    MaskedSignals maskedSignals2 = (MaskedSignals) MaskedSignals.PARSER.parsePartialFrom(jVar, a2Var);
                    if (maskedSignals2 != null) {
                        mergeFrom(maskedSignals2);
                    }
                    return this;
                } catch (InvalidProtocolBufferException e) {
                    MaskedSignals maskedSignals3 = (MaskedSignals) e.getUnfinishedMessage();
                    try {
                        throw e.unwrapIOException();
                    } catch (Throwable th) {
                        th = th;
                        maskedSignals = maskedSignals3;
                        if (maskedSignals != null) {
                            mergeFrom(maskedSignals);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (maskedSignals != null) {
                    mergeFrom(maskedSignals);
                }
                throw th;
            }
        }
    }

    @Override // com.explorestack.protobuf.GeneratedMessageV3, com.explorestack.protobuf.AbstractMessage, com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message, com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    public MaskedSignals mo387getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    public static MaskedSignals parseDelimitedFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (MaskedSignals) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, a2Var);
    }

    public static MaskedSignals parseFrom(ByteBuffer byteBuffer, a2 a2Var) throws InvalidProtocolBufferException {
        return (MaskedSignals) PARSER.parseFrom(byteBuffer, a2Var);
    }

    @Override // com.explorestack.protobuf.MessageLite, com.explorestack.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static MaskedSignals parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (MaskedSignals) PARSER.parseFrom(byteString);
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static MaskedSignals parseFrom(ByteString byteString, a2 a2Var) throws InvalidProtocolBufferException {
        return (MaskedSignals) PARSER.parseFrom(byteString, a2Var);
    }

    public static MaskedSignals parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (MaskedSignals) PARSER.parseFrom(bArr);
    }

    public static MaskedSignals parseFrom(byte[] bArr, a2 a2Var) throws InvalidProtocolBufferException {
        return (MaskedSignals) PARSER.parseFrom(bArr, a2Var);
    }

    public static MaskedSignals parseFrom(InputStream inputStream) throws IOException {
        return (MaskedSignals) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static MaskedSignals parseFrom(InputStream inputStream, a2 a2Var) throws IOException {
        return (MaskedSignals) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, a2Var);
    }

    public static MaskedSignals parseFrom(j jVar) throws IOException {
        return (MaskedSignals) GeneratedMessageV3.parseWithIOException(PARSER, jVar);
    }

    public static MaskedSignals parseFrom(j jVar, a2 a2Var) throws IOException {
        return (MaskedSignals) GeneratedMessageV3.parseWithIOException(PARSER, jVar, a2Var);
    }

    private MaskedSignals(d3 d3Var) {
        super(d3Var);
        this.memoizedIsInitialized = (byte) -1;
    }

    private MaskedSignals() {
        this.memoizedIsInitialized = (byte) -1;
    }
}
