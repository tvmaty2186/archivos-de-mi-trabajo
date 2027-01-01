package defpackage;

import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import androidx.datastore.preferences.protobuf.DescriptorProtos$ExtensionRangeOptions$VerificationState;
import androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$EnumType;
import androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$FieldPresence;
import androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$JsonFormat;
import androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$MessageEncoding;
import androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$RepeatedFieldEncoding;
import androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$Utf8Validation;
import androidx.datastore.preferences.protobuf.DescriptorProtos$FieldDescriptorProto$Label;
import androidx.datastore.preferences.protobuf.DescriptorProtos$FieldDescriptorProto$Type;
import androidx.datastore.preferences.protobuf.DescriptorProtos$FieldOptions$CType;
import androidx.datastore.preferences.protobuf.DescriptorProtos$FieldOptions$JSType;
import androidx.datastore.preferences.protobuf.DescriptorProtos$FieldOptions$OptionRetention;
import androidx.datastore.preferences.protobuf.DescriptorProtos$FieldOptions$OptionTargetType;
import androidx.datastore.preferences.protobuf.DescriptorProtos$FileOptions$OptimizeMode;
import androidx.datastore.preferences.protobuf.DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic;
import androidx.datastore.preferences.protobuf.DescriptorProtos$MethodOptions$IdempotencyLevel;
import androidx.datastore.preferences.protobuf.Field$Cardinality;
import androidx.datastore.preferences.protobuf.Field$Kind;
import androidx.datastore.preferences.protobuf.JavaFeaturesProto$JavaFeatures$Utf8Validation;
import androidx.datastore.preferences.protobuf.NullValue;
import androidx.datastore.preferences.protobuf.Syntax;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class nf2 implements z35 {
    public static final nf2 b = new nf2(0);
    public static final nf2 c = new nf2(1);
    public static final nf2 d = new nf2(2);
    public static final nf2 e = new nf2(3);
    public static final nf2 f = new nf2(4);
    public static final nf2 g = new nf2(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final nf2 f3718h = new nf2(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final nf2 f3719i = new nf2(7);
    public static final nf2 j = new nf2(8);
    public static final nf2 k = new nf2(9);
    public static final nf2 l = new nf2(10);
    public static final nf2 m = new nf2(11);
    public static final nf2 n = new nf2(12);
    public static final nf2 o = new nf2(13);
    public static final nf2 p = new nf2(14);
    public static final nf2 q = new nf2(15);
    public static final nf2 r = new nf2(16);
    public static final nf2 s = new nf2(17);
    public static final nf2 t = new nf2(18);
    public static final nf2 u = new nf2(19);
    public static final nf2 v = new nf2(20);
    public static final nf2 w = new nf2(21);
    public final /* synthetic */ int a;

    public /* synthetic */ nf2(int i2) {
        this.a = i2;
    }

    @Override // defpackage.z35
    public final boolean isInRange(int i2) {
        switch (this.a) {
            case 0:
                return DescriptorProtos$Edition.forNumber(i2) != null;
            case 1:
                return DescriptorProtos$ExtensionRangeOptions$VerificationState.forNumber(i2) != null;
            case 2:
                return DescriptorProtos$FeatureSet$EnumType.forNumber(i2) != null;
            case 3:
                return DescriptorProtos$FeatureSet$FieldPresence.forNumber(i2) != null;
            case 4:
                return DescriptorProtos$FeatureSet$JsonFormat.forNumber(i2) != null;
            case 5:
                return DescriptorProtos$FeatureSet$MessageEncoding.forNumber(i2) != null;
            case 6:
                return DescriptorProtos$FeatureSet$RepeatedFieldEncoding.forNumber(i2) != null;
            case 7:
                return DescriptorProtos$FeatureSet$Utf8Validation.forNumber(i2) != null;
            case 8:
                return DescriptorProtos$FieldDescriptorProto$Label.forNumber(i2) != null;
            case 9:
                return DescriptorProtos$FieldDescriptorProto$Type.forNumber(i2) != null;
            case 10:
                return DescriptorProtos$FieldOptions$CType.forNumber(i2) != null;
            case 11:
                return DescriptorProtos$FieldOptions$JSType.forNumber(i2) != null;
            case 12:
                return DescriptorProtos$FieldOptions$OptionRetention.forNumber(i2) != null;
            case 13:
                return DescriptorProtos$FieldOptions$OptionTargetType.forNumber(i2) != null;
            case 14:
                return DescriptorProtos$FileOptions$OptimizeMode.forNumber(i2) != null;
            case 15:
                return DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic.forNumber(i2) != null;
            case 16:
                return DescriptorProtos$MethodOptions$IdempotencyLevel.forNumber(i2) != null;
            case 17:
                return Field$Cardinality.forNumber(i2) != null;
            case 18:
                return Field$Kind.forNumber(i2) != null;
            case 19:
                return JavaFeaturesProto$JavaFeatures$Utf8Validation.forNumber(i2) != null;
            case 20:
                return NullValue.forNumber(i2) != null;
            default:
                return Syntax.forNumber(i2) != null;
        }
    }
}
