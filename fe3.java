package defpackage;

import android.util.Log;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class fe3 {
    public final int a;
    public final int b;
    public final long c;
    public final byte[] d;

    public fe3(long j, int i2, int i3, byte[] bArr) {
        this.a = i2;
        this.b = i3;
        this.c = j;
        this.d = bArr;
    }

    public static fe3 a(long j, ByteOrder byteOrder) {
        long[] jArr = {j};
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[je3.E[4]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putInt((int) jArr[0]);
        return new fe3(4, 1, byteBufferWrap.array());
    }

    public static fe3 b(he3 he3Var, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[je3.E[5]]);
        byteBufferWrap.order(byteOrder);
        he3 he3Var2 = new he3[]{he3Var}[0];
        byteBufferWrap.putInt((int) he3Var2.a);
        byteBufferWrap.putInt((int) he3Var2.b);
        return new fe3(5, 1, byteBufferWrap.array());
    }

    public static fe3 c(int i2, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[je3.E[3]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putShort((short) new int[]{i2}[0]);
        return new fe3(3, 1, byteBufferWrap.array());
    }

    public final double d(ByteOrder byteOrder) throws Throwable {
        Object objG = g(byteOrder);
        if (objG == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objG instanceof String) {
            return Double.parseDouble((String) objG);
        }
        if (objG instanceof long[]) {
            long[] jArr = (long[]) objG;
            if (jArr.length == 1) {
                return jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objG instanceof int[]) {
            int[] iArr = (int[]) objG;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objG instanceof double[]) {
            double[] dArr = (double[]) objG;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objG instanceof he3[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        he3[] he3VarArr = (he3[]) objG;
        if (he3VarArr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        he3 he3Var = he3VarArr[0];
        return he3Var.a / he3Var.b;
    }

    public final int e(ByteOrder byteOrder) throws Throwable {
        Object objG = g(byteOrder);
        if (objG == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objG instanceof String) {
            return Integer.parseInt((String) objG);
        }
        if (objG instanceof long[]) {
            long[] jArr = (long[]) objG;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objG instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objG;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    public final String f(ByteOrder byteOrder) throws Throwable {
        Object objG = g(byteOrder);
        if (objG == null) {
            return null;
        }
        if (objG instanceof String) {
            return (String) objG;
        }
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        if (objG instanceof long[]) {
            long[] jArr = (long[]) objG;
            while (i2 < jArr.length) {
                sb.append(jArr[i2]);
                i2++;
                if (i2 != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objG instanceof int[]) {
            int[] iArr = (int[]) objG;
            while (i2 < iArr.length) {
                sb.append(iArr[i2]);
                i2++;
                if (i2 != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objG instanceof double[]) {
            double[] dArr = (double[]) objG;
            while (i2 < dArr.length) {
                sb.append(dArr[i2]);
                i2++;
                if (i2 != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(objG instanceof he3[])) {
            return null;
        }
        he3[] he3VarArr = (he3[]) objG;
        while (i2 < he3VarArr.length) {
            sb.append(he3VarArr[i2].a);
            sb.append('/');
            sb.append(he3VarArr[i2].b);
            i2++;
            if (i2 != he3VarArr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v13, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v14, types: [long[]] */
    /* JADX WARN: Type inference failed for: r13v15, types: [he3[]] */
    /* JADX WARN: Type inference failed for: r13v16, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v17, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v18, types: [he3[]] */
    /* JADX WARN: Type inference failed for: r13v19, types: [double[]] */
    /* JADX WARN: Type inference failed for: r13v20, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v21, types: [double[]] */
    public final Serializable g(ByteOrder byteOrder) throws Throwable {
        ee3 ee3Var;
        String str;
        byte b;
        ?? r13;
        byte[] bArr = this.d;
        ee3 ee3Var2 = null;
        try {
            ee3Var = new ee3(bArr);
            try {
                ee3Var.b = byteOrder;
                int i2 = this.a;
                int length = 0;
                int i3 = this.b;
                switch (i2) {
                    case 1:
                    case 6:
                        if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                            str = new String(bArr, je3.N);
                            try {
                                ee3Var.close();
                                return str;
                            } catch (IOException e) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e);
                                return str;
                            }
                        }
                        String str2 = new String(new char[]{(char) (b + 48)});
                        try {
                            ee3Var.close();
                            return str2;
                        } catch (IOException e2) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                            return str2;
                        }
                    case 2:
                    case 7:
                        if (i3 >= je3.F.length) {
                            int i4 = 0;
                            while (true) {
                                byte[] bArr2 = je3.F;
                                if (i4 >= bArr2.length) {
                                    length = bArr2.length;
                                    break;
                                }
                                if (bArr[i4] != bArr2[i4]) {
                                    break;
                                }
                                i4++;
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        while (length < i3) {
                            byte b2 = bArr[length];
                            if (b2 == 0) {
                                break;
                            }
                            if (b2 >= 32) {
                                sb.append((char) b2);
                            } else {
                                sb.append('?');
                            }
                            length++;
                        }
                        str = sb.toString();
                        ee3Var.close();
                        return str;
                    case 3:
                        r13 = new int[i3];
                        while (length < i3) {
                            r13[length] = ee3Var.readUnsignedShort();
                            length++;
                        }
                        try {
                            ee3Var.close();
                            return r13;
                        } catch (IOException e3) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                            return r13;
                        }
                    case 4:
                        r13 = new long[i3];
                        while (length < i3) {
                            r13[length] = ((long) ee3Var.readInt()) & 4294967295L;
                            length++;
                        }
                        ee3Var.close();
                        return r13;
                    case 5:
                        r13 = new he3[i3];
                        while (length < i3) {
                            r13[length] = new he3(((long) ee3Var.readInt()) & 4294967295L, ((long) ee3Var.readInt()) & 4294967295L);
                            length++;
                        }
                        ee3Var.close();
                        return r13;
                    case 8:
                        r13 = new int[i3];
                        while (length < i3) {
                            r13[length] = ee3Var.readShort();
                            length++;
                        }
                        ee3Var.close();
                        return r13;
                    case 9:
                        r13 = new int[i3];
                        while (length < i3) {
                            r13[length] = ee3Var.readInt();
                            length++;
                        }
                        ee3Var.close();
                        return r13;
                    case 10:
                        r13 = new he3[i3];
                        while (length < i3) {
                            r13[length] = new he3(ee3Var.readInt(), ee3Var.readInt());
                            length++;
                        }
                        ee3Var.close();
                        return r13;
                    case 11:
                        r13 = new double[i3];
                        while (length < i3) {
                            r13[length] = ee3Var.readFloat();
                            length++;
                        }
                        ee3Var.close();
                        return r13;
                    case 12:
                        r13 = new double[i3];
                        while (length < i3) {
                            r13[length] = ee3Var.readDouble();
                            length++;
                        }
                        ee3Var.close();
                        return r13;
                    default:
                        try {
                            ee3Var.close();
                            return null;
                        } catch (IOException e4) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                            return null;
                        }
                }
            } catch (IOException unused) {
                if (ee3Var != null) {
                    try {
                        ee3Var.close();
                    } catch (IOException e5) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e5);
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                ee3Var2 = ee3Var;
                if (ee3Var2 != null) {
                    try {
                        ee3Var2.close();
                    } catch (IOException e6) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                    }
                }
                throw th;
            }
        } catch (IOException unused2) {
            ee3Var = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(je3.D[this.a]);
        sb.append(", data length:");
        return js1.k(sb, ")", this.d.length);
    }

    public fe3(int i2, int i3, byte[] bArr) {
        this(-1L, i2, i3, bArr);
    }
}
