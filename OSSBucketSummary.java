package com.alibaba.sdk.android.oss.model;

import defpackage.dv9;
import defpackage.js1;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class OSSBucketSummary {
    private CannedAccessControlList acl;
    public Date createDate;
    public String extranetEndpoint;
    public String intranetEndpoint;
    public String location;
    public String name;
    public Owner owner;
    public String storageClass;

    public String getAcl() {
        CannedAccessControlList cannedAccessControlList = this.acl;
        if (cannedAccessControlList != null) {
            return cannedAccessControlList.toString();
        }
        return null;
    }

    public void setAcl(String str) {
        this.acl = CannedAccessControlList.parseACL(str);
    }

    public String toString() {
        String str = this.storageClass;
        String str2 = this.name;
        if (str == null) {
            StringBuilder sbO = js1.o("OSSBucket [name=", str2, ", creationDate=");
            sbO.append(this.createDate);
            sbO.append(", owner=");
            sbO.append(this.owner.toString());
            sbO.append(", location=");
            return dv9.l(sbO, this.location, "]");
        }
        StringBuilder sbO2 = js1.o("OSSBucket [name=", str2, ", creationDate=");
        sbO2.append(this.createDate);
        sbO2.append(", owner=");
        sbO2.append(this.owner.toString());
        sbO2.append(", location=");
        sbO2.append(this.location);
        sbO2.append(", storageClass=");
        return dv9.l(sbO2, this.storageClass, "]");
    }
}
