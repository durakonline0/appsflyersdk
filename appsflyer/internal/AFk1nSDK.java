package com.appsflyer.internal;

import kotlin.jvm.internal.ByteCompanionObject;
import mx_android.support.v4.view.MotionEventCompat;

/* loaded from: classes.dex */
public final class AFk1nSDK {
    private static byte[] component2 = new byte[256];
    static final byte[] getMonetizationNetwork = new byte[256];
    static final int[] AFAdRevenueData = new int[256];
    static final int[] getRevenue = new int[256];
    static final int[] getCurrencyIso4217Code = new int[256];
    static final int[] getMediationNetwork = new int[256];
    private static int[] areAllFieldsValid = new int[10];

    static {
        byte[] bArr;
        int i;
        byte b = 1;
        byte b2 = 1;
        do {
            b = (byte) (((b & ByteCompanionObject.MIN_VALUE) != 0 ? 27 : 0) ^ ((b << 1) ^ b));
            byte b3 = (byte) (b2 ^ (b2 << 1));
            byte b4 = (byte) (b3 ^ (b3 << 2));
            byte b5 = (byte) (b4 ^ (b4 << 4));
            b2 = (byte) (b5 ^ ((b5 & ByteCompanionObject.MIN_VALUE) != 0 ? (byte) 9 : (byte) 0));
            bArr = component2;
            i = b & 255;
            int i2 = b2 & 255;
            bArr[i] = (byte) (((((b2 ^ 99) ^ ((i2 << 1) | (i2 >> 7))) ^ ((i2 << 2) | (i2 >> 6))) ^ ((i2 << 3) | (i2 >> 5))) ^ ((i2 >> 4) | (i2 << 4)));
        } while (i != 1);
        bArr[0] = 99;
        for (int i3 = 0; i3 < 256; i3++) {
            int i4 = component2[i3] & 255;
            getMonetizationNetwork[i4] = (byte) i3;
            int i5 = i3 << 1;
            if (i5 >= 256) {
                i5 ^= 283;
            }
            int i6 = i5 << 1;
            if (i6 >= 256) {
                i6 ^= 283;
            }
            int i7 = i6 << 1;
            if (i7 >= 256) {
                i7 ^= 283;
            }
            int i8 = i7 ^ i3;
            int i9 = ((i5 ^ (i6 ^ i7)) << 24) | (i8 << 16) | ((i8 ^ i6) << 8) | (i8 ^ i5);
            AFAdRevenueData[i4] = i9;
            getRevenue[i4] = (i9 >>> 8) | (i9 << 24);
            getCurrencyIso4217Code[i4] = (i9 >>> 16) | (i9 << 16);
            getMediationNetwork[i4] = (i9 << 8) | (i9 >>> 24);
        }
        areAllFieldsValid[0] = 16777216;
        int i10 = 1;
        for (int i11 = 1; i11 < 10; i11++) {
            i10 <<= 1;
            if (i10 >= 256) {
                i10 ^= 283;
            }
            areAllFieldsValid[i11] = i10 << 24;
        }
    }

    public static byte[][] getMediationNetwork(int i) {
        byte[][] bArr = new byte[4][];
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = i >>> (i2 << 3);
            bArr[i2] = new byte[]{(byte) (i3 & 3), (byte) ((i3 >> 2) & 3), (byte) ((i3 >> 4) & 3), (byte) ((i3 >> 6) & 3)};
        }
        return bArr;
    }

    public static int[] getMonetizationNetwork(byte[] bArr, int i) {
        int i2 = i;
        if (bArr.length != 16) {
            throw new IllegalArgumentException();
        }
        int i3 = 4;
        int i4 = (i2 + 1) * 4;
        int[] iArr = new int[i4];
        int i5 = 0;
        for (int i6 = 0; i6 < 4; i6++) {
            int i7 = i5 + 3;
            int i8 = ((bArr[i5 + 1] & 255) << 16) | (bArr[i5] << 24) | ((bArr[i5 + 2] & 255) << 8);
            i5 += 4;
            iArr[i6] = i8 | (bArr[i7] & 255);
        }
        int i9 = 4;
        int i10 = 0;
        int i11 = 0;
        while (i9 < i4) {
            int i12 = iArr[i9 - 1];
            if (i10 == 0) {
                byte[] bArr2 = component2;
                i12 = ((bArr2[i12 >>> 24] & 255) | (((bArr2[(i12 >>> 16) & MotionEventCompat.ACTION_MASK] << 24) | ((bArr2[(i12 >>> 8) & MotionEventCompat.ACTION_MASK] & 255) << 16)) | ((bArr2[i12 & MotionEventCompat.ACTION_MASK] & 255) << 8))) ^ areAllFieldsValid[i11];
                i10 = 4;
                i11++;
            }
            iArr[i9] = i12 ^ iArr[i9 - 4];
            i9++;
            i10--;
        }
        if (bArr.length != 16) {
            throw new IllegalArgumentException();
        }
        int[] iArr2 = new int[i4];
        int i13 = i2 * 4;
        iArr2[0] = iArr[i13];
        int i14 = 1;
        iArr2[1] = iArr[i13 + 1];
        iArr2[2] = iArr[i13 + 2];
        iArr2[3] = iArr[i13 + 3];
        int i15 = i13 - 4;
        while (i14 < i2) {
            int i16 = iArr[i15];
            int[] iArr3 = AFAdRevenueData;
            byte[] bArr3 = component2;
            int i17 = iArr3[bArr3[i16 >>> 24] & 255];
            int[] iArr4 = getRevenue;
            int i18 = i17 ^ iArr4[bArr3[(i16 >>> 16) & MotionEventCompat.ACTION_MASK] & 255];
            int[] iArr5 = getCurrencyIso4217Code;
            int i19 = i18 ^ iArr5[bArr3[(i16 >>> 8) & MotionEventCompat.ACTION_MASK] & 255];
            int[] iArr6 = getMediationNetwork;
            iArr2[i3] = iArr6[bArr3[i16 & MotionEventCompat.ACTION_MASK] & 255] ^ i19;
            int i20 = iArr[i15 + 1];
            iArr2[i3 + 1] = ((iArr4[bArr3[(i20 >>> 16) & MotionEventCompat.ACTION_MASK] & 255] ^ iArr3[bArr3[i20 >>> 24] & 255]) ^ iArr5[bArr3[(i20 >>> 8) & MotionEventCompat.ACTION_MASK] & 255]) ^ iArr6[bArr3[i20 & MotionEventCompat.ACTION_MASK] & 255];
            int i21 = iArr[i15 + 2];
            int i22 = i3 + 3;
            iArr2[i3 + 2] = iArr6[bArr3[i21 & MotionEventCompat.ACTION_MASK] & 255] ^ ((iArr3[bArr3[i21 >>> 24] & 255] ^ iArr4[bArr3[(i21 >>> 16) & MotionEventCompat.ACTION_MASK] & 255]) ^ iArr5[bArr3[(i21 >>> 8) & MotionEventCompat.ACTION_MASK] & 255]);
            int i23 = iArr[i15 + 3];
            i3 += 4;
            iArr2[i22] = iArr6[bArr3[i23 & MotionEventCompat.ACTION_MASK] & 255] ^ ((iArr3[bArr3[i23 >>> 24] & 255] ^ iArr4[bArr3[(i23 >>> 16) & MotionEventCompat.ACTION_MASK] & 255]) ^ iArr5[bArr3[(i23 >>> 8) & MotionEventCompat.ACTION_MASK] & 255]);
            i15 -= 4;
            i14++;
            i2 = i;
        }
        iArr2[i3] = iArr[i15];
        iArr2[i3 + 1] = iArr[i15 + 1];
        iArr2[i3 + 2] = iArr[i15 + 2];
        iArr2[i3 + 3] = iArr[i15 + 3];
        return iArr2;
    }
}