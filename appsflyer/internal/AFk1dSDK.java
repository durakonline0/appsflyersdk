package com.appsflyer.internal;

import mx_android.support.v4.view.MotionEventCompat;

/* loaded from: classes.dex */
public final class AFk1dSDK {
    public int AFAdRevenueData;
    public int getCurrencyIso4217Code;
    public int getMonetizationNetwork;

    public static void AFAdRevenueData(int[] iArr) {
        for (int i = 0; i < iArr.length / 2; i++) {
            int i2 = iArr[i];
            iArr[i] = iArr[(iArr.length - i) - 1];
            iArr[(iArr.length - i) - 1] = i2;
        }
    }

    public static int getCurrencyIso4217Code(int i) {
        AFk1tSDK aFk1tSDK = AFk1tSDK.getMediationNetwork;
        int i2 = (i >>> 24) & MotionEventCompat.ACTION_MASK;
        int i3 = (i >>> 16) & MotionEventCompat.ACTION_MASK;
        int i4 = (i >>> 8) & MotionEventCompat.ACTION_MASK;
        int i5 = i & MotionEventCompat.ACTION_MASK;
        int[][] iArr = aFk1tSDK.getMonetizationNetwork;
        return ((iArr[0][i2] + iArr[1][i3]) ^ iArr[2][i4]) + iArr[3][i5];
    }
}