package com.appsflyer.internal;

import defpackage.GwHwB5T50IfgSza8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class AFg1ySDK {
    final int AFAdRevenueData;
    final int getCurrencyIso4217Code;

    @NotNull
    final String getMediationNetwork;
    final int getMonetizationNetwork;
    final int getRevenue;

    public AFg1ySDK(int i, int i2, int i3, int i4, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.getCurrencyIso4217Code = i;
        this.AFAdRevenueData = i2;
        this.getMonetizationNetwork = i3;
        this.getRevenue = i4;
        this.getMediationNetwork = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFg1ySDK)) {
            return false;
        }
        AFg1ySDK aFg1ySDK = (AFg1ySDK) obj;
        return this.getCurrencyIso4217Code == aFg1ySDK.getCurrencyIso4217Code && this.AFAdRevenueData == aFg1ySDK.AFAdRevenueData && this.getMonetizationNetwork == aFg1ySDK.getMonetizationNetwork && this.getRevenue == aFg1ySDK.getRevenue && Intrinsics.areEqual(this.getMediationNetwork, aFg1ySDK.getMediationNetwork);
    }

    public final int hashCode() {
        return this.getMediationNetwork.hashCode() + cFChqirlTnQ.bOsh5AT0NCg9W7(this.getRevenue, cFChqirlTnQ.bOsh5AT0NCg9W7(this.getMonetizationNetwork, cFChqirlTnQ.bOsh5AT0NCg9W7(this.AFAdRevenueData, Integer.hashCode(this.getCurrencyIso4217Code) * 31, 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        int i = this.getCurrencyIso4217Code;
        int i2 = this.AFAdRevenueData;
        int i3 = this.getMonetizationNetwork;
        int i4 = this.getRevenue;
        String str = this.getMediationNetwork;
        StringBuilder sb = new StringBuilder("CmpTcfData(policyVersion=");
        sb.append(i);
        sb.append(", gdprApplies=");
        sb.append(i2);
        sb.append(", cmpSdkId=");
        sb.append(i3);
        sb.append(", cmpSdkVersion=");
        sb.append(i4);
        sb.append(", tcString=");
        return GwHwB5T50IfgSza8.BKr7xLGYOWEAUO9n46V1oRl(sb, str, ")");
    }
}