package com.appsflyer.internal;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFg1sSDK;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.internal.ServerProtocol;
import com.google.android.gms.location.LocationRequest;
import defpackage.ErHTRQplcJDxP;
import defpackage.GwHwB5T50IfgSza8;
import defpackage.ifcZUTdYGjL1OAoSkKUI;
import defpackage.jmXNLOQrjt9YIjqLV7qIjFKvbNuIy;
import defpackage.rpEbY1O6Mci;
import defpackage.u8YLAEbZmgCIlM;
import fZRmU2.wLZws7.eduxx7;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mx_android.support.v4.media.TransportMediator;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFg1qSDK implements AFg1rSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int i = 1;
    private static int w;

    @NotNull
    private final AFg1sSDK AFAdRevenueData;

    @NotNull
    private final ifcZUTdYGjL1OAoSkKUI AFKeystoreWrapper;

    @NotNull
    private final AFc1pSDK areAllFieldsValid;

    @NotNull
    private final AFc1oSDK component1;

    @NotNull
    private final AFg1vSDK component2;

    @NotNull
    private final AFh1tSDK component3;

    @NotNull
    private final AFi1sSDK component4;

    @NotNull
    private final AFf1cSDK copy;

    @NotNull
    private final ifcZUTdYGjL1OAoSkKUI copydefault;

    @NotNull
    private final AFc1gSDK equals;

    @NotNull
    private final AFi1lSDK getCurrencyIso4217Code;

    @NotNull
    private final Context getMediationNetwork;

    @NotNull
    private final AFj1pSDK getMonetizationNetwork;

    @NotNull
    private final String getRevenue;

    @NotNull
    private final AFg1xSDK hashCode;

    @NotNull
    private final AFc1eSDK toString;
    private static char[] AFInAppEventType = {35909, 35928, 35921, 35926, 35927, 35903, 35904, 35924, 35933, 35910, 35931, 35879, 35908, 35905, 35911};
    private static int AFLogger = 1912311267;
    private static boolean AFInAppEventParameterName = true;
    private static boolean registerClient = true;

    public AFg1qSDK(@NotNull String str, @NotNull Context context, @NotNull AFi1lSDK aFi1lSDK, @NotNull AFg1sSDK aFg1sSDK, @NotNull AFj1pSDK aFj1pSDK, @NotNull AFg1vSDK aFg1vSDK, @NotNull AFh1tSDK aFh1tSDK, @NotNull AFc1oSDK aFc1oSDK, @NotNull AFc1pSDK aFc1pSDK, @NotNull AFi1sSDK aFi1sSDK, @NotNull AFf1cSDK aFf1cSDK, @NotNull AFc1gSDK aFc1gSDK, @NotNull AFg1xSDK aFg1xSDK, @NotNull AFc1eSDK aFc1eSDK) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(aFi1lSDK, "");
        Intrinsics.checkNotNullParameter(aFg1sSDK, "");
        Intrinsics.checkNotNullParameter(aFj1pSDK, "");
        Intrinsics.checkNotNullParameter(aFg1vSDK, "");
        Intrinsics.checkNotNullParameter(aFh1tSDK, "");
        Intrinsics.checkNotNullParameter(aFc1oSDK, "");
        Intrinsics.checkNotNullParameter(aFc1pSDK, "");
        Intrinsics.checkNotNullParameter(aFi1sSDK, "");
        Intrinsics.checkNotNullParameter(aFf1cSDK, "");
        Intrinsics.checkNotNullParameter(aFc1gSDK, "");
        Intrinsics.checkNotNullParameter(aFg1xSDK, "");
        Intrinsics.checkNotNullParameter(aFc1eSDK, "");
        this.getRevenue = str;
        this.getMediationNetwork = context;
        this.getCurrencyIso4217Code = aFi1lSDK;
        this.AFAdRevenueData = aFg1sSDK;
        this.getMonetizationNetwork = aFj1pSDK;
        this.component2 = aFg1vSDK;
        this.component3 = aFh1tSDK;
        this.component1 = aFc1oSDK;
        this.areAllFieldsValid = aFc1pSDK;
        this.component4 = aFi1sSDK;
        this.copy = aFf1cSDK;
        this.equals = aFc1gSDK;
        this.hashCode = aFg1xSDK;
        this.toString = aFc1eSDK;
        this.copydefault = ErHTRQplcJDxP.XDzZMkav9OH2o7CE4T5FW(new Function0<AppsFlyerProperties>() { // from class: com.appsflyer.internal.AFg1qSDK.5
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
            public final AppsFlyerProperties invoke() {
                return AppsFlyerProperties.getInstance();
            }
        });
        this.AFKeystoreWrapper = ErHTRQplcJDxP.XDzZMkav9OH2o7CE4T5FW(new Function0<SimpleDateFormat>() { // from class: com.appsflyer.internal.AFg1qSDK.3
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: AFAdRevenueData, reason: merged with bridge method [inline-methods] */
            public final SimpleDateFormat invoke() {
                return new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            }
        });
    }

    private final void AFAdRevenueData(Map<String, Object> map) {
        try {
            long jLongValue = ((Long) getMediationNetwork(new Object[]{this}, -1521351773, 1521351785, System.identityHashCode(this))).longValue();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            map.put("installDate", simpleDateFormat.format(new Date(jLongValue)));
            int i2 = i + 15;
            w = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
        } catch (Exception e) {
            AFLogger.afErrorLog("Exception while collecting install date. ", e);
        }
    }

    private void AFInAppEventParameterName(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        long j = this.component3.hashCode;
        if (j != 0) {
            w = (i + 41) % 128;
            map.put("prev_session_dur", Long.valueOf(j));
            i = (w + 31) % 128;
        }
        w = (i + 111) % 128;
    }

    private void AFInAppEventType(@NotNull Map<String, Object> map) {
        getMediationNetwork(new Object[]{this, map}, -2015365334, 2015365335, System.identityHashCode(this));
    }

    private static void AFKeystoreWrapper(@NotNull Map<String, Object> map) {
        int i2 = w + 41;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            AFa1zSDK.getMonetizationNetwork();
            AFa1zSDK.getRevenue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        Object monetizationNetwork = AFa1zSDK.getMonetizationNetwork();
        String revenue = AFa1zSDK.getRevenue();
        if (monetizationNetwork == null || revenue == null || Integer.parseInt(revenue) <= 0) {
            return;
        }
        w = (i + 57) % 128;
        map.put("reinstallCounter", revenue);
        map.put("originalAppsflyerId", monetizationNetwork);
    }

    private void AFLogger(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        String string = getMonetizationNetwork().getString(AppsFlyerProperties.EXTENSION);
        if (string != null) {
            w = (i + 39) % 128;
            if (string.length() == 0) {
                return;
            }
            w = (i + 117) % 128;
            map.put(AppsFlyerProperties.EXTENSION, string);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x007a -> B:20:0x006a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(java.lang.String r10, java.lang.String r11, int[] r12, int r13, java.lang.Object[] r14) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1qSDK.a(java.lang.String, java.lang.String, int[], int, java.lang.Object[]):void");
    }

    private void afDebugLog(@NotNull Map<String, Object> map) {
        String revenue;
        Intrinsics.checkNotNullParameter(map, "");
        if (getMonetizationNetwork().getBoolean(AppsFlyerProperties.COLLECT_FACEBOOK_ATTR_ID, true)) {
            i = (w + 113) % 128;
            try {
                this.getMediationNetwork.getPackageManager().getApplicationInfo("com.facebook.katana", 0);
                revenue = this.areAllFieldsValid.getRevenue(this.getMediationNetwork);
                w = (i + LocationRequest.PRIORITY_NO_POWER) % 128;
            } catch (Throwable unused) {
                revenue = null;
            }
            if (revenue != null) {
                w = (i + 119) % 128;
                map.put("fb", revenue);
            }
        }
    }

    private static long areAllFieldsValid() {
        i = (w + 121) % 128;
        long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        i = (w + 3) % 128;
        return jCurrentTimeMillis;
    }

    private void component1(@NotNull Map<String, Object> map) throws NumberFormatException {
        i = (w + 53) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        AFf1cSDK.getMonetizationNetwork(map, this.areAllFieldsValid);
        int i2 = i + 43;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private String component2() {
        String string = getMonetizationNetwork().getString(AppsFlyerProperties.AF_STORE_FROM_API);
        if (string == null) {
            i = (w + 75) % 128;
            string = getCurrencyIso4217Code("AF_STORE");
        }
        int i2 = i + 95;
        w = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    private static /* synthetic */ Object component3(Object[] objArr) {
        AFg1qSDK aFg1qSDK = (AFg1qSDK) objArr[0];
        Map map = (Map) objArr[1];
        String str = (String) objArr[2];
        i = (w + 85) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        if (aFg1qSDK.getMonetizationNetwork().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            map.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
            return null;
        }
        String mediationNetwork = aFg1qSDK.copy.getMediationNetwork(aFg1qSDK.component1);
        if (mediationNetwork != null && mediationNetwork.length() != 0) {
            int i2 = w + 87;
            i = i2 % 128;
            if (i2 % 2 == 0) {
                map.put("imei", mediationNetwork);
                int i3 = 7 / 0;
            } else {
                map.put("imei", mediationNetwork);
            }
        }
        String revenue = aFg1qSDK.getRevenue(str);
        if (revenue != null) {
            int i4 = w + 43;
            i = i4 % 128;
            if (i4 % 2 == 0) {
                aFg1qSDK.component1.AFAdRevenueData("androidIdCached", revenue);
                map.put("android_id", revenue);
                int i5 = 37 / 0;
            } else {
                aFg1qSDK.component1.AFAdRevenueData("androidIdCached", revenue);
                map.put("android_id", revenue);
            }
        } else {
            AFLogger.afInfoLog("Android ID was not collected.");
        }
        AFb1mSDK currencyIso4217Code = AFb1kSDK.getCurrencyIso4217Code(aFg1qSDK.getMediationNetwork);
        if (currencyIso4217Code != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Boolean bool = currencyIso4217Code.getMediationNetwork;
            Intrinsics.checkNotNullExpressionValue(bool, "");
            linkedHashMap.put("isManual", bool);
            String str2 = currencyIso4217Code.getCurrencyIso4217Code;
            Intrinsics.checkNotNullExpressionValue(str2, "");
            linkedHashMap.put("val", str2);
            Boolean bool2 = currencyIso4217Code.getRevenue;
            if (bool2 != null) {
                linkedHashMap.put("isLat", bool2);
            }
            map.put("oaid", linkedHashMap);
        }
        return null;
    }

    private boolean component4() {
        w = (i + 59) % 128;
        boolean z = Boolean.parseBoolean(this.component1.getMonetizationNetwork("sentSuccessfully", null));
        w = (i + 69) % 128;
        return z;
    }

    private final void copy(Map<String, Object> map) {
        UiModeManager uiModeManager;
        int i2 = w + 19;
        i = i2 % 128;
        if (i2 % 2 != 0 || Build.VERSION.SDK_INT >= 117) {
            uiModeManager = (UiModeManager) this.getMediationNetwork.getSystemService(UiModeManager.class);
        } else {
            Object systemService = this.getMediationNetwork.getSystemService("uimode");
            uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
        }
        if (uiModeManager == null || uiModeManager.getCurrentModeType() != 4) {
            return;
        }
        map.put("tv", Boolean.TRUE);
        i = (w + 63) % 128;
    }

    private void copydefault(@NotNull Map<String, Object> map) {
        long seconds;
        TimeUnit timeUnit;
        long j;
        Intrinsics.checkNotNullParameter(map, "");
        long currencyIso4217Code = this.component1.getCurrencyIso4217Code("AppsFlyerTimePassedSincePrevLaunch", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.component1.getRevenue("AppsFlyerTimePassedSincePrevLaunch", jCurrentTimeMillis);
        if (currencyIso4217Code > 0) {
            int i2 = w + 121;
            i = i2 % 128;
            if (i2 % 2 == 0) {
                timeUnit = TimeUnit.MILLISECONDS;
                j = jCurrentTimeMillis % currencyIso4217Code;
            } else {
                timeUnit = TimeUnit.MILLISECONDS;
                j = jCurrentTimeMillis - currencyIso4217Code;
            }
            seconds = timeUnit.toSeconds(j);
        } else {
            w = (i + 13) % 128;
            seconds = -1;
        }
        map.put("timepassedsincelastlaunch", String.valueOf(seconds));
    }

    private void d(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        if (this.component1.getRevenue("is_stop_tracking_used")) {
            i = (w + 49) % 128;
            map.put("istu", String.valueOf(this.component1.getMediationNetwork("is_stop_tracking_used", false)));
            i = (w + 79) % 128;
        }
        int i2 = i + 125;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void e(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.Object> r4) {
        /*
            r3 = this;
            int r0 = com.appsflyer.internal.AFg1qSDK.w
            int r0 = r0 + 5
            int r1 = r0 % 128
            com.appsflyer.internal.AFg1qSDK.i = r1
            int r0 = r0 % 2
            java.lang.String r1 = "didConfigureTokenRefreshService="
            java.lang.String r2 = ""
            if (r0 != 0) goto L31
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            android.content.Context r0 = r3.getMediationNetwork
            boolean r0 = com.appsflyer.internal.AFg1tSDK.getMediationNetwork(r0)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            r2.append(r0)
            java.lang.String r1 = r2.toString()
            com.appsflyer.AFLogger.afDebugLog(r1)
            r1 = 45
            int r1 = r1 / 0
            r1 = 1
            r0 = r0 ^ r1
            if (r0 == r1) goto L4b
            goto L66
        L31:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            android.content.Context r0 = r3.getMediationNetwork
            boolean r0 = com.appsflyer.internal.AFg1tSDK.getMediationNetwork(r0)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            r2.append(r0)
            java.lang.String r1 = r2.toString()
            com.appsflyer.AFLogger.afDebugLog(r1)
            if (r0 != 0) goto L66
        L4b:
            int r0 = com.appsflyer.internal.AFg1qSDK.i
            int r0 = r0 + 33
            int r1 = r0 % 128
            com.appsflyer.internal.AFg1qSDK.w = r1
            int r0 = r0 % 2
            java.lang.String r1 = "tokenRefreshConfigured"
            if (r0 != 0) goto L5f
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r4.put(r1, r0)
            goto L66
        L5f:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r4.put(r1, r0)
            r4 = 0
            throw r4
        L66:
            com.appsflyer.internal.AFc1oSDK r0 = r3.component1
            boolean r0 = com.appsflyer.internal.AFg1tSDK.getCurrencyIso4217Code(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r1 = "registeredUninstall"
            r4.put(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1qSDK.e(java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void equals(java.util.Map<java.lang.String, java.lang.Object> r4) {
        /*
            r3 = this;
            int r0 = com.appsflyer.internal.AFg1qSDK.w
            int r0 = r0 + 85
            int r1 = r0 % 128
            com.appsflyer.internal.AFg1qSDK.i = r1
            r1 = 2
            int r0 = r0 % r1
            if (r0 != 0) goto L19
            com.appsflyer.AppsFlyerProperties r0 = r3.getMonetizationNetwork()
            boolean r0 = r0.isOtherSdkStringDisabled()
            int r2 = r1 / 0
            if (r0 != 0) goto L36
            goto L23
        L19:
            com.appsflyer.AppsFlyerProperties r0 = r3.getMonetizationNetwork()
            boolean r0 = r0.isOtherSdkStringDisabled()
            if (r0 != 0) goto L36
        L23:
            com.appsflyer.internal.AFg1sSDK r0 = r3.AFAdRevenueData
            android.content.Context r2 = r3.getMediationNetwork
            com.appsflyer.internal.AFg1sSDK$AFa1uSDK r0 = r0.AFAdRevenueData(r2)
            float r0 = r0.getRevenue
            java.lang.String r2 = "batteryLevel"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r4.put(r2, r0)
        L36:
            int r4 = com.appsflyer.internal.AFg1qSDK.i
            int r4 = r4 + 69
            int r0 = r4 % 128
            com.appsflyer.internal.AFg1qSDK.w = r0
            int r4 = r4 % r1
            if (r4 != 0) goto L42
            return
        L42:
            r4 = 0
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1qSDK.equals(java.util.Map):void");
    }

    private final void getCurrencyIso4217Code(Map<String, Object> map, int i2) {
        w = (i + 75) % 128;
        try {
            if (this.areAllFieldsValid.n_().versionCode > this.component1.getMediationNetwork("versionCode", 0)) {
                w = (i + 39) % 128;
                this.component1.getRevenue("versionCode", this.areAllFieldsValid.n_().versionCode);
            }
            map.put("app_version_code", String.valueOf(this.areAllFieldsValid.n_().versionCode));
            map.put("app_version_name", this.areAllFieldsValid.n_().versionName);
            map.put("targetSDKver", Integer.valueOf(this.areAllFieldsValid.getRevenue.getRevenue.getApplicationInfo().targetSdkVersion));
            map.put("date1", getMediationNetwork().format(new Date(((Long) getMediationNetwork(new Object[]{this}, -1521351773, 1521351785, System.identityHashCode(this))).longValue())));
            map.put("date2", getMediationNetwork().format(new Date(this.areAllFieldsValid.n_().lastUpdateTime)));
            Object[] objArr = new Object[1];
            a(null, "\u008d\u0085\u0087\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", null, 126 - TextUtils.lastIndexOf("", '0', 0), objArr);
            String strIntern = ((String) objArr[0]).intern();
            SimpleDateFormat mediationNetwork = getMediationNetwork();
            Intrinsics.checkNotNullExpressionValue(mediationNetwork, "");
            map.put(strIntern, getCurrencyIso4217Code(mediationNetwork, i2));
        } catch (Throwable th) {
            AFLogger.afErrorLog("Exception while collecting app version data ", th, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object getMediationNetwork(java.lang.Object[] r5, int r6, int r7, int r8) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1qSDK.getMediationNetwork(java.lang.Object[], int, int, int):java.lang.Object");
    }

    private final AppsFlyerProperties getMonetizationNetwork() {
        int i2 = i + 79;
        w = i2 % 128;
        if (i2 % 2 == 0) {
            return (AppsFlyerProperties) this.copydefault.getValue();
        }
        int i3 = 88 / 0;
        return (AppsFlyerProperties) this.copydefault.getValue();
    }

    private void hashCode(@NotNull Map<String, Object> map) {
        int i2 = w + 101;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("is_pc", Boolean.valueOf(this.getMediationNetwork.getApplicationContext().getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")));
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("is_pc", Boolean.valueOf(this.getMediationNetwork.getApplicationContext().getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")));
            throw null;
        }
    }

    private void i(@NotNull Map<String, Object> map) {
        AFb1mSDK aFb1mSDKL_;
        int i2 = i + 57;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            aFb1mSDKL_ = AFb1kSDK.l_(this.getMediationNetwork.getContentResolver());
            int i3 = 54 / 0;
            if (aFb1mSDKL_ == null) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            aFb1mSDKL_ = AFb1kSDK.l_(this.getMediationNetwork.getContentResolver());
            if (aFb1mSDKL_ == null) {
                return;
            }
        }
        i = (w + 97) % 128;
        map.put("amazon_aid", aFb1mSDKL_.getCurrencyIso4217Code);
        map.put("amazon_aid_limit", String.valueOf(aFb1mSDKL_.getRevenue));
    }

    private void registerClient(@NotNull Map<String, Object> map) {
        i = (w + 51) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        map.put("af_preinstalled", String.valueOf(this.areAllFieldsValid.getMediationNetwork(this.getMediationNetwork)));
        int i2 = w + 91;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private final void toString(Map<String, Object> map) {
        int i2 = i + 117;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            AFg1kSDK.AFAdRevenueData(this.getMediationNetwork);
            throw null;
        }
        if (AFg1kSDK.AFAdRevenueData(this.getMediationNetwork)) {
            map.put("inst_app", Boolean.TRUE);
            i = (w + 29) % 128;
        }
    }

    private static void unregisterClient(@NotNull Map<String, Object> map) {
        getMediationNetwork(new Object[]{map}, -43428876, 43428885, (int) System.currentTimeMillis());
    }

    private void w(@NotNull Map<String, Object> map) {
        int i2 = i + 31;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            this.copy.getMediationNetwork();
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        String mediationNetwork = this.copy.getMediationNetwork();
        if (mediationNetwork == null || mediationNetwork.length() == 0) {
            return;
        }
        int i3 = w + 83;
        i = i3 % 128;
        if (i3 % 2 != 0) {
            map.put("appsflyerKey", mediationNetwork);
        } else {
            map.put("appsflyerKey", mediationNetwork);
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getRevenue(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        AFi1pSDK aFi1pSDK = this.component4.getMediationNetwork;
        AFi1tSDK aFi1tSDKAFAdRevenueData = aFi1pSDK != null ? aFi1pSDK.AFAdRevenueData() : null;
        if (aFi1tSDKAFAdRevenueData != null) {
            map.put("network", aFi1tSDKAFAdRevenueData.getRevenue);
            map.put("ivc", Boolean.valueOf(aFi1tSDKAFAdRevenueData.getCurrencyIso4217Code()));
            if (getMonetizationNetwork().getBoolean(AppsFlyerProperties.DISABLE_NETWORK_DATA, false)) {
                w = (i + 95) % 128;
            } else {
                w = (i + 89) % 128;
                String str = aFi1tSDKAFAdRevenueData.getCurrencyIso4217Code;
                if (str != null) {
                    map.put("operator", str);
                }
                String str2 = aFi1tSDKAFAdRevenueData.getMediationNetwork;
                if (str2 != null) {
                    map.put("carrier", str2);
                    return;
                }
            }
            int i2 = i + 7;
            w = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
        }
    }

    private static /* synthetic */ Object areAllFieldsValid(Object[] objArr) {
        AFg1qSDK aFg1qSDK = (AFg1qSDK) objArr[0];
        Map map = (Map) objArr[1];
        Intrinsics.checkNotNullParameter(map, "");
        AFh1tSDK aFh1tSDK = aFg1qSDK.component3;
        HashMap map2 = new HashMap(aFh1tSDK.AFAdRevenueData);
        aFh1tSDK.AFAdRevenueData.clear();
        aFh1tSDK.getCurrencyIso4217Code.getCurrencyIso4217Code("gcd");
        Intrinsics.checkNotNullExpressionValue(map2, "");
        if (map2.isEmpty()) {
            w = (i + 29) % 128;
            return null;
        }
        int i2 = (i + 111) % 128;
        w = i2;
        int i3 = i2 + 31;
        i = i3 % 128;
        if (i3 % 2 != 0) {
            Map<String, Object> monetizationNetwork = AFa1uSDK.getMonetizationNetwork((Map<String, Object>) map);
            Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
            monetizationNetwork.put("gcd", map2);
            return null;
        }
        Map<String, Object> monetizationNetwork2 = AFa1uSDK.getMonetizationNetwork((Map<String, Object>) map);
        Intrinsics.checkNotNullExpressionValue(monetizationNetwork2, "");
        monetizationNetwork2.put("gcd", map2);
        int i4 = 88 / 0;
        return null;
    }

    private static /* synthetic */ Object component4(Object[] objArr) {
        Map map = (Map) objArr[0];
        int i2 = i + 107;
        w = i2 % 128;
        try {
        } catch (Exception e) {
            AFLogger.afErrorLog("Exception while collecting display language name. ", e);
        }
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            map.put("lang", Locale.getDefault().getDisplayLanguage());
            throw null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        map.put("lang", Locale.getDefault().getDisplayLanguage());
        try {
            map.put("lang_code", Locale.getDefault().getLanguage());
            i = (w + 51) % 128;
        } catch (Exception e2) {
            AFLogger.afErrorLog("Exception while collecting display language code. ", e2);
        }
        try {
            map.put("country", Locale.getDefault().getCountry());
            return null;
        } catch (Exception e3) {
            AFLogger.afErrorLog("Exception while collecting country name. ", e3);
            return null;
        }
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getMonetizationNetwork(@NotNull AFh1jSDK aFh1jSDK) throws NumberFormatException {
        w = (i + 21) % 128;
        Intrinsics.checkNotNullParameter(aFh1jSDK, "");
        Map<String, Object> map = aFh1jSDK.getCurrencyIso4217Code;
        if (aFh1jSDK.getMediationNetwork()) {
            String str = aFh1jSDK.areAllFieldsValid;
            AFc1eSDK aFc1eSDK = this.toString;
            getCurrencyIso4217Code(aFh1jSDK, str, aFc1eSDK.getMonetizationNetwork, aFc1eSDK.getCurrencyIso4217Code);
        } else if (!(aFh1jSDK instanceof AFh1fSDK)) {
            Intrinsics.checkNotNullExpressionValue(map, "");
            String str2 = aFh1jSDK.component4;
            Intrinsics.checkNotNullExpressionValue(str2, "");
            getMediationNetwork(new Object[]{this, map, str2}, 1127076864, -1127076862, System.identityHashCode(this));
        }
        if (CollectionsKt.listOf((Object[]) new AFe1mSDK[]{AFe1mSDK.CONVERSION, AFe1mSDK.LAUNCH, AFe1mSDK.INAPP}).contains(aFh1jSDK.getCurrencyIso4217Code())) {
            Intrinsics.checkNotNullExpressionValue(map, "");
            hashCode(map);
        }
        if (aFh1jSDK.getMonetizationNetwork()) {
            i = (w + 29) % 128;
            Intrinsics.checkNotNullExpressionValue(map, "");
            component1(map);
            i = (w + 81) % 128;
        }
        Intrinsics.checkNotNullExpressionValue(map, "");
        w(map);
        AFKeystoreWrapper(map);
        getMediationNetwork(new Object[]{this, map}, -2015365334, 2015365335, System.identityHashCode(this));
        AFLogger(map);
        getMediationNetwork(map);
        AFAdRevenueData(map, aFh1jSDK.getMediationNetwork());
        e(map);
        d(map);
        AFAdRevenueData(map, aFh1jSDK);
        map.put("af_events_api", AppEventsConstants.EVENT_PARAM_VALUE_YES);
    }

    private static /* synthetic */ Object component2(Object[] objArr) {
        AFg1qSDK aFg1qSDK = (AFg1qSDK) objArr[0];
        w = (i + 79) % 128;
        String monetizationNetwork = aFg1qSDK.component1.getMonetizationNetwork("androidIdCached", null);
        try {
            String string = Settings.Secure.getString(aFg1qSDK.getMediationNetwork.getContentResolver(), "android_id");
            if (string != null) {
                w = (i + 13) % 128;
                return string;
            }
        } catch (Exception e) {
            AFLogger.afErrorLog(e.getMessage(), e);
        }
        if (monetizationNetwork == null) {
            return null;
        }
        AFLogger.afDebugLog("use cached AndroidId: " + monetizationNetwork);
        int i2 = w + 3;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            return monetizationNetwork;
        }
        throw null;
    }

    private static /* synthetic */ Object component1(Object[] objArr) {
        AFg1qSDK aFg1qSDK = (AFg1qSDK) objArr[0];
        Map map = (Map) objArr[1];
        AFg1sSDK.AFa1uSDK aFa1uSDKAFAdRevenueData = aFg1qSDK.AFAdRevenueData.AFAdRevenueData(aFg1qSDK.getMediationNetwork);
        float f = aFa1uSDKAFAdRevenueData.getRevenue;
        String str = aFa1uSDKAFAdRevenueData.AFAdRevenueData;
        map.put("btl", String.valueOf(f));
        if (str != null) {
            i = (w + 95) % 128;
            map.put("btch", str);
        }
        int i2 = i + 31;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 14 / 0;
        }
        return null;
    }

    private final String equals() {
        File fileAFAdRevenueData = AFAdRevenueData(getMediationNetwork("ro.appsflyer.preinstall.path"));
        if (getMonetizationNetwork(fileAFAdRevenueData)) {
            fileAFAdRevenueData = AFAdRevenueData(getCurrencyIso4217Code("AF_PRE_INSTALL_PATH"));
        }
        if (getMonetizationNetwork(fileAFAdRevenueData)) {
            fileAFAdRevenueData = AFAdRevenueData("/data/local/tmp/pre_install.appsflyer");
        }
        if (getMonetizationNetwork(fileAFAdRevenueData)) {
            fileAFAdRevenueData = AFAdRevenueData("/etc/pre_install.appsflyer");
            w = (i + 51) % 128;
        }
        if (getMonetizationNetwork(fileAFAdRevenueData)) {
            i = (w + 101) % 128;
            return null;
        }
        String packageName = this.getMediationNetwork.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "");
        return getMonetizationNetwork(fileAFAdRevenueData, packageName);
    }

    private final boolean copy() {
        return ((Boolean) getMediationNetwork(new Object[]{this}, -932948428, 932948439, System.identityHashCode(this))).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004e, code lost:
    
        if (r1.toString.equals != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0062, code lost:
    
        if (r1.toString.equals != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0064, code lost:
    
        com.appsflyer.internal.AFg1qSDK.w = (com.appsflyer.internal.AFg1qSDK.i + 93) % 128;
        com.appsflyer.internal.AFh1ySDK.i$default(com.appsflyer.AFLogger.INSTANCE, com.appsflyer.internal.AFg1cSDK.APP_SET_ID, "App Set Id was collected, but will not be included in the payload.To prevent collection entirely, call disableAppSetId() before initializing the SDK.", false, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0078, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0079, code lost:
    
        com.appsflyer.internal.AFh1ySDK.i$default(com.appsflyer.AFLogger.INSTANCE, com.appsflyer.internal.AFg1cSDK.APP_SET_ID, "App Set ID collection is disabled. Skipping inclusion in the event payload.", false, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0087, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object copydefault(java.lang.Object[] r18) {
        /*
            r0 = 0
            r1 = r18[r0]
            com.appsflyer.internal.AFg1qSDK r1 = (com.appsflyer.internal.AFg1qSDK) r1
            r2 = 1
            r2 = r18[r2]
            java.util.Map r2 = (java.util.Map) r2
            r3 = 2
            r4 = r18[r3]
            com.appsflyer.internal.AFe1mSDK r4 = (com.appsflyer.internal.AFe1mSDK) r4
            java.lang.String r5 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r5)
            java.util.List r5 = copydefault()
            boolean r4 = r5.contains(r4)
            r5 = 0
            if (r4 != 0) goto L23
            return r5
        L23:
            com.appsflyer.internal.AFc1eSDK r4 = r1.toString
            boolean r4 = r4.getMediationNetwork()
            java.lang.String r6 = "app_set_id"
            if (r4 == 0) goto L88
            int r4 = com.appsflyer.internal.AFg1qSDK.i
            int r4 = r4 + 55
            int r7 = r4 % 128
            com.appsflyer.internal.AFg1qSDK.w = r7
            int r4 = r4 % r3
            java.lang.String r3 = "app_set_id_disabled"
            if (r4 == 0) goto L51
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            kotlin.Pair r3 = kotlin.TuplesKt.to(r3, r4)
            java.util.Map r3 = kotlin.collections.MapsKt.mapOf(r3)
            r2.put(r6, r3)
            com.appsflyer.internal.AFc1eSDK r1 = r1.toString
            com.appsflyer.internal.AFb1gSDK r1 = r1.equals
            r2 = 15
            int r2 = r2 / r0
            if (r1 == 0) goto L79
            goto L64
        L51:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r2.put(r6, r0)
            com.appsflyer.internal.AFc1eSDK r0 = r1.toString
            com.appsflyer.internal.AFb1gSDK r0 = r0.equals
            if (r0 == 0) goto L79
        L64:
            int r0 = com.appsflyer.internal.AFg1qSDK.i
            int r0 = r0 + 93
            int r0 = r0 % 128
            com.appsflyer.internal.AFg1qSDK.w = r0
            com.appsflyer.AFLogger r6 = com.appsflyer.AFLogger.INSTANCE
            com.appsflyer.internal.AFg1cSDK r7 = com.appsflyer.internal.AFg1cSDK.APP_SET_ID
            java.lang.String r8 = "App Set Id was collected, but will not be included in the payload.To prevent collection entirely, call disableAppSetId() before initializing the SDK."
            r9 = 0
            r10 = 4
            r11 = 0
            com.appsflyer.internal.AFh1ySDK.i$default(r6, r7, r8, r9, r10, r11)
            return r5
        L79:
            com.appsflyer.AFLogger r12 = com.appsflyer.AFLogger.INSTANCE
            com.appsflyer.internal.AFg1cSDK r13 = com.appsflyer.internal.AFg1cSDK.APP_SET_ID
            java.lang.String r14 = "App Set ID collection is disabled. Skipping inclusion in the event payload."
            r15 = 0
            r16 = 4
            r17 = 0
            com.appsflyer.internal.AFh1ySDK.i$default(r12, r13, r14, r15, r16, r17)
            return r5
        L88:
            com.appsflyer.internal.AFc1eSDK r0 = r1.toString
            com.appsflyer.internal.AFb1gSDK r0 = r0.equals
            if (r0 == 0) goto Lba
            int r1 = r0.getRevenue
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r4 = "scope"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r4, r1)
            java.lang.String r4 = "id"
            java.lang.String r0 = r0.getCurrencyIso4217Code
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r0)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r1, r0}
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r2.put(r6, r0)
            int r0 = com.appsflyer.internal.AFg1qSDK.i
            int r0 = r0 + 19
            int r1 = r0 % 128
            com.appsflyer.internal.AFg1qSDK.w = r1
            int r0 = r0 % r3
            if (r0 != 0) goto Lb9
            return r5
        Lb9:
            throw r5
        Lba:
            int r0 = com.appsflyer.internal.AFg1qSDK.w
            int r0 = r0 + 103
            int r1 = r0 % 128
            com.appsflyer.internal.AFg1qSDK.i = r1
            int r0 = r0 % r3
            if (r0 == 0) goto Lc6
            return r5
        Lc6:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1qSDK.copydefault(java.lang.Object[]):java.lang.Object");
    }

    private final SimpleDateFormat getMediationNetwork() {
        w = (i + 87) % 128;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) this.AFKeystoreWrapper.getValue();
        int i2 = w + 45;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            return simpleDateFormat;
        }
        throw null;
    }

    private void component2(@NotNull Map<String, ? extends Object> map) {
        getMediationNetwork(new Object[]{this, map}, -2029029470, 2029029475, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void AFAdRevenueData(@NotNull AFh1jSDK aFh1jSDK) {
        boolean zAreEqual;
        AFd1aSDK aFd1aSDK;
        Intrinsics.checkNotNullParameter(aFh1jSDK, "");
        if (!this.areAllFieldsValid.component1()) {
            int i2 = i + 37;
            w = i2 % 128;
            if (i2 % 2 == 0) {
                Map<String, Object> monetizationNetwork = AFa1uSDK.getMonetizationNetwork(aFh1jSDK.getCurrencyIso4217Code);
                Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
                monetizationNetwork.put("ad_ids_disabled", Boolean.TRUE);
            } else {
                Map<String, Object> monetizationNetwork2 = AFa1uSDK.getMonetizationNetwork(aFh1jSDK.getCurrencyIso4217Code);
                Intrinsics.checkNotNullExpressionValue(monetizationNetwork2, "");
                monetizationNetwork2.put("ad_ids_disabled", Boolean.TRUE);
                throw null;
            }
        } else {
            AFh1pSDK aFh1pSDK = this.areAllFieldsValid.AFAdRevenueData.component2;
            if (aFh1pSDK == null) {
                i = (w + 101) % 128;
                return;
            }
            String str = aFh1pSDK.getMonetizationNetwork;
            if (str != null && str.length() != 0) {
                aFh1jSDK.getMonetizationNetwork("gaidError", aFh1pSDK.getMonetizationNetwork);
            }
            String str2 = aFh1pSDK.getRevenue;
            if (str2 != null) {
                i = (w + 121) % 128;
                if (aFh1pSDK.getCurrencyIso4217Code != null) {
                    aFh1jSDK.getMonetizationNetwork("advertiserId", str2);
                    aFh1jSDK.getMonetizationNetwork("advertiserIdEnabled", String.valueOf(aFh1pSDK.getCurrencyIso4217Code));
                    aFh1jSDK.getMonetizationNetwork("isGaidWithGps", String.valueOf(aFh1pSDK.getMediationNetwork));
                }
            }
        }
        AFh1pSDK aFh1pSDK2 = this.areAllFieldsValid.AFAdRevenueData.component2;
        if (aFh1pSDK2 != null) {
            i = (w + 45) % 128;
            zAreEqual = Intrinsics.areEqual(aFh1pSDK2.component3, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        aFh1jSDK.getMonetizationNetwork("GAID_retry", String.valueOf(zAreEqual));
        if (!CollectionsKt.listOf((Object[]) new AFe1mSDK[]{AFe1mSDK.CONVERSION, AFe1mSDK.LAUNCH}).contains(aFh1jSDK.getCurrencyIso4217Code()) || (aFd1aSDK = this.toString.component4) == null) {
            return;
        }
        int i3 = w + 7;
        i = i3 % 128;
        if (i3 % 2 != 0) {
            Map<String, Object> monetizationNetwork3 = AFa1uSDK.getMonetizationNetwork(aFh1jSDK.getCurrencyIso4217Code);
            Intrinsics.checkNotNullExpressionValue(monetizationNetwork3, "");
            monetizationNetwork3.put("fetchAdIdLatency", Long.valueOf(aFd1aSDK.getRevenue));
            int i4 = i + 33;
            w = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 92 / 0;
                return;
            }
            return;
        }
        Map<String, Object> monetizationNetwork4 = AFa1uSDK.getMonetizationNetwork(aFh1jSDK.getCurrencyIso4217Code);
        Intrinsics.checkNotNullExpressionValue(monetizationNetwork4, "");
        monetizationNetwork4.put("fetchAdIdLatency", Long.valueOf(aFd1aSDK.getRevenue));
        throw null;
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getMediationNetwork(@NotNull AFh1jSDK aFh1jSDK) {
        w = (i + 55) % 128;
        Intrinsics.checkNotNullParameter(aFh1jSDK, "");
        Map<String, Object> map = aFh1jSDK.getCurrencyIso4217Code;
        Intrinsics.checkNotNullExpressionValue(map, "");
        AFAdRevenueData(map);
        Map<String, Object> map2 = aFh1jSDK.getCurrencyIso4217Code;
        Intrinsics.checkNotNullExpressionValue(map2, "");
        getCurrencyIso4217Code(map2, aFh1jSDK.component1);
        Map<String, Object> map3 = aFh1jSDK.getCurrencyIso4217Code;
        Intrinsics.checkNotNullExpressionValue(map3, "");
        AFAdRevenueData(map3, aFh1jSDK.component1);
        Map<String, Object> map4 = aFh1jSDK.getCurrencyIso4217Code;
        Intrinsics.checkNotNullExpressionValue(map4, "");
        registerClient(map4);
        Map<String, Object> map5 = aFh1jSDK.getCurrencyIso4217Code;
        Intrinsics.checkNotNullExpressionValue(map5, "");
        afDebugLog(map5);
        Map<String, Object> map6 = aFh1jSDK.getCurrencyIso4217Code;
        Intrinsics.checkNotNullExpressionValue(map6, "");
        AFe1mSDK currencyIso4217Code = aFh1jSDK.getCurrencyIso4217Code();
        Intrinsics.checkNotNullExpressionValue(currencyIso4217Code, "");
        getMediationNetwork(new Object[]{this, map6, currencyIso4217Code}, -1926240735, 1926240745, System.identityHashCode(this));
        int i2 = i + 119;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @SuppressLint({"HardwareIds"})
    private final String component1() {
        return (String) getMediationNetwork(new Object[]{this}, 969328908, -969328900, System.identityHashCode(this));
    }

    private static void areAllFieldsValid(@NotNull Map<String, Object> map) throws UnsupportedEncodingException {
        w = (i + 59) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        Object[] objArr = new Object[1];
        a(null, "\u008f\u0089\u0087\u0083\u008e", null, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + TransportMediator.KEYCODE_MEDIA_PLAY, objArr);
        map.put(((String) objArr[0]).intern(), Build.BRAND);
        map.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, Build.DEVICE);
        map.put("product", Build.PRODUCT);
        map.put(ServerProtocol.DIALOG_PARAM_SDK_VERSION, String.valueOf(Build.VERSION.SDK_INT));
        map.put(DeviceRequestsHelper.DEVICE_INFO_MODEL, Build.MODEL);
        map.put("deviceType", Build.TYPE);
        w = (i + 21) % 128;
    }

    private final void component4(Map<String, Object> map) {
        getMediationNetwork(new Object[]{this, map}, -217749996, 217750002, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getRevenue(@NotNull AFh1jSDK aFh1jSDK) {
        int i2 = i + 89;
        w = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(aFh1jSDK, "");
            Map<String, Object> map = aFh1jSDK.getCurrencyIso4217Code;
            Intrinsics.checkNotNullExpressionValue(map, "");
            map.put("open_referrer", aFh1jSDK.getMediationNetwork);
            String str = aFh1jSDK.component2;
            if (str == null || StringsKt.VchQeUkSMEJQcrgmWbIWntT(str)) {
                return;
            }
            int i3 = i + 41;
            w = i3 % 128;
            if (i3 % 2 == 0) {
                map.put("af_web_referrer", aFh1jSDK.component2);
                return;
            } else {
                map.put("af_web_referrer", aFh1jSDK.component2);
                throw null;
            }
        }
        Intrinsics.checkNotNullParameter(aFh1jSDK, "");
        Map<String, Object> map2 = aFh1jSDK.getCurrencyIso4217Code;
        Intrinsics.checkNotNullExpressionValue(map2, "");
        map2.put("open_referrer", aFh1jSDK.getMediationNetwork);
        throw null;
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getCurrencyIso4217Code(@NotNull AFh1jSDK aFh1jSDK) throws UnsupportedEncodingException {
        i = (w + 1) % 128;
        Intrinsics.checkNotNullParameter(aFh1jSDK, "");
        Map<String, Object> map = aFh1jSDK.getCurrencyIso4217Code;
        Intrinsics.checkNotNullExpressionValue(map, "");
        getCurrencyIso4217Code(map, aFh1jSDK.getMediationNetwork());
        areAllFieldsValid(map);
        getMediationNetwork(new Object[]{map}, -43428876, 43428885, (int) System.currentTimeMillis());
        getRevenue(map);
        getMediationNetwork(new Object[]{this, map, this.toString.AFAdRevenueData}, -361587280, 361587287, System.identityHashCode(this));
        i(map);
        map.put("cell", MapsKt.mapOf(TuplesKt.to("mcc", Integer.valueOf(this.getMediationNetwork.getResources().getConfiguration().mcc)), TuplesKt.to("mnc", Integer.valueOf(this.getMediationNetwork.getResources().getConfiguration().mnc))));
        map.put("sig", (String) getMediationNetwork(new Object[]{this}, -1875348758, 1875348758, System.identityHashCode(this)));
        map.put("last_boot_time", Long.valueOf(areAllFieldsValid()));
        map.put("disk", (String) getMediationNetwork(new Object[0], -879088668, 879088672, (int) System.currentTimeMillis()));
        i = (w + 85) % 128;
    }

    private void component3(@NotNull Map<String, Object> map) {
        getMediationNetwork(new Object[]{this, map}, 1978462197, -1978462194, System.identityHashCode(this));
    }

    @NotNull
    private static String component3() {
        return (String) getMediationNetwork(new Object[0], -879088668, 879088672, (int) System.currentTimeMillis());
    }

    private static /* synthetic */ Object getMediationNetwork(Object[] objArr) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        long blockSizeLong = statFs.getBlockSizeLong();
        long availableBlocksLong = statFs.getAvailableBlocksLong() * blockSizeLong;
        long blockCountLong = statFs.getBlockCountLong() * blockSizeLong;
        double dPow = Math.pow(2.0d, 20.0d);
        String str = ((long) (availableBlocksLong / dPow)) + "/" + ((long) (blockCountLong / dPow));
        int i2 = w + 117;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            return str;
        }
        throw null;
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getMonetizationNetwork(@NotNull Map<String, Object> map) {
        Object objGqAfB3RmclakAxSTU3u3yxtna5h6;
        i = (w + 27) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        String str = this.toString.getMediationNetwork;
        if (str != null) {
            int i2 = i + 25;
            w = i2 % 128;
            if (i2 % 2 == 0) {
                if (map.get("af_deeplink") != null) {
                    AFLogger.afDebugLog("Skip 'af' payload as deeplink was found by path");
                } else {
                    try {
                        u8YLAEbZmgCIlM u8ylaebzmgcilm = rpEbY1O6Mci.cI6eXgojI3ZT6ZT0K2Zvm;
                        JSONObject jSONObject = new JSONObject(str);
                        jSONObject.put("isPush", "true");
                        map.put("af_deeplink", jSONObject.toString());
                        objGqAfB3RmclakAxSTU3u3yxtna5h6 = Unit.bOsh5AT0NCg9W7;
                    } catch (Throwable th) {
                        u8YLAEbZmgCIlM u8ylaebzmgcilm2 = rpEbY1O6Mci.cI6eXgojI3ZT6ZT0K2Zvm;
                        objGqAfB3RmclakAxSTU3u3yxtna5h6 = jmXNLOQrjt9YIjqLV7qIjFKvbNuIy.GqAfB3RmclakAxSTU3u3yxtna5h6(th);
                    }
                    Throwable thBOsh5AT0NCg9W7 = rpEbY1O6Mci.bOsh5AT0NCg9W7(objGqAfB3RmclakAxSTU3u3yxtna5h6);
                    if (thBOsh5AT0NCg9W7 != null) {
                        i = (w + 123) % 128;
                        AFh1ySDK.e$default(AFLogger.INSTANCE, AFg1cSDK.GENERAL, "Exception while trying to create JSONObject from pushPayload", thBOsh5AT0NCg9W7, false, false, false, false, 120, null);
                    }
                }
            } else {
                map.get("af_deeplink");
                throw null;
            }
        }
        this.toString.getMediationNetwork = null;
        w = (i + 53) % 128;
    }

    private static /* synthetic */ Object getRevenue(Object[] objArr) {
        AFg1qSDK aFg1qSDK = (AFg1qSDK) objArr[0];
        Map map = (Map) objArr[1];
        int i2 = i + 77;
        w = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(map, "");
            String string = aFg1qSDK.getMonetizationNetwork().getString(AppsFlyerProperties.ONELINK_ID);
            String string2 = aFg1qSDK.getMonetizationNetwork().getString(AppsFlyerProperties.ONELINK_VERSION);
            if (string != null) {
                map.put("onelink_id", string);
            }
            if (string2 != null) {
                map.put("onelink_ver", string2);
                w = (i + 121) % 128;
            }
            return null;
        }
        Intrinsics.checkNotNullParameter(map, "");
        aFg1qSDK.getMonetizationNetwork().getString(AppsFlyerProperties.ONELINK_ID);
        aFg1qSDK.getMonetizationNetwork().getString(AppsFlyerProperties.ONELINK_VERSION);
        throw null;
    }

    private static List<AFe1mSDK> copydefault() {
        w = (i + 103) % 128;
        List<AFe1mSDK> listListOf = CollectionsKt.listOf((Object[]) new AFe1mSDK[]{AFe1mSDK.CONVERSION, AFe1mSDK.LAUNCH, AFe1mSDK.INAPP, AFe1mSDK.MANUAL_PURCHASE_VALIDATION, AFe1mSDK.ARS_VALIDATE, AFe1mSDK.PURCHASE_VALIDATE, AFe1mSDK.ADREVENUE});
        w = (i + 67) % 128;
        return listListOf;
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getMediationNetwork(@NotNull Map<String, Object> map) {
        i = (w + 77) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        String revenue = AFb1jSDK.getRevenue(this.areAllFieldsValid.getMonetizationNetwork);
        if (revenue != null) {
            map.put("uid", revenue);
            boolean mediationNetwork = this.areAllFieldsValid.getMonetizationNetwork.getMediationNetwork("CUSTOM_INSTALL_ID_APPLIED", false);
            Intrinsics.checkNotNullExpressionValue(Boolean.valueOf(mediationNetwork), "");
            if (mediationNetwork) {
                map.put("custom_install_id", Boolean.TRUE);
                return;
            }
            return;
        }
        int i2 = w + 93;
        i = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getCurrencyIso4217Code(@NotNull Map<String, Object> map) {
        String[] strArr;
        w = (i + 15) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        String string = getMonetizationNetwork().getString(AppsFlyerProperties.APP_ID);
        if (string != null) {
            i = (w + 53) % 128;
            map.put(AppsFlyerProperties.APP_ID, string);
        }
        String string2 = getMonetizationNetwork().getString(AppsFlyerProperties.CURRENCY_CODE);
        if (string2 != null) {
            if (string2.length() != 3) {
                StringBuilder sb = new StringBuilder("WARNING: currency code should be 3 characters!!! '");
                sb.append(string2);
                sb.append("' is not a legal value.");
                String string3 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "");
                AFLogger.afWarnLog(string3);
                w = (i + 87) % 128;
            }
            map.put("currency", string2);
        }
        String string4 = getMonetizationNetwork().getString(AppsFlyerProperties.IS_UPDATE);
        if (string4 != null) {
            map.put("isUpdate", string4);
        }
        String string5 = getMonetizationNetwork().getString(AppsFlyerProperties.ADDITIONAL_CUSTOM_DATA);
        if (string5 != null) {
            int i2 = w + 123;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                map.put("customData", string5);
            } else {
                map.put("customData", string5);
                throw null;
            }
        }
        String string6 = getMonetizationNetwork().getString(AppsFlyerProperties.APP_USER_ID);
        if (string6 != null) {
            map.put("appUserId", string6);
        }
        String string7 = getMonetizationNetwork().getString(AppsFlyerProperties.USER_EMAILS);
        if (string7 != null) {
            i = (w + 39) % 128;
            map.put("user_emails", string7);
        }
        AFb1uSDK aFb1uSDK = this.toString.getRevenue;
        if (aFb1uSDK == null || (strArr = aFb1uSDK.getMediationNetwork) == null) {
            return;
        }
        int i3 = i + 19;
        w = i3 % 128;
        if (i3 % 2 == 0) {
            map.put("sharing_filter", strArr);
        } else {
            map.put("sharing_filter", strArr);
            throw null;
        }
    }

    private final String getRevenue(String str) {
        int i2;
        if (!getMonetizationNetwork().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID, false) || (str != null && str.length() != 0)) {
            if (str != null) {
                i2 = i + 85;
                w = i2 % 128;
                return str;
            }
            return null;
        }
        int i3 = w + 39;
        i = i3 % 128;
        if (i3 % 2 == 0) {
            copy();
            throw null;
        }
        if (copy()) {
            str = (String) getMediationNetwork(new Object[]{this}, 969328908, -969328900, System.identityHashCode(this));
            i2 = i + 55;
            w = i2 % 128;
            return str;
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static String getMediationNetwork(String str) {
        w = (i + 95) % 128;
        try {
            Object objInvoke = eduxx7.getMethod(eduxx7.cHPSv1("android.os.SystemProperties"), "get", String.class).invoke(null, str);
            Intrinsics.checkNotNull(objInvoke, "");
            String str2 = (String) objInvoke;
            int i2 = w + 69;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                return str2;
            }
            throw null;
        } catch (Throwable th) {
            AFLogger.afErrorLog(th.getMessage(), th);
            return null;
        }
    }

    private String getRevenue() {
        return (String) getMediationNetwork(new Object[]{this}, -1875348758, 1875348758, System.identityHashCode(this));
    }

    private static /* synthetic */ Object getMonetizationNetwork(Object[] objArr) throws JSONException {
        AFg1qSDK aFg1qSDK = (AFg1qSDK) objArr[0];
        Map map = (Map) objArr[1];
        String str = (String) objArr[2];
        i = (w + 81) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(str, "");
        try {
            String monetizationNetwork = aFg1qSDK.component1.getMonetizationNetwork("prev_event_name", null);
            if (monetizationNetwork != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("prev_event_timestamp", aFg1qSDK.component1.getCurrencyIso4217Code("prev_event_timestamp", -1L));
                jSONObject.put("prev_event_name", monetizationNetwork);
                map.put("prev_event", jSONObject);
            }
            aFg1qSDK.component1.AFAdRevenueData("prev_event_name", str);
            aFg1qSDK.component1.getRevenue("prev_event_timestamp", System.currentTimeMillis());
            int i2 = i + 59;
            w = i2 % 128;
            if (i2 % 2 == 0) {
                return null;
            }
            throw null;
        } catch (Exception e) {
            AFLogger.afErrorLog("Error while processing previous event.", e);
            return null;
        }
    }

    private void getMediationNetwork(@NotNull Map<String, Object> map, @NotNull String str) {
        getMediationNetwork(new Object[]{this, map, str}, 1127076864, -1127076862, System.identityHashCode(this));
    }

    private void AFAdRevenueData(@NotNull Map<String, Object> map, boolean z) {
        w = (i + 53) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        map.put("platformextension", this.getRevenue);
        if (z) {
            map.put("platform_extension_v2", this.getCurrencyIso4217Code.AFAdRevenueData());
            w = (i + 125) % 128;
        }
    }

    private String AFAdRevenueData(int i2) {
        String monetizationNetwork;
        w = (i + 53) % 128;
        String string = getMonetizationNetwork().getString("preInstallName");
        if (string != null) {
            int i3 = w + 15;
            i = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 12 / 0;
            }
            return string;
        }
        if (this.component1.getRevenue("preInstallName")) {
            monetizationNetwork = this.component1.getMonetizationNetwork("preInstallName", null);
        } else {
            if (i2 <= 1) {
                int i5 = i + 99;
                w = i5 % 128;
                if (i5 % 2 == 0) {
                    String strEquals = equals();
                    if (strEquals == null) {
                        int i6 = w + 19;
                        i = i6 % 128;
                        if (i6 % 2 != 0) {
                            strEquals = getCurrencyIso4217Code("AF_PRE_INSTALL_NAME");
                        } else {
                            getCurrencyIso4217Code("AF_PRE_INSTALL_NAME");
                            throw null;
                        }
                    }
                    string = strEquals;
                } else {
                    equals();
                    throw null;
                }
            }
            if (string != null) {
                this.component1.AFAdRevenueData("preInstallName", string);
            }
            monetizationNetwork = string;
        }
        if (monetizationNetwork != null) {
            i = (w + 73) % 128;
            getMonetizationNetwork().set("preInstallName", monetizationNetwork);
        }
        return monetizationNetwork;
    }

    private String getMonetizationNetwork(int i2) {
        boolean z;
        int i3 = w + 57;
        i = i3 % 128;
        String strComponent2 = null;
        if (i3 % 2 == 0) {
            this.component1.getRevenue("INSTALL_STORE");
            throw null;
        }
        if (this.component1.getRevenue("INSTALL_STORE")) {
            return this.component1.getMonetizationNetwork("INSTALL_STORE", null);
        }
        if (i2 <= 1) {
            z = true;
        } else {
            i = (w + 117) % 128;
            z = false;
        }
        if (!z) {
            w = (i + 23) % 128;
        } else {
            strComponent2 = component2();
        }
        this.component1.AFAdRevenueData("INSTALL_STORE", strComponent2);
        return strComponent2;
    }

    private static void getMonetizationNetwork(@NotNull Map<String, Object> map, String str) {
        i = (w + 43) % 128;
        Intrinsics.checkNotNullParameter(map, "");
        if (str != null) {
            i = (w + 77) % 128;
            map.put("phone", str);
            w = (i + 1) % 128;
        }
    }

    private void AFAdRevenueData(@NotNull Map<String, Object> map, String str) {
        boolean z;
        int i2 = w + 101;
        i = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            if (str != null && str.length() != 0) {
                int i3 = i + 17;
                w = i3 % 128;
                if (i3 % 2 == 0) {
                    map.put("referrer", str);
                    w = (i + 67) % 128;
                } else {
                    map.put("referrer", str);
                    throw null;
                }
            }
            String monetizationNetwork = this.component1.getMonetizationNetwork("extraReferrers", null);
            if (monetizationNetwork != null) {
                map.put("extraReferrers", monetizationNetwork);
            }
            String referrer = getMonetizationNetwork().getReferrer(this.component1);
            if (referrer == null || referrer.length() == 0) {
                w = (i + 17) % 128;
                z = true;
            } else {
                z = false;
            }
            if (!(!z)) {
                return;
            }
            int i4 = w + 67;
            i = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 10 / 0;
                if (map.get("referrer") != null) {
                    return;
                }
            } else if (map.get("referrer") != null) {
                return;
            }
            map.put("referrer", referrer);
            return;
        }
        Intrinsics.checkNotNullParameter(map, "");
        throw null;
    }

    private static /* synthetic */ Object getCurrencyIso4217Code(Object[] objArr) throws NoSuchAlgorithmException {
        AFg1qSDK aFg1qSDK = (AFg1qSDK) objArr[0];
        i = (w + 55) % 128;
        String strN_ = AFj1iSDK.N_(aFg1qSDK.getMediationNetwork.getApplicationContext().getPackageManager(), aFg1qSDK.getMediationNetwork.getApplicationContext().getPackageName());
        int i2 = i + 121;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 27 / 0;
        }
        return strN_;
    }

    private static boolean getMonetizationNetwork(File file) {
        w = (i + 93) % 128;
        if (file == null || (!file.exists())) {
            return true;
        }
        i = (w + 39) % 128;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x005e -> B:43:0x0081). Please report as a decompilation issue!!! */
    private static String getMonetizationNetwork(File file, String str) {
        InputStreamReader inputStreamReader;
        int i2 = w;
        int i3 = i2 + 87;
        i = i3 % 128;
        ?? r2 = i3 % 2;
        if (r2 != 0) {
            try {
                try {
                    if (file == null) {
                        int i4 = i2 + 39;
                        i = i4 % 128;
                        if (i4 % 2 == 0) {
                            int i5 = 58 / 0;
                        }
                        return null;
                    }
                    try {
                        Properties properties = new Properties();
                        inputStreamReader = new InputStreamReader(new FileInputStream(file), Charset.defaultCharset());
                        try {
                            properties.load(inputStreamReader);
                            AFLogger.afInfoLog("Found PreInstall property!");
                            String property = properties.getProperty(str);
                            try {
                                inputStreamReader.close();
                            } catch (Throwable th) {
                                AFLogger.afErrorLog(th.getMessage(), th);
                            }
                            return property;
                        } catch (FileNotFoundException unused) {
                            AFLogger.afDebugLog("PreInstall file wasn't found: " + file.getAbsolutePath());
                            r2 = inputStreamReader;
                            if (inputStreamReader != null) {
                                inputStreamReader.close();
                                r2 = inputStreamReader;
                            }
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            AFLogger.afErrorLog(th.getMessage(), th);
                            r2 = inputStreamReader;
                            if (inputStreamReader != null) {
                                inputStreamReader.close();
                                r2 = inputStreamReader;
                            }
                            return null;
                        }
                    } catch (FileNotFoundException unused2) {
                        inputStreamReader = null;
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamReader = null;
                    }
                } catch (Throwable th4) {
                    AFLogger.afErrorLog(th4.getMessage(), th4);
                    r2 = r2;
                }
            } catch (Throwable th5) {
                if (r2 != 0) {
                    try {
                        r2.close();
                    } catch (Throwable th6) {
                        AFLogger.afErrorLog(th6.getMessage(), th6);
                    }
                }
                throw th5;
            }
        } else {
            throw null;
        }
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final long getCurrencyIso4217Code() {
        w = (i + 7) % 128;
        long jCurrentTimeMillis = System.currentTimeMillis();
        i = (w + LocationRequest.PRIORITY_NO_POWER) % 128;
        return jCurrentTimeMillis;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void getCurrencyIso4217Code(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.Object> r7, boolean r8) {
        /*
            r6 = this;
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "ro.product.cpu.abi"
            java.lang.String r1 = getMediationNetwork(r1)
            java.lang.String r2 = "cpu_abi"
            r0.put(r2, r1)
            java.lang.String r1 = "ro.product.cpu.abi2"
            java.lang.String r1 = getMediationNetwork(r1)
            java.lang.String r2 = "cpu_abi2"
            r0.put(r2, r1)
            java.lang.String r1 = "os.arch"
            java.lang.String r1 = getMediationNetwork(r1)
            java.lang.String r2 = "arch"
            r0.put(r2, r1)
            java.lang.String r1 = "ro.build.display.id"
            java.lang.String r1 = getMediationNetwork(r1)
            java.lang.String r2 = "build_display_id"
            r0.put(r2, r1)
            if (r8 == 0) goto L9a
            int r8 = com.appsflyer.internal.AFg1qSDK.w
            int r8 = r8 + 41
            int r1 = r8 % 128
            com.appsflyer.internal.AFg1qSDK.i = r1
            r1 = 2
            int r8 = r8 % r1
            java.lang.String r2 = "appsFlyerCount"
            r3 = 217750002(0xcfa99f2, float:3.8611251E-31)
            r4 = -217749996(0xfffffffff3056614, float:-1.0568937E31)
            if (r8 != 0) goto L64
            java.lang.Object[] r8 = new java.lang.Object[]{r6, r0}
            int r5 = java.lang.System.identityHashCode(r6)
            getMediationNetwork(r8, r4, r3, r5)
            com.appsflyer.internal.AFc1pSDK r8 = r6.areAllFieldsValid
            com.appsflyer.internal.AFc1oSDK r8 = r8.getMonetizationNetwork
            r3 = 1
            int r8 = r8.getMediationNetwork(r2, r3)
            r2 = 5
            if (r8 > r2) goto L9a
            goto L7a
        L64:
            java.lang.Object[] r8 = new java.lang.Object[]{r6, r0}
            int r5 = java.lang.System.identityHashCode(r6)
            getMediationNetwork(r8, r4, r3, r5)
            com.appsflyer.internal.AFc1pSDK r8 = r6.areAllFieldsValid
            com.appsflyer.internal.AFc1oSDK r8 = r8.getMonetizationNetwork
            r3 = 0
            int r8 = r8.getMediationNetwork(r2, r3)
            if (r8 > r1) goto L9a
        L7a:
            int r8 = com.appsflyer.internal.AFg1qSDK.i
            int r8 = r8 + 85
            int r2 = r8 % 128
            com.appsflyer.internal.AFg1qSDK.w = r2
            int r8 = r8 % r1
            if (r8 != 0) goto L8f
            com.appsflyer.internal.AFj1pSDK r8 = r6.getMonetizationNetwork
            java.util.Map r8 = r8.AFAdRevenueData()
            r0.putAll(r8)
            goto L9a
        L8f:
            com.appsflyer.internal.AFj1pSDK r7 = r6.getMonetizationNetwork
            java.util.Map r7 = r7.AFAdRevenueData()
            r0.putAll(r7)
            r7 = 0
            throw r7
        L9a:
            com.appsflyer.internal.AFg1vSDK r8 = r6.component2
            android.content.Context r1 = r6.getMediationNetwork
            java.util.Map r8 = r8.getMediationNetwork(r1)
            java.lang.String r1 = "dim"
            r0.put(r1, r8)
            java.lang.String r8 = "deviceData"
            r7.put(r8, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFg1qSDK.getCurrencyIso4217Code(java.util.Map, boolean):void");
    }

    private static /* synthetic */ Object AFAdRevenueData(Object[] objArr) {
        AFg1qSDK aFg1qSDK = (AFg1qSDK) objArr[0];
        Map map = (Map) objArr[1];
        int i2 = i + 119;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(map, "");
            map.putAll(aFg1qSDK.hashCode.getCurrencyIso4217Code());
            int i3 = 68 / 0;
        } else {
            Intrinsics.checkNotNullParameter(map, "");
            map.putAll(aFg1qSDK.hashCode.getCurrencyIso4217Code());
        }
        int i4 = i + 53;
        w = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 1 / 0;
        }
        return null;
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getMonetizationNetwork(@NotNull Map<String, Object> map, @NotNull AFe1mSDK aFe1mSDK) {
        getMediationNetwork(new Object[]{this, map, aFe1mSDK}, -1926240735, 1926240745, System.identityHashCode(this));
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    public final void getCurrencyIso4217Code(@NotNull Map<String, Object> map, int i2, int i3) {
        Intrinsics.checkNotNullParameter(map, "");
        map.put("counter", String.valueOf(i2));
        map.put("iaecounter", String.valueOf(i3));
        boolean z = true;
        if (!component4()) {
            i = (w + 115) % 128;
        } else {
            w = (i + 61) % 128;
            z = false;
        }
        map.put("isFirstCall", String.valueOf(z));
        i = (w + 37) % 128;
    }

    private void AFAdRevenueData(@NotNull Map<String, Object> map, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(map, "");
        String strAreAllFieldsValid = this.areAllFieldsValid.areAllFieldsValid();
        String strAFAdRevenueData = AFAdRevenueData(this.component1, strAreAllFieldsValid);
        boolean z2 = false;
        if (strAFAdRevenueData == null || Intrinsics.areEqual(strAFAdRevenueData, strAreAllFieldsValid)) {
            z = false;
        } else {
            i = (w + 17) % 128;
            z = true;
        }
        if (strAFAdRevenueData == null) {
            int i3 = i + 79;
            w = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (strAreAllFieldsValid != null) {
                z2 = true;
            }
        }
        if (z || z2) {
            map.put("af_latestchannel", strAreAllFieldsValid);
        }
        String monetizationNetwork = getMonetizationNetwork(i2);
        if (monetizationNetwork != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "");
            Object lowerCase = monetizationNetwork.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            map.put("af_installstore", lowerCase);
        }
        String strAFAdRevenueData2 = AFAdRevenueData(i2);
        if (strAFAdRevenueData2 != null) {
            int i4 = i + 11;
            w = i4 % 128;
            if (i4 % 2 == 0) {
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "");
                Object lowerCase2 = strAFAdRevenueData2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "");
                map.put("af_preinstall_name", lowerCase2);
            } else {
                Locale locale3 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale3, "");
                Object lowerCase3 = strAFAdRevenueData2.toLowerCase(locale3);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "");
                map.put("af_preinstall_name", lowerCase3);
                throw null;
            }
        } else {
            i = (w + 77) % 128;
        }
        String strComponent2 = component2();
        if (strComponent2 != null) {
            Locale locale4 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale4, "");
            Object lowerCase4 = strComponent2.toLowerCase(locale4);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "");
            map.put("af_currentstore", lowerCase4);
        }
    }

    @NotNull
    private String getCurrencyIso4217Code(@NotNull SimpleDateFormat simpleDateFormat, int i2) {
        Intrinsics.checkNotNullParameter(simpleDateFormat, "");
        String monetizationNetwork = this.component1.getMonetizationNetwork("appsFlyerFirstInstall", null);
        if (monetizationNetwork == null) {
            int i3 = i + 125;
            w = i3 % 128;
            if (i3 % 2 == 0 ? i2 > 1 : i2 > 0) {
                monetizationNetwork = "";
            } else {
                AFLogger.afDebugLog("AppsFlyer: first launch detected");
                String str = simpleDateFormat.format(new Date());
                w = (i + 121) % 128;
                monetizationNetwork = str;
            }
            this.component1.AFAdRevenueData("appsFlyerFirstInstall", monetizationNetwork);
            i = (w + 59) % 128;
        }
        AFh1ySDK.i$default(AFLogger.INSTANCE, AFg1cSDK.GENERAL, GwHwB5T50IfgSza8.NvKEmNvvoxd5feWOBJrd("AppsFlyer: first launch date: ", monetizationNetwork), false, 4, null);
        Intrinsics.checkNotNullExpressionValue(monetizationNetwork, "");
        return monetizationNetwork;
    }

    private static String AFAdRevenueData(AFc1oSDK aFc1oSDK, String str) {
        w = (i + 77) % 128;
        String monetizationNetwork = aFc1oSDK.getMonetizationNetwork("CACHED_CHANNEL", null);
        if (monetizationNetwork != null) {
            i = (w + 27) % 128;
            return monetizationNetwork;
        }
        aFc1oSDK.AFAdRevenueData("CACHED_CHANNEL", str);
        return str;
    }

    private static File AFAdRevenueData(String str) {
        if (str != null) {
            try {
                if (StringsKt.mnqiWayhs1d3no1sbTsDY9XqyMa(str).toString().length() > 0) {
                    return new File(StringsKt.mnqiWayhs1d3no1sbTsDY9XqyMa(str).toString());
                }
                i = (w + 3) % 128;
            } catch (Throwable th) {
                AFLogger.afErrorLog(th.getMessage(), th);
            }
        }
        w = (i + 5) % 128;
        return null;
    }

    private void getCurrencyIso4217Code(@NotNull AFh1jSDK aFh1jSDK, String str, String str2, AFb1rSDK aFb1rSDK) {
        i = (w + 53) % 128;
        Intrinsics.checkNotNullParameter(aFh1jSDK, "");
        Map<String, Object> map = aFh1jSDK.getCurrencyIso4217Code;
        if (aFh1jSDK.getCurrencyIso4217Code() == AFe1mSDK.CONVERSION) {
            i = (w + 13) % 128;
            Intrinsics.checkNotNullExpressionValue(map, "");
            equals(map);
            copy(map);
            toString(map);
            AFa1zSDK.getMonetizationNetwork(this.equals, this.areAllFieldsValid);
            i = (w + 3) % 128;
        }
        Intrinsics.checkNotNullExpressionValue(map, "");
        copydefault(map);
        getMediationNetwork(new Object[]{this, map}, 1978462197, -1978462194, System.identityHashCode(this));
        getMediationNetwork(new Object[]{this, map}, -2029029470, 2029029475, System.identityHashCode(this));
        getMonetizationNetwork(map, str2);
        AFAdRevenueData(map, str);
        AFInAppEventParameterName(map);
        if (aFb1rSDK != null) {
            int i2 = i + 9;
            w = i2 % 128;
            if (i2 % 2 == 0) {
                aFb1rSDK.getMonetizationNetwork(map);
            } else {
                aFb1rSDK.getMonetizationNetwork(map);
                int i3 = 18 / 0;
            }
        }
    }

    private static void AFAdRevenueData(@NotNull Map<String, Object> map, @NotNull AFh1jSDK aFh1jSDK) {
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(aFh1jSDK, "");
        String str = aFh1jSDK.component4;
        if (str != null) {
            map.put("eventName", str);
            Map map2 = aFh1jSDK.AFAdRevenueData;
            if (map2 == null) {
                map2 = new HashMap();
            }
            map.put("eventValue", new JSONObject(map2).toString());
        }
    }

    @Override // com.appsflyer.internal.AFg1rSDK
    @NotNull
    public final Long AFAdRevenueData() {
        return (Long) getMediationNetwork(new Object[]{this}, -1521351773, 1521351785, System.identityHashCode(this));
    }

    private final String getCurrencyIso4217Code(String str) {
        w = (i + 63) % 128;
        String monetizationNetwork = this.areAllFieldsValid.getMonetizationNetwork(str);
        int i2 = i + 3;
        w = i2 % 128;
        if (i2 % 2 == 0) {
            return monetizationNetwork;
        }
        throw null;
    }

    private void getCurrencyIso4217Code(@NotNull Map<String, Object> map, String str) {
        getMediationNetwork(new Object[]{this, map, str}, -361587280, 361587287, System.identityHashCode(this));
    }
}