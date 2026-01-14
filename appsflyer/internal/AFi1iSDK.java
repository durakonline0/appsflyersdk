package com.appsflyer.internal;

import defpackage.vDhWNMzuUqKh7SHNyHZeV72XsIuW;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class AFi1iSDK {
    public final long getCurrencyIso4217Code;
    public final String getMediationNetwork;
    public final String getMonetizationNetwork;
    public final long getRevenue;

    public AFi1iSDK(long j, long j2, String str, String str2) {
        this.getRevenue = j;
        this.getCurrencyIso4217Code = j2;
        this.getMonetizationNetwork = str;
        this.getMediationNetwork = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFi1iSDK)) {
            return false;
        }
        AFi1iSDK aFi1iSDK = (AFi1iSDK) obj;
        return this.getRevenue == aFi1iSDK.getRevenue && this.getCurrencyIso4217Code == aFi1iSDK.getCurrencyIso4217Code && Intrinsics.areEqual(this.getMonetizationNetwork, aFi1iSDK.getMonetizationNetwork) && Intrinsics.areEqual(this.getMediationNetwork, aFi1iSDK.getMediationNetwork);
    }

    public final int hashCode() {
        int iHashCode = (Long.hashCode(this.getCurrencyIso4217Code) + (Long.hashCode(this.getRevenue) * 31)) * 31;
        String str = this.getMonetizationNetwork;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.getMediationNetwork;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        long j = this.getRevenue;
        long j2 = this.getCurrencyIso4217Code;
        String str = this.getMonetizationNetwork;
        String str2 = this.getMediationNetwork;
        StringBuilder sb = new StringBuilder("PlayIntegrityApiData(piaTimestamp=");
        sb.append(j);
        sb.append(", ttrMillis=");
        sb.append(j2);
        sb.append(", piaToken=");
        sb.append(str);
        return vDhWNMzuUqKh7SHNyHZeV72XsIuW.GVU74RDx6zy(sb, ", errorCode=", str2, ")");
    }
}