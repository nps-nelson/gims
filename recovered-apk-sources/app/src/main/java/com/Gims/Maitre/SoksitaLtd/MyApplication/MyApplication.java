package com.Gims.Maitre.SoksitaLtd.MyApplication;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.C0232k0;
import androidx.lifecycle.InterfaceC0218e;
import androidx.lifecycle.InterfaceC0255w;
import com.google.ads.mediation.C3073d;
import com.onesignal.OneSignal;
import java.util.Date;
import p047d3.C3981a;
import p088g6.C4328g;
import p142l3.C4782k;

/* JADX INFO: loaded from: classes.dex */
public class MyApplication extends Application implements Application.ActivityLifecycleCallbacks, InterfaceC0218e {

    /* JADX INFO: renamed from: m */
    public Activity f2194m;

    /* JADX INFO: renamed from: n */
    public C4782k f2195n;

    /* JADX INFO: renamed from: o */
    public C3981a f2196o;

    /* JADX INFO: renamed from: a */
    public final void m1336a() {
        super.onCreate();
        registerActivityLifecycleCallbacks(this);
        C0232k0.f902u.f908r.mo655a(this);
        this.f2196o = new C3981a(getApplicationContext(), 1);
        C4782k c4782k = new C4782k();
        c4782k.f5683a = null;
        c4782k.f5684b = false;
        c4782k.f5685c = false;
        c4782k.f5686d = 0L;
        this.f2195n = c4782k;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (!this.f2196o.f3389a.getString("OpenAdNetwork", "").equalsIgnoreCase("admob") || this.f2195n.f5685c) {
            return;
        }
        this.f2194m = activity;
    }

    @Override // android.app.Application
    public final void onCreate() {
        m1336a();
        if (TextUtils.isEmpty("")) {
            OneSignal.initWithContext(getApplicationContext(), "");
        }
    }

    @Override // androidx.lifecycle.InterfaceC0218e
    public final void onStart(InterfaceC0255w interfaceC0255w) {
        if (this.f2196o.f3389a.getString("OpenAdNetwork", "").equalsIgnoreCase("admob")) {
            C4782k c4782k = this.f2195n;
            Activity activity = this.f2194m;
            C4328g c4328g = new C4328g(4);
            if (c4782k.f5685c) {
                return;
            }
            if (c4782k.f5683a == null || new Date().getTime() - c4782k.f5686d >= 14400000) {
                c4782k.m3695a(activity);
            } else {
                if (activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                c4782k.f5685c = true;
                c4782k.f5683a.setFullScreenContentCallback(new C3073d(c4782k, c4328g, activity));
                c4782k.f5683a.show(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
