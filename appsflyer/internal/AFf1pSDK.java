package com.appsflyer.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.ResponseNetwork;

/* loaded from: classes.dex */
public final class AFf1pSDK extends AFf1uSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int AFInAppEventParameterName = 1760829264;
    private static int AFInAppEventType = 2059786070;
    private static byte[] AFKeystoreWrapper = {-102, 97, -125, 124, 108};
    private static short[] AFLogger = null;
    private static int d = 0;
    private static int registerClient = -1524191679;
    private static int unregisterClient = 1;
    private final AFc1pSDK copydefault;
    private final AFg1rSDK equals;
    private final String hashCode;
    private final AFc1gSDK toString;

    public AFf1pSDK(@NonNull String str, @NonNull AFc1bSDK aFc1bSDK) {
        super(new AFg1uSDK(), aFc1bSDK, str);
        this.copydefault = aFc1bSDK.getCurrencyIso4217Code();
        this.toString = aFc1bSDK.registerClient();
        this.hashCode = str;
        this.equals = aFc1bSDK.component4();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r13, byte r14, short r15, int r16, int r17, java.lang.Object[] r18) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFf1pSDK.a(int, byte, short, int, int, java.lang.Object[]):void");
    }

    private void equals() {
        unregisterClient = (d + 41) % 128;
        ((AFf1uSDK) this).areAllFieldsValid.getCurrencyIso4217Code("sentRegisterRequestToAF", true);
        AFLogger.afDebugLog("[register] Successfully registered for Uninstall Tracking");
        unregisterClient = (d + 9) % 128;
    }

    public static /* synthetic */ Object getMediationNetwork(Object[] objArr, int i, int i2, int i3) {
        int i4 = ~i2;
        int i5 = (((~((~i) | i3)) | i4) * (-318)) + (i2 * (-317)) + (i * 319);
        int i6 = ~(i4 | i3);
        int i7 = ~i3;
        return (((~((i | i2) | i3)) | (~((i4 | i7) | i))) * 318) + (((i6 | (~((i7 | i) | i2))) * 318) + i5) != 1 ? getMonetizationNetwork(objArr) : getMediationNetwork(objArr);
    }

    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) {
        AFf1pSDK aFf1pSDK = (AFf1pSDK) objArr[0];
        PackageManager packageManager = (PackageManager) objArr[1];
        ApplicationInfo applicationInfo = aFf1pSDK.copydefault.n_().applicationInfo;
        if (applicationInfo == null) {
            int i = unregisterClient + 103;
            d = i % 128;
            if (i % 2 == 0) {
                return "";
            }
            throw null;
        }
        String string = packageManager.getApplicationLabel(applicationInfo).toString();
        int i2 = d + 73;
        unregisterClient = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    @NonNull
    private String s_(PackageManager packageManager) {
        return (String) getMediationNetwork(new Object[]{this, packageManager}, -182789500, 182789500, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFf1uSDK
    public final void AFAdRevenueData(AFh1jSDK aFh1jSDK) {
        int i = unregisterClient + 29;
        d = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFf1uSDK
    public final void areAllFieldsValid(AFh1jSDK aFh1jSDK) {
        int i = unregisterClient + 23;
        d = i % 128;
        if (i % 2 != 0) {
            this.copydefault.component4();
            throw null;
        }
        String strComponent4 = this.copydefault.component4();
        if (strComponent4 != null) {
            aFh1jSDK.getMonetizationNetwork("advertiserId", strComponent4);
            unregisterClient = (d + 35) % 128;
        }
    }

    @Override // com.appsflyer.internal.AFf1uSDK, com.appsflyer.internal.AFe1eSDK
    public final boolean copydefault() {
        return ((Boolean) getMediationNetwork(new Object[]{this}, 222839034, -222839033, System.identityHashCode(this))).booleanValue();
    }

    @Override // com.appsflyer.internal.AFf1uSDK
    public final void getCurrencyIso4217Code(AFh1jSDK aFh1jSDK) {
        d = (unregisterClient + 53) % 128;
    }

    @Override // com.appsflyer.internal.AFe1eSDK, com.appsflyer.internal.AFe1lSDK
    public final void getRevenue() {
        d = (unregisterClient + 55) % 128;
        super.getRevenue();
        ResponseNetwork responseNetwork = ((AFe1eSDK) this).component3;
        if (responseNetwork != null && responseNetwork.isSuccessful()) {
            equals();
        }
        unregisterClient = (d + 49) % 128;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        if (r2.getRevenue() != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        r12.getMonetizationNetwork("app_version_code", java.lang.Integer.toString(r11.copydefault.n_().versionCode));
        r12.getMonetizationNetwork("app_version_name", r11.copydefault.n_().versionName);
        r12.getMonetizationNetwork(com.facebook.internal.NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, (java.lang.String) getMediationNetwork(new java.lang.Object[]{r11, r0.getPackageManager()}, -182789500, 182789500, java.lang.System.identityHashCode(r11)));
        r12.getMonetizationNetwork("installDate", com.appsflyer.internal.AFa1uSDK.getMediationNetwork(new java.text.SimpleDateFormat("yyyy-MM-dd_HHmmssZ", java.util.Locale.US), r11.copydefault.n_().firstInstallTime));
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0088, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0089, code lost:
    
        com.appsflyer.AFLogger.afErrorLog("Exception while collecting application version info.", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0182, code lost:
    
        com.appsflyer.AFLogger.afInfoLog("CustomerUserId not set, Tracking is disabled", true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x018e, code lost:
    
        throw new java.lang.IllegalStateException("CustomerUserId not set, register is not sent");
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0196, code lost:
    
        throw new java.lang.IllegalStateException("Context is not provided, can't send register request");
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001b, code lost:
    
        if (r0 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r0 != null) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    @Override // com.appsflyer.internal.AFf1uSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void getMediationNetwork(com.appsflyer.internal.AFh1jSDK r12) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFf1pSDK.getMediationNetwork(com.appsflyer.internal.AFh1jSDK):void");
    }

    @Override // com.appsflyer.internal.AFf1uSDK
    public final void getMonetizationNetwork(AFh1jSDK aFh1jSDK) {
        unregisterClient = (d + 103) % 128;
    }

    @Override // com.appsflyer.internal.AFf1uSDK
    public final void getRevenue(AFh1jSDK aFh1jSDK) {
        int i = unregisterClient + 7;
        d = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        int i = (d + 35) % 128;
        unregisterClient = i;
        int i2 = i + 69;
        d = i2 % 128;
        if (i2 % 2 == 0) {
            return Boolean.FALSE;
        }
        int i3 = 75 / 0;
        return Boolean.FALSE;
    }
}