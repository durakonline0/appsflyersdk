package com.appsflyer.internal;

import android.os.Build;
import android.view.ViewConfiguration;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFd1xSDK;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.internal.ServerProtocol;
import com.google.android.gms.location.LocationRequest;
import defpackage.ErHTRQplcJDxP;
import defpackage.c9QC4Q8jsrLdpXekyHl;
import defpackage.ifcZUTdYGjL1OAoSkKUI;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFd1ySDK implements AFd1xSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static long copy = -1417917781629150226L;
    private static int copydefault = 1;
    private static int equals;

    @NotNull
    private final ifcZUTdYGjL1OAoSkKUI AFAdRevenueData;

    @NotNull
    private final ifcZUTdYGjL1OAoSkKUI areAllFieldsValid;

    @NotNull
    private final String component1;

    @NotNull
    private final ifcZUTdYGjL1OAoSkKUI component2;

    @NotNull
    private final ifcZUTdYGjL1OAoSkKUI component3;
    private AFd1xSDK.AFa1ySDK component4;

    @NotNull
    private final ifcZUTdYGjL1OAoSkKUI getCurrencyIso4217Code;

    @NotNull
    private final ifcZUTdYGjL1OAoSkKUI getMediationNetwork;

    @NotNull
    private final ifcZUTdYGjL1OAoSkKUI getMonetizationNetwork;

    @NotNull
    private AFc1bSDK getRevenue;

    public AFd1ySDK(@NotNull AFc1bSDK aFc1bSDK) {
        Intrinsics.checkNotNullParameter(aFc1bSDK, "");
        this.getRevenue = aFc1bSDK;
        this.getCurrencyIso4217Code = ErHTRQplcJDxP.XDzZMkav9OH2o7CE4T5FW(new Function0<AFf1lSDK>() { // from class: com.appsflyer.internal.AFd1ySDK.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
            public final AFf1lSDK invoke() {
                AFf1lSDK aFf1lSDKComponent1 = AFd1ySDK.getMonetizationNetwork(AFd1ySDK.this).component1();
                Intrinsics.checkNotNullExpressionValue(aFf1lSDKComponent1, "");
                return aFf1lSDKComponent1;
            }
        });
        this.getMediationNetwork = ErHTRQplcJDxP.XDzZMkav9OH2o7CE4T5FW(new Function0<AFc1pSDK>() { // from class: com.appsflyer.internal.AFd1ySDK.5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: getMonetizationNetwork, reason: merged with bridge method [inline-methods] */
            public final AFc1pSDK invoke() {
                AFc1pSDK currencyIso4217Code = AFd1ySDK.getMonetizationNetwork(AFd1ySDK.this).getCurrencyIso4217Code();
                Intrinsics.checkNotNullExpressionValue(currencyIso4217Code, "");
                return currencyIso4217Code;
            }
        });
        this.getMonetizationNetwork = ErHTRQplcJDxP.XDzZMkav9OH2o7CE4T5FW(new Function0<AFc1oSDK>() { // from class: com.appsflyer.internal.AFd1ySDK.3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: getMonetizationNetwork, reason: merged with bridge method [inline-methods] */
            public final AFc1oSDK invoke() {
                AFc1oSDK aFc1oSDKComponent2 = AFd1ySDK.getMonetizationNetwork(AFd1ySDK.this).component2();
                Intrinsics.checkNotNullExpressionValue(aFc1oSDKComponent2, "");
                return aFc1oSDKComponent2;
            }
        });
        this.AFAdRevenueData = ErHTRQplcJDxP.XDzZMkav9OH2o7CE4T5FW(new Function0<AFf1cSDK>() { // from class: com.appsflyer.internal.AFd1ySDK.9
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
            public final AFf1cSDK invoke() {
                AFf1cSDK aFf1cSDKAFKeystoreWrapper = AFd1ySDK.getMonetizationNetwork(AFd1ySDK.this).AFKeystoreWrapper();
                Intrinsics.checkNotNullExpressionValue(aFf1cSDKAFKeystoreWrapper, "");
                return aFf1cSDKAFKeystoreWrapper;
            }
        });
        this.component2 = ErHTRQplcJDxP.XDzZMkav9OH2o7CE4T5FW(new Function0<ExecutorService>() { // from class: com.appsflyer.internal.AFd1ySDK.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
            public final ExecutorService invoke() {
                ExecutorService mediationNetwork = AFd1ySDK.getMonetizationNetwork(AFd1ySDK.this).getMediationNetwork();
                Intrinsics.checkNotNullExpressionValue(mediationNetwork, "");
                return mediationNetwork;
            }
        });
        this.component1 = "6.17.3";
        this.areAllFieldsValid = ErHTRQplcJDxP.XDzZMkav9OH2o7CE4T5FW(new Function0<AFd1uSDK>() { // from class: com.appsflyer.internal.AFd1ySDK.4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
            public final AFd1uSDK invoke() {
                AFc1gSDK aFc1gSDKRegisterClient = AFd1ySDK.getMonetizationNetwork(AFd1ySDK.this).registerClient();
                Intrinsics.checkNotNullExpressionValue(aFc1gSDKRegisterClient, "");
                return new AFd1uSDK(aFc1gSDKRegisterClient);
            }
        });
        this.component3 = ErHTRQplcJDxP.XDzZMkav9OH2o7CE4T5FW(new Function0<AFd1vSDK>() { // from class: com.appsflyer.internal.AFd1ySDK.6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
            public final AFd1vSDK invoke() {
                return new AFd1vSDK(AFd1ySDK.this.AFAdRevenueData());
            }
        });
    }

    private static void a(String str, int i, Object[] objArr) {
        char[] charArray = str;
        if (str != null) {
            $11 = ($10 + 37) % 128;
            charArray = str.toCharArray();
        }
        char[] cArr = charArray;
        AFk1lSDK aFk1lSDK = new AFk1lSDK();
        aFk1lSDK.getMonetizationNetwork = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        aFk1lSDK.getRevenue = 0;
        while (true) {
            int i2 = aFk1lSDK.getRevenue;
            if (i2 >= cArr.length) {
                break;
            }
            $11 = ($10 + 29) % 128;
            jArr[i2] = (cArr[i2] ^ (i2 * aFk1lSDK.getMonetizationNetwork)) ^ (copy ^ (-2523060390901184290L));
            aFk1lSDK.getRevenue = i2 + 1;
        }
        char[] cArr2 = new char[length];
        aFk1lSDK.getRevenue = 0;
        while (true) {
            int i3 = aFk1lSDK.getRevenue;
            if (i3 >= cArr.length) {
                break;
            }
            $11 = ($10 + 77) % 128;
            cArr2[i3] = (char) jArr[i3];
            aFk1lSDK.getRevenue = i3 + 1;
        }
        String str2 = new String(cArr2);
        int i4 = $11 + 87;
        $10 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        objArr[0] = str2;
    }

    private final AFh1aSDK areAllFieldsValid() {
        AFi1zSDK aFi1zSDK;
        int i = copydefault + 53;
        equals = i % 128;
        if (i % 2 != 0) {
            AFi1wSDK aFi1wSDK = getMediationNetwork().AFAdRevenueData.AFAdRevenueData;
            throw null;
        }
        AFi1wSDK aFi1wSDK2 = getMediationNetwork().AFAdRevenueData.AFAdRevenueData;
        if (aFi1wSDK2 != null && (aFi1zSDK = aFi1wSDK2.getMonetizationNetwork) != null) {
            equals = (copydefault + 37) % 128;
            return aFi1zSDK.getCurrencyIso4217Code;
        }
        int i2 = copydefault + 79;
        equals = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private final AFf1cSDK component1() {
        equals = (copydefault + 17) % 128;
        AFf1cSDK aFf1cSDK = (AFf1cSDK) this.AFAdRevenueData.getValue();
        int i = copydefault + 113;
        equals = i % 128;
        if (i % 2 == 0) {
            return aFf1cSDK;
        }
        throw null;
    }

    @NotNull
    private AFd1wSDK component2() {
        int i = equals + 29;
        copydefault = i % 128;
        if (i % 2 != 0) {
            return (AFd1wSDK) this.component3.getValue();
        }
        throw null;
    }

    private final AFc1oSDK component3() {
        equals = (copydefault + 97) % 128;
        AFc1oSDK aFc1oSDK = (AFc1oSDK) this.getMonetizationNetwork.getValue();
        copydefault = (equals + 29) % 128;
        return aFc1oSDK;
    }

    private final ExecutorService component4() {
        return (ExecutorService) getRevenue(new Object[]{this}, -1221964614, 1221964616, System.identityHashCode(this));
    }

    private final void copy() {
        String mediationNetwork;
        int i = equals + 101;
        copydefault = i % 128;
        if (i % 2 == 0) {
            areAllFieldsValid();
            throw null;
        }
        AFh1aSDK aFh1aSDKAreAllFieldsValid = areAllFieldsValid();
        if (aFh1aSDKAreAllFieldsValid != null) {
            if (!AFAdRevenueData(aFh1aSDKAreAllFieldsValid)) {
                AFh1ySDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "skipping", false, 4, null);
                return;
            }
            int i2 = equals + 23;
            copydefault = i2 % 128;
            if (i2 % 2 == 0) {
                mediationNetwork = component1().getMediationNetwork();
                int i3 = 66 / 0;
                if (mediationNetwork == null) {
                    return;
                }
            } else {
                mediationNetwork = component1().getMediationNetwork();
                if (mediationNetwork == null) {
                    return;
                }
            }
            String string = new JSONObject((Map) getRevenue(new Object[]{getCurrencyIso4217Code(aFh1aSDKAreAllFieldsValid), AFAdRevenueData().getMediationNetwork()}, -1519321264, 1519321264, (int) System.currentTimeMillis())).toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            Intrinsics.checkNotNullExpressionValue(mediationNetwork, "");
            getRevenue(new Object[]{this, string, mediationNetwork}, -1047452469, 1047452473, System.identityHashCode(this));
        }
    }

    private final synchronized void copydefault() {
        boolean monetizationNetwork;
        try {
            AFh1aSDK aFh1aSDKAreAllFieldsValid = areAllFieldsValid();
            if (aFh1aSDKAreAllFieldsValid != null) {
                if (aFh1aSDKAreAllFieldsValid.getRevenue == -1) {
                    equals = (copydefault + 109) % 128;
                    component3().getCurrencyIso4217Code("af_send_exc_to_server_window");
                } else if (component3().getCurrencyIso4217Code("af_send_exc_to_server_window", -1L) == -1) {
                    getMediationNetwork(aFh1aSDKAreAllFieldsValid);
                }
                monetizationNetwork = getMonetizationNetwork(aFh1aSDKAreAllFieldsValid);
            } else {
                monetizationNetwork = false;
            }
            AFd1xSDK.AFa1ySDK aFa1ySDK = this.component4;
            if (aFa1ySDK != null) {
                int i = equals + 67;
                copydefault = i % 128;
                if (i % 2 != 0) {
                    aFa1ySDK.onConfigurationChanged(monetizationNetwork);
                } else {
                    aFa1ySDK.onConfigurationChanged(monetizationNetwork);
                    throw null;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6 A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:3:0x0001, B:5:0x000e, B:7:0x0014, B:11:0x001c, B:13:0x002a, B:16:0x0048, B:18:0x004f, B:20:0x0056, B:22:0x0065, B:24:0x0069, B:26:0x007b, B:28:0x0086, B:33:0x009b, B:35:0x00a6, B:44:0x00b3, B:46:0x00b9, B:48:0x00bf, B:50:0x00cd, B:52:0x00d1, B:54:0x00d7, B:56:0x00e5, B:58:0x00f3, B:60:0x00f7, B:62:0x00fd, B:64:0x0103, B:66:0x0106, B:68:0x010c, B:70:0x0112, B:72:0x0116, B:74:0x011c, B:76:0x0122, B:78:0x0126, B:80:0x0131, B:85:0x013a, B:86:0x013b, B:92:0x014a, B:99:0x01b5, B:101:0x01b9, B:103:0x01bf, B:104:0x01c3, B:94:0x015a, B:96:0x0178, B:97:0x0194, B:89:0x0142, B:41:0x00ae, B:42:0x00af, B:31:0x0091, B:98:0x01a5, B:109:0x01ca, B:112:0x01cf, B:82:0x0137, B:37:0x00a9, B:110:0x01cd), top: B:115:0x0001, inners: #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00af A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:3:0x0001, B:5:0x000e, B:7:0x0014, B:11:0x001c, B:13:0x002a, B:16:0x0048, B:18:0x004f, B:20:0x0056, B:22:0x0065, B:24:0x0069, B:26:0x007b, B:28:0x0086, B:33:0x009b, B:35:0x00a6, B:44:0x00b3, B:46:0x00b9, B:48:0x00bf, B:50:0x00cd, B:52:0x00d1, B:54:0x00d7, B:56:0x00e5, B:58:0x00f3, B:60:0x00f7, B:62:0x00fd, B:64:0x0103, B:66:0x0106, B:68:0x010c, B:70:0x0112, B:72:0x0116, B:74:0x011c, B:76:0x0122, B:78:0x0126, B:80:0x0131, B:85:0x013a, B:86:0x013b, B:92:0x014a, B:99:0x01b5, B:101:0x01b9, B:103:0x01bf, B:104:0x01c3, B:94:0x015a, B:96:0x0178, B:97:0x0194, B:89:0x0142, B:41:0x00ae, B:42:0x00af, B:31:0x0091, B:98:0x01a5, B:109:0x01ca, B:112:0x01cf, B:82:0x0137, B:37:0x00a9, B:110:0x01cd), top: B:115:0x0001, inners: #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b3 A[Catch: all -> 0x0017, PHI: r4
      0x00b3: PHI (r4v13 java.lang.String) = (r4v12 java.lang.String), (r4v16 java.lang.String) binds: [B:43:0x00b1, B:38:0x00aa] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0017, blocks: (B:3:0x0001, B:5:0x000e, B:7:0x0014, B:11:0x001c, B:13:0x002a, B:16:0x0048, B:18:0x004f, B:20:0x0056, B:22:0x0065, B:24:0x0069, B:26:0x007b, B:28:0x0086, B:33:0x009b, B:35:0x00a6, B:44:0x00b3, B:46:0x00b9, B:48:0x00bf, B:50:0x00cd, B:52:0x00d1, B:54:0x00d7, B:56:0x00e5, B:58:0x00f3, B:60:0x00f7, B:62:0x00fd, B:64:0x0103, B:66:0x0106, B:68:0x010c, B:70:0x0112, B:72:0x0116, B:74:0x011c, B:76:0x0122, B:78:0x0126, B:80:0x0131, B:85:0x013a, B:86:0x013b, B:92:0x014a, B:99:0x01b5, B:101:0x01b9, B:103:0x01bf, B:104:0x01c3, B:94:0x015a, B:96:0x0178, B:97:0x0194, B:89:0x0142, B:41:0x00ae, B:42:0x00af, B:31:0x0091, B:98:0x01a5, B:109:0x01ca, B:112:0x01cf, B:82:0x0137, B:37:0x00a9, B:110:0x01cd), top: B:115:0x0001, inners: #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cd A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:3:0x0001, B:5:0x000e, B:7:0x0014, B:11:0x001c, B:13:0x002a, B:16:0x0048, B:18:0x004f, B:20:0x0056, B:22:0x0065, B:24:0x0069, B:26:0x007b, B:28:0x0086, B:33:0x009b, B:35:0x00a6, B:44:0x00b3, B:46:0x00b9, B:48:0x00bf, B:50:0x00cd, B:52:0x00d1, B:54:0x00d7, B:56:0x00e5, B:58:0x00f3, B:60:0x00f7, B:62:0x00fd, B:64:0x0103, B:66:0x0106, B:68:0x010c, B:70:0x0112, B:72:0x0116, B:74:0x011c, B:76:0x0122, B:78:0x0126, B:80:0x0131, B:85:0x013a, B:86:0x013b, B:92:0x014a, B:99:0x01b5, B:101:0x01b9, B:103:0x01bf, B:104:0x01c3, B:94:0x015a, B:96:0x0178, B:97:0x0194, B:89:0x0142, B:41:0x00ae, B:42:0x00af, B:31:0x0091, B:98:0x01a5, B:109:0x01ca, B:112:0x01cf, B:82:0x0137, B:37:0x00a9, B:110:0x01cd), top: B:115:0x0001, inners: #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final synchronized void equals() {
        /*
            Method dump skipped, instructions count: 466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1ySDK.equals():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCurrencyIso4217Code(AFd1ySDK aFd1ySDK) {
        equals = (copydefault + 119) % 128;
        Intrinsics.checkNotNullParameter(aFd1ySDK, "");
        aFd1ySDK.copy();
        equals = (copydefault + 11) % 128;
    }

    private final AFf1lSDK getMediationNetwork() {
        AFf1lSDK aFf1lSDK;
        int i = copydefault + 121;
        equals = i % 128;
        if (i % 2 != 0) {
            aFf1lSDK = (AFf1lSDK) this.getCurrencyIso4217Code.getValue();
            int i2 = 71 / 0;
        } else {
            aFf1lSDK = (AFf1lSDK) this.getCurrencyIso4217Code.getValue();
        }
        equals = (copydefault + 31) % 128;
        return aFf1lSDK;
    }

    public static final /* synthetic */ AFc1bSDK getMonetizationNetwork(AFd1ySDK aFd1ySDK) {
        int i = copydefault;
        equals = (i + 19) % 128;
        AFc1bSDK aFc1bSDK = aFd1ySDK.getRevenue;
        equals = (i + 97) % 128;
        return aFc1bSDK;
    }

    public static /* synthetic */ Object getRevenue(Object[] objArr, int i, int i2, int i3) {
        int i4 = (i2 * (-929)) + (i * (-464));
        int i5 = ~i;
        int i6 = i2 | i3;
        int i7 = ((i5 | i6) * 465) + ((i2 | (~(i3 | i5))) * 930) + (((~i6) | i5) * (-465)) + i4;
        if (i7 == 1) {
            AFd1ySDK aFd1ySDK = (AFd1ySDK) objArr[0];
            AFd1xSDK.AFa1ySDK aFa1ySDK = (AFd1xSDK.AFa1ySDK) objArr[1];
            copydefault = (equals + 57) % 128;
            aFd1ySDK.component4 = aFa1ySDK;
            ((ExecutorService) getRevenue(new Object[]{aFd1ySDK}, -1221964614, 1221964616, System.identityHashCode(aFd1ySDK))).execute(new WCqkSAQYiqNNi(aFd1ySDK, 1));
            copydefault = (equals + 61) % 128;
            return null;
        }
        if (i7 == 2) {
            return getMediationNetwork(objArr);
        }
        if (i7 == 3) {
            return AFAdRevenueData(objArr);
        }
        if (i7 == 4) {
            return getCurrencyIso4217Code(objArr);
        }
        Map map = (Map) objArr[0];
        List list = (List) objArr[1];
        equals = (copydefault + 47) % 128;
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("deviceInfo", map), TuplesKt.to("excs", AFd1tSDK.AFAdRevenueData(list)));
        copydefault = (equals + 11) % 128;
        return mapMapOf;
    }

    @NotNull
    public final AFd1zSDK AFAdRevenueData() {
        equals = (copydefault + 119) % 128;
        AFd1zSDK aFd1zSDK = (AFd1zSDK) this.areAllFieldsValid.getValue();
        int i = equals + 95;
        copydefault = i % 128;
        if (i % 2 != 0) {
            return aFd1zSDK;
        }
        throw null;
    }

    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        AFd1ySDK aFd1ySDK = (AFd1ySDK) objArr[0];
        Throwable th = (Throwable) objArr[1];
        String str = (String) objArr[2];
        int i = equals + 121;
        copydefault = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(th, "");
            Intrinsics.checkNotNullParameter(str, "");
            ((ExecutorService) getRevenue(new Object[]{aFd1ySDK}, -1221964614, 1221964616, System.identityHashCode(aFd1ySDK))).execute(new c9QC4Q8jsrLdpXekyHl(aFd1ySDK, th, str, 12));
            return null;
        }
        Intrinsics.checkNotNullParameter(th, "");
        Intrinsics.checkNotNullParameter(str, "");
        ((ExecutorService) getRevenue(new Object[]{aFd1ySDK}, -1221964614, 1221964616, System.identityHashCode(aFd1ySDK))).execute(new c9QC4Q8jsrLdpXekyHl(aFd1ySDK, th, str, 12));
        throw null;
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        AFd1ySDK aFd1ySDK = (AFd1ySDK) objArr[0];
        equals = (copydefault + 39) % 128;
        ExecutorService executorService = (ExecutorService) aFd1ySDK.component2.getValue();
        int i = copydefault + 45;
        equals = i % 128;
        if (i % 2 == 0) {
            return executorService;
        }
        throw null;
    }

    private final AFc1pSDK getMonetizationNetwork() {
        AFc1pSDK aFc1pSDK;
        int i = copydefault + 49;
        equals = i % 128;
        if (i % 2 != 0) {
            aFc1pSDK = (AFc1pSDK) this.getMediationNetwork.getValue();
            int i2 = 51 / 0;
        } else {
            aFc1pSDK = (AFc1pSDK) this.getMediationNetwork.getValue();
        }
        int i3 = equals + 63;
        copydefault = i3 % 128;
        if (i3 % 2 != 0) {
            return aFc1pSDK;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMediationNetwork(AFd1ySDK aFd1ySDK, Throwable th, String str) {
        copydefault = (equals + 67) % 128;
        Intrinsics.checkNotNullParameter(aFd1ySDK, "");
        Intrinsics.checkNotNullParameter(th, "");
        Intrinsics.checkNotNullParameter(str, "");
        AFh1aSDK aFh1aSDKAreAllFieldsValid = aFd1ySDK.areAllFieldsValid();
        boolean z = false;
        if (aFh1aSDKAreAllFieldsValid != null && aFd1ySDK.getMonetizationNetwork(aFh1aSDKAreAllFieldsValid)) {
            z = true;
        }
        if (z) {
            copydefault = (equals + 33) % 128;
            aFd1ySDK.AFAdRevenueData().getRevenue(th, str);
        }
    }

    private final boolean getMonetizationNetwork(AFh1aSDK aFh1aSDK) {
        int i = copydefault + LocationRequest.PRIORITY_NO_POWER;
        equals = i % 128;
        if (i % 2 == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long currencyIso4217Code = component3().getCurrencyIso4217Code("af_send_exc_to_server_window", -1L);
            if (aFh1aSDK.getMediationNetwork >= TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis)) {
                if (currencyIso4217Code == -1 || currencyIso4217Code < jCurrentTimeMillis) {
                    return false;
                }
                return getRevenue(aFh1aSDK);
            }
            int i2 = equals + 123;
            copydefault = i2 % 128;
            if (i2 % 2 != 0) {
                return false;
            }
            throw null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        component3().getCurrencyIso4217Code("af_send_exc_to_server_window", -1L);
        long j = aFh1aSDK.getMediationNetwork;
        TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis2);
        throw null;
    }

    @Override // com.appsflyer.internal.AFd1xSDK
    public final void getCurrencyIso4217Code() {
        int i = copydefault + 51;
        equals = i % 128;
        if (i % 2 == 0) {
            ((ExecutorService) getRevenue(new Object[]{this}, -1221964614, 1221964616, System.identityHashCode(this))).execute(new WCqkSAQYiqNNi(this, 2));
            equals = (copydefault + 113) % 128;
        } else {
            ((ExecutorService) getRevenue(new Object[]{this}, -1221964614, 1221964616, System.identityHashCode(this))).execute(new WCqkSAQYiqNNi(this, 2));
            throw null;
        }
    }

    private final boolean AFAdRevenueData(AFh1aSDK aFh1aSDK) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long currencyIso4217Code = component3().getCurrencyIso4217Code("af_send_exc_to_server_window", -1L);
        if (aFh1aSDK.getMediationNetwork >= TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis) && currencyIso4217Code != -1) {
            int i = copydefault + 51;
            equals = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
            if (currencyIso4217Code >= jCurrentTimeMillis) {
                int mediationNetwork = component3().getMediationNetwork("af_send_exc_min", -1);
                if (mediationNetwork != -1 && AFAdRevenueData().AFAdRevenueData() >= mediationNetwork) {
                    return getRevenue(aFh1aSDK);
                }
                int i2 = copydefault + 103;
                equals = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 15 / 0;
                }
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMediationNetwork(AFd1ySDK aFd1ySDK) {
        int i = copydefault + 121;
        equals = i % 128;
        if (i % 2 == 0) {
            Intrinsics.checkNotNullParameter(aFd1ySDK, "");
            aFd1ySDK.equals();
        } else {
            Intrinsics.checkNotNullParameter(aFd1ySDK, "");
            aFd1ySDK.equals();
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRevenue(AFd1ySDK aFd1ySDK) {
        int i = equals + 85;
        copydefault = i % 128;
        if (i % 2 != 0) {
            Intrinsics.checkNotNullParameter(aFd1ySDK, "");
            aFd1ySDK.copydefault();
        } else {
            Intrinsics.checkNotNullParameter(aFd1ySDK, "");
            aFd1ySDK.copydefault();
            throw null;
        }
    }

    private final Map<String, String> getCurrencyIso4217Code(AFh1aSDK aFh1aSDK) {
        Object[] objArr = new Object[1];
        a("퍒䪹\ue0a7ắ뒸", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 39419, objArr);
        Map<String, String> mapMapOf = MapsKt.mapOf(TuplesKt.to(((String) objArr[0]).intern(), Build.BRAND), TuplesKt.to(DeviceRequestsHelper.DEVICE_INFO_MODEL, Build.MODEL), TuplesKt.to("app_id", getMonetizationNetwork().getRevenue.getRevenue.getPackageName()), TuplesKt.to("p_ex", new AFa1ySDK().getMediationNetwork()), TuplesKt.to("api", String.valueOf(Build.VERSION.SDK_INT)), TuplesKt.to(ServerProtocol.DIALOG_PARAM_SDK_VERSION, this.component1), TuplesKt.to("uid", AFb1jSDK.getRevenue(getMonetizationNetwork().getMonetizationNetwork)), TuplesKt.to("exc_config", aFh1aSDK.getMonetizationNetwork()));
        copydefault = (equals + 109) % 128;
        return mapMapOf;
    }

    private final void getMediationNetwork(AFh1aSDK aFh1aSDK) {
        int i;
        AFc1oSDK aFc1oSDKComponent3;
        int i2 = equals + 93;
        copydefault = i2 % 128;
        if (i2 % 2 == 0) {
            i = aFh1aSDK.getCurrencyIso4217Code;
            long jCurrentTimeMillis = System.currentTimeMillis() ^ TimeUnit.DAYS.toMillis(aFh1aSDK.getRevenue);
            aFc1oSDKComponent3 = component3();
            aFc1oSDKComponent3.getRevenue("af_send_exc_to_server_window", jCurrentTimeMillis);
        } else {
            i = aFh1aSDK.getCurrencyIso4217Code;
            long millis = TimeUnit.DAYS.toMillis(aFh1aSDK.getRevenue) + System.currentTimeMillis();
            aFc1oSDKComponent3 = component3();
            aFc1oSDKComponent3.getRevenue("af_send_exc_to_server_window", millis);
        }
        aFc1oSDKComponent3.getRevenue("af_send_exc_min", i);
    }

    @Override // com.appsflyer.internal.AFd1xSDK
    public final void getRevenue() {
        int i = equals + 41;
        copydefault = i % 128;
        if (i % 2 == 0) {
            ((ExecutorService) getRevenue(new Object[]{this}, -1221964614, 1221964616, System.identityHashCode(this))).execute(new WCqkSAQYiqNNi(this, 0));
            int i2 = 23 / 0;
        } else {
            ((ExecutorService) getRevenue(new Object[]{this}, -1221964614, 1221964616, System.identityHashCode(this))).execute(new WCqkSAQYiqNNi(this, 0));
        }
        equals = (copydefault + 121) % 128;
    }

    private final void AFAdRevenueData(String str, String str2) {
        getRevenue(new Object[]{this, str, str2}, -1047452469, 1047452473, System.identityHashCode(this));
    }

    private final boolean getRevenue(AFh1aSDK aFh1aSDK) {
        new AFd1sSDK();
        String str = this.component1;
        String str2 = aFh1aSDK.AFAdRevenueData;
        Intrinsics.checkNotNullExpressionValue(str2, "");
        boolean currencyIso4217Code = AFd1sSDK.getCurrencyIso4217Code(str, str2);
        int i = equals + 23;
        copydefault = i % 128;
        if (i % 2 != 0) {
            return currencyIso4217Code;
        }
        throw null;
    }

    private static Map<String, Object> getRevenue(Map<String, ? extends Object> map, List<AFc1cSDK> list) {
        return (Map) getRevenue(new Object[]{map, list}, -1519321264, 1519321264, (int) System.currentTimeMillis());
    }

    @Override // com.appsflyer.internal.AFd1xSDK
    public final void getRevenue(@NotNull Throwable th, @NotNull String str) {
        getRevenue(new Object[]{this, th, str}, 1146782962, -1146782959, System.identityHashCode(this));
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) {
        AFd1ySDK aFd1ySDK = (AFd1ySDK) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        equals = (copydefault + 41) % 128;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        aFd1ySDK.component2().getRevenue(bytes, MapsKt.mapOf(TuplesKt.to("Authorization", AFj1bSDK.getRevenue(str, str2))), 2000);
        int i = copydefault + 37;
        equals = i % 128;
        if (i % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // com.appsflyer.internal.AFd1xSDK
    public final void getMediationNetwork(AFd1xSDK.AFa1ySDK aFa1ySDK) {
        getRevenue(new Object[]{this, aFa1ySDK}, -704073125, 704073126, System.identityHashCode(this));
    }
}