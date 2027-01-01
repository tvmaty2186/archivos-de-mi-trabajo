package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class iq0 extends w34 {
    public final /* synthetic */ int m;

    public /* synthetic */ iq0(int i2) {
        this.m = i2;
    }

    @Override // defpackage.w34
    public final Object S(Object obj) {
        switch (this.m) {
            case 0:
                obj.getClass();
                if (obj instanceof Boolean) {
                    return (Boolean) obj;
                }
                if (obj instanceof String) {
                    return Boolean.valueOf(Boolean.parseBoolean((String) obj));
                }
                return null;
            case 1:
                obj.getClass();
                if (obj instanceof Integer) {
                    return Double.valueOf(((Number) obj).intValue());
                }
                if (obj instanceof Long) {
                    return Double.valueOf(((Number) obj).longValue());
                }
                if (obj instanceof String) {
                    return (Double) w34.Z(this, (String) obj);
                }
                String string = obj.toString();
                string.getClass();
                try {
                    return Double.valueOf(Double.parseDouble(string));
                } catch (Throwable unused) {
                    return null;
                }
            case 2:
                obj.getClass();
                if (obj instanceof Integer) {
                    return Float.valueOf(((Number) obj).intValue());
                }
                if (obj instanceof Long) {
                    return Float.valueOf(((Number) obj).longValue());
                }
                if (obj instanceof String) {
                    return (Float) w34.Z(this, (String) obj);
                }
                String string2 = obj.toString();
                string2.getClass();
                try {
                    return Float.valueOf(Float.parseFloat(string2));
                } catch (Throwable unused2) {
                    return null;
                }
            case 3:
                obj.getClass();
                if (obj instanceof Number) {
                    return Integer.valueOf(((Number) obj).intValue());
                }
                if (obj instanceof String) {
                    return (Integer) w34.Z(this, (String) obj);
                }
                return null;
            default:
                obj.getClass();
                if (obj instanceof Number) {
                    return Long.valueOf(((Number) obj).longValue());
                }
                if (obj instanceof String) {
                    return (Long) w34.Z(this, (String) obj);
                }
                return null;
        }
    }

    @Override // defpackage.w34
    public final Object T(String str) {
        switch (this.m) {
            case 0:
                str.getClass();
                return Boolean.valueOf(Boolean.parseBoolean(str));
            case 1:
                str.getClass();
                try {
                    return Double.valueOf(Double.parseDouble(str));
                } catch (Throwable unused) {
                    return null;
                }
            case 2:
                str.getClass();
                try {
                    return Float.valueOf(Float.parseFloat(str));
                } catch (Throwable unused2) {
                    return null;
                }
            case 3:
                str.getClass();
                try {
                    return Integer.valueOf(Integer.parseInt(str));
                } catch (Throwable unused3) {
                    return null;
                }
            default:
                str.getClass();
                try {
                    return Long.valueOf(Long.parseLong(str));
                } catch (Throwable unused4) {
                    return null;
                }
        }
    }
}
