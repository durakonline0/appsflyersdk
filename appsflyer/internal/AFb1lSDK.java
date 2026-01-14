package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFb1aSDK;
import defpackage.jmXNLOQrjt9YIjqLV7qIjFKvbNuIy;
import defpackage.rpEbY1O6Mci;
import defpackage.u8YLAEbZmgCIlM;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
final class AFb1lSDK implements Application.ActivityLifecycleCallbacks {
    private volatile boolean AFAdRevenueData;

    @NotNull
    private final Runnable component1;
    private ScheduledFuture<?> component4;

    @NotNull
    private final AFa1rSDK getCurrencyIso4217Code;

    @NotNull
    private final ScheduledExecutorService getMediationNetwork;

    @NotNull
    private final AFi1kSDK getMonetizationNetwork;

    @NotNull
    final AFb1aSDK.AFa1ySDK getRevenue;

    public AFb1lSDK(@NotNull ScheduledExecutorService scheduledExecutorService, @NotNull AFa1rSDK aFa1rSDK, @NotNull AFi1kSDK aFi1kSDK, @NotNull AFb1aSDK.AFa1ySDK aFa1ySDK) {
        Intrinsics.checkNotNullParameter(scheduledExecutorService, "");
        Intrinsics.checkNotNullParameter(aFa1rSDK, "");
        Intrinsics.checkNotNullParameter(aFi1kSDK, "");
        Intrinsics.checkNotNullParameter(aFa1ySDK, "");
        this.getMediationNetwork = scheduledExecutorService;
        this.getCurrencyIso4217Code = aFa1rSDK;
        this.getMonetizationNetwork = aFi1kSDK;
        this.getRevenue = aFa1ySDK;
        this.component1 = new gyyNCCFV6l(this, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMediationNetwork(AFb1lSDK aFb1lSDK, Activity activity) {
        Object objGqAfB3RmclakAxSTU3u3yxtna5h6;
        Intrinsics.checkNotNullParameter(aFb1lSDK, "");
        Intrinsics.checkNotNullParameter(activity, "");
        try {
            u8YLAEbZmgCIlM u8ylaebzmgcilm = rpEbY1O6Mci.cI6eXgojI3ZT6ZT0K2Zvm;
            aFb1lSDK.getRevenue.getMonetizationNetwork(new AFh1rSDK(activity, aFb1lSDK.getMonetizationNetwork));
            objGqAfB3RmclakAxSTU3u3yxtna5h6 = Unit.bOsh5AT0NCg9W7;
        } catch (Throwable th) {
            u8YLAEbZmgCIlM u8ylaebzmgcilm2 = rpEbY1O6Mci.cI6eXgojI3ZT6ZT0K2Zvm;
            objGqAfB3RmclakAxSTU3u3yxtna5h6 = jmXNLOQrjt9YIjqLV7qIjFKvbNuIy.GqAfB3RmclakAxSTU3u3yxtna5h6(th);
        }
        Throwable thBOsh5AT0NCg9W7 = rpEbY1O6Mci.bOsh5AT0NCg9W7(objGqAfB3RmclakAxSTU3u3yxtna5h6);
        if (thBOsh5AT0NCg9W7 != null) {
            AFLogger.afErrorLog("Listener thrown an exception: ", thBOsh5AT0NCg9W7, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRevenue(AFb1lSDK aFb1lSDK) {
        Object objGqAfB3RmclakAxSTU3u3yxtna5h6;
        Intrinsics.checkNotNullParameter(aFb1lSDK, "");
        aFb1lSDK.AFAdRevenueData = false;
        try {
            u8YLAEbZmgCIlM u8ylaebzmgcilm = rpEbY1O6Mci.cI6eXgojI3ZT6ZT0K2Zvm;
            aFb1lSDK.getRevenue.getMediationNetwork();
            objGqAfB3RmclakAxSTU3u3yxtna5h6 = Unit.bOsh5AT0NCg9W7;
        } catch (Throwable th) {
            u8YLAEbZmgCIlM u8ylaebzmgcilm2 = rpEbY1O6Mci.cI6eXgojI3ZT6ZT0K2Zvm;
            objGqAfB3RmclakAxSTU3u3yxtna5h6 = jmXNLOQrjt9YIjqLV7qIjFKvbNuIy.GqAfB3RmclakAxSTU3u3yxtna5h6(th);
        }
        Throwable thBOsh5AT0NCg9W7 = rpEbY1O6Mci.bOsh5AT0NCg9W7(objGqAfB3RmclakAxSTU3u3yxtna5h6);
        if (thBOsh5AT0NCg9W7 != null) {
            AFLogger.afErrorLog("Background task failed with a throwable: ", thBOsh5AT0NCg9W7);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "");
        AFa1rSDK aFa1rSDK = this.getCurrencyIso4217Code;
        Intent intent = activity.getIntent();
        if (((intent == null || !"android.intent.action.VIEW".equals(intent.getAction())) ? null : intent.getData()) != null && intent != aFa1rSDK.getCurrencyIso4217Code) {
            aFa1rSDK.getCurrencyIso4217Code = intent;
        }
        this.getMonetizationNetwork.getMonetizationNetwork(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
        if (this.AFAdRevenueData) {
            ScheduledExecutorService scheduledExecutorService = this.getMediationNetwork;
            Runnable runnable = this.component1;
            AFb1aSDK.Companion aFa1uSDK = AFb1aSDK.INSTANCE;
            this.component4 = scheduledExecutorService.schedule(runnable, AFb1aSDK.Companion.getRevenue(), TimeUnit.MILLISECONDS);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
        if (!this.AFAdRevenueData) {
            this.AFAdRevenueData = true;
            this.getMediationNetwork.execute(new jXlo6iooTYc9(0, this, activity));
        } else {
            ScheduledFuture<?> scheduledFuture = this.component4;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "");
        Intrinsics.checkNotNullParameter(bundle, "");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
    }
}