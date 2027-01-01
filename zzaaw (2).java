package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaaw extends zzbl {
    public static final zzaaw zzJ = new zzaaw(new zzaav());
    public final boolean zzK;
    public final boolean zzL;
    public final boolean zzM;
    public final boolean zzN;
    public final boolean zzO;
    public final boolean zzP;
    public final boolean zzQ;
    public final boolean zzR;
    public final boolean zzS;
    public final boolean zzT;
    public final boolean zzU;
    public final boolean zzV;
    public final boolean zzW;
    public final boolean zzX;
    public final boolean zzY;
    private final SparseArray zzZ;
    private final SparseBooleanArray zzaa;

    static {
        String str = zzfq.zza;
        Integer.toString(1000, 36);
        Integer.toString(1001, 36);
        Integer.toString(1002, 36);
        Integer.toString(1003, 36);
        Integer.toString(1004, 36);
        Integer.toString(1005, 36);
        Integer.toString(1006, 36);
        Integer.toString(1007, 36);
        Integer.toString(1008, 36);
        Integer.toString(1009, 36);
        Integer.toString(TTAdConstant.IMAGE_MODE_1010, 36);
        Integer.toString(TTAdConstant.IMAGE_MODE_1011, 36);
        Integer.toString(TTAdConstant.IMAGE_MODE_1012, 36);
        Integer.toString(1013, 36);
        Integer.toString(1014, 36);
        Integer.toString(1015, 36);
        Integer.toString(1016, 36);
        Integer.toString(1017, 36);
        Integer.toString(1018, 36);
    }

    private zzaaw(zzaav zzaavVar) {
        super(zzaavVar);
        this.zzK = zzaavVar.zzz();
        this.zzL = false;
        this.zzM = zzaavVar.zzA();
        this.zzN = false;
        this.zzO = zzaavVar.zzB();
        this.zzP = false;
        this.zzQ = false;
        this.zzR = false;
        this.zzS = false;
        this.zzT = zzaavVar.zzC();
        this.zzU = zzaavVar.zzD();
        this.zzV = zzaavVar.zzE();
        this.zzW = false;
        this.zzX = zzaavVar.zzF();
        this.zzY = false;
        this.zzZ = zzaavVar.zzG();
        this.zzaa = zzaavVar.zzH();
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzaaw.class == obj.getClass()) {
            zzaaw zzaawVar = (zzaaw) obj;
            if (super.equals(zzaawVar) && this.zzK == zzaawVar.zzK && this.zzM == zzaawVar.zzM && this.zzO == zzaawVar.zzO && this.zzT == zzaawVar.zzT && this.zzU == zzaawVar.zzU && this.zzV == zzaawVar.zzV && this.zzX == zzaawVar.zzX) {
                SparseBooleanArray sparseBooleanArray = this.zzaa;
                SparseBooleanArray sparseBooleanArray2 = zzaawVar.zzaa;
                int size = sparseBooleanArray.size();
                if (sparseBooleanArray2.size() == size) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            SparseArray sparseArray = this.zzZ;
                            SparseArray sparseArray2 = zzaawVar.zzZ;
                            int size2 = sparseArray.size();
                            if (sparseArray2.size() != size2) {
                                break;
                            }
                            for (int i3 = 0; i3 < size2; i3++) {
                                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i3));
                                if (iIndexOfKey < 0) {
                                    break;
                                }
                                Map map = (Map) sparseArray.valueAt(i3);
                                Map map2 = (Map) sparseArray2.valueAt(iIndexOfKey);
                                if (map2.size() != map.size()) {
                                    break;
                                }
                                for (Map.Entry entry : map.entrySet()) {
                                    zzzx zzzxVar = (zzzx) entry.getKey();
                                    if (!map2.containsKey(zzzxVar) || !Objects.equals(entry.getValue(), map2.get(zzzxVar))) {
                                        break;
                                    }
                                }
                            }
                            return true;
                        }
                        if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i2)) < 0) {
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbl
    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.zzK ? 1 : 0)) * 961) + (this.zzM ? 1 : 0)) * 961) + (this.zzO ? 1 : 0)) * 28629151) + (this.zzT ? 1 : 0)) * 31) + (this.zzU ? 1 : 0)) * 31) + (this.zzV ? 1 : 0)) * 961) + (this.zzX ? 1 : 0)) * 31;
    }

    public final boolean zza(int i2) {
        return this.zzaa.get(i2);
    }

    @Deprecated
    public final boolean zzb(int i2, zzzx zzzxVar) {
        Map map = (Map) this.zzZ.get(i2);
        return map != null && map.containsKey(zzzxVar);
    }

    @Nullable
    @Deprecated
    public final zzaax zzc(int i2, zzzx zzzxVar) {
        Map map = (Map) this.zzZ.get(i2);
        if (map != null) {
            return (zzaax) map.get(zzzxVar);
        }
        return null;
    }

    public final zzaav zzd() {
        return new zzaav(this, null);
    }

    public final /* synthetic */ SparseArray zze() {
        return this.zzZ;
    }

    public final /* synthetic */ SparseBooleanArray zzf() {
        return this.zzaa;
    }

    public /* synthetic */ zzaaw(zzaav zzaavVar, byte[] bArr) {
        this(zzaavVar);
    }
}
