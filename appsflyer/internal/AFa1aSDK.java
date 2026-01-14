package com.appsflyer.internal;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFb1zSDK;
import com.facebook.FacebookSdk;
import com.facebook.applinks.AppLinkData;
import com.facebook.share.internal.ShareConstants;
import fZRmU2.wLZws7.eduxx7;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class AFa1aSDK implements AFa1bSDK {

    @NotNull
    private final AFc1gSDK AFAdRevenueData;
    private boolean getMonetizationNetwork;
    Map<String, Object> getRevenue;

    public static final class AFa1uSDK implements AFb1zSDK.AFa1uSDK {
        private /* synthetic */ long getCurrencyIso4217Code;

        public AFa1uSDK(long j) {
            this.getCurrencyIso4217Code = j;
        }

        @Override // com.appsflyer.internal.AFb1zSDK.AFa1uSDK
        public final void AFAdRevenueData(String str) {
            Map<String, Object> map = AFa1aSDK.this.getRevenue;
            if (map != null) {
                map.put("error", str);
            }
        }

        @Override // com.appsflyer.internal.AFb1zSDK.AFa1uSDK
        public final void getMediationNetwork(String str, String str2, String str3) {
            Map<String, Object> map;
            if (str != null) {
                AFLogger.afInfoLog("Facebook Deferred AppLink data received: ".concat(str));
                Map<String, Object> map2 = AFa1aSDK.this.getRevenue;
                if (map2 != null) {
                    map2.put("link", str);
                }
                if (str2 != null && (map = AFa1aSDK.this.getRevenue) != null) {
                    map.put("target_url", str2);
                }
                if (str3 != null) {
                    AFa1aSDK aFa1aSDK = AFa1aSDK.this;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put(ShareConstants.PROMO_CODE, str3);
                    linkedHashMap.put(ShareConstants.DEEPLINK_CONTEXT, linkedHashMap2);
                    Map<String, Object> map3 = aFa1aSDK.getRevenue;
                    if (map3 != null) {
                        map3.put("extras", linkedHashMap);
                    }
                }
            } else {
                Map<String, Object> map4 = AFa1aSDK.this.getRevenue;
                if (map4 != null) {
                    map4.put("link", "");
                }
            }
            String strValueOf = String.valueOf(System.currentTimeMillis() - this.getCurrencyIso4217Code);
            Map<String, Object> map5 = AFa1aSDK.this.getRevenue;
            if (map5 != null) {
                map5.put("ttr", strValueOf);
            }
        }
    }

    public AFa1aSDK(@NotNull AFc1gSDK aFc1gSDK) {
        Intrinsics.checkNotNullParameter(aFc1gSDK, "");
        this.AFAdRevenueData = aFc1gSDK;
    }

    @Override // com.appsflyer.internal.AFa1bSDK
    public final Map<String, Object> getCurrencyIso4217Code() {
        return this.getRevenue;
    }

    @Override // com.appsflyer.internal.AFa1bSDK
    public final void getMediationNetwork() throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Context context;
        if (getMonetizationNetwork() && (context = this.AFAdRevenueData.getRevenue) != null) {
            this.getRevenue = new LinkedHashMap();
            AFa1uSDK aFa1uSDK = new AFa1uSDK(System.currentTimeMillis());
            try {
                FacebookSdk facebookSdk = FacebookSdk.INSTANCE;
                eduxx7.getMethod(FacebookSdk.class, "sdkInitialize", Context.class).invoke(null, context);
                Method method = eduxx7.getMethod(AppLinkData.class, "fetchDeferredAppLinkData", Context.class, String.class, AppLinkData.CompletionHandler.class);
                Object objNewProxyInstance = Proxy.newProxyInstance(AppLinkData.CompletionHandler.class.getClassLoader(), new Class[]{AppLinkData.CompletionHandler.class}, new InvocationHandler() { // from class: com.appsflyer.internal.AFb1zSDK.1
                    private /* synthetic */ AFa1uSDK getMonetizationNetwork;
                    private /* synthetic */ Class getRevenue;

                    public AnonymousClass1(Class cls, AFa1uSDK aFa1uSDK2) {
                        cls = cls;
                        aFa1uSDK = aFa1uSDK2;
                    }

                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method2, Object[] objArr) {
                        String string;
                        String string2;
                        String string3;
                        Bundle bundle;
                        if (!method2.getName().equals("onDeferredAppLinkDataFetched")) {
                            AFa1uSDK aFa1uSDK2 = aFa1uSDK;
                            if (aFa1uSDK2 != null) {
                                aFa1uSDK2.AFAdRevenueData("onDeferredAppLinkDataFetched invocation failed");
                            }
                            return null;
                        }
                        Object obj2 = objArr[0];
                        if (obj2 != null) {
                            Bundle bundle2 = (Bundle) Bundle.class.cast(eduxx7.getMethod(cls, "getArgumentBundle", null).invoke(cls.cast(obj2), null));
                            if (bundle2 != null) {
                                string2 = bundle2.getString(AppLinkData.ARGUMENTS_NATIVE_URL);
                                string3 = bundle2.getString("target_url");
                                Bundle bundle3 = bundle2.getBundle("extras");
                                string = (bundle3 == null || (bundle = bundle3.getBundle(ShareConstants.DEEPLINK_CONTEXT)) == null) ? null : bundle.getString(ShareConstants.PROMO_CODE);
                            } else {
                                string = null;
                                string2 = null;
                                string3 = null;
                            }
                            AFa1uSDK aFa1uSDK3 = aFa1uSDK;
                            if (aFa1uSDK3 != null) {
                                aFa1uSDK3.getMediationNetwork(string2, string3, string);
                            }
                        } else {
                            AFa1uSDK aFa1uSDK4 = aFa1uSDK;
                            if (aFa1uSDK4 != null) {
                                aFa1uSDK4.getMediationNetwork(null, null, null);
                            }
                        }
                        return null;
                    }
                });
                String string = context.getString(context.getResources().getIdentifier("facebook_app_id", "string", context.getPackageName()));
                if (TextUtils.isEmpty(string)) {
                    aFa1uSDK2.AFAdRevenueData("Facebook app id not defined in resources");
                } else {
                    method.invoke(null, context, string, objNewProxyInstance);
                }
            } catch (ClassNotFoundException e) {
                AFLogger.afErrorLogForExcManagerOnly("FB class missing error", e);
                aFa1uSDK2.AFAdRevenueData(e.toString());
            } catch (IllegalAccessException e2) {
                AFLogger.afErrorLogForExcManagerOnly("FB illegal access", e2);
                aFa1uSDK2.AFAdRevenueData(e2.toString());
            } catch (NoSuchMethodException e3) {
                AFLogger.afErrorLogForExcManagerOnly("FB method missing error", e3);
                aFa1uSDK2.AFAdRevenueData(e3.toString());
            } catch (InvocationTargetException e4) {
                AFLogger.afErrorLogForExcManagerOnly("FB invocation error", e4);
                aFa1uSDK2.AFAdRevenueData(e4.toString());
            }
        }
    }

    @Override // com.appsflyer.internal.AFa1bSDK
    public final void getMonetizationNetwork(boolean z) {
        this.getMonetizationNetwork = z;
    }

    @Override // com.appsflyer.internal.AFa1bSDK
    public final boolean getRevenue() {
        if (!getMonetizationNetwork()) {
            return false;
        }
        Map<String, Object> map = this.getRevenue;
        return map == null || map.isEmpty();
    }

    private boolean getMonetizationNetwork() {
        return this.getMonetizationNetwork;
    }
}